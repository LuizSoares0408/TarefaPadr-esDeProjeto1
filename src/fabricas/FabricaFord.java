package fabricas;

import produtos.CarroEsportivo;
import produtos.CarroPopular;
import produtos.Fiesta;

public class FabricaFord implements FabricaDeCarros {
    @Override
    public CarroPopular criarCarroPopular() {
        return new Fiesta();
    }

    @Override
    public CarroEsportivo criarCarroEsportivo() {
        return null;
    }
}
