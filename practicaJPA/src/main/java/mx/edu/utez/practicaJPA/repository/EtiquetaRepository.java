package mx.edu.utez.practicaJPA.repository;

import mx.edu.utez.practicaJPA.entity.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtiquetaRepository extends JpaRepository<Etiqueta, Long> {}