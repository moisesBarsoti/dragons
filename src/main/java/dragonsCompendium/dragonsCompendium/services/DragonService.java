package dragonsCompendium.dragonsCompendium.services;

import dragonsCompendium.dragonsCompendium.models.Dragon;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@Slf4j
public class DragonService {
    private List<Dragon> repository = new ArrayList<>();

    public List<Dragon> getAllDragons() {
        return repository;
    }

    public Dragon createDragon(Dragon dragon) {
        dragon.setId(Math.abs( new Random().nextLong() ));
        repository.add(dragon);
        return dragon;
    }

    public Optional<Dragon> getDragonById(Long id) {
        log.info("Estou pegando id");
        return findDragonById(id);
    }

    public void deleteDragon(Long id) {
        repository.remove(findDragonById(id).get());
    }

    public Dragon updateDragon(Long id, Dragon dragon) {
        repository.remove(findDragonById(id).get());
        dragon.setId(id);
        repository.add(dragon);
        return dragon;
    }

    private Optional<Dragon> findDragonById(Long id) {
        var optionalDragon = repository.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst();

        log.info("Dados do optional {} {}", optionalDragon, id);

        if(optionalDragon.isEmpty()) {
            throw new
            ResponseStatusException
                    (HttpStatus.NOT_FOUND, "Dragão com id" + id + "não encontrado");
        }

        return optionalDragon;
    }

}
