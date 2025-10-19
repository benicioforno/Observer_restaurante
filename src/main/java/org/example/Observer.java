package org.example;

public interface Observer {
    void update(Subject s);
    void setSubject(Subject s);
}
