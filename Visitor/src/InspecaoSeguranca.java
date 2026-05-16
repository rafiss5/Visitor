public class InspecaoSeguranca implements VisitanteSetor {
    @Override
    public void visitar(Armazem armazem) {
        System.out.println("\n=== INSPEÇÃO DE SEGURANÇA - ARMAZÉM ===");
        System.out.println("Responsável: " + armazem.getResponsavel());
        System.out.println("Nível de risco: " + armazem.getNivelRisco() + "/10");
        System.out.println("Quantidade de equipamentos: " + armazem.getQuantidadeEquipamentos());

        if (armazem.getNivelRisco() > 7) {
            System.out.println("  ALERTA: Nível de risco elevado! Necessário revisão urgente.");
        } else {
            System.out.println(" Nível de risco aceitável.");
        }

        if (armazem.isPendenciaEstrutural()) {
            System.out.println("  Pendência estrutural identificada!");
        } else {
            System.out.println(" Sem pendências estruturais.");
        }

        System.out.println("Status: " + (armazem.isOrganizado() ? "Organizado" : "Desorganizado"));
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("\n=== INSPEÇÃO DE SEGURANÇA - ADMINISTRATIVO ===");
        System.out.println("Responsável: " + administrativo.getResponsavel());
        System.out.println("Quantidade de colaboradores: " + administrativo.getQuantidadeColaboradores());

        if (administrativo.isConformidadeNormas()) {
            System.out.println(" Documentação e normas em conformidade.");
        } else {
            System.out.println("  Não conformidade com normas identificada!");
        }

        System.out.println("Status dos documentos: " + (administrativo.isDocumentosOk() ? "OK" : "Pendente"));
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("\n=== INSPEÇÃO DE SEGURANÇA - FROTA ===");
        System.out.println("Responsável: " + frota.getResponsavel());
        System.out.println("Quantidade de veículos: " + frota.getQuantidadeVeiculos());
        System.out.println("Quantidade de motoristas: " + frota.getQuantidadeMotoristas());
        System.out.println("Nível de manutenção: " + frota.getNivelManutencao() + "/10");

        if (frota.isVeiculosSeguros()) {
            System.out.println(" Todos os veículos possuem itens de segurança.");
        } else {
            System.out.println("  Veículos sem itens de segurança obrigatórios!");
        }

        if (frota.getNivelManutencao() < 5) {
            System.out.println("  Manutenção abaixo do recomendado!");
        } else {
            System.out.println(" Manutenção em dia.");
        }
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("\n=== INSPEÇÃO DE SEGURANÇA - PRODUÇÃO ===");
        System.out.println("Responsável: " + producao.getResponsavel());
        System.out.println("Quantidade de colaboradores: " + producao.getQuantidadeColaboradores());

        if (producao.isEpiUtilizado()) {
            System.out.println(" EPIs sendo utilizados corretamente.");
        } else {
            System.out.println("  CRÍTICO: Colaboradores sem EPI!");
        }

        if (producao.isMaquinasOk()) {
            System.out.println(" Máquinas em condições seguras.");
        } else {
            System.out.println(" Máquinas com problemas de segurança!");
        }

        System.out.println("Nível de produtividade: " + producao.getNivelProdutividade() + "/10");
    }
}


