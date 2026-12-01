package playstation.controller;

import playstation.dataBase;

import classes.section;
import java.io.File;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import org.controlsfx.control.textfield.TextFields;

public class sectionController implements Initializable {

    @FXML
    private BorderPane container;

    @FXML
    private TextField txt_sectionName;

    @FXML
    private TextField txt_sectionHourPrice;

    @FXML
    private TextField txt_sectionGamePrice;

    @FXML
    private TextField txt_sectionMultiHourPrice;

    @FXML
    private TextField txt_sectionImagePath;

    @FXML
    private Label lbl_message;

    @FXML
    private Button btn_search;

    @FXML
    private Button btn_browse;

    @FXML
    private Button btn_edit;

    @FXML
    private TableView<section> table_section;

    @FXML
    private TableColumn<section, String> col_sectionName;

    @FXML
    private TableColumn<section, Float> col_sectionSinglePrice;

    @FXML
    private TableColumn<section, Float> col_sectionMultiPrice;

    @FXML
    private TableColumn<section, Float> col_sectionGamePrice;

    @FXML
    private TableColumn<section, String> col_sectionImgPath;

    @FXML
    private TableColumn<section, Integer> col_deviceCount;

    @FXML
    private TableColumn<section, Float> col_workingHours;

    private String[] allSection = {};
    private int sectionID = 0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureTable();
        refreshSectionAutoComplete();
        connectEnterNavigation();
        loadSectionSummary();
        btn_edit.setDisable(true);
        txt_sectionName.requestFocus();
    }

    public void addBtn() {
        clearMessageStyle();
        SectionForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        String result = dataBase.insertNewSection(
                form.sectionName,
                form.sectionHourPrice,
                form.multiHourPrice,
                form.sectionGamePrice,
                form.imagePath
        );

        if (result.contains("Duplicate") || result.contains("Duplicate entry")) {
            showError("هذا القسم مسجل من قبل");
            txt_sectionName.requestFocus();
            return;
        }

        lbl_message.setText(result);
        dataBase.inserActions(loginController.loginUser.getUserName() + " قام بإضافة قسم جديد");
        resetForm();
        refreshSectionAutoComplete();
        loadSectionSummary();
    }

    public void btnBrowse() {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(container.getScene().getWindow());
        if (file != null) {
            txt_sectionImagePath.setText(file.getPath());
        }
        txt_sectionImagePath.requestFocus();
    }

    public void searchButton() {
        clearMessageStyle();
        String sectionName = clean(txt_sectionName.getText());
        if (sectionName.isEmpty()) {
            showError("اكتب اسم القسم للبحث");
            txt_sectionName.requestFocus();
            return;
        }

        try {
            String[] sectionData = dataBase.getSectionByName(sectionName);
            if (sectionData == null) {
                sectionID = 0;
                btn_edit.setDisable(true);
                clearPriceFields();
                lbl_message.setText("القسم غير موجود، يمكنك إضافته كقسم جديد");
                txt_sectionHourPrice.requestFocus();
                return;
            }

            sectionID = Integer.parseInt(sectionData[0]);
            txt_sectionName.setText(sectionData[1]);
            txt_sectionHourPrice.setText(sectionData[2]);
            txt_sectionMultiHourPrice.setText(sectionData[3]);
            txt_sectionGamePrice.setText(sectionData[4]);
            txt_sectionImagePath.setText(sectionData[5]);
            btn_edit.setDisable(false);
            lbl_message.setText("تم تحميل بيانات القسم، يمكنك تعديل الأسعار أو الصورة");
            txt_sectionHourPrice.requestFocus();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    public void editButton() {
        clearMessageStyle();
        if (sectionID <= 0) {
            showError("ابحث عن القسم أولاً قبل التعديل");
            txt_sectionName.requestFocus();
            return;
        }

        SectionForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        try {
            int updatedRows = dataBase.updateSection(
                    sectionID,
                    form.sectionName,
                    form.sectionHourPrice,
                    form.multiHourPrice,
                    form.sectionGamePrice,
                    form.imagePath
            );
            if (updatedRows == 0) {
                showError("لم يتم العثور على القسم للتعديل");
                return;
            }

            lbl_message.setText("تم التعديل");
            dataBase.inserActions(loginController.loginUser.getUserName() + " قام بتعديل قسم " + form.sectionName);
            resetForm();
            refreshSectionAutoComplete();
            loadSectionSummary();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    private void configureTable() {
        col_sectionName.setCellValueFactory(new PropertyValueFactory<>("sectionName"));
        col_sectionSinglePrice.setCellValueFactory(new PropertyValueFactory<>("sectionHourPrice"));
        col_sectionMultiPrice.setCellValueFactory(new PropertyValueFactory<>("sectionMultiHourPrice"));
        col_sectionGamePrice.setCellValueFactory(new PropertyValueFactory<>("sectionGamePrice"));
        col_sectionImgPath.setCellValueFactory(new PropertyValueFactory<>("imagePath"));
        col_deviceCount.setCellValueFactory(new PropertyValueFactory<>("deviceCount"));
        col_workingHours.setCellValueFactory(new PropertyValueFactory<>("workingHours"));
    }

    private void loadSectionSummary() {
        try {
            ObservableList<section> sections = FXCollections.observableArrayList();
            Object[] table = dataBase.getPlayStationSectionSummaryRows();
            for (Object rowObject : table) {
                String[] row = (String[]) rowObject;
                sections.add(new section(
                        Integer.parseInt(row[0]),
                        row[1],
                        parseFloat(row[2]),
                        parseFloat(row[3]),
                        parseFloat(row[4]),
                        row[5],
                        Integer.parseInt(row[6]),
                        parseFloat(row[7])
                ));
            }
            table_section.setItems(sections);
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    private void refreshSectionAutoComplete() {
        allSection = dataBase.gettingColumnFromDatabaseIntoArray("section", "sectionName", "Id");
        TextFields.bindAutoCompletion(txt_sectionName, allSection);
    }

    private void connectEnterNavigation() {
        txt_sectionName.setOnAction((event) -> searchButton());
        moveOnEnter(txt_sectionHourPrice, txt_sectionMultiHourPrice);
        moveOnEnter(txt_sectionMultiHourPrice, txt_sectionGamePrice);
        moveOnEnter(txt_sectionGamePrice, txt_sectionImagePath);
        txt_sectionImagePath.setOnAction((event) -> saveCurrentForm());
        btn_browse.setOnKeyPressed((event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                btnBrowse();
                event.consume();
            }
        });
    }

    private void moveOnEnter(TextField textField, Node nextNode) {
        textField.setOnAction((event) -> nextNode.requestFocus());
    }

    private void saveCurrentForm() {
        if (sectionID > 0) {
            editButton();
        } else {
            addBtn();
        }
    }

    private SectionForm readAndValidateForm() {
        String sectionName = clean(txt_sectionName.getText());
        String imagePath = clean(txt_sectionImagePath.getText());

        if (sectionName.isEmpty()) {
            showError("ادخل اسم القسم");
            txt_sectionName.requestFocus();
            return null;
        }

        try {
            return new SectionForm(
                    sectionName,
                    parseFloat(txt_sectionHourPrice.getText()),
                    parseFloat(txt_sectionMultiHourPrice.getText()),
                    parseFloat(txt_sectionGamePrice.getText()),
                    imagePath
            );
        } catch (NumberFormatException ex) {
            showError("ادخل الأسعار بشكل صحيح");
            txt_sectionHourPrice.requestFocus();
            return null;
        }
    }

    private void resetForm() {
        sectionID = 0;
        txt_sectionName.clear();
        clearPriceFields();
        txt_sectionImagePath.clear();
        btn_edit.setDisable(true);
        txt_sectionName.requestFocus();
    }

    private void clearPriceFields() {
        txt_sectionHourPrice.clear();
        txt_sectionMultiHourPrice.setText("0");
        txt_sectionGamePrice.setText("0");
        txt_sectionImagePath.clear();
    }

    private void clearMessageStyle() {
        lbl_message.setStyle("");
    }

    private void showError(String message) {
        lbl_message.setStyle("-fx-text-fill:#E64848");
        lbl_message.setText(message);
    }

    private float parseFloat(String value) {
        return Float.parseFloat(clean(value));
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private static class SectionForm {

        private final String sectionName;
        private final float sectionHourPrice;
        private final float multiHourPrice;
        private final float sectionGamePrice;
        private final String imagePath;

        private SectionForm(String sectionName, float sectionHourPrice, float multiHourPrice, float sectionGamePrice, String imagePath) {
            this.sectionName = sectionName;
            this.sectionHourPrice = sectionHourPrice;
            this.multiHourPrice = multiHourPrice;
            this.sectionGamePrice = sectionGamePrice;
            this.imagePath = imagePath;
        }
    }
}
