package ru.vladislav.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vladislav.model.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    boolean existsByNumber(String number);
}