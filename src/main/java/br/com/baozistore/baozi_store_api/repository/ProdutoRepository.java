package br.com.baozistore.baozi_store_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.baozistore.baozi_store_api.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
