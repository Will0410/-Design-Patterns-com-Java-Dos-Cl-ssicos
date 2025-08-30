import java.util.ArrayList;
import java.util.List;

public class Promocao implements Subject {
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void adicionarObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(String mensagem) {
        for (Observer observer : observers) {
            observer.atualizar(mensagem);
        }
    }

    // Método que dispara uma nova promoção
    public void novaPromocao(String descricao) {
        System.out.println("Nova promoção: " + descricao);
        notificarObservers(descricao);
    }
}
