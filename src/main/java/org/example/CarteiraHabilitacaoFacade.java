package org.example;

public class CarteiraHabilitacaoFacade {
    private ExamePratico examePratico;
    private ExamePsicologico examePsicologico;
    private ExameTeorico exameTeorico;

    public CarteiraHabilitacaoFacade() {
        this.examePratico = new ExamePratico();
        this.examePsicologico = new ExamePsicologico();
        this.exameTeorico = new ExameTeorico();
    }

    public CarteiraHabilitacaoFacade(ExamePratico examePratico, ExamePsicologico examePsicologico, ExameTeorico exameTeorico) {
        this.examePratico = examePratico;
        this.examePsicologico = examePsicologico;
        this.exameTeorico = exameTeorico;
    }

    public boolean podeReceberCarteira(Aluno aluno) {
        return examePratico.estaAprovado(aluno)
            && examePsicologico.estaAprovado(aluno)
            && exameTeorico.estaAprovado(aluno);
    }
}
