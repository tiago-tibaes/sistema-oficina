package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;

public class ClienteDomainTests {

    @Test
    @DisplayName("Deve criar cliente ativo com dados válidos")
    void criarClienteValido() {
        Cliente c = Cliente.criarNovo("Maria Silva", "maria@exemplo.com", "11999999999", "52998224725");
        assertNotNull(c.getId());
        assertTrue(c.isAtivo());
        assertEquals("Maria Silva", c.getNome());
        assertEquals("maria@exemplo.com", c.getEmail().getValor());
        assertEquals("52998224725", c.getCpf().getValor());
    }

    @Test
    @DisplayName("Deve rejeitar CPF inválido")
    void cpfInvalido() {
        assertThrows(DomainException.class, () -> Cliente.criarNovo("João", "joao@ex.com", "", "00000000000"));
    }

    @Test
    @DisplayName("Deve validar email e nome não vazio")
    void emailENome() {
        assertThrows(DomainException.class, () -> Cliente.criarNovo(" ", "joao@ex.com", null, "52998224725"));
        assertThrows(DomainException.class, () -> Cliente.criarNovo("João", "invalido", null, "52998224725"));
    }

    @Test
    @DisplayName("Deve permitir atualização de dados via método de domínio")
    void atualizarDados() {
        Cliente c = Cliente.criarNovo("Ana", "ana@ex.com", null, "52998224725");
        c.atualizarDados("Ana Paula", "ana.paula@ex.com", "11988887777");
        assertEquals("Ana Paula", c.getNome());
        assertEquals("ana.paula@ex.com", c.getEmail().getValor());
        assertEquals("11988887777", c.getTelefone().getValor());
    }

    @Test
    @DisplayName("Soft delete deve marcar cliente como inativo")
    void softDelete() {
        Cliente c = Cliente.criarNovo("Carlos", "carlos@ex.com", null, "52998224725");
        c.excluir();
        assertFalse(c.isAtivo());
        c.restaurar();
        assertTrue(c.isAtivo());
    }
}
