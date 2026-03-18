package com.github.seuusuario.service;

import com.github.seuusuario.dto.ColaboradorDTO;
import com.github.seuusuario.entities.Colaborador;
import com.github.seuusuario.entities.Departamento;
import com.github.seuusuario.repository.ColaboradorRepository;
import com.github.seuusuario.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ColaboradorService {

    private final ColaboradorRepository colaboradorRepository;
    private final DepartamentoRepository departamentoRepository;

    public ColaboradorService(ColaboradorRepository colaboradorRepository, DepartamentoRepository departamentoRepository) {
        this.colaboradorRepository = colaboradorRepository;
        this.departamentoRepository = departamentoRepository;
    }

    public ColaboradorDTO insert(ColaboradorDTO dto) {
        Departamento departamento = departamentoRepository.findById(dto.getDepartamentoId()).get();

        Colaborador entity = new Colaborador();
        entity.setNome(dto.getNome());
        entity.setCpf(dto.getCpf());
        entity.setEmail(dto.getEmail());
        entity.setSalario(dto.getSalario());
        entity.setDepartamento(departamento);

        entity = colaboradorRepository.save(entity);
        return new ColaboradorDTO(entity);
    }

    public List<ColaboradorDTO> findAll() {
        List<Colaborador> lista = colaboradorRepository.findAll();
        return lista.stream().map(ColaboradorDTO::new).collect(Collectors.toList());
    }
}
