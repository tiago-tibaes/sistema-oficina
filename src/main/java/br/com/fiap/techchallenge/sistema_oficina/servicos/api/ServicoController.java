package br.com.fiap.techchallenge.sistema_oficina.servicos.api;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/servicos")
public class ServicoController {

    private final CriarServicoUseCase criar;
    private final AtualizarServicoUseCase atualizar;
    private final BuscarServicoPorIdUseCase buscarPorId;
    private final ListarServicosUseCase listarTodos;
    private final DeletarServicoUseCase deletar;

    public ServicoController(CriarServicoUseCase criar,
                             AtualizarServicoUseCase atualizar,
                             BuscarServicoPorIdUseCase buscarPorId,
                             ListarServicosUseCase listarTodos,
                             DeletarServicoUseCase deletar) {
        this.criar = criar;
        this.atualizar = atualizar;
        this.buscarPorId = buscarPorId;
        this.listarTodos = listarTodos;
        this.deletar = deletar;
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<ServicoResponseDTO> criar(@RequestBody ServicoRequestDTO dto) {
        ServicoResponseDTO responseDTO = criar.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<ServicoResponseDTO> atualizar(@PathVariable("id") UUID id,
                                                        @RequestBody ServicoRequestDTO dto) {
        ServicoResponseDTO result = atualizar.execute(id, dto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<ServicoResponseDTO> buscar(@PathVariable("id") UUID id) {
        ServicoResponseDTO responseDTO = buscarPorId.execute(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    @PreAuthorize("hasRole('admin') or hasRole('cliente')")
    public ResponseEntity<List<ServicoResponseDTO>> listar() {
        List<ServicoResponseDTO> responsesDTOs = listarTodos.execute();
        return ResponseEntity.ok(responsesDTOs);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deletar(@PathVariable("id") UUID id) {
        deletar.execute(id);
        return ResponseEntity.noContent().build();
    }

}
