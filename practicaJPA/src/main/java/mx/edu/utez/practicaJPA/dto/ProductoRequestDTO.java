package mx.edu.utez.practicaJPA.dto;

public record ProductoRequestDTO(
        String nombre, Double precio, Integer stock, Long categoriaId) {}