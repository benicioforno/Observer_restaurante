package org.example;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Setter @Getter
@ToString @EqualsAndHashCode
public class Cozinheiro implements Observer{
    private static final AtomicLong id = new AtomicLong(0);
    private String nome;
    private List<Subject> subjectList;

    public Cozinheiro(String nome){
        this.id.getAndIncrement();
        this.nome = nome;
        this.subjectList = new ArrayList<>();
    }

    @Override
    public void update(Subject s){
        if (s instanceof Pedido){
            Pedido p = (Pedido) s;
            if(p.getUpdate() == StatusPedido.AGUARDANDO) {
                System.out.println("Cozinheiro " + getNome() + " está preparando pedido " + p.getNomePrato());
                System.out.println("Cozinheiro " + getNome() + " terminou o pedido " + p.getNomePrato() + ", status do pedido " + p.getStatusPedido().toString().toLowerCase());
                p.alterarStatus(StatusPedido.PRONTO);
            }
        }
    }

    @Override
    public void setSubject(Subject s){
        this.subjectList.add(s);
    }
}
