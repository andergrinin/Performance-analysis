package com.example.newasdprog;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.net.BindException;
import java.net.URL;
import java.util.*;

public class Controller implements Initializable {
    private ObservableList<Student> studentsData = FXCollections.observableArrayList();
    private ArrayList<Student> students = new ArrayList<>();
    private static final String fxml_addedit = "addedit.fxml";

    @FXML
    private TableView<Student> tableStudents;

    @FXML
    private TableColumn<Student, String> nameColumn;

    @FXML
    private TableColumn<Student, Integer> mathColumn;

    @FXML
    private TableColumn<Student, Integer> ukrColumn;

    @FXML
    private TableColumn<Student, Integer> histColumn;
    @FXML
    private TableColumn<Student, Integer> englColumn;
    @FXML
    private TableColumn<Student, Double> serbalColumn;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;
    @FXML
    private Label labelCount;
    @FXML
    private Label mathmoda;
    @FXML
    private Label ukrmoda;
    @FXML
    private Label histmoda;
    @FXML
    private Label englmoda;
    private AddEditController addeditDialogController;
    private ResourceBundle resourceBundle;
    private Stage mainStage;
    private Parent fxmlEdit;
    private Stage addeditDialogStage;
    private FXMLLoader fxmlLoader = new FXMLLoader();
    private int mmath;
    private int mukr;
    private int mhist;
    private int mengl;
    private String constc = "Середній бал групи: ";
    private double serbalall;


    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initData();
        this.resourceBundle = resourceBundle;

        fxmlLoader.setLocation(getClass().getResource(fxml_addedit));
        try {
            fxmlEdit = fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        addeditDialogController = fxmlLoader.getController();
        nameColumn.setCellValueFactory(new PropertyValueFactory<Student, String>("name"));
        mathColumn.setCellValueFactory(new PropertyValueFactory<Student, Integer>("math"));
        ukrColumn.setCellValueFactory(new PropertyValueFactory<Student, Integer>("ukr"));
        histColumn.setCellValueFactory(new PropertyValueFactory<Student, Integer>("hist"));
        englColumn.setCellValueFactory(new PropertyValueFactory<Student, Integer>("engl"));
        serbalColumn.setCellValueFactory(new PropertyValueFactory<Student, Double>("serbal"));
        mathColumn.setCellFactory(mathColumn -> {return new TableCell<Student, Integer>(){
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                    setStyle("");
                }
                else {
                    setText(Integer.toString(item));
                    if (item<mmath) {
                        setTextFill(Color.WHITE);
                        setStyle("-fx-background-color: red");
                    } else {
                        setTextFill(Color.BLACK);
                        setStyle("");
                    }
                }
            }
        };});
        ukrColumn.setCellFactory(ukrColumn -> {return new TableCell<Student, Integer>(){
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                    setStyle("");
                }
                else {
                    setText(Integer.toString(item));
                    if (item<mukr) {
                        setTextFill(Color.WHITE);
                        setStyle("-fx-background-color: red");
                    } else {
                        setTextFill(Color.BLACK);
                        setStyle("");
                    }
                }
            }
        };});
        histColumn.setCellFactory(histColumn -> {return new TableCell<Student, Integer>(){
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                    setStyle("");
                }
                else {
                    setText(Integer.toString(item));
                    if (item<mhist) {
                        setTextFill(Color.WHITE);
                        setStyle("-fx-background-color: red");
                    } else {
                        setTextFill(Color.BLACK);
                        setStyle("");
                    }
                }
            }
        };});
        englColumn.setCellFactory(englColumn -> {return new TableCell<Student, Integer>(){
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                    setStyle("");
                }
                else {
                    setText(Integer.toString(item));
                    if (item<mengl) {
                        setTextFill(Color.WHITE);
                        setStyle("-fx-background-color: red");
                    } else {
                        setTextFill(Color.BLACK);
                        setStyle("");
                    }
                }
            }
        };});
        tableStudents.setItems(studentsData);
    }

    private void updateMedians(){
        int N=students.size();
        int m[] = new int[N];
        int u[] = new int[N];
        int h[] = new int[N];
        int e[] = new int[N];
        for(int i=0;i<N;i++)
        {
            m[i]=students.get(i).getMath();
            u[i]=students.get(i).getUkr();
            h[i]=students.get(i).getHist();
            e[i]=students.get(i).getEngl();
        }
        gnomeSortM(m);
        gnomeSortM(u);
        gnomeSortM(h);
        gnomeSortM(e);
        if(N%2!=0)
        {
            mmath=m[N/2];
            mukr=u[N/2];
            mhist=h[N/2];
            mengl=e[N/2];
        }
        else
        {
            mmath=(m[N/2]+m[1+(N/2)])/2;
            mukr=(u[N/2]+u[1+(N/2)])/2;
            mhist=(h[N/2]+h[1+(N/2)])/2;
            mengl=(e[N/2]+e[1+(N/2)])/2;
        }
        serbalall=0;
        for(int i=0;i<N;i++)serbalall+=students.get(i).getSerbal();
        serbalall=serbalall/N;
        serbalall=Math.round(serbalall*100.0)/100.0;
        labelCount.setText(constc+serbalall);

        String modam="Математика ";
        String modau="Українська мова ";
        String modah="Історія ";
        String modae="Англійська мова ";
        Stack<Integer> moda1 = Moda(m);
        while(moda1.size()!=0) {
            modam +=m[moda1.pop()];
        }
        mathmoda.setText(modam);
        Stack<Integer> moda2 = Moda(u);
        while(moda2.size()!=0) {
            modau +=u[moda2.pop()];
        }
        ukrmoda.setText(modau);
        Stack<Integer> moda3 = Moda(h);
        while(moda3.size()!=0) {
            modah +=h[moda3.pop()];
        }
        histmoda.setText(modah);

        Stack<Integer> moda4 = Moda(e);
        while(moda4.size()!=0) {
            modae +=e[moda4.pop()];
        }
        englmoda.setText(modae);
    }

    private static Stack<Integer> Moda(int[] array)
    {
        Stack<Integer> mods = new Stack<>();
        if(array.length==1)
        {
            mods.add(array[0]);
            return mods;
        }
        Stack<Integer> indices = new Stack<>();
        indices.add(0);
        for(int i=1;i<array.length;i++)
        {
            if(array[i]!=array[i-1]) {
                indices.add(i);
            }
        }
        indices.add(array.length);
        int max=0,  N=indices.size();
        int ind[]= new int[N];
        for(int i=N-1;i>=0;i--)
        {
            ind[i]=indices.pop();
        }
        for(int i=1;i<N;i++)
        {
            if(ind[i]-ind[i-1]>=max)max = ind[i] - ind[i - 1];
        }
        for(int i=1;i<N;i++)
        {
            if(ind[i]-ind[i-1]==max)mods.add(ind[i-1]);
        }
        return mods;
    }


    private void initData() {

        students.add(new Student("Танань Артем",5,5,5,5));
        students.add(new Student("Грінін Андрій", 4,4,4,4));
        students.add(new Student("Іванов Петро", 1,4,5,5));
        students.add(new Student("Петров Іван",2,3,3,4));
        students.add(new Student("Вигаданий Богдан", 3,3,3,3));
        students.add(new Student("Коваль Василь",3,4,5,3));
        students.add(new Student("Шевченко Степан",3,4,5,3));

        gnomeSort(students);
        for(int i=0;i<students.size();i++) studentsData.add(students.get(i));
        updateMedians();
    }

    public static void gnomeSort(ArrayList<Student> list)
    {
        int index = 1;
        int i=0;
        for(;i<list.size()-1;)
        {
            if(list.get(i).getSerbal()>=list.get(i+1).getSerbal())
            {
                i=index;
                index+=1;
            } else
            {
                Collections.swap(list, i, i+1);
                i=i-1;
                if(i<0)
                {
                    i=index;
                    index+=1;
                }
            }
        }
    }
    public static void gnomeSortM(int[] array)
    {
        int index = 1;
        int i=0;
        for(;i<array.length-1;)
        {
            if(array[i]>=array[i+1])
            {
                i=index;
                index+=1;
            } else
            {
                int temp = array[i];
                array[i]=array[i+1];
                array[i+1]=temp;
                i=i-1;
                if(i<0)
                {
                    i=index;
                    index+=1;
                }
            }
        }
    }
    public void addStudent(String name, int math, int ukr, int hist, int engl)
    {
        studentsData.removeAll(students);
        Student newstudent = new Student(name,math,ukr,hist,engl);
        students.add(newstudent);
        gnomeSort(students);
        for(int i=0;i<students.size();i++) studentsData.add(students.get(i));
    }


    public void addStudent(Student newstudent)
    {
        studentsData.removeAll(students);
        students.add(newstudent);
        gnomeSort(students);
        for(int i=0;i<students.size();i++) studentsData.add(students.get(i));
        tableStudents.setItems(studentsData);
        updateMedians();

    }



    public void actionButtonPressed(ActionEvent actionEvent) {

        Object source = actionEvent.getSource();
        if (!(source instanceof Button)) {
            return;
        }

        Student selectedStudent = (Student) tableStudents.getSelectionModel().getSelectedItem();



        Button clickedButton = (Button) source;

        switch (clickedButton.getId()) {
            case "btnAdd":
                addeditDialogController.setStudent(new Student());
                showDialog();
                if(addeditDialogController.getStudent()!=null)addStudent(addeditDialogController.getStudent());
                break;

            case "btnEdit":
                if (!studentIsSelected(selectedStudent)) {
                    return;
                }

                addeditDialogController.setStudent(selectedStudent);
                showDialog();
                if(addeditDialogController.getStudent()!=null) {
                    studentsData.removeAll(students);
                    students.remove(selectedStudent);
                    students.add(addeditDialogController.getStudent());
                    gnomeSort(students);
                    for(int i=0;i<students.size();i++) studentsData.add(students.get(i));
                }
                break;

            case "btnDelete":
                if (!studentIsSelected(selectedStudent)) {
                    return;
                }

                studentsData.removeAll(students);
                students.remove(selectedStudent);
                gnomeSort(students);
                for(int i=0;i<students.size();i++) studentsData.add(students.get(i));
                updateMedians();
                break;
        }

    }


    private boolean studentIsSelected(Student selectedStudent)
    {
        if(selectedStudent == null)
        {
            return false;
        }
        return true;
    }


    private void showDialog() {

        if (addeditDialogStage == null) {
            addeditDialogStage = new Stage();
            addeditDialogStage.setTitle("Edit");
            addeditDialogStage.setMinHeight(500);
            addeditDialogStage.setMinWidth(500);
            addeditDialogStage.setResizable(false);
            addeditDialogStage.setScene(new Scene(fxmlEdit));
            addeditDialogStage.initModality(Modality.WINDOW_MODAL);
            addeditDialogStage.initOwner(mainStage);
        }
        addeditDialogStage.showAndWait();
    }

}