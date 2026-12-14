package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;

public class VeiculoDomainTests {

    @Test
    @DisplayName("Deve criar veículo ativo com dados válidos")
    void criarVeiculoValido() {
        Veiculo v = Veiculo.criarNovo("ABC1234", "Toyota", "Corolla", 2023);
        assertNotNull(v.getId());
        assertTrue(v.isAtivo());
        assertEquals("ABC1234", v.getPlaca().getValor());
        assertEquals("Toyota", v.getMarca().getValor());
        assertEquals("Corolla", v.getModelo().getValor());
        assertEquals(2023, v.getAno().getValor());
    }

    @Test
    @DisplayName("Deve criar veículo com Value Objects validados")
    void criarVeiculoComValueObjects() {
        Veiculo v = Veiculo.criarNovo("abc-1234", "  Honda  ", "  Civic  ", 2022);
        assertEquals("ABC1234", v.getPlaca().getValor());
        assertEquals("Honda", v.getMarca().getValor());
        assertEquals("Civic", v.getModelo().getValor());
        assertEquals(2022, v.getAno().getValor());
    }

    @Test
    @DisplayName("Deve rejeitar criação com placa inválida")
    void rejeitarPlacaInvalida() {
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("", "Fiat", "Uno", 2020));
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("INVALIDA", "Fiat", "Uno", 2020));
    }

    @Test
    @DisplayName("Deve rejeitar criação com marca inválida")
    void rejeitarMarcaInvalida() {
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("ABC1234", " ", "Modelo", 2020));
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("ABC1234", null, "Modelo", 2020));
    }

    @Test
    @DisplayName("Deve rejeitar criação com modelo inválido")
    void rejeitarModeloInvalido() {
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("ABC1234", "Marca", " ", 2020));
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("ABC1234", "Marca", null, 2020));
    }

    @Test
    @DisplayName("Deve rejeitar criação com ano inválido")
    void rejeitarAnoInvalido() {
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("ABC1234", "Ford", "Ka", 1899));
        assertThrows(DomainException.class, () -> Veiculo.criarNovo("ABC1234", "Ford", "Ka", null));
    }

    @Test
    @DisplayName("Deve permitir atualização de dados via método de domínio")
    void atualizarDados() {
        Veiculo v = Veiculo.criarNovo("ABC1234", "Volkswagen", "Gol", 2020);
        v.atualizarDados("Volkswagen", "Gol G6", 2021);
        assertEquals("Volkswagen", v.getMarca().getValor());
        assertEquals("Gol G6", v.getModelo().getValor());
        assertEquals(2021, v.getAno().getValor());
    }

    @Test
    @DisplayName("Placa deve ser imutável")
    void placaImutavel() {
        Veiculo v = Veiculo.criarNovo("ABC1234", "Chevrolet", "Onix", 2022);
        String placaOriginal = v.getPlaca().getValor();
        v.atualizarDados("Chevrolet", "Onix Plus", 2023);
        assertEquals(placaOriginal, v.getPlaca().getValor());
    }

    @Test
    @DisplayName("Soft delete deve marcar veículo como inativo")
    void softDelete() {
        Veiculo v = Veiculo.criarNovo("ABC1234", "Nissan", "Versa", 2021);
        v.excluir();
        assertFalse(v.isAtivo());
        v.restaurar();
        assertTrue(v.isAtivo());
    }

    @Test
    @DisplayName("Deve criar veículo com clienteId")
    void criarVeiculoComClienteId() {
        UUID clienteId = UUID.randomUUID();
        Veiculo v = Veiculo.criarNovo(clienteId, "ABC1234", "Toyota", "Corolla", 2023);

        assertNotNull(v.getId());
        assertEquals(clienteId, v.getClienteId());
        assertTrue(v.isAtivo());
        assertNotNull(v.getDtCriacao());
        assertNull(v.getDtAtualizacao());
        assertNull(v.getDtExclusao());
    }

    @Test
    @DisplayName("Deve reconstituir veículo sem clienteId")
    void reconstituirVeiculoSemClienteId() {
        UUID id = UUID.randomUUID();
        LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
        LocalDateTime dtAtualizacao = LocalDateTime.now().minusDays(5);

        Veiculo v = Veiculo.reconstituir(id, "XYZ9876", "Honda", "Civic", 2022,
                                         dtCriacao, dtAtualizacao, null);

        assertEquals(id, v.getId());
        assertNull(v.getClienteId());
        assertEquals("XYZ9876", v.getPlaca().getValor());
        assertEquals("Honda", v.getMarca().getValor());
        assertEquals("Civic", v.getModelo().getValor());
        assertEquals(2022, v.getAno().getValor());
        assertEquals(dtCriacao, v.getDtCriacao());
        assertEquals(dtAtualizacao, v.getDtAtualizacao());
        assertNull(v.getDtExclusao());
        assertTrue(v.isAtivo());
    }

    @Test
    @DisplayName("Deve reconstituir veículo com clienteId")
    void reconstituirVeiculoComClienteId() {
        UUID id = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
        LocalDateTime dtExclusao = LocalDateTime.now().minusDays(1);

        Veiculo v = Veiculo.reconstituir(id, clienteId, "DEF5678", "Ford", "Ka", 2021,
                                         dtCriacao, null, dtExclusao);

        assertEquals(id, v.getId());
        assertEquals(clienteId, v.getClienteId());
        assertEquals("DEF5678", v.getPlaca().getValor());
        assertEquals(dtCriacao, v.getDtCriacao());
        assertNull(v.getDtAtualizacao());
        assertEquals(dtExclusao, v.getDtExclusao());
        assertFalse(v.isAtivo());
    }

    @Test
    @DisplayName("Deve vincular cliente ao veículo")
    void vincularCliente() {
        Veiculo v = Veiculo.criarNovo("ABC1234", "Fiat", "Uno", 2020);
        assertNull(v.getClienteId());

        UUID clienteId = UUID.randomUUID();
        v.vincularCliente(clienteId);

        assertEquals(clienteId, v.getClienteId());
        assertNotNull(v.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve desvincular cliente do veículo")
    void desvincularCliente() {
        UUID clienteId = UUID.randomUUID();
        Veiculo v = Veiculo.criarNovo(clienteId, "ABC1234", "Fiat", "Uno", 2020);
        assertEquals(clienteId, v.getClienteId());

        v.desvincularCliente();

        assertNull(v.getClienteId());
        assertNotNull(v.getDtAtualizacao());
    }

    @Test
    @DisplayName("Atualizar dados deve atualizar dtAtualizacao")
    void atualizarDadosDeveAtualizarData() {
        Veiculo v = Veiculo.criarNovo("ABC1234", "Volkswagen", "Gol", 2020);
        assertNull(v.getDtAtualizacao());

        v.atualizarDados("Volkswagen", "Gol G6", 2021);

        assertNotNull(v.getDtAtualizacao());
    }
}
