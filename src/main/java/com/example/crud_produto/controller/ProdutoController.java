package com.example.crud_produto.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud_produto.repository.ProdutoRepository;

import com.example.crud_produto.model.Produto; 

@RestController
@RequestMapping("/api/produtos")//Rota raiz
public class ProdutoController
 {
    @Autowired
    ProdutoRepository produtorepo;

    @GetMapping
    public List<Produto> getAllProdutos(){
        return produtorepo.findAll();
    }

    @GetMapping("/{id}")//chave indica que é uma variável
    public Optional<Produto> getProdutoById(@PathVariable Long id){
        return produtorepo.findById(id);
    }

    @PostMapping
    public void saveProduto(@RequestBody Produto produto){
        produtorepo.save(produto);
    }

    @PutMapping("/{id}")
    public void updateProduto(@RequestBody Produto produto,
                              @PathVariable Long id){
        produtorepo.save(produto);
    }

    @DeleteMapping("/{id}")
    public void deleteProdutoById(@PathVariable Long id){
        produtorepo.deleteById(id);
    }


}
