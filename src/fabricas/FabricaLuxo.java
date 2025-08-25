package fabricas;

import produtos.CarroEsportivo;
import produtos.CarroPopular;
import produtos.Ferrari;

public class FabricaLuxo implements FabricaDeCarros {
    @Override
    public CarroPopular criarCarroPopular() {
        return null;
    }

    @Override
    public CarroEsportivo criarCarroEsportivo() {
        return new Ferrari();
    }
}
