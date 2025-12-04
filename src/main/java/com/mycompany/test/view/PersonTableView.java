package com.mycompany.test.view;

import com.mycompany.test.controller.PersonController;
import com.mycompany.test.model.Entities.Person;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PersonTableView {

    private final PersonController controller = new PersonController();

    private final ObservableList<Person> data = FXCollections.observableArrayList();

    private TableView<Person> table;

    private TextField txtFilterCi;
    private TextField txtFilterName;
    private TextField txtFilterLastname;

    public void show(Stage stage) {
        BorderPane root = new BorderPane();

        HBox filters = buildFilters();

        table = buildTable();
        refreshTable();

        Button btnAdd = new Button("Agregar Persona");
        btnAdd.setOnAction(e -> showPersonForm(null));

        root.setTop(filters);
        root.setCenter(table);
        root.setBottom(btnAdd);

        BorderPane.setMargin(btnAdd, new Insets(10));
        BorderPane.setMargin(filters, new Insets(10));

        stage.setScene(new Scene(root, 700, 450));
        stage.setTitle("Gestión de Personas");
        stage.show();
    }

    private HBox buildFilters() {
        txtFilterCi = new TextField();
        txtFilterCi.setPromptText("Filtrar CI");

        txtFilterName = new TextField();
        txtFilterName.setPromptText("Filtrar Nombre");

        txtFilterLastname = new TextField();
        txtFilterLastname.setPromptText("Filtrar Apellido");

        txtFilterCi.textProperty().addListener((obs, oldV, newV) -> refreshTable());
        txtFilterName.textProperty().addListener((obs, oldV, newV) -> refreshTable());
        txtFilterLastname.textProperty().addListener((obs, oldV, newV) -> refreshTable());

        HBox h = new HBox(10, txtFilterCi, txtFilterName, txtFilterLastname);
        h.setPadding(new Insets(10));

        return h;
    }

    private TableView<Person> buildTable() {
        TableView<Person> table = new TableView<>();

        TableColumn<Person, String> colCi = new TableColumn<>("CI");
        colCi.setCellValueFactory(new PropertyValueFactory<>("ci"));

        TableColumn<Person, String> colName = new TableColumn<>("Nombre");
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Person, String> colLastname = new TableColumn<>("Apellido");
        colLastname.setCellValueFactory(new PropertyValueFactory<>("lastname"));

        TableColumn<Person, Integer> colAge = new TableColumn<>("Edad");
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Person, Void> colEdit = new TableColumn<>("Editar");
        colEdit.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("Editar");

            {
                btn.setOnAction(e -> {
                    Person p = getTableView().getItems().get(getIndex());
                    showPersonForm(p);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        TableColumn<Person, Void> colDelete = new TableColumn<>("Eliminar");
        colDelete.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("X");

            {
                btn.setOnAction(e -> {
                    Person p = getTableView().getItems().get(getIndex());
                    controller.deletePerson(p.getId());
                    refreshTable();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        table.getColumns().addAll(colCi, colName, colLastname, colAge, colEdit, colDelete);
        table.setItems(data);
        return table;
    }

    private void showPersonForm(Person personToEdit) {
        Stage form = new Stage();
        form.initModality(Modality.APPLICATION_MODAL);

        form.setTitle(personToEdit == null ? "Agregar Persona" : "Editar Persona");

        TextField txtCi = new TextField();
        TextField txtName = new TextField();
        TextField txtLastname = new TextField();
        TextField txtAge = new TextField();

        if (personToEdit != null) {
            txtCi.setText(personToEdit.getCi());
            txtCi.setDisable(true); // NO permitir cambiar CI
            txtName.setText(personToEdit.getName());
            txtLastname.setText(personToEdit.getLastname());
            txtAge.setText(String.valueOf(personToEdit.getAge()));
        }

        Button btnSave = new Button("Guardar");

        btnSave.setOnAction(e -> {
            try {
                String ci = txtCi.getText();
                String name = txtName.getText();
                String lastname = txtLastname.getText();
                int age = Integer.parseInt(txtAge.getText());

                if (personToEdit == null) {
                    controller.createPerson(ci, name, lastname, age);
                } else {
                    controller.updatePerson(personToEdit.getId(), ci, name, lastname, age);
                }

                refreshTable();
                form.close();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK);
                alert.show();
            }
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(new Label("CI:"), 0, 0);
        grid.add(txtCi, 1, 0);

        grid.add(new Label("Nombre:"), 0, 1);
        grid.add(txtName, 1, 1);

        grid.add(new Label("Apellido:"), 0, 2);
        grid.add(txtLastname, 1, 2);

        grid.add(new Label("Edad:"), 0, 3);
        grid.add(txtAge, 1, 3);

        HBox box = new HBox(btnSave);
        box.setPadding(new Insets(10));

        BorderPane layout = new BorderPane();
        layout.setCenter(grid);
        layout.setBottom(box);

        form.setScene(new Scene(layout, 350, 250));
        form.show();
    }

    private void refreshTable() {
        String ci = txtFilterCi.getText();
        String name = txtFilterName.getText();
        String lastname = txtFilterLastname.getText();

        data.setAll(controller.getPersons(ci, name, lastname, null));
    }

}
