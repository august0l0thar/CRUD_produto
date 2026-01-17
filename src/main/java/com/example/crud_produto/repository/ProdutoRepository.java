package com.example.crud_produto.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.crud_produto.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{
    //<Faz a referência do model(Tabela) com o repository>
    
}
