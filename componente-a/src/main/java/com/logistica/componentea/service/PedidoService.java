package com.logistica.componentea.service;

import com.logistica.componentea.model.Cliente;
import com.logistica.componentea.model.Pedido;
import com.logistica.componentea.repository.ClienteRepository;
import com.logistica.componentea.repository.PedidoRepository;
import com.logistica.comun.CodigoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final CodigoService codigoService = new CodigoService();

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public Pedido crearPedido(Long clienteId, BigDecimal total) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + clienteId));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFechaCreacion(LocalDateTime.now());
        pedido.setTotal(total);
        pedido.setEstado("CREADO");

        // Código único con la librería compartida
        String codigo = codigoService.generarCodigoUnico("PED");
        pedido.setCodigo(codigo);

        return pedidoRepository.save(pedido);
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
    }
}
