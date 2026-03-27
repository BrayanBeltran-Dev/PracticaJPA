package mx.edu.utez.practicaJPA.service;

import mx.edu.utez.practicaJPA.dto.ProductoRequestDTO;
import mx.edu.utez.practicaJPA.dto.ProductoResponseDTO;
import mx.edu.utez.practicaJPA.entity.Categoria;
import mx.edu.utez.practicaJPA.entity.Etiqueta;
import mx.edu.utez.practicaJPA.entity.Producto;
import mx.edu.utez.practicaJPA.repository.CategoriaRepository;
import mx.edu.utez.practicaJPA.repository.EtiquetaRepository;
import mx.edu.utez.practicaJPA.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;
    private final EtiquetaRepository etiquetaRepo;

    public ProductoService(ProductoRepository pr, CategoriaRepository cr, EtiquetaRepository er) {
        this.productoRepo = pr; this.categoriaRepo = cr; this.etiquetaRepo = er;
    }

    @Transactional
    public Producto crear(ProductoRequestDTO dto) {
        Categoria cat = categoriaRepo.findById(dto.categoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
        Producto p = new Producto(dto.nombre(), dto.precio(), dto.stock());
        cat.addProducto(p);  // mantiene bidireccionalidad
        return productoRepo.save(p);
    }

    @Transactional
    public Producto asignarEtiqueta(Long productoId, Long etiquetaId) {
        Producto p = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        Etiqueta e = etiquetaRepo.findById(etiquetaId)
                .orElseThrow(() -> new RuntimeException("Etiqueta no encontrada"));
        p.getEtiquetas().add(e);
        return productoRepo.save(p);
    }

    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> listar() {
        return productoRepo.findAll().stream().map(p -> new ProductoResponseDTO(
                p.getId(), p.getNombre(), p.getPrecio(), p.getStock(),
                p.getCategoria() != null ? p.getCategoria().getNombre() : null,
                p.getEtiquetas().stream().map(Etiqueta::getNombre).toList()
        )).toList();
    }
}