package org.example;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Setter
@Getter
@ToString
@EqualsAndHashCode
public class Pedido implements Subject{
    private static final AtomicLong id = new AtomicLong(0);
    private String nomePrato;
    private StatusPedido statusPedido;
    private List<Observer> observerList;

    public Pedido(String nomePrato){
        this.id.getAndIncrement();
        this.nomePrato = nomePrato;
        this.statusPedido = null;
        this.observerList = new ArrayList<>();
    }

    public void alterarStatus(StatusPedido s){
        this.setStatusPedido(s);
        notifyObserver();
    }

    @Override
    public void attach(Observer o) {
        this.observerList.add(o);
    }

    @Override
    public void dettach(Observer o) {
        this.observerList.remove(o);
    }

    @Override
    public void notifyObserver() {
        for (Observer o : observerList){
            o.update(this);
        }
    }

    @Override
    public Object getUpdate() {
        return this.getStatusPedido();
    }
}
