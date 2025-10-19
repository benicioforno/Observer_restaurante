package org.example;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Setter
@Getter
@ToString
@EqualsAndHashCode
public class Garcom implements Observer{
    private static final AtomicLong id = new AtomicLong(0);
    private String nome;
    private List<Subject> subjectList;

    public Garcom(String nome){
        this.id.getAndIncrement();
        this.nome = nome;
        this.subjectList = new ArrayList<>();
    }

    @Override
    public void update(Subject s) {
        if(s instanceof Pedido){
            Pedido p = (Pedido) s;
            if(p.getUpdate() == StatusPedido.PRONTO) {
                System.out.println("Pedido " + p.getNomePrato() + " saiu para entrega.");

                p.setStatusPedido(StatusPedido.ENTREGUE);

                System.out.println("Pedido " + p.getNomePrato() + " entregue, status do pedido " + p.getStatusPedido().toString().toLowerCase());
            }
        }
    }

    @Override
    public void setSubject(Subject s){
        this.subjectList.add(s);
    }
}
