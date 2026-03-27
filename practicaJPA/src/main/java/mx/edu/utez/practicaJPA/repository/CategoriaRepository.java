package mx.edu.utez.practicaJPA.repository;

import mx.edu.utez.practicaJPA.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}