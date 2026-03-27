package mx.edu.utez.practicaJPA.controller;

import mx.edu.utez.practicaJPA.dto.ProductoRequestDTO;
import mx.edu.utez.practicaJPA.dto.ProductoResponseDTO;
import mx.edu.utez.practicaJPA.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService s) { this.service = s; }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ProductoRequestDTO dto) {
        return ResponseEntity.ok(service.crear(dto));
    }

    @GetMapping
    public List<ProductoResponseDTO> listar() { return service.listar(); }

    @PostMapping("/{id}/etiquetas/{etiquetaId}")
    public ResponseEntity<?> asignarEtiqueta(@PathVariable Long id, @PathVariable Long etiquetaId) {
        return ResponseEntity.ok(service.asignarEtiqueta(id, etiquetaId));
    }
}