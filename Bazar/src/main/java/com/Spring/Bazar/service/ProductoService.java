
package com.Spring.Bazar.service;

import com.Spring.Bazar.model.Producto;
import com.Spring.Bazar.repository.IProductoRepository;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoService implements IProductoService{
    
    @Autowired
    private IProductoRepository prodRepo;
    
    @Override
    public List<Producto> getProductos() {
        List<Producto> listaProductos = prodRepo.findAll();
        return listaProductos;
    }

    @Override
    public void saveProducto(Producto prod) {
        prodRepo.save(prod);
    }

    @Override
    public void deleteProducto(Long id) {
        prodRepo.deleteById(id);
    }

    @Override
    public Producto findProducto(Long id) {
        Producto prod = prodRepo.findById(id).orElse(null);
        
        return prod;
    }

    @Override
    public void editProducto(Producto prod) {
        this.saveProducto(prod);
    }

    @Override
    public List<Producto> menor5() {
        List<Producto> listaProductos = this.getProductos();
        List<Producto> listaMenores5 = new ArrayList();
        
        for(Producto prod : listaProductos){
            if(prod.getCantidad_disponible() < 5){
                listaMenores5.add(prod);
            }
        }
        
        return listaMenores5;
    }
    
     @Override
    public boolean productosDisponibles(List<Producto> productos) {
            for (Producto producto : productos) {
                if (producto.getCantidad_disponible() <= 0) {
                    return false;
                }
        }
        return true;    
    }
    
    @Transactional
    public void actualizarCantidadDisponible(Producto prod) {
        if (prod.getCantidad_disponible() > 0) {
            prod.setCantidad_disponible(prod.getCantidad_disponible() - 1);
            prodRepo.save(prod);
        } else {
            throw new RuntimeException("No hay suficientes unidades disponibles para el producto con código: " + prod.getCodigo_producto());
        }
    }
}
