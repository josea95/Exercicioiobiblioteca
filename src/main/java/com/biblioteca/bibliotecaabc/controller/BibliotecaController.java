package com.biblioteca.bibliotecaabc.controller;
import com.biblioteca.bibliotecaabc.entity.Biblioteca;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.biblioteca.bibliotecaabc.service.BibliotecaService;

@RestController
@RequestMapping("/bibliotecaabc")
public class BibliotecaController {

    @Autowired
    private BibliotecaService bibliotecaService;

    @PostMapping("/save")
    public ResponseEntity<String> save (@RequestBody Biblioteca biblioteca ) {
      try {
          String mensagem = this.bibliotecaService.save(biblioteca);
          return new ResponseEntity<String>( "Salvo com sucesso", HttpStatus.OK);
      } catch (Exception e) {
          return new ResponseEntity<String>( "Erro ao salvar!",HttpStatus.BAD_REQUEST);
      }

    }
}
