package br.com.calculos.calculos.services;

import br.com.calculos.calculos.entities.Carro;
import org.springframework.stereotype.Service;

@Service
public class CarroService {


    public String cadastrarService(Carro carro) {
        return "Carro salvo com sucesso!";
    }

    public Carro buscarPorIdService(int id) {
        if (id==1){
            Carro carro = new Carro();
            carro.setMarca("HONDA");
            carro.setModelo("FIT");
            carro.setCor("Preto");

            return carro;
        }else{
            return null;
        }

    }
}
