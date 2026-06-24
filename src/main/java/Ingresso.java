import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ingresso {

    private double preco;
    private String tipo;
    private Map<String, Double> descontos = new HashMap<>();
    private List<IngressoObserver> observadores = new ArrayList<>();

    public Ingresso(double preco, String tipo, Map<String, Double> descontos){
        this.preco = preco;
        this.tipo = tipo;
        this.descontos = descontos;
    }

    public void aplicarDesconto(String desconto){
        this.preco = preco - descontos.get(desconto);
        notifcarObservadores();
    }

    public double getPreco(){
        return this.preco;
    }

    public void setPreco(double preco){
        this.preco = preco;
        notifcarObservadores();
    }

    public void adcionarObservador(IngressoObserver observador){
        this.observadores.add(observador);
    }

    public void removerObservador(IngressoObserver observador){
        this.observadores.remove(observador);
    }

    public void notifcarObservadores(){
        for(IngressoObserver observador : observadores){
            observador.informarMudancaNoPreco(this.preco);
        }
    }
}
