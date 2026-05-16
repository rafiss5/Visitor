public class Administrativo implements Setor {
    private int quantidadeColaboradores;
    private String responsavel;
    private boolean documentosOk;
    private boolean conformidadeNormas;
    private int quantidadeComputadores;

    public Administrativo(int quantidadeColaboradores, String responsavel,
                          boolean documentosOk, boolean conformidadeNormas, int quantidadeComputadores) {
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.responsavel = responsavel;
        this.documentosOk = documentosOk;
        this.conformidadeNormas = conformidadeNormas;
        this.quantidadeComputadores = quantidadeComputadores;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }

    public int getQuantidadeColaboradores() { return quantidadeColaboradores; }
    public String getResponsavel() { return responsavel; }
    public boolean isDocumentosOk() { return documentosOk; }
    public boolean isConformidadeNormas() { return conformidadeNormas; }
    public int getQuantidadeComputadores() { return quantidadeComputadores; }
}