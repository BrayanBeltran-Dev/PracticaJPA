package mx.edu.utez.practicaJPA.repository;

import mx.edu.utez.practicaJPA.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {}