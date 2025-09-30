
package com.Spring.Bazar.controller;

import com.Spring.Bazar.model.Producto;
import com.Spring.Bazar.service.ProductoService;
import jakarta.validation.Valid;
import java.util.List;
import org.apache.logging.log4j.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductoController {
    
    @Autowired
    private ProductoService prodServ;
    
    @PostMapping("/productos/crear")
    public ResponseEntity createProducto(@Valid @RequestBody Producto prod, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return new ResponseEntity<>((bindingResult.getFieldError().getDefaultMessage()), HttpStatus.BAD_REQUEST);
        }
        
        prodServ.saveProducto(prod);
        return new ResponseEntity<>("Producto creado", HttpStatus.OK);
    }
    
    @GetMapping("/productos")
    public List<Producto> getProductos(){
        return prodServ.getProductos();
    }
    
    @GetMapping("/productos/{codigo_producto}")
    public Producto getProducto(@PathVariable Long codigo_producto){
        Producto prod = prodServ.findProducto(codigo_producto);
        
        return prod;
    }
    
    @DeleteMapping("/productos/eliminar/{codigo_producto}")
    public String deleteProducto(@PathVariable Long codigo_producto){
        prodServ.deleteProducto(codigo_producto);
        
        return "Producto eliminado";
    }
    
    @PutMapping("/productos/editar/{codigo_producto}")
    public Producto editProducto(@PathVariable Long codigo_producto, @RequestBody Producto prod){     
        prodServ.editProducto(prod);
        
        return prodServ.findProducto(prod.getCodigo_producto());
    }
    
    @GetMapping("/productos/falta_stock")
    public List<Producto> getMenores5(){
        return prodServ.menor5();
    }
}
