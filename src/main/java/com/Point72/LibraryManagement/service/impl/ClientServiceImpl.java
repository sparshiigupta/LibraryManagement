package com.Point72.LibraryManagement.service.impl;

import com.Point72.LibraryManagement.dto.request.RegisterClientRequest;
import com.Point72.LibraryManagement.dto.response.ClientDTO;
import com.Point72.LibraryManagement.entity.BookTransaction;
import com.Point72.LibraryManagement.entity.Client;
import com.Point72.LibraryManagement.exception.ResourceNotFoundException;
import com.Point72.LibraryManagement.repository.ClientRepository;
import com.Point72.LibraryManagement.repository.TransactionRepository;
import com.Point72.LibraryManagement.service.IClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ClientServiceImpl - Service implementation for client operations
 */
@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final ClientRepository clientRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public ClientDTO registerClient(RegisterClientRequest request) {
        // Create new client entity
        Client client = Client.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .activeBorrows(0)
                .membershipDate(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();

        // Save client
        Client savedClient = clientRepository.save(client);

        // Create transaction record
        BookTransaction transaction = BookTransaction.builder()
                .type(BookTransaction.TransactionType.CLIENT_REGISTERED)
                .clientId(savedClient.getId())
                .description(String.format("Client '%s' registered", savedClient.getName()))
                .timestamp(LocalDateTime.now())
                .build();
        transactionRepository.save(transaction);

        return ClientDTO.fromEntity(savedClient);
    }

    @Override
    public ClientDTO getClientById(String clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + clientId));
        return ClientDTO.fromEntity(client);
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(client -> ClientDTO.fromEntity(client))
                .collect(Collectors.toList());
    }
}
