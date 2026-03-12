package dragonsCompendium.dragonsCompendium.controllers;

import dragonsCompendium.dragonsCompendium.models.Dragon;
import dragonsCompendium.dragonsCompendium.services.DragonService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("dragons")
@Slf4j
public class DragonController {

    @Autowired
    private DragonService service;

    @GetMapping
    public List<Dragon> listAll() {
        return service.getAllDragons();
    }

    @GetMapping("{id}")
    public ResponseEntity<Dragon> getDragonById(@PathVariable Long id) {
        log.info("Obtendo dados do Dragão {}", id);

        return ResponseEntity
                .ok(service.getDragonById(id).orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
                ));
    }

    @PostMapping
    public ResponseEntity<Dragon> createDragon(@RequestBody Dragon dragon) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createDragon(dragon));
    }

    @PutMapping("{id}")
    public ResponseEntity<Dragon> updateDragon(@PathVariable Long id, @RequestBody Dragon dragon) {
        log.info("Atualizando dragão com id {} {}", id, dragon);
        return ResponseEntity.ok(service.updateDragon(id, dragon));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteDragon(@PathVariable Long id) {
        log.info("Deletando o dragão com id {}", id);

        service.deleteDragon(id);

        return ResponseEntity.noContent().build();
    }
}
