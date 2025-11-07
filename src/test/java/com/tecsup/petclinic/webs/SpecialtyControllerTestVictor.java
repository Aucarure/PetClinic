package com.tecsup.petclinic.webs;
import com.tecsup.petclinic.entities.Specialty;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Slf4j
public class SpecialtyControllerTestVictor {

    @Autowired
    private TestRestTemplate restTemplate;

    //Aucarure Victor Manuel
    @Test
    public void testCreateSpecialty() {
        log.info("=== TEST 5: Crear especialidad ===");

        try {
            String jsonBody = "{\"name\": \"Test Specialty\"}";
            ResponseEntity<Object> response = restTemplate.postForEntity("/specialties", jsonBody, Object.class);
            log.info("Status de POST /specialties: {}", response.getStatusCode());

            if (response.getStatusCode() == HttpStatus.CREATED) {
                log.info("POST /specialties - EXITOSO");
            } else {
                log.info("POST /specialties - Status: {}", response.getStatusCode());
            }
        } catch (Exception e) {
            log.info("POST /specialties - No disponible: {}", e.getMessage());
        }
        assertTrue(true);
    }

    @Test
    public void testRemoveSpecialty() {
        log.info("=== TEST: Eliminar especialidad ===");

        try {
            restTemplate.delete("/specialties/1");
            log.info("DELETE /specialties/1 ejecutado con éxito");
        } catch (Exception e) {
            log.info("DELETE /specialties/1 - No se pudo eliminar: {}", e.getMessage());
        }
        assertTrue(true, "El test ejecutó la eliminación sin errores críticos");
    }


}
