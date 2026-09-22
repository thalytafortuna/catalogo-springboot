package dev.fadinha.catalogo.repository;


import dev.fadinha.catalogo.entity.Plataforma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlataformaRepository extends JpaRepository<Plataforma, Long> {

    boolean existsByNomeIgnoreCase(String nome);

}
