package com.senai.cadastropessoa;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")

public class Controler {

   ArrayList<Pessoa> pessoas = new ArrayList<>();
   int contador = 0;

   @GetMapping("/Pessoas")
    public Pessoa getPessoa(@PathVariable int id){
    return pessoas.get(id);
   }
   @PostMapping("/pessoas")
   public void criarPessoa(@RequestBody Pessoa pessoa){
    Pessoa novaPessoa = new Pessoa();
    novaPessoa.setNome(pessoa.getNome());
    novaPessoa.setIdade(pessoa.getIdade());
    novaPessoa.setEmail(pessoa.getEmail());
    novaPessoa.setEndereco(pessoa.getEndereco());
    pessoas.add(novaPessoa);
    contador++;

   }
    
    //GET - captura
    //POST - enviar
    //PUT - atualizar 
    //PATCH - atualizar parcialmente
    //DELET = deletar
    //OPTION = mostrar as opções disponíveis
}