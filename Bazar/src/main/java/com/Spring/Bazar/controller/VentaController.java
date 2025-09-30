
package com.Spring.Bazar.controller;

import com.Spring.Bazar.dto.VentaDTO;
import com.Spring.Bazar.model.Producto;
import com.Spring.Bazar.model.Venta;
import com.Spring.Bazar.service.VentaService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VentaController {
    
    @Autowired
    private VentaService ventaServ;
    
    @PostMapping("/ventas/crear")
    public ResponseEntity<Venta> realizarVenta(@RequestBody Venta venta) {
        try {
            Venta ventaRealizada = ventaServ.saveVenta(venta);
            return new ResponseEntity<>(ventaRealizada, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/ventas")
    public List<Venta> getVentas(){
        return ventaServ.getVentas();
    }
    
    @GetMapping("/ventas/{codigo_venta}")
    public Venta getVenta(@PathVariable Long codigo_venta){
        return ventaServ.findVenta(codigo_venta);
    }
    
    @DeleteMapping("/ventas/eliminar/{codigo_venta}")
    public String deleteVenta(@PathVariable Long codigo_venta){
        ventaServ.deleteVenta(codigo_venta);
        
        return "Venta borrada";
    }
    
    @PutMapping("/ventas/editar/{codigo_venta}")
    public Venta editVenta(@PathVariable Long codigo_venta, @RequestBody Venta vent){
        ventaServ.editVenta(vent);
        
        return ventaServ.findVenta(vent.getCodigo_venta());
    }
    
    @GetMapping("/ventas/productos/{codigo_venta}")
    public List<Producto> getVentas(@PathVariable Long codigo_venta){
        return ventaServ.getProductos(codigo_venta);
    }
    
    @GetMapping("/ventas/fecha/{fecha_venta}")
    public String getCantTotal(@PathVariable("fecha_venta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha_venta){
        return "Cantidad de ventas de la fecha " + fecha_venta + ": " + ventaServ.getCantVentas(fecha_venta) + "\nMonto total vendido: " + ventaServ.getMonto(fecha_venta);
    }
    
    @GetMapping("/ventas/mayor_venta")
    public VentaDTO getVentaMay(){
        return ventaServ.getVentaMay();
    }
}
