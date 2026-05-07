package com.Point72.LibraryManagement.service;

import com.Point72.LibraryManagement.dto.request.RegisterClientRequest;
import com.Point72.LibraryManagement.dto.response.ClientDTO;

import java.util.List;

public interface IClientService {
    ClientDTO registerClient(RegisterClientRequest request);
    ClientDTO getClientById(String clientId);
    List<ClientDTO> getAllClients();
}

