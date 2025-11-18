package com.example.pescaditos.service;

import com.example.pescaditos.model.Combinado;
import com.example.pescaditos.repository.CombinadoRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CombinadoService {

    private final CombinadoRepository combinadoRepository;

    public CombinadoService(CombinadoRepository combinadoRepository){
        this.combinadoRepository = combinadoRepository;
    }

    public List<Combinado> listarTodas(){
        return combinadoRepository.findAll();
    }

    public Optional<Combinado> buscarPorId(Integer id){
        return combinadoRepository.findById(id);
    }

    public Combinado crearCombinado(Combinado combinado){
        return combinadoRepository.save(combinado);
    }

    public Optional<Combinado> actualizarCombinado(Integer id, Combinado data){
        return combinadoRepository.findById(id).map(existing -> {

            existing.setNombre(data.getNombre());
            existing.setDescripcion(data.getDescripcion());
            existing.setPrecio(data.getPrecio());
            existing.setDisponible(data.getDisponible());
            existing.setCategoria(data.getCategoria());

            return combinadoRepository.save(existing);
        });
    }

    public boolean eliminarCombinado(Integer id){
        if (combinadoRepository.existsById(id)) {
            combinadoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}



