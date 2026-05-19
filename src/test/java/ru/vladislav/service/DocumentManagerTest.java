package ru.vladislav.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.vladislav.exception.DocumentException;
import ru.vladislav.model.Invoice;
import ru.vladislav.repository.DocumentRepository;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class DocumentManagerTest {

    @Autowired
    private DocumentManager documentManager;

    @Autowired
    private DocumentRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void shouldSaveDocumentSuccessfully() {
        Invoice invoice = new Invoice("INV-001", LocalDate.now(), "Admin", 100.0, "RUB", 1.0, "Товар", 10);

        documentManager.addDocument(invoice);

        assertThat(repository.findAll()).hasSize(1);
        assertThat(repository.existsByNumber("INV-001")).isTrue();
    }

    @Test
    void shouldThrowExceptionWhenNumberIsDuplicate() {
        Invoice doc1 = new Invoice("DUP-123", LocalDate.now(), "User1", 50.0, "RUB", 1.0, "A", 1);
        Invoice doc2 = new Invoice("DUP-123", LocalDate.now(), "User2", 150.0, "RUB", 1.0, "B", 2);

        documentManager.addDocument(doc1);

        assertThatThrownBy(() -> documentManager.addDocument(doc2))
                .isInstanceOf(DocumentException.class)
                .hasMessageContaining("уже существует");
    }

    @Test
    void shouldDeleteDocument() {
        Invoice invoice = new Invoice("DEL-999", LocalDate.now(), "Admin", 10.0, "RUB", 1.0, "X", 1);
        documentManager.addDocument(invoice);

        documentManager.deleteDocument(invoice);

        assertThat(repository.findAll()).isEmpty();
    }
}