package ru.vladislav.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vladislav.exception.DocumentException;
import ru.vladislav.model.Document;
import ru.vladislav.repository.DocumentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentManager {

    private final DocumentRepository repository;

    @Transactional
    public void addDocument(Document doc) {
        if (repository.existsByNumber(doc.getNumber())) {
            throw new DocumentException("Документ с номером " + doc.getNumber() + " уже существует!");
        }
        repository.save(doc);
    }

    @Transactional(readOnly = true)
    public List<Document> getDocuments() {
        return repository.findAll();
    }

    @Transactional
    public void deleteDocument(Document doc) {
        repository.delete(doc);
    }
}