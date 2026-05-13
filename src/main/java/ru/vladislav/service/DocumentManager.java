package ru.vladislav.service;

import ru.vladislav.model.Document;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DocumentManager {
    private final List<Document> documents = new ArrayList<>();

    public void addDocument(Document doc) {
        if (doc != null) {
            documents.add(doc);
        }
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    public void deleteSelected() {
        documents.removeIf(Document::isSelected);
    }

    public Document getDocument(int index) {
        if (index >= 0 && index < documents.size()) {
            return documents.get(index);
        }
        return null;
    }
}