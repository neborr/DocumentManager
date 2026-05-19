package ru.vladislav.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.vladislav.model.Document;
import ru.vladislav.repository.DocumentRepository;

import java.time.LocalDate;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentRepository documentRepository;

    @FXML private TableView<Document> documentTable;
    @FXML private TableColumn<Document, String> colNumber;
    @FXML private TableColumn<Document, LocalDate> colDate;
    @FXML private TableColumn<Document, String> colUser;
    @FXML private TableColumn<Document, Double> colSum;

    @FXML
    public void initialize() {
        colNumber.setCellValueFactory(new PropertyValueFactory<>("number"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colUser.setCellValueFactory(new PropertyValueFactory<>("user"));
        colSum.setCellValueFactory(new PropertyValueFactory<>("sum"));

        refreshData();
    }

    public void refreshData() {
        documentTable.setItems(FXCollections.observableArrayList(documentRepository.findAll()));
    }

    @FXML
    private void handleDelete() {
        Document selected = documentTable.getSelectionModel().getSelectedItem();

        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Подтверждение удаления");
            alert.setHeaderText("Вы уверены, что хотите удалить документ №" + selected.getNumber() + "?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                documentRepository.delete(selected);
                refreshData();
            }
        } else {
            showWarning("Ничего не выбрано", "Пожалуйста, выберите документ в таблице для удаления.");
        }
    }

    private void showWarning(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}