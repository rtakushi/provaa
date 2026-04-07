package com.rt.provarenan.repositories;

import com.rt.provarenan.models.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
