package com.example.newasdprog;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ResourceBundle;

public class AddEditController implements Initializable{

    public TextField Name;
    public TextField Math;
    public TextField Ukr;
    public TextField Hist;
    public TextField Engl;
    private Student student;
    private ResourceBundle resourceBundle;
    public void initialize(URL location, ResourceBundle resources) {
        this.resourceBundle = resources;
    }
    public void onOk(ActionEvent actionEvent) throws FileNotFoundException {
        String strN= Name.getText();
        int math  = Integer.valueOf(Math.getText());
        int ukr  = Integer.valueOf(Ukr.getText());
        int hist  = Integer.valueOf(Hist.getText());
        int engl  = Integer.valueOf(Engl.getText());

        if( ! ( (strN != null) && (strN.length()>0) ) )
        {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("УВАГА!!!");
            alert.setHeaderText("Введіть ім'я!");
            alert.showAndWait();
            return;
        }
        if(math<1 || math>5 ||ukr<1|| ukr>5 ||hist<1 ||hist>5||engl<1||engl>5)
        {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("УВАГА!!!");
            alert.setHeaderText("Помилка введення оцінок (1-min, 5-max)!");
            alert.showAndWait();
            return;
        }
        student.setName(strN);
        student.setMath(math);
        student.setUkr(ukr);
        student.setHist(hist);
        student.setEngl(engl);
        actionClose(actionEvent);
//        Student addedStudent
//        Main.addTrooper(strN, chckW,  side, rezrb.getText() );
//        DnewSoldier.window.close();
    }

    private void actionClose(ActionEvent actionEvent)
    {
        Node source = (Node) actionEvent.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.hide();
    }
    @FXML
    private void onCancel(ActionEvent actionEvent) {
        student=null;
        actionClose(actionEvent);
    }

    public void setStudent(Student student)
    {
        if(student==null)
        {
            return;
        }
        this.student = student;
        Name.setText(student.getName());
        Math.setText(String.valueOf(student.getMath()));
        Ukr.setText(String.valueOf(student.getUkr()));
        Hist.setText(String.valueOf(student.getHist()));
        Engl.setText(String.valueOf(student.getEngl()));
    }
    public Student getStudent(){return student;}
}
