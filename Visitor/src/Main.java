import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Armazem armazem = new Armazem(15, "Carlos Silva", 8, 50, false, true);
        Administrativo administrativo = new Administrativo(20, "Ana Souza", true, true, 25);
        Frota frota = new Frota(12, "Roberto Santos", 4, false, 18);
        Producao producao = new Producao(50, "Marcos Lima", 7, true, true);

        List<Setor> setores = new ArrayList<>();
        setores.add(armazem);
        setores.add(administrativo);
        setores.add(frota);
        setores.add(producao);

        InspecaoSeguranca inspecaoSeguranca = new InspecaoSeguranca();
        AvaliacaoLimpeza avaliacaoLimpeza = new AvaliacaoLimpeza();

        System.out.println("=".repeat(60));
        System.out.println("    SISTEMA DE INSPEÇÃO EMPRESARIAL");
        System.out.println("=".repeat(60));

        System.out.println("\n\n" + "=".repeat(60));
        System.out.println("         INSPEÇÃO DE SEGURANÇA");
        System.out.println("=".repeat(60));

        for (Setor setor : setores) {
            setor.aceitar(inspecaoSeguranca);
        }

        System.out.println("\n\n" + "=".repeat(60));
        System.out.println("         AVALIAÇÃO DE LIMPEZA");
        System.out.println("=".repeat(60));

        for (Setor setor : setores) {
            setor.aceitar(avaliacaoLimpeza);
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("         INSPEÇÕES FINALIZADAS");
        System.out.println("=".repeat(60));

        System.out.println("\n Benefício do padrão Visitor:");
        System.out.println("As operações de inspeção são executadas sem modificar as classes dos setores.");
        System.out.println("Cada visitante sabe como tratar cada tipo de setor de forma específica.");
        System.out.println("Novas operações podem ser adicionadas criando novos visitantes!");
    }
}