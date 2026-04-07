package com.rt.provarenan.controllers;

import com.rt.provarenan.models.Produto;
import com.rt.provarenan.services.ProdutoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoServices services;

    @PostMapping
    public Produto save(@RequestBody Produto produto){
        return services.save(produto);
    }

    @GetMapping
    public List<Produto> findAll(){
        return services.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Produto> findById(@PathVariable Long id){
        return services.findById(id);
    }

    @PutMapping("/{id}")
    public Produto update(@RequestBody Produto produto, @PathVariable Long id){
        return services.update(produto, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        services.delete(id);
    }


}
