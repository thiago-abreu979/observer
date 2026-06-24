public class Cliente implements IngressoObserver{
    private String nome;

    public Cliente(String nome){
        this.nome = nome;
    }

    @Override
    public void informarMudancaNoPreco(double preco){
        System.out.println("Cliente " + this.nome + " notificado, novo preco: " + preco);
    }
}
