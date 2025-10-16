/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio.pkg2;

/**
 *
 * @author Aluno
 */
public class Desafio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        import java.util.*; 
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CaixaRapidoRefatorado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria("João", 1000.0);
        ServicoCambio cambio = new ServicoCambio();
        SimuladorEmprestimo emprestimo = new SimuladorEmprestimo();
        ExtratoBancario extrato = new ExtratoBancario(conta);

        int opcao;
        do {
            System.out.println("==== CAIXA RÁPIDO ====");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Câmbio (Real -> Dólar)");
            System.out.println("5 - Simular Empréstimo");
            System.out.println("6 - Ver Extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual: R$ " + conta.getSaldo());
                    break;
                case 2:
                    System.out.print("Valor para depósito: ");
                    double dep = sc.nextDouble();
                    conta.depositar(dep);
                    extrato.registrarMovimento(new Movimentacao("Depósito", dep));
                    break;
                case 3:
                    System.out.print("Valor para saque: ");
                    double saque = sc.nextDouble();
                    if (conta.sacar(saque)) {
                        extrato.registrarMovimento(new Movimentacao("Saque", -saque));
                    }
                    break;
                case 4:
                    System.out.print("Valor em reais: ");
                    double valorReais = sc.nextDouble();
                    double valorDolar = cambio.converterRealParaDolar(valorReais);
                    System.out.printf("Valor em dólar: US$ %.2f%n", valorDolar);
                    break;
                case 5:
                    System.out.print("Valor do empréstimo: ");
                    double valorEmprestimo = sc.nextDouble();
                    System.out.print("Meses para pagar: ");
                    int meses = sc.nextInt();
                    emprestimo.simular(valorEmprestimo, meses);
                    break;
                case 6:
                    extrato.mostrarExtrato();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 0);

        sc.close();
    }
}

class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
            return false;
        }
    }
}

class ServicoCambio {
    private static final double TAXA_DOLAR = 5.60;

    public double converterRealParaDolar(double valorEmReais) {
        if (valorEmReais <= 0) {
            System.out.println("Valor inválido para conversão!");
            return 0;
        }
        return valorEmReais / TAXA_DOLAR;
    }
}

class Movimentacao {
    private String tipo;
    private double valor;
    private String dataHora;

    public Movimentacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getDescricao() {
        return dataHora + " - " + tipo + ": R$ " + String.format("%.2f", valor);
    }
}

class ExtratoBancario {
    private List<Movimentacao> movimentacoes;
    private ContaBancaria conta;

    public ExtratoBancario(ContaBancaria conta) {
        this.conta = conta;
        this.movimentacoes = new ArrayList<>();
    }

    public void registrarMovimento(Movimentacao mov) {
        movimentacoes.add(mov);
    }

    public void mostrarExtrato() {
        System.out.println("=== Extrato da Conta de " + conta.getTitular() + " ===");
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
        } else {
            for (Movimentacao m : movimentacoes) {
                System.out.println(m.getDescricao());
            }
        }
        System.out.println("Saldo atual: R$ " + conta.getSaldo());
    }
}

class SimuladorEmprestimo {
    public void simular(double valor, int meses) {
        double taxaJuros = 0.02; // 2% ao mês
        double total = valor * Math.pow(1 + taxaJuros, meses);
        double parcela = total / meses;
        System.out.printf("Valor total a pagar: R$ %.2f%n", total);
        System.out.printf("Valor da parcela mensal: R$ %.2f%n", parcela);
    }
}

