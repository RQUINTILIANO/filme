package br.com.cinelist.repository;
 
import java.util.List;

import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
 
import br.com.cinelist.model.Filme;
 
// >>> COMENTE [C4] <<<
public interface FilmeRepository extends JpaRepository<Filme, Long> {
        // >>> COMENTE [C1] <<<
    List<Filme> findByTituloContainingIgnoreCase(String titulo, org.springframework.data.domain.Sort sort);
}


