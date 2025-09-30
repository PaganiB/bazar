
package com.Spring.Bazar.controller;

import com.Spring.Bazar.model.Cliente;
import com.Spring.Bazar.service.IClienteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClienteController {
    
    @Autowired
    public IClienteService clienteServ;
    
    @GetMapping("/clientes")
    public List<Cliente> getClientes(){
        List<Cliente> listaCli = clienteServ.getClientes();
        return listaCli;
    }
    
    @PostMapping("/clientes/crear")
    public String saveCliente(@RequestBody Cliente cli){
        clienteServ.saveCliente(cli);
        
        return "Cliente creado";
    }
    
    @GetMapping("/clientes/{id_cliente}")
    public Cliente getCliente(@PathVariable Long id_cliente){
        Cliente cli = clienteServ.findCliente(id_cliente);
        return cli;
    }
    
    @DeleteMapping("/clientes/eliminar/{id_cliente}")
    public String deleteCliente(@PathVariable Long id_cliente){
        clienteServ.deleteCliente(id_cliente);
        return "Cliente borrado";
    }
    
    @PutMapping("/clientes/editar/{id_cliente}")
    public Cliente editCliente(@PathVariable Long id_cliente, @RequestBody Cliente cli){
        
        clienteServ.editCliente(cli);
        
        return clienteServ.findCliente(cli.getId_cliente());
    }
}
