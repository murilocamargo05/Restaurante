package br.fastfood.facade;

import br.fastfood.model.Burger;
import br.fastfood.model.Bebida;
import br.fastfood.model.Sobremesa;
import br.fastfood.model.Combo;
import br.fastfood.model.ItemCombo;


public class ComboFacade {
    private Combo combo;

    public void criarCombo(int codigo) {
        switch (codigo) {
            case 1:
                combo = new Combo(
                        new Burger("Big Cheddar", 18.00),
                        new Bebida("Coca-Cola", 8.00),
                        new Sobremesa("Sundae", 9.90)
                );
                break;
            case 2:
                combo = new Combo(
                        new Burger("Mega Bacon", 16.00),
                        new Bebida("Guaraná", 7.50),
                        new Sobremesa("Torta de Maçã", 9.00)
                );
                break;
            case 3:
                combo = new Combo(
                        new Burger("Mini Burger", 12.00),
                        new Bebida("Suco Laranja", 6.00),
                        new Sobremesa("Sorvete", 4.90)
                );
                break;
            default:
                System.out.println("Código de combo inválido!");
                break;
        }
    }

    public void exibirItens() {
        if (combo == null) {
            System.out.println("Nenhum combo criado ainda!");
            return;
        }

        System.out.println("╔════════════════════════════════╗");
        System.out.println("║   DETALHES DO PEDIDO           ║");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("🍔 Burger    : " + combo.getBurger().getNome() + " (R$ " + String.format("%.2f", combo.getBurger().getPreco()) + ")");
        System.out.println("🥤 Bebida    : " + combo.getBebida().getNome() + " (R$ " + String.format("%.2f", combo.getBebida().getPreco()) + ")");
        System.out.println("🍰 Sobremesa : " + combo.getSobremesa().getNome() + " (R$ " + String.format("%.2f", combo.getSobremesa().getPreco()) + ")");
        System.out.printf("💰 TOTAL     : R$ %.2f\n", getPrecoTotal());
    }


    public double getPrecoTotal() {
        if (combo != null) {
            return combo.getPrecoTotal();
        }
        return 0.0;
    }
}
