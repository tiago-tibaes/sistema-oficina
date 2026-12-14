package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.api;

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

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.AtualizarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.BuscarVeiculoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.BuscarVeiculosPorClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.CriarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.DeletarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.ListarVeiculosUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.shared.VeiculoConverter;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {
    private final CriarVeiculoUseCase criar;
    private final BuscarVeiculoPorIdUseCase buscarPorId;
    private final BuscarVeiculosPorClienteUseCase buscarPorCliente;
    private final AtualizarVeiculoUseCase atualizar;
    private final ListarVeiculosUseCase listar;
    private final DeletarVeiculoUseCase deletar;
    private final VeiculoConverter converter;

    public VeiculoController(CriarVeiculoUseCase criar,
                             BuscarVeiculoPorIdUseCase buscarPorId,
                             BuscarVeiculosPorClienteUseCase buscarPorCliente,
                             AtualizarVeiculoUseCase atualizar,
                             ListarVeiculosUseCase listar,
                             DeletarVeiculoUseCase deletar,
                             VeiculoConverter converter) {
        this.criar = criar;
        this.buscarPorId = buscarPorId;
        this.buscarPorCliente = buscarPorCliente;
        this.atualizar = atualizar;
        this.listar = listar;
        this.deletar = deletar;
        this.converter = converter;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<VeiculoResponseDTO> criar(@RequestBody VeiculoRequestDTO dto) {
        Veiculo v = criar.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.toResponseDTO(v));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<VeiculoResponseDTO> buscar(@PathVariable("id") UUID id) {
        Veiculo v = buscarPorId.execute(id);
        return ResponseEntity.ok(converter.toResponseDTO(v));
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<VeiculoResponseDTO>> listar() {
        List<VeiculoResponseDTO> resposta = listar.execute()
                .stream()
                .map(converter::toResponseDTO)
                .toList();
        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/cliente/{clienteId}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<List<VeiculoResponseDTO>> buscarPorCliente(@PathVariable("clienteId") UUID clienteId) {
        List<VeiculoResponseDTO> resposta = buscarPorCliente.execute(clienteId)
                .stream()
                .map(converter::toResponseDTO)
                .toList();
        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<VeiculoResponseDTO> atualizar(@PathVariable("id") UUID id,
                                                        @RequestBody VeiculoRequestDTO dto) {
        Veiculo v = atualizar.execute(id, dto);
        return ResponseEntity.ok(converter.toResponseDTO(v));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deletar(@PathVariable("id") UUID id) {
        deletar.execute(id);
        return ResponseEntity.noContent().build();
    }

}
