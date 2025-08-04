import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AlunoTest {
    private Aluno aluno;
    ExamePsicologico examePsicologico;
    ExameTeorico exameTeorico;
    ExamePratico examePratico;

    @BeforeEach
    public void setUp() {
        aluno = new Aluno("Teste");
        examePsicologico = new ExamePsicologico();
        exameTeorico = new ExameTeorico();
        examePratico = new ExamePratico();
    }

    @Test
    public void testAlunoReprovadoExamePsicologico() {
        examePsicologico.adicionarReprovado(aluno);
        CarteiraHabilitacaoFacade facade = new CarteiraHabilitacaoFacade(examePratico, examePsicologico, exameTeorico);
        Assertions.assertFalse(facade.podeReceberCarteira(aluno));
    }

    @Test
    public void testAlunoReprovadoExameTeorico() {
        exameTeorico.adicionarReprovado(aluno);
        CarteiraHabilitacaoFacade facade = new CarteiraHabilitacaoFacade(examePratico, examePsicologico, exameTeorico);
        Assertions.assertFalse(facade.podeReceberCarteira(aluno));
    }

    @Test
    public void testAlunoReprovadoExamePratico() {
        examePratico.adicionarReprovado(aluno);
        CarteiraHabilitacaoFacade facade = new CarteiraHabilitacaoFacade(examePratico, examePsicologico, exameTeorico);
        Assertions.assertFalse(facade.podeReceberCarteira(aluno));
    }

    @Test
    public void testAlunoAprovadoTodosExames() {
        CarteiraHabilitacaoFacade facade = new CarteiraHabilitacaoFacade();
        Assertions.assertTrue(facade.podeReceberCarteira(aluno));
    }
}
