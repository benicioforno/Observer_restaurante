package org.example;

public interface Subject {
    void attach(Observer o);
    void dettach(Observer o);
    void notifyObserver();
    Object getUpdate();
}
