public class AvaliacaoLimpeza implements VisitanteSetor {
    @Override
    public void visitar(Armazem armazem) {
        System.out.println("\n=== AVALIAÇÃO DE LIMPEZA - ARMAZÉM ===");
        System.out.println("Status de organização: " + (armazem.isOrganizado() ? "Organizado" : "Desorganizado"));

        if (armazem.isOrganizado()) {
            System.out.println(" Armazém bem organizado e limpo.");
        } else {
            System.out.println("  Necessita de reorganização e limpeza.");
        }

        System.out.println("Pontos críticos: " + (armazem.isPendenciaEstrutural() ?
                "Pendências estruturais podem acumular sujeira" : "Sem pontos críticos"));
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("\n=== AVALIAÇÃO DE LIMPEZA - ADMINISTRATIVO ===");
        System.out.println("Ambiente administrativo avaliado.");
        System.out.println("Quantidade de estações de trabalho: " + administrativo.getQuantidadeComputadores());

        if (administrativo.isDocumentosOk()) {
            System.out.println(" Documentação organizada e arquivada.");
        } else {
            System.out.println("  Documentação desorganizada afetando limpeza.");
        }

        System.out.println("Recomendação: Manter rotina de limpeza e organização.");
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("\n=== AVALIAÇÃO DE LIMPEZA - FROTA ===");
        System.out.println("Quantidade de veículos: " + frota.getQuantidadeVeiculos());

        if (frota.getNivelManutencao() > 6) {
            System.out.println("Veículos com boa aparência e limpeza.");
        } else {
            System.out.println("  Veículos necessitando limpeza externa e interna.");
        }

        System.out.println("Verificar periodicamente a limpeza dos veículos.");
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("\n=== AVALIAÇÃO DE LIMPEZA - PRODUÇÃO ===");
        System.out.println("Setor de produção com " + producao.getQuantidadeColaboradores() + " colaboradores.");

        if (producao.isMaquinasOk()) {
            System.out.println(" Máquinas limpas e conservadas.");
        } else {
            System.out.println("️ Máquinas sujas necessitando limpeza.");
        }

        System.out.println("Observação: Setor de produção requer limpeza diária.");
        System.out.println("Nível de produtividade atual: " + producao.getNivelProdutividade() + "/10");
    }
}