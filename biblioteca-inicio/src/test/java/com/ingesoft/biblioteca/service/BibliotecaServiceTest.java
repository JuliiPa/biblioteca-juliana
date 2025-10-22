package com.ingesoft.biblioteca.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class BibliotecaServiceTest {

    @Autowired
    BibliotecaService bibliotecaService;
    
    @Test
    public void prestamoExitoso(){
    try {
        //Arrange -- prepara la prueba

        // Act -- realiza la acción
        bibliotecaService.prestarCopiaDeLibro(1L, 1L);

        // Assert -- valida que el resultado sea el esperado

        } catch (Exception e){
        Assertions.fail();
        }
    }

    public void usuarioNoExiste_PrestamoFalla(){
            try {
        //Arrange -- prepara la prueba

        // Act -- realiza la acción
        bibliotecaService.prestarCopiaDeLibro(-10L, 1L);

        // Assert -- valida que el resultado sea el esperado
        Assertions.fail();

    } catch (Exception e){
        }
    }
}


