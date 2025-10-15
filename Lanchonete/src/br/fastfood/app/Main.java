package br.fastfood.app;

import java.util.Scanner;
import br.fastfood.facade.ComboFacade;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ComboFacade facade = new ComboFacade();

        System.out.println("╔════════════════════════════════╗");
        System.out.println("║   LANCHONETE FAST-FOOD        ║");
        System.out.println("╚════════════════════════════════╝");

        boolean continuar = true;

        while (continuar) {
            exibirMenu();

            System.out.print("\n🍽️ Sua escolha: ");
            int escolha = scanner.nextInt();

            if (escolha == 0) {
                System.out.println("🙏 Obrigado pela preferência! 👋");
                continuar = false;
            } else if (escolha >= 1 && escolha <= 3) {
                facade.criarCombo(escolha);
                System.out.println(); // linha em branco
                facade.exibirItens(); // ← já exibe com emojis e total
            } else {
                System.out.println("❌ Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== MENU DE COMBOS ===");
        System.out.println("1 – Combo Master    🍔🥤🍰 (R$ 35,90)");
        System.out.println("2 – Super Combo     🍔🥤🍰 (R$ 32,50)");
        System.out.println("3 – Combo Kids      🍔🥤🍰 (R$ 22,90)");
        System.out.println("0 – Sair 🚪");
    }
}
