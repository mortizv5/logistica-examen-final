package com.logistica.componentea.service;

import com.logistica.componentea.model.Cliente;
import com.logistica.componentea.repository.ClienteRepository;
import com.logistica.comun.CodigoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final CodigoService codigoService = new CodigoService();

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public Cliente crearCliente(Cliente cliente) {
        // Generar código único usando la librería compartida
        String codigo = codigoService.generarCodigoUnico("CLI");
        cliente.setCodigo(codigo);
        return clienteRepository.save(cliente);
    }

    @Transactional(readOnly = true)
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente obtenerPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    }
}
