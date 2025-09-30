
package com.Spring.Bazar.service;

import com.Spring.Bazar.model.Producto;
import java.util.List;


public interface IProductoService {
    
    public List<Producto> getProductos();
    
    public void saveProducto(Producto prod);
    
    public void deleteProducto(Long id);
    
    public Producto findProducto(Long id);
    
    public void editProducto(Producto prod);
    
    public List<Producto> menor5();
    
     public boolean productosDisponibles(List<Producto> productos);
     
     public void actualizarCantidadDisponible(Producto prod);
}
