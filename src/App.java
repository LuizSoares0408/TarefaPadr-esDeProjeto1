import fabricas.FabricaDeCarros;
import fabricas.FabricaFord;
import fabricas.FabricaLuxo;
import produtos.CarroEsportivo;
import produtos.CarroPopular;

public class App {
    public static void main(String[] args) {
        FabricaDeCarros fabricaFord = new FabricaFord();
        CarroPopular fiesta = fabricaFord.criarCarroPopular();

        System.out.println("--- Criando um carro popular da Ford ---");
        fiesta.exibirDetalhes();

        System.out.println();

        FabricaDeCarros fabricaLuxo = new FabricaLuxo();
        CarroEsportivo ferrari = fabricaLuxo.criarCarroEsportivo();

        System.out.println("--- Criando um carro esportivo de luxo ---");
        ferrari.exibirDetalhes();
    }
}
