package ru.vladislav;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import ru.vladislav.model.Document;
import ru.vladislav.service.DocumentManager;
import ru.vladislav.service.FileService;
import ru.vladislav.ui.DocumentDialog;

import java.io.File;
import java.util.List;

@SpringBootApplication
public class MainApp extends Application {

    private ConfigurableApplicationContext springContext;
    private DocumentManager documentManager;
    private FileService fileService;
    private ObservableList<Document> observableDocuments;
    private TableView<Document> table;

    @Override
    public void init() {
        springContext = SpringApplication.run(MainApp.class);
        documentManager = springContext.getBean(DocumentManager.class);
        fileService = springContext.getBean(FileService.class);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Тест");

        observableDocuments = FXCollections.observableArrayList(documentManager.getDocuments());

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #f4f4f4;"); // Светлый фон

        // таблица
        table = new TableView<>(observableDocuments);
        table.setEditable(true);

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setStyle("-fx-selection-bar: #0078d7; -fx-selection-bar-non-focused: #d3d3d3;");

        // Колонка с чекбоксами
        TableColumn<Document, Boolean> checkCol = new TableColumn<>("");
        checkCol.setMinWidth(40);
        checkCol.setMaxWidth(40);
        checkCol.setCellValueFactory(cellData -> {
            Document doc = cellData.getValue();
            SimpleBooleanProperty prop = new SimpleBooleanProperty(doc.isSelected());
            prop.addListener((obs, oldVal, newVal) -> doc.setSelected(newVal));
            return prop;
        });
        checkCol.setCellFactory(CheckBoxTableCell.forTableColumn(checkCol));

        // Колонка названия документа
        TableColumn<Document, String> nameCol = new TableColumn<>("Список документов");
        nameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getShortDescription()));

        table.getColumns().addAll(checkCol, nameCol);

        // Панель кнопок справа
        VBox buttonPanel = new VBox(12);
        buttonPanel.setPadding(new Insets(0, 0, 0, 15));
        buttonPanel.setPrefWidth(200);
        buttonPanel.setAlignment(Pos.TOP_CENTER);

        String[] labels = {
                "Накладная", "Платёжка", "Заявка на оплату",
                "Сохранить", "Загрузить", "Просмотр", "Удалить", "Выход"
        };

        for (String label : labels) {
            Button btn = new Button(label);
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(35);

            if (label.equals("Выход")) {
                btn.setStyle("-fx-base: #e74c3c; -fx-text-fill: white;");
            } else if (label.equals("Удалить")) {
                btn.setStyle("-fx-base: #f39c12; -fx-text-fill: white;");
            }

            btn.setOnAction(e -> handleAction(label, primaryStage));
            buttonPanel.getChildren().add(btn);
        }

        root.setCenter(table);
        root.setRight(buttonPanel);

        Scene scene = new Scene(root, 1000, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleAction(String action, Stage stage) {
        switch (action) {
            case "Накладная", "Платёжка", "Заявка на оплату" -> {
                DocumentDialog dialog = new DocumentDialog(stage, action);
                dialog.showAndWait();
                Document res = dialog.getResult();
                if (res != null) {
                    try {
                        documentManager.addDocument(res);
                        refresh();
                    } catch (Exception e) {
                        showError("Ошибка сохранения", "Не удалось сохранить: " + e.getMessage());
                    }
                }
            }
            case "Сохранить" -> {
                Document sel = table.getSelectionModel().getSelectedItem();
                if (sel == null) {
                    showError("Внимание", "Выберите документ в таблице для сохранения");
                    return;
                }
                FileChooser fc = new FileChooser();
                fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("TXT files", "*.txt"));
                File f = fc.showSaveDialog(stage);
                if (f != null) {
                    try {
                        fileService.saveDocument(sel, f);
                    } catch (Exception e) {
                        showError("Ошибка файла", "Не удалось сохранить файл");
                    }
                }
            }
            case "Загрузить" -> {
                FileChooser fc = new FileChooser();
                File f = fc.showOpenDialog(stage);
                if (f != null) {
                    try {
                        Document doc = fileService.loadDocument(f);
                        documentManager.addDocument(doc);
                        refresh();
                    } catch (Exception e) {
                        showError("Ошибка загрузки", "Документ не загружен. Причина: " + e.getMessage());
                    }
                }
            }
            case "Просмотр" -> {
                Document sel = table.getSelectionModel().getSelectedItem();
                if (sel != null) showMemo(sel);
            }
            case "Удалить" -> {
                List<Document> toDel = observableDocuments.stream().filter(Document::isSelected).toList();
                if (toDel.isEmpty()) {
                    showError("Удаление", "Отметьте чекбоксами документы для удаления");
                    return;
                }
                toDel.forEach(documentManager::deleteDocument);
                refresh();
            }
            case "Выход" -> Platform.exit();
        }
    }

    private void showMemo(Document doc) {
        Stage s = new Stage();
        s.setTitle("Просмотр: " + doc.getClass().getSimpleName());

        TextArea t = new TextArea(doc.getFullDetails());
        t.setEditable(false);
        t.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 13;");
        VBox.setVgrow(t, Priority.ALWAYS);

        Button ok = new Button("Закрыть");
        ok.setPrefWidth(100);
        ok.setOnAction(e -> s.close());

        VBox l = new VBox(15, t, ok);
        l.setAlignment(Pos.CENTER);
        l.setPadding(new Insets(15));
        l.setStyle("-fx-background-color: #ffffff;");

        s.setScene(new Scene(l, 450, 400));
        s.show();
    }

    private void showError(String title, String content) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.showAndWait();
    }

    private void refresh() {
        observableDocuments.setAll(documentManager.getDocuments());
    }

    @Override
    public void stop() {
        if (springContext != null) springContext.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}