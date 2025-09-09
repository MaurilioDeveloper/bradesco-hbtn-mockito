package mockito;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class CalculadoraTest {

    @Mock
    private ServicoMatematico servico;

    @InjectMocks
    private Calculadora calculadora;

    @Test
    void deveSomarUsandoServicoMockado() {
        // arrange
        when(servico.somar(2, 3)).thenReturn(5);

        // act
        int resultado = calculadora.soma(2, 3);

        // assert
        assertEquals(5, resultado);
        verify(servico).somar(2, 3);
        verifyNoMoreInteractions(servico);
    }
}
