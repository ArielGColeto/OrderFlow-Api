package com.orderflow.api.cliente.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
public class Cliente
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", length = 150, nullable = false)
    private String nome;

    @Column (name = "tipo_pessoa", nullable = false)
    private String tipoPessoa;

    @Column (name = "documento", unique = true, length = 14)
    private String documento;

    @Column (name = "telefone", length = 20)
    private String telefone;

    @Column (name="email", length = 254)
    private String email;

    @Column (name="ativo", nullable = false)
    private Boolean ativo = true;

    @Column(name= "criado_em", nullable = false, insertable = false, updatable = false)
    private LocalDateTime criadoEm;

    public Cliente(String documento, String email, String nome, String telefone, String tipoPessoa) {
        this.documento = documento;
        this.email = email;
        this.nome = nome;
        this.telefone = telefone;
        this.tipoPessoa = tipoPessoa;
    }

    public Cliente() {
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTipoPessoa() {
        return tipoPessoa;
    }

    public void setTipoPessoa(String tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
    }
}
