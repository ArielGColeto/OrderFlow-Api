package com.orderflow.api.cliente.service;

import com.orderflow.api.cliente.model.Cliente;
import com.orderflow.api.cliente.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService
{
    private final ClienteRepository clienteRepository;

    public ClienteService (ClienteRepository clienteRepository)
    {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public Cliente salvar(Cliente cliente)
    {
        validarCliente(cliente);
        return clienteRepository.save(cliente);
    }

    @Transactional(readOnly = true)
    public List<Cliente> listarTodos()
    {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Cliente> buscarPorId(Long id)
    {
        return clienteRepository.findById(id);
    }

    @Transactional
    public void inativar(Long id)
    {
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
        cliente.setAtivo(false);

        clienteRepository.save(cliente);
    }

    public void validarCliente(Cliente cliente)
    {
        Boolean telefoneVazio = cliente.getTelefone() == null || cliente.getTelefone().isBlank();
        Boolean emailVazio = cliente.getEmail() == null || cliente.getEmail().isBlank();

        if (cliente.getNome() == null || cliente.getNome().isBlank())
        {
            throw new IllegalArgumentException("Nome é Obrigatorio");
        }
        else if(!"pf".equals(cliente.getTipoPessoa()) && !"pj".equals(cliente.getTipoPessoa()))
        {
            throw new IllegalArgumentException("Informe o se é pessoa fisica ou juridica");
        }
        else if(telefoneVazio && emailVazio)
        {
            throw new IllegalArgumentException("Iforme pelo menos um meio de contato");
        }
    }
}
