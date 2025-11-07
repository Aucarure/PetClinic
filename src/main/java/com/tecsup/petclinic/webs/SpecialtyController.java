package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.services.SpecialtyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@Slf4j
public class SpecialtyController {

    private final SpecialtyService specialtyService;

    public SpecialtyController(SpecialtyService specialtyService) {
        this.specialtyService = specialtyService;
    }

    @GetMapping(value = "/specialties")
    public ResponseEntity<List<Specialty>> findAllSpecialties() {
        List<Specialty> specialties = specialtyService.findAll();
        return ResponseEntity.ok(specialties);
    }

    @PostMapping(value = "/specialties")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Specialty> create(@RequestBody Specialty specialty) {
        Specialty newSpecialty = specialtyService.create(specialty);
        return ResponseEntity.status(HttpStatus.CREATED).body(newSpecialty);
    }

    @GetMapping(value = "/specialties/{id}")
    public ResponseEntity<Specialty> findById(@PathVariable Integer id) {
        try {
            Specialty specialty = specialtyService.findById(id);
            return ResponseEntity.ok(specialty);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping(value = "/specialties/{id}")
    public ResponseEntity<Specialty> update(@RequestBody Specialty specialty, @PathVariable Integer id) {
        try {
            specialty.setId(id);
            Specialty updatedSpecialty = specialtyService.update(specialty);
            return ResponseEntity.ok(updatedSpecialty);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping(value = "/specialties/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        try {
            specialtyService.delete(id);
            return ResponseEntity.ok("Deleted Specialty ID: " + id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}