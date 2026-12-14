package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.AtualizarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl.AtualizarClienteUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.BuscarClientePorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl.BuscarClientePorIdUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.CriarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl.CriarClienteUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.DeletarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl.DeletarClienteUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.ListarClientesUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl.ListarClientesUseCaseImpl;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;

public class UseCasesTests {

    @Test
    @DisplayName("CriarClienteUseCaseImpl deve salvar cliente válido")
    void criarCliente() {
        ClienteRepository repo = mock(ClienteRepository.class);
        when(repo.salvar(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));

        CriarClienteUseCase useCase = new CriarClienteUseCaseImpl(repo);
        ClienteRequestDTO dto = new ClienteRequestDTO("Maria", "maria@ex.com", "11999998888", "52998224725", null);
        Cliente result = useCase.execute(dto);

        assertNotNull(result.getId());
        verify(repo, times(1)).salvar(any(Cliente.class));
    }

    @Test
    @DisplayName("BuscarClientePorIdUseCaseImpl deve retornar cliente quando existir")
    void buscarClientePorId() {
        ClienteRepository repo = mock(ClienteRepository.class);
        UUID id = UUID.randomUUID();
        Cliente c = Cliente.criarNovo("João", "joao@ex.com", null, "52998224725");
        when(repo.buscarPorId(id)).thenReturn(Optional.of(c));

        BuscarClientePorIdUseCase useCase = new BuscarClientePorIdUseCaseImpl(repo);
        Cliente found = useCase.execute(id);
        assertEquals(c, found);
    }

    @Test
    @DisplayName("BuscarClientePorIdUseCaseImpl deve lançar exceção quando não existir")
    void buscarClienteNaoExiste() {
        ClienteRepository repo = mock(ClienteRepository.class);
        when(repo.buscarPorId(any())).thenReturn(Optional.empty());
        BuscarClientePorIdUseCase useCase = new BuscarClientePorIdUseCaseImpl(repo);
        assertThrows(DomainException.class, () -> useCase.execute(UUID.randomUUID()));
    }

    @Test
    @DisplayName("AtualizarClienteUseCaseImpl deve atualizar e salvar")
    void atualizarCliente() {
        ClienteRepository repo = mock(ClienteRepository.class);
        UUID id = UUID.randomUUID();
        Cliente c = Cliente.criarNovo("Ana", "ana@ex.com", null, "52998224725");
        when(repo.buscarPorId(id)).thenReturn(Optional.of(c));
        when(repo.salvar(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));

        AtualizarClienteUseCase useCase = new AtualizarClienteUseCaseImpl(repo);
        ClienteRequestDTO dto = new ClienteRequestDTO("Ana Paula", "ana.paula@ex.com", "11888887777", c.getCpf().getValor(), null);
        Cliente atualizado = useCase.execute(id, dto);

        assertEquals("Ana Paula", atualizado.getNome());
        assertEquals("ana.paula@ex.com", atualizado.getEmail().getValor());
        verify(repo, times(1)).salvar(c);
    }

    @Test
    @DisplayName("ListarClientesUseCaseImpl deve retornar lista do repositório")
    void listarClientes() {
        ClienteRepository repo = mock(ClienteRepository.class);
        List<Cliente> lista = Arrays.asList(
                Cliente.criarNovo("A", "a@ex.com", null, "52998224725"),
                Cliente.criarNovo("B", "b@ex.com", null, "39053344705")
        );
        when(repo.listarTodos()).thenReturn(lista);
        ListarClientesUseCase useCase = new ListarClientesUseCaseImpl(repo);
        assertEquals(2, useCase.execute().size());
    }

    @Test
    @DisplayName("DeletarClienteUseCaseImpl deve desativar e salvar (soft delete)")
    void deletarCliente() {
        ClienteRepository repo = mock(ClienteRepository.class);
        UUID id = UUID.randomUUID();
        Cliente c = Cliente.criarNovo("Carlos", "c@ex.com", null, "52998224725");
        when(repo.buscarPorId(id)).thenReturn(Optional.of(c));

        DeletarClienteUseCase useCase = new DeletarClienteUseCaseImpl(repo);
        useCase.execute(id);

        ArgumentCaptor<Cliente> clienteCaptor = ArgumentCaptor.forClass(Cliente.class);
        verify(repo).salvar(clienteCaptor.capture());
        assertFalse(clienteCaptor.getValue().isAtivo());
    }
}
