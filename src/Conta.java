class Conta {
    String titular;
    int numero;
    double saldo;
    final double TAXA_OPERACAO = 0.50;

    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor - TAXA_OPERACAO;
            System.out.println("Depósito realizado com sucesso!");
            mostrarSaldo();
        } else {
            System.out.println("Valor inválido para depósito!");
        }
    }

    void sacar(double valor) {
        double valorTotal = valor + TAXA_OPERACAO;
        if (valorTotal > saldo) {
            System.out.println("Saldo insuficiente para saque!");
        } else if (valor <= 0) {
            System.out.println("Valor inválido para saque!");
        } else {
            saldo -= valorTotal;
            System.out.println("Saque realizado com sucesso!");
            mostrarSaldo();
        }
    }

    void transferir(double valor, int contaDestino) {
        double valorTotal = valor + TAXA_OPERACAO;
        if (valorTotal > saldo) {
            System.out.println("Saldo insuficiente para transferência!");
        } else if (valor <= 0) {
            System.out.println("Valor inválido para transferência!");
        } else {
            saldo -= valorTotal;
            System.out.println("Transferência de R$" + valor + " para conta " + contaDestino + " realizada com sucesso!");
            mostrarSaldo();
        }
    }

    void pagar(double valor) {
        double valorTotal = valor + TAXA_OPERACAO;
        if (valorTotal > saldo) {
            System.out.println("Saldo insuficiente para pagamento!");
        } else if (valor <= 0) {
            System.out.println("Valor inválido para pagamento!");
        } else {
            saldo -= valorTotal;
            System.out.println("Pagamento de R$" + valor + " realizado com sucesso!");
            mostrarSaldo();
        }
    }

    void mostrarSaldo() {
        System.out.println("Saldo atual: R$" + String.format("%.2f", saldo));
    }

    void mostrarInformacoes() {
        System.out.println("\nInformações da Conta:");
        System.out.println("Titular: " + titular);
        System.out.println("Número da Conta: " + numero);
        System.out.println("Saldo: R$" + String.format("%.2f", saldo));
    }
}