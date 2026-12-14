package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.CNPJ;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.CPF;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.Email;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.Telefone;

public class Cliente {
    private final UUID id;
    private String nome;
    private Email email;
    private Telefone telefone;
    private CPF cpf;
    private CNPJ cnpj;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtExclusao;

    private Cliente(UUID id, String nome, Email email, Telefone telefone, CPF cpf, CNPJ cnpj,
                    LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        setNome(nome);
        this.email = Objects.requireNonNull(email, "email é obrigatório");
        this.telefone = telefone;
        validarDocumentos(cpf, cnpj);
        this.cpf = cpf;
        this.cnpj = cnpj;
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtExclusao = dtExclusao;
    }

    private void validarDocumentos(CPF cpf, CNPJ cnpj) {
        if (cpf == null && cnpj == null) {
            throw new DomainException("CPF ou CNPJ é obrigatório");
        }
    }

    public static Cliente criarNovo(String nome, String email, String telefone, String cpf) {
        return criarNovo(nome, email, telefone, cpf, null);
    }

    public static Cliente criarNovo(String nome, String email, String telefone, String cpf, String cnpj) {
        LocalDateTime agora = LocalDateTime.now();
        return new Cliente(
            UUID.randomUUID(),
            nome,
            Email.criar(email),
            Telefone.criar(telefone),
            cpf != null && !cpf.trim().isEmpty() ? CPF.criar(cpf) : null,
            cnpj != null && !cnpj.trim().isEmpty() ? CNPJ.criar(cnpj) : null,
            agora,
            null,
            null
        );
    }

    public static Cliente reconstituir(UUID id, String nome, String email, String telefone, String cpf,
                                        LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {
        return reconstituir(id, nome, email, telefone, cpf, null, dtCriacao, dtAtualizacao, dtExclusao);
    }

    public static Cliente reconstituir(UUID id, String nome, String email, String telefone, String cpf, String cnpj,
                                        LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {
        return new Cliente(
            id,
            nome,
            Email.criar(email),
            Telefone.criar(telefone),
            cpf != null && !cpf.trim().isEmpty() ? CPF.criar(cpf) : null,
            cnpj != null && !cnpj.trim().isEmpty() ? CNPJ.criar(cnpj) : null,
            dtCriacao,
            dtAtualizacao,
            dtExclusao
        );
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Email getEmail() {
        return email;
    }

    public Telefone getTelefone() {
        return telefone;
    }

    public CPF getCpf() {
        return cpf;
    }

    public CNPJ getCnpj() {
        return cnpj;
    }

    public boolean isPessoaFisica() {
        return cpf != null;
    }

    public boolean isPessoaJuridica() {
        return cnpj != null;
    }

    public String getDocumento() {
        if (cpf != null) {
            return cpf.getValor();
        }
        if (cnpj != null) {
            return cnpj.getValor();
        }
        return null;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public LocalDateTime getDtAtualizacao() {
        return dtAtualizacao;
    }

    public LocalDateTime getDtExclusao() {
        return dtExclusao;
    }

    public boolean isAtivo() {
        return dtExclusao == null;
    }

    public void atualizarDados(String nome, String email, String telefone) {
        setNome(nome);
        this.email = Email.criar(email);
        this.telefone = Telefone.criar(telefone);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void excluir() {
        this.dtExclusao = LocalDateTime.now();
    }

    public void restaurar() {
        this.dtExclusao = null;
    }

    private void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new DomainException("Nome não pode ser vazio");
        }
        this.nome = nome.trim();
    }
}
