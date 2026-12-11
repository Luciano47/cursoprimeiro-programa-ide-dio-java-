/**
 * PrimeiroPrograma — primeiro programa em Java (curso DIO, IDE).
 *
 * Mostra os conceitos básicos de um programa Java:
 * saudação, variáveis, soma de dois números e uma tabuada resumida.
 * Roda em modo demonstração, sem precisar digitar nada.
 */
public class PrimeiroPrograma {

    static String saudacao(String nome) {
        return "Olá, " + nome + "! Bem-vindo ao seu primeiro programa em Java.";
    }

    static int somar(int a, int b) {
        return a + b;
    }

    static void tabuadaResumida(int numero) {
        System.out.println("Tabuada resumida do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("  %d x %2d = %3d%n", numero, i, numero * i);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Primeiro Programa em Java ===");
        System.out.println(saudacao("Luciano"));

        int a = 15;
        int b = 27;
        int soma = somar(a, b);
        System.out.printf("Soma: %d + %d = %d%n", a, b, soma);

        double media = soma / 2.0;
        System.out.printf("Média dos dois números: %.1f%n", media);

        tabuadaResumida(7);

        // Verificações simples (teste embutido)
        boolean ok = somar(2, 3) == 5
                && somar(-4, 4) == 0
                && saudacao("Ana").contains("Ana");
        System.out.println(ok ? "Teste: OK ✅" : "Teste: FALHOU ❌");
        if (!ok) {
            System.exit(1);
        }
    }
}
