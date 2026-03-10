package ru.re0one.lab3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class NewStudentController {
    public Label errorLabel;
    private Stage stage;

    private Student student;

    public void setStudent(Student student) {
        this.student = student;
        tfLastName.setText(student.getLastName());
        tfFirstName.setText(student.getFirstName());
        tfAge.setText(String.valueOf(student.getAge()));
        tfCity.setText(student.getCity());
        tfGroup.setText(student.getGroup());
        tfOtchestvo.setText(student.getOtchestvo());
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
    @FXML
    public TextField tfGroup;

    @FXML
    public TextField tfCity;

    @FXML
    public TextField tfOtchestvo;

    @FXML
    private TextField tfAge;

    @FXML
    private TextField tfFirstName;

    @FXML
    private TextField tfLastName;

    @FXML
    void onCancelClick(ActionEvent event) {
        stage.close();
    }

    @FXML
    void onOkClick(ActionEvent event) {
        try {
            int age = Integer.parseInt(tfAge.getText());
            if (age <= 0) {
                showAlert("Ошибка", "Некорректный возраст", "Возраст должен всегда быть положительным числом");
                return;
            }
            student.setAge(age);
        } catch (NumberFormatException e) {
            showAlert("Ошибка", "Некорректный возраст", "Возраст должен быть числом");
        }
        student.setLastName(tfLastName.getText());
        student.setFirstName(tfFirstName.getText());
        student.setAge(Integer.parseInt(tfAge.getText()));
        student.setCity(tfCity.getText());
        student.setGroup(tfGroup.getText());
        student.setOtchestvo(tfOtchestvo.getText());
        stage.close();
    }

    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

}
