package com.Ubam.Medicamento.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.Ubam.Medicamento.model.Medicamento;
import com.Ubam.Medicamento.service.MedicamentoService;
@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {
    @Autowired
    private MedicamentoService medicamentoService;
    @GetMapping
    public List<Medicamento> mostrar() {
        return medicamentoService.mostrarMedicamentos();
    }
    @PostMapping
    public Medicamento agregar(@RequestBody Medicamento medicamento) {
        return medicamentoService.agregarMedicamento(medicamento);
    }
}





