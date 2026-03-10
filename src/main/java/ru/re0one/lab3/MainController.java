package ru.re0one.lab3;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private TableColumn<Student, String> groupColumn;

    @FXML
    private TableColumn<Student, String> cityColumn;

    @FXML
    private TableColumn<Student, String> otchestvoColumn;

    @FXML
    private Button add;

    @FXML
    private TableColumn<Student, Integer> ageColumn;

    @FXML
    private Button delete;

    @FXML
    private Button edit;

    @FXML
    private Button exit;

    @FXML
    private TableColumn<Student, String> firstNameColumn;

    @FXML
    private TableColumn<Student, String> lastNameColumn;

    @FXML
    private Label lbinfo;

    @FXML
    private TableView<Student> tableStudents;

    private ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML
    void initialize() {
        students.add(0, new Student("Иванов", "Иван", 18, "Александрович", "Муром", "ПИН"));
        students.add(1, new Student("Белова", "Екатерина", 19, "Алексеевна", "Владимир", "ИС"));
        students.add(2, new Student("Сомов", "Владимир", 25, "Владиславович", "Муром", "ИБ"));

        lastNameColumn.setCellValueFactory(cell -> cell.getValue().lastNameProperty());
        firstNameColumn.setCellValueFactory(cell -> cell.getValue().firstNameProperty());
        ageColumn.setCellValueFactory(cell -> cell.getValue().ageProperty().asObject());
        otchestvoColumn.setCellValueFactory(cell -> cell.getValue().otchestvoProperty());
        cityColumn.setCellValueFactory(cell -> cell.getValue().cityProperty());
        groupColumn.setCellValueFactory(cell -> cell.getValue().groupProperty());

        tableStudents.setItems(students);
        tableStudents.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue<? extends Student> observableValue, Student lastStudent, Student current) {
                if (current != null) {
                    lbinfo.setText(current.toString());
                }
            }
        });
    }

    @FXML
    void onAddClick(ActionEvent event) throws IOException {

        Student student = new Student();
        try {
            showDialog(student);
            if (!isStudentEmpty(student)) {
                students.add(student);
            }
        } catch (IOException e) {
            showAlert("Ошибка", "Ошибка добавления", e.getMessage());
        }
    }

    @FXML
    void onDeleteClick(ActionEvent event) {
        Student student = tableStudents.getSelectionModel().getSelectedItem();
        if (student != null) {
            students.remove(student);
            lbinfo.setText("Удален студент " + student.getFirstName() + " " + student.getLastName());
        } else {
            showAlert("Ошибка", "Удаление невозможно", "Выберите студента для удаления");
        }

    }

    @FXML
    void onEditClick(ActionEvent event) {
        Student student = tableStudents.getSelectionModel().getSelectedItem();
        if (student == null) {
            showAlert("Ошибка", "Редактирование невозможно", "Выберите студента для редактирования");
            return;
        }

        try {
            showDialog(student);
        } catch (IOException e) {
            showAlert("Ошибка", "Ошибка редактирования", e.getMessage());
        }
    }

    @FXML
    void onExitClick(ActionEvent event) {
        Platform.exit();
    }

    private boolean isStudentEmpty(Student student) {
        return student.getFirstName().isEmpty() && student.getLastName().isEmpty() && student.getOtchestvo().isEmpty()
                && student.getCity().isEmpty() && student.getGroup().isEmpty() && student.getAge() == 0;
    }

    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showDialog(Student student) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("new-student.fxml"));
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = new Stage();

        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(MainApplication.getStage());

        NewStudentController controller = fxmlLoader.getController();
        controller.setStage(stage);
        controller.setStudent(student);

        stage.setTitle("Информация о студенте");
        stage.setScene(scene);
        stage.showAndWait();
    }
}
