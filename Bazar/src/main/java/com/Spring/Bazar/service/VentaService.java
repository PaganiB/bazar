
package com.Spring.Bazar.service;

import com.Spring.Bazar.dto.VentaDTO;
import com.Spring.Bazar.model.Producto;
import com.Spring.Bazar.model.Venta;
import com.Spring.Bazar.repository.IVentaRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VentaService implements IVentaService{
    
    @Autowired
    private IVentaRepository ventaRepo;
    @Autowired
    private ProductoService prodServ;
    
    @Override
    public List<Venta> getVentas() {
        List<Venta> listaVenta = ventaRepo.findAll();
        return listaVenta;
    }

    @Override
    public Venta saveVenta(Venta venta) {
        // Verificar la disponibilidad de productos
        if (prodServ.productosDisponibles(venta.getListaProductos())) {
            
            // Actualizar la cantidad disponible de los productos y guardar la venta
            for (Producto producto : venta.getListaProductos()) {
                prodServ.actualizarCantidadDisponible(producto);
            }
            
            return ventaRepo.save(venta);
        } else {
            throw new RuntimeException("No hay suficientes productos disponibles para realizar la venta");
        }
    }

    @Override
    public void deleteVenta(Long id) {
        ventaRepo.deleteById(id);
    }
    
    @Override
    public Venta findVenta(Long id) {
        Venta vent = ventaRepo.findById(id).orElse(null);
        return vent;
    }

    @Override
    public void editVenta(Venta vent) {
        this.saveVenta(vent);
    }

    @Override
    public List<Producto> getProductos(Long id) {
        Venta vent = ventaRepo.findById(id).orElse(null);
        
        return vent.getListaProductos();
    }

    @Override
    public int getCantVentas(LocalDate fecha_venta) {
        int cant = 0;
        List<Venta> listaVentas = this.getVentas();
        for(Venta vent : listaVentas){
            if(vent.getFecha_venta().equals(fecha_venta)){
                cant++;
            }
        }
        return cant;
    }

    @Override
    public double getMonto(LocalDate fecha_venta) {
        double total = 0;
        List<Venta> listaVentas = this.getVentas();
        for(Venta vent : listaVentas){
            if(vent.getFecha_venta().equals(fecha_venta)){
                total += vent.getTotal();
            }
        }
        return total;
    }

    @Override
    public VentaDTO getVentaMay() {
        VentaDTO ventDTO = new VentaDTO();
        List<Venta> listaVenta = this.getVentas();
        Venta venta = new Venta();
        double may = 0;
        
        for(Venta vent : listaVenta){
            if(vent.getTotal() > may){
                may = vent.getTotal();
            }
        }
        
        for(Venta vent : listaVenta){
            if(vent.getTotal().equals(may)){
                venta = this.findVenta(vent.getCodigo_venta());
            }
        }
        
        List<Producto> listaProd = venta.getListaProductos();
        int cant = 0;
        for(Producto prod : listaProd){
            cant++; 
        }
        
        ventDTO.setCodigo_venta(venta.getCodigo_venta());
        ventDTO.setTotal(venta.getTotal());
        ventDTO.setCantProd(cant);
        ventDTO.setNombre(venta.getCliente().getNombre());
        ventDTO.setApellido(venta.getCliente().getApellido());
        
        return ventDTO;
    }

    @Override
    public boolean controlVenta(Venta vent) {
        boolean b = true;
        List<Producto> listaTodosProductos = prodServ.getProductos();
        List<Producto> listaProd = vent.getListaProductos();
        List<Producto> listaCompra = new ArrayList();
        
        for(Producto produ : listaTodosProductos){
            for(Producto prod : listaProd){
                prodServ.findProducto(prod.getCodigo_producto());
                if(prod.getCodigo_producto() == produ.getCodigo_producto()){
                    listaCompra.add(produ);
                }
            }
        }
        
        for(Producto prod : listaCompra){
            prodServ.findProducto(prod.getCodigo_producto());
            System.out.println("codigo: " + prod.getCodigo_producto());
            System.out.println("cantidad disponible: " + prod.getCantidad_disponible());
            if(prod.getCantidad_disponible() == 0){
                b = false;
                break;
            }              
        }
        return b;
    }
    
    /*public void descontar(Venta vent){
        List<Producto> listaProd = vent.getListaProductos();
        for(Producto prod : listaProd){
            prodServ.findProducto(prod.getCodigo_producto());
            System.out.println("cantidad disponible antes: "+ prod.getCantidad_disponible());
            prod.setCosto(prod.getCosto());
            prod.setMarca(prod.getMarca());
            prod.setNombre(prod.getNombre());
            prod.setCantidad_disponible(prod.getCantidad_disponible() - 1);
            prodServ.saveProducto(prod);
            System.out.println("cantidad disponible despues : "+ prod.getCantidad_disponible());
        }        
    }*/

}
