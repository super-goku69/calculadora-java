package com.github.seuusuario.dto;

import com.github.seuusuario.entities.Departamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DepartamentoDTO {

    private Long id;

    @NotBlank(message = "Nome do departamento é obrigatório")
    @Size(min = 3, max = 100, message = "Nome do departamento deve ter entre 3 e 100 caracteres")
    private String nome;

    public DepartamentoDTO() {
    }

    public DepartamentoDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public DepartamentoDTO(Departamento entity) {
        this.id = entity.getId();
        this.nome = entity.getNome();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
