package fabricas;

import produtos.CarroEsportivo;
import produtos.CarroPopular;

public interface FabricaDeCarros {
    CarroPopular criarCarroPopular();

    CarroEsportivo criarCarroEsportivo();
}
