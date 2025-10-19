package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Garcom g = new Garcom("Benicio");
        Cozinheiro c = new Cozinheiro("Marcela");

        Pedido p1 = new Pedido("Macarrao com almondegas");
        Pedido p2 = new Pedido("Hamburguer");

        p1.attach(g);
        p1.attach(c);
        p2.attach(g);
        p2.attach(c);

        g.setSubject(p1);
        g.setSubject(p2);
        c.setSubject(p1);
        c.setSubject(p2);

        p1.alterarStatus(StatusPedido.AGUARDANDO);
        p2.alterarStatus(StatusPedido.AGUARDANDO);
    }
}