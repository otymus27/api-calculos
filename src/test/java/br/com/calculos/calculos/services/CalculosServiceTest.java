package br.com.calculos.calculos.services;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class CalculosServiceTest {

    @Autowired
    CalculosService calculosService;

    @Test
    void cenario01(){
        List<Integer> lista = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);

        int retorno = this.calculosService.somar(lista);
        assertEquals(6,retorno);
    }

    @Test
    void cenario02(){
        List<Integer> lista = new ArrayList<>();
        lista.add(null);
        lista.add(4);
        lista.add(5);

        int retorno = this.calculosService.somar(lista);
        assertEquals(9,retorno);
    }

    @Test
    void cenario03(){
        List<Integer> lista = new ArrayList<>();
        lista.add(null);
        lista.add(4);
        lista.add(5);

        assertThrows(Exception.class, () -> {
            int retorno = this.calculosService.somar(lista);
        });
    }
}
