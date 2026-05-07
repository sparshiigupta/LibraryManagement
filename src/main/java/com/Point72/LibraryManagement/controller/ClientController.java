package com.Point72.LibraryManagement.controller;

import com.Point72.LibraryManagement.dto.request.RegisterClientRequest;
import com.Point72.LibraryManagement.dto.response.ClientDTO;
import com.Point72.LibraryManagement.service.IClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ClientController - REST API endpoints for client operations
 */
@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    /**
     * Register a new client
     * POST /api/clients
     */
    @PostMapping
    public ResponseEntity<ClientDTO> registerClient(
            @Valid @RequestBody RegisterClientRequest request) {

        ClientDTO client = clientService.registerClient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(client);
    }

    /**
     * Get all clients
     * GET /api/clients
     */
    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAllClients() {
        List<ClientDTO> clients = clientService.getAllClients();
        return ResponseEntity.ok(clients);
    }

    /**
     * Get client by ID
     * GET /api/clients/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable String id) {
        ClientDTO client = clientService.getClientById(id);
        return ResponseEntity.ok(client);
    }
}
