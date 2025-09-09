package mockito;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BancoServiceTest {

    @Test
    public void testConsultarSaldo() {
        // Criando mock do repositório
        ContaRepository repo = mock(ContaRepository.class);

        // Criando conta simulada
        Conta conta = new Conta("123", 100.0);

        // Definindo comportamento do mock
        when(repo.buscarConta("123")).thenReturn(conta);

        // Criando serviço com o mock
        BancoService service = new BancoService(repo);

        // Testando consulta de saldo
        double saldo = service.consultarSaldo("123");

        // Verificando se o saldo está correto
        assertEquals(100.0, saldo, 0.0001);

        // Verificando se o método buscarConta foi chamado
        verify(repo, times(1)).buscarConta("123");
        verifyNoMoreInteractions(repo);
    }

    @Test
    public void testDepositar() {
        // Criando mock do repositório
        ContaRepository repo = mock(ContaRepository.class);

        // Criando conta simulada
        Conta conta = new Conta("123", 100.0);

        // Definindo comportamento do mock
        when(repo.buscarConta("123")).thenReturn(conta);

        // Criando serviço com o mock
        BancoService service = new BancoService(repo);

        // Executando depósito
        service.depositar("123", 50.0);

        // Verificando se o saldo foi atualizado
        assertEquals(150.0, conta.getSaldo(), 0.0001);

        // Verificando se os métodos foram chamados corretamente
        verify(repo, times(1)).buscarConta("123");
        verify(repo, times(1)).salvar(conta);
        verifyNoMoreInteractions(repo);
    }
}
