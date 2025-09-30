
package com.Spring.Bazar.service;

import com.Spring.Bazar.dto.VentaDTO;
import com.Spring.Bazar.model.Producto;
import com.Spring.Bazar.model.Venta;
import java.time.LocalDate;
import java.util.List;


public interface IVentaService {
    
    public List<Venta> getVentas();
    
    public Venta saveVenta(Venta vent);
    
    public void deleteVenta(Long id);
    
    public Venta findVenta(Long id);
    
    public void editVenta(Venta vent);
    
    public List<Producto> getProductos(Long id);
    
    public int getCantVentas(LocalDate fecha_venta);
    
    public double getMonto(LocalDate fecha_venta);
    
    public VentaDTO getVentaMay();
    
    public boolean controlVenta(Venta vent);
    
}
