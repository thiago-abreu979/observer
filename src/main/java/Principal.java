import java.util.HashMap;
import java.util.Map;

public class Principal {
    public static void main(String[] Args){

        IngressoObserver cliente1 = new Cliente("Rose");
        IngressoObserver cliente2 = new Cliente("Atos");
        Map<String, Double> descontosDisponiveis = new HashMap<>();
        descontosDisponiveis.put("10off", 10.00);

        Ingresso ingresso = new Ingresso(100.00, "Comum", descontosDisponiveis);

        ingresso.adcionarObservador(cliente1);
        ingresso.adcionarObservador(cliente2);

        ingresso.aplicarDesconto("10off");
        ingresso.setPreco(100.00);

    }
}
