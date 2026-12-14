package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.api;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.AtualizarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.BuscarClientePorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.CriarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.DeletarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.ListarClientesUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.shared.ClienteConverter;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final CriarClienteUseCase criar;
    private final BuscarClientePorIdUseCase buscarPorId;
    private final AtualizarClienteUseCase atualizar;
    private final ListarClientesUseCase listar;
    private final DeletarClienteUseCase deletar;
    private final ClienteConverter converter;

    public ClienteController(CriarClienteUseCase criar,
                             BuscarClientePorIdUseCase buscarPorId,
                             AtualizarClienteUseCase atualizar,
                             ListarClientesUseCase listar,
                             DeletarClienteUseCase deletar,
                             ClienteConverter converter) {
        this.criar = criar;
        this.buscarPorId = buscarPorId;
        this.atualizar = atualizar;
        this.listar = listar;
        this.deletar = deletar;
        this.converter = converter;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<ClienteResponseDTO> criar(@RequestBody ClienteRequestDTO dto) {
        Cliente c = criar.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.toResponseDTO(c));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<ClienteResponseDTO> buscar(@PathVariable("id") UUID id) {
        Cliente c = buscarPorId.execute(id);
        return ResponseEntity.ok(converter.toResponseDTO(c));
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<ClienteResponseDTO>> listar() {
        List<ClienteResponseDTO> resposta = listar.execute()
                .stream()
                .map(converter::toResponseDTO)
                .toList();
        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<ClienteResponseDTO> atualizar(@PathVariable("id") UUID id,
                                                        @RequestBody ClienteRequestDTO dto) {
        Cliente c = atualizar.execute(id, dto);
        return ResponseEntity.ok(converter.toResponseDTO(c));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deletar(@PathVariable("id") UUID id) {
        deletar.execute(id);
        return ResponseEntity.noContent().build();
    }

}
