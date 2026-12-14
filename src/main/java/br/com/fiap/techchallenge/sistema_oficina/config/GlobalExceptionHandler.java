package br.com.fiap.techchallenge.sistema_oficina.config;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.OrdemServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrcamentoNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleOrcamentoNotFound(OrcamentoNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(OrdemServicoNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleOrdemServicoNotFound(OrdemServicoNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(ServicoNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleServicoNotFound(ServicoNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(InsumoNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleInsumoNotFound(InsumoNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(PecaNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePecaNotFound(PecaNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(OrcamentoException.class)
    public ResponseEntity<Map<String, String>> handleOrcamentoException(OrcamentoException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<Map<String, String>> handleDomainException(DomainException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException.class)
    public ResponseEntity<Map<String, String>> handleClienteDomainException(
            br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException.class)
    public ResponseEntity<Map<String, String>> handleVeiculoDomainException(
            br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException.class)
    public ResponseEntity<Map<String, String>> handleOrdemServicoDomainException(
            br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Erro interno do servidor"));
    }
}
