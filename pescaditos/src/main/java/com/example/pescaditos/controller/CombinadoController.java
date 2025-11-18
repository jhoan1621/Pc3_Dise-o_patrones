package com.example.pescaditos.controller;

import com.example.pescaditos.model.Combinado;
import com.example.pescaditos.service.CombinadoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/combinados")
public class CombinadoController {

    private final CombinadoService combinadoService;

    public CombinadoController (CombinadoService combinadoService){
        this.combinadoService = combinadoService;
    }

    @GetMapping
    public List<Combinado> obtenerCombinado(){
        return combinadoService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Combinado>
    obtenerCombinadoPorId(@PathVariable Integer id){
        return combinadoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?>
    crearCombinado(@RequestBody Combinado combinado){
        if(combinado.getNombre() == null || combinado.getNombre().trim().isEmpty()){
            return ResponseEntity.badRequest().body("El campo nombre es obligatorio");
        }

        if(combinado.getDescripcion() == null || combinado.getDescripcion().trim().isEmpty()){
            return ResponseEntity.badRequest().body("El campo descripcion es obligatorio");
        }

        if(combinado.getPrecio() == null || combinado.getPrecio() <= 0){
            return ResponseEntity.badRequest().body("El campo precio debe ser mayor a 0");
        }

        if(combinado.getCategoria() == null || combinado.getCategoria().trim().isEmpty()){
            return ResponseEntity.badRequest().body("El campo categoria es obligatorio");
        }

        if (combinado.getDisponible() == null){
            return ResponseEntity.badRequest().body("El campo disponible es obligatorio (true/false)");
        }

        return ResponseEntity.ok(combinadoService.crearCombinado(combinado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (combinadoService.eliminarCombinado(id)) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.notFound().build(); // 404
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Integer id,
            @RequestBody Combinado combinado) {

        return combinadoService.actualizarCombinado(id, combinado)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
