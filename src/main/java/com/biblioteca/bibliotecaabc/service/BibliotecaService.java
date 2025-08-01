package com.biblioteca.bibliotecaabc.service;

import com.biblioteca.bibliotecaabc.entity.Biblioteca;
import org.springframework.stereotype.Service;

@Service
public class BibliotecaService {
    public String save(Biblioteca biblioteca){
        return ("Biblioteca salva com sucesso");
    }

}
