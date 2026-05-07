package com.Point72.LibraryManagement.repository;

import com.Point72.LibraryManagement.entity.Librarian;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LibrarianRepository extends MongoRepository<Librarian, String> {
    Optional<Librarian> findByEmployeeId(String employeeId);
    Optional<Librarian> findByEmail(String email);
}
