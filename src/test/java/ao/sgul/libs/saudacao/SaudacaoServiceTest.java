package ao.sgul.libs.saudacao;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SaudacaoServiceTest {

    @Test
    void saudaNome() {
        assertEquals("Olá, Sambongo!", new SaudacaoService("Olá").saudar("Sambongo"));
    }

    @Test
    void saudaNomeAusente() {
        assertEquals("Olá, amigo!", new SaudacaoService("Olá").saudar(null));
        assertEquals("Olá, amigo!", new SaudacaoService("Olá").saudar("  "));
    }

    @Test
    void prefixoPersonalizado() {
        assertEquals("Bom dia, João!", new SaudacaoService("Bom dia").saudar(" João "));
        assertThrows(IllegalArgumentException.class, () -> new SaudacaoService(" "));
    }
}
