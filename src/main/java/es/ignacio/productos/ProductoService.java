package es.ignacio.productos;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {
        return repository.findAll().stream()
                .map(ProductoResponse::desde)
                .toList();
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        Producto guardado = repository.save(new Producto(request.nombre(), request.precio()));
        return ProductoResponse.desde(guardado);
    }
}
