public class Frota implements Setor {
    private int quantidadeVeiculos;
    private String responsavel;
    private int nivelManutencao;
    private boolean veiculosSeguros;
    private int quantidadeMotoristas;

    public Frota(int quantidadeVeiculos, String responsavel, int nivelManutencao,
                 boolean veiculosSeguros, int quantidadeMotoristas) {
        this.quantidadeVeiculos = quantidadeVeiculos;
        this.responsavel = responsavel;
        this.nivelManutencao = nivelManutencao;
        this.veiculosSeguros = veiculosSeguros;
        this.quantidadeMotoristas = quantidadeMotoristas;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }

    // Getters
    public int getQuantidadeVeiculos() { return quantidadeVeiculos; }
    public String getResponsavel() { return responsavel; }
    public int getNivelManutencao() { return nivelManutencao; }
    public boolean isVeiculosSeguros() { return veiculosSeguros; }
    public int getQuantidadeMotoristas() { return quantidadeMotoristas; }
}