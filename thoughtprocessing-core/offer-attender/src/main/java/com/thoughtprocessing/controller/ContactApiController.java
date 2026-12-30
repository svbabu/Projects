package com.thoughtprocessing.controller;


import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/thoughtprocessing-core")
@CrossOrigin(origins="https://distemperately-merrier-joella.ngrok-free.dev")
//@CrossOrigin("origins=http://localhost:8080")
public class ContactApiController {
    /*
     * Integration Check:
     *
     * Core module: lanternflow
     * Main application: OfferAttenderCEO
     *
     * Core controllers and services are discovered
     * through Spring Boot component scanning.
     *
     * Core is included as a Maven library dependency.
     */

    @GetMapping("/checkincorecontact")
    public ResponseEntity<String> corecontactApi() {

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body("Core module integrated with OfferAttender successfully");
    }

    /*private final ContactService contactService;

    @Autowired
    public ContactApiController(ContactService contactService) {
        this.contactService = contactService;
    }



    @PostMapping("/submit")
    public ResponseEntity<String> submit(
            @RequestBody MessageDto dto) {

        contactService.saveMessage(dto);

        return ResponseEntity.ok("Saved");
    }*/

}
