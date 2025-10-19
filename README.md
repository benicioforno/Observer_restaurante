# Padrão Observer em um Restaurante (Observer_restaurante)

Um projeto Java simples para demonstrar a implementação do Padrão de Design **Observer** (Observador) no contexto de um restaurante.

Neste cenário:
* `Pedido` é o **Subject** (Observável).
* `Garcom` e `Cozinheiro` são os **Observers** (Observadores).

Quando o `StatusPedido` de um `Pedido` é alterado (por exemplo, de `AGUARDANDO` para `PRONTO`), ele notifica todos os seus observadores (o garçom e o cozinheiro) para que eles possam reagir à mudança.

## Diagrama de Classes

```mermaid
classDiagram
    Subject <|.. Pedido
    Observer <|.. Garcom
    Observer <|.. Cozinheiro
    Pedido *-- StatusPedido
    class Subject {
        <<interface>>
      attach(Observer o)void
      detach(Observer o)void
      notifyObserver()void
      getUpdate()Object
    }
    class Observer {
      update(Subject s)void
      setSubject(Subject s)void
    }
    class Pedido {
      -AtomicLong id
      -String nomePrato
      -StatusPedido statusPedido
      -List<Observer> observerList;
      +alterarStatus(StatusPedido s)void
    }
    class Garcom {
        -AtomicLong id
        -String nome
        -List<Subject> subjectList
    }
    class Cozinheiro {
        -AtomicLong id
        -String nome
        -List<Subject> subjectList
    }
    class StatusPedido {
        <<enumeration>>
        AGUARDANDO,
        PRONTO,
        ENTREGUE
    }
```