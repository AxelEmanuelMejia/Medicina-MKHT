package com.Ubam.Medicamento.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.Ubam.Medicamento.model.Medicamento;
@Service
public class MedicamentoService {
    private final List<Medicamento> medicamentos = new ArrayList<>();

    public List<Medicamento> mostrarMedicamentos() {
        return medicamentos;
    }

    public Medicamento agregarMedicamento(Medicamento m) {
        medicamentos.add(m);
        return m;
    }
}


