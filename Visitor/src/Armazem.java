public class Armazem implements Setor {
    private int quantidadeColaboradores;
    private String responsavel;
    private int nivelRisco;
    private int quantidadeEquipamentos;
    private boolean organizado;
    private boolean pendenciaEstrutural;

    public Armazem(int quantidadeColaboradores, String responsavel, int nivelRisco,
                   int quantidadeEquipamentos, boolean organizado, boolean pendenciaEstrutural) {
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.responsavel = responsavel;
        this.nivelRisco = nivelRisco;
        this.quantidadeEquipamentos = quantidadeEquipamentos;
        this.organizado = organizado;
        this.pendenciaEstrutural = pendenciaEstrutural;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }

    public int getQuantidadeColaboradores() { return quantidadeColaboradores; }
    public String getResponsavel() { return responsavel; }
    public int getNivelRisco() { return nivelRisco; }
    public int getQuantidadeEquipamentos() { return quantidadeEquipamentos; }
    public boolean isOrganizado() { return organizado; }
    public boolean isPendenciaEstrutural() { return pendenciaEstrutural; }
}
