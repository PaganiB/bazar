
package com.Spring.Bazar.service;

import com.Spring.Bazar.model.Cliente;
import com.Spring.Bazar.repository.IClienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService implements IClienteService{
    
    @Autowired
    private IClienteRepository clienteRepo;

    @Override
    public List<Cliente> getClientes() {
        List<Cliente> listaClientes = clienteRepo.findAll();
        return listaClientes;
    }

    @Override
    public void saveCliente(Cliente cli) {
        clienteRepo.save(cli);
    }

    @Override
    public void deleteCliente(Long id) {
        clienteRepo.deleteById(id);
    }

    @Override
    public Cliente findCliente(Long id) {
        Cliente cli = clienteRepo.findById(id).orElse(null);
        return cli;
    }

    @Override
    public void editCliente(Cliente cli) {
        this.saveCliente(cli);
    }
    
}
