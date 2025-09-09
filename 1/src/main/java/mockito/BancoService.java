package mockito;

public class BancoService {
    private final ContaRepository contaRepository;

    public BancoService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public double consultarSaldo(String numeroConta) {
        Conta conta = contaRepository.buscarConta(numeroConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada: " + numeroConta);
        }
        return conta.getSaldo();
    }

    public void depositar(String numeroConta, double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de depósito inválido: " + valor);
        }
        Conta conta = contaRepository.buscarConta(numeroConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada: " + numeroConta);
        }
        conta.setSaldo(conta.getSaldo() + valor);
        contaRepository.salvar(conta);
    }
}
