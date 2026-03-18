package com.github.seuusuario.controller;

import com.github.seuusuario.dto.ColaboradorDTO;
import com.github.seuusuario.service.ColaboradorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colaboradores")
public class ColaboradorController {

    private final ColaboradorService colaboradorService;

    public ColaboradorController(ColaboradorService colaboradorService) {
        this.colaboradorService = colaboradorService;
    }

    @PostMapping
    public ResponseEntity<ColaboradorDTO> insert(@Valid @RequestBody ColaboradorDTO dto) {
        dto = colaboradorService.insert(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<ColaboradorDTO>> findAll() {
        List<ColaboradorDTO> lista = colaboradorService.findAll();
        return ResponseEntity.ok(lista);
    }
}
