import org.example.ControleAcademicoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ControleAcademicoServiceTest {
    private final ControleAcademicoService service = new ControleAcademicoService();

    @Test
    public void testAprovadoComMedia7efreque75(){
        String resultado = service.verificarSituacao(7.0, 75);
        assertEquals("Aprovado", resultado);
    }

    @Test
    public void testaAprovadoComMediaAcimade7(){
        String resultado = service.verificarSituacao(8.5, 90);
        assertEquals("Aprovado", resultado);
    }

    @Test
    public void testProvaFinal(){
        String resultado = service.verificarSituacao(6.0, 75);
        assertEquals("Prova Final", resultado);
    }

    @Test
    public void testReprovadoPorMedia(){
        String resultado = service.verificarSituacao(3.5, 75);
        assertEquals("Reprovado", resultado);
    }

    @Test
    public void testReprovadoPorFrequencia(){
        String resultado = service.verificarSituacao(7.0, 60);
        assertEquals("Reprovado", resultado);
    }
}