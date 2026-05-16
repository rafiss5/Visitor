public class Producao implements Setor {
    private int quantidadeColaboradores;
    private String responsavel;
    private int nivelProdutividade;
    private boolean maquinasOk;
    private boolean epiUtilizado;

    public Producao(int quantidadeColaboradores, String responsavel, int nivelProdutividade,
                    boolean maquinasOk, boolean epiUtilizado) {
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.responsavel = responsavel;
        this.nivelProdutividade = nivelProdutividade;
        this.maquinasOk = maquinasOk;
        this.epiUtilizado = epiUtilizado;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }

    public int getQuantidadeColaboradores() { return quantidadeColaboradores; }
    public String getResponsavel() { return responsavel; }
    public int getNivelProdutividade() { return nivelProdutividade; }
    public boolean isMaquinasOk() { return maquinasOk; }
    public boolean isEpiUtilizado() { return epiUtilizado; }
}