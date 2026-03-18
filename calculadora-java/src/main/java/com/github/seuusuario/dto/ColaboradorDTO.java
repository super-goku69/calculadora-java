package com.github.seuusuario.dto;

import com.github.seuusuario.entities.Colaborador;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ColaboradorDTO {

    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    private String nome;

    @NotBlank(message = "CPF é obrigatório")
    @Size(min = 11, max = 11, message = "CPF deve ter 11 caracteres")
    private String cpf;

    @NotBlank(message = "Email é obrigatório")
    @Size(min = 5, max = 100, message = "Email deve ter entre 5 e 100 caracteres")
    @Email(message = "Email inválido")
    private String email;

    @NotNull(message = "Salário é obrigatório")
    @Positive(message = "Salário deve ser maior que zero")
    private Double salario;

    @NotNull(message = "Departamento é obrigatório")
    private Long departamentoId;

    private String departamentoNome;

    public ColaboradorDTO() {
    }

    public ColaboradorDTO(Long id, String nome, String cpf, String email, Double salario, Long departamentoId, String departamentoNome) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.salario = salario;
        this.departamentoId = departamentoId;
        this.departamentoNome = departamentoNome;
    }

    public ColaboradorDTO(Colaborador entity) {
        this.id = entity.getId();
        this.nome = entity.getNome();
        this.cpf = entity.getCpf();
        this.email = entity.getEmail();
        this.salario = entity.getSalario();
        this.departamentoId = entity.getDepartamento().getId();
        this.departamentoNome = entity.getDepartamento().getNome();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public Double getSalario() {
        return salario;
    }

    public Long getDepartamentoId() {
        return departamentoId;
    }

    public String getDepartamentoNome() {
        return departamentoNome;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void setDepartamentoId(Long departamentoId) {
        this.departamentoId = departamentoId;
    }

    public void setDepartamentoNome(String departamentoNome) {
        this.departamentoNome = departamentoNome;
    }
}
