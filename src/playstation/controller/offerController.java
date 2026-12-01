package playstation.controller;

import classes.offerClass;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.controlsfx.control.textfield.AutoCompletionBinding;
import org.controlsfx.control.textfield.TextFields;
import playstation.dataBase;

public class offerController implements Initializable {

    @FXML
    private TextField txt_sectionID;

    @FXML
    private TextField txt_mainUnit;

    @FXML
    private TextField txt_addUnit;

    @FXML
    private TextField txt_hourDiscount;

    @FXML
    private DatePicker startDate;

    @FXML
    private DatePicker endDate;

    @FXML
    private TableView<offerClass> offerTable;

    @FXML
    private TableColumn<offerClass, Integer> col_id;

    @FXML
    private TableColumn<offerClass, String> col_Section;

    @FXML
    private TableColumn<offerClass, Float> col_mainItem;

    @FXML
    private TableColumn<offerClass, Float> col_addItem;

    @FXML
    private TableColumn<offerClass, Float> col_hourDiscount;

    @FXML
    private TableColumn<offerClass, String> col_startDate;

    @FXML
    private TableColumn<offerClass, String> col_endDate;

    @FXML
    private TableColumn<offerClass, String> col_offerName;

    @FXML
    private TextField txt_offerName;

    @FXML
    private Label lbl_message;

    @FXML
    private Button btn_edit;

    @FXML
    private CheckBox chk_extraTimeOffer;

    @FXML
    private CheckBox chk_hourDiscountOffer;

    private String[] allSections = {};
    private String[] allOffers = {};
    private int offerId = 0;
    private String loadedOfferName = "";
    private boolean loadingOffer = false;
    private boolean changingOfferType = false;
    private AutoCompletionBinding<String> sectionAutoComplete;
    private AutoCompletionBinding<String> offerAutoComplete;
    private static final String VISIBLE_INPUT_STYLE = "-fx-text-fill:#111827;"
            + "-fx-prompt-text-fill:#64748b;"
            + "-fx-highlight-fill:#bfdbfe;"
            + "-fx-highlight-text-fill:#0f172a;";

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureTable();
        configureVisibleInputs();
        configureOfferTypeChoice();
        refreshAutoComplete();
        connectEnterNavigation();
        loadOfferSummary();
        btn_edit.setDisable(true);
        txt_offerName.requestFocus();
    }

    public void addBtn() {
        clearMessageStyle();
        OfferForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        String result = dataBase.insertNewOffer(
                form.sectionId,
                form.mainUnit,
                form.addUnit,
                form.hourDiscount,
                form.startDate,
                form.endDate,
                form.offerName
        );

        if (result.contains("Duplicate") || result.contains("Duplicate entry")) {
            showError("هناك عرض بنفس الاسم");
            txt_offerName.requestFocus();
            return;
        }

        lbl_message.setText(result);
        dataBase.inserActions(loginController.loginUser.getUserName() + " قام بإضافة عرض جديد");
        resetForm();
        loadOfferSummary();
        refreshAutoComplete();
    }

    public void searchButton() {
        clearMessageStyle();
        loadOfferByName(clean(txt_offerName.getText()), true);
    }

    public void editButton() {
        clearMessageStyle();
        if (offerId <= 0) {
            showError("ابحث عن العرض أولا قبل التعديل");
            txt_offerName.requestFocus();
            return;
        }

        OfferForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        try {
            int updatedRows = dataBase.updateOffer(
                    offerId,
                    form.sectionId,
                    form.mainUnit,
                    form.addUnit,
                    form.hourDiscount,
                    form.startDate,
                    form.endDate,
                    form.offerName
            );
            if (updatedRows == 0) {
                showError("لم يتم العثور على العرض للتعديل");
                return;
            }

            lbl_message.setText("تم التعديل");
            dataBase.inserActions(loginController.loginUser.getUserName() + " قام بتعديل عرض " + form.offerName);
            resetForm();
            loadOfferSummary();
            refreshAutoComplete();
        } catch (SQLException ex) {
            if (ex.getMessage().contains("Duplicate")) {
                showError("هناك عرض بنفس الاسم");
            } else {
                showError(ex.getMessage());
            }
        }
    }

    private void configureTable() {
        col_id.setCellValueFactory(new PropertyValueFactory<>("ID"));
        col_Section.setCellValueFactory(new PropertyValueFactory<>("sectionName"));
        col_mainItem.setCellValueFactory(new PropertyValueFactory<>("mainUnit"));
        col_addItem.setCellValueFactory(new PropertyValueFactory<>("aadUnit"));
        col_hourDiscount.setCellValueFactory(new PropertyValueFactory<>("hourDiscount"));
        col_startDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        col_endDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        col_offerName.setCellValueFactory(new PropertyValueFactory<>("offerName"));
        offerTable.setOnMouseClicked((event) -> {
            offerClass selectedOffer = offerTable.getSelectionModel().getSelectedItem();
            if (selectedOffer != null) {
                fillOfferFromSummary(selectedOffer, true);
            }
        });
    }

    private void loadOfferSummary() {
        try {
            ObservableList<offerClass> offers = FXCollections.observableArrayList();
            Object[] table = dataBase.getOfferSummaryRows();
            for (Object rowObject : table) {
                String[] row = (String[]) rowObject;
                offers.add(new offerClass(
                        Integer.parseInt(row[0]),
                        Integer.parseInt(row[1]),
                        row[2],
                        parseFloat(row[3]),
                        parseFloat(row[4]),
                        parseFloat(row[5]),
                        row[6],
                        row[7],
                        row[8]
                ));
            }
            offerTable.setItems(offers);
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    private void refreshAutoComplete() {
        if (sectionAutoComplete != null) {
            sectionAutoComplete.dispose();
        }
        if (offerAutoComplete != null) {
            offerAutoComplete.dispose();
        }

        allSections = dataBase.gettingColumnFromDatabaseIntoArray("section", "sectionName", "id");
        allOffers = dataBase.gettingColumnFromDatabaseIntoArray("offer", "offerName", "id");
        sectionAutoComplete = TextFields.bindAutoCompletion(txt_sectionID, allSections);
        offerAutoComplete = TextFields.bindAutoCompletion(txt_offerName, allOffers);
        offerAutoComplete.setOnAutoCompleted((event) -> {
            String selectedOfferName = clean(event.getCompletion());
            if (!selectedOfferName.isEmpty()) {
                txt_offerName.setText(selectedOfferName);
                Platform.runLater(() -> loadOfferByName(selectedOfferName, true));
            }
        });
    }

    private void connectEnterNavigation() {
        txt_offerName.setOnAction((event) -> searchButton());
        txt_offerName.focusedProperty().addListener((observable, oldValue, focused) -> {
            String offerName = clean(txt_offerName.getText());
            if (!focused && !loadingOffer && isKnownOffer(offerName) && !offerName.equals(loadedOfferName)) {
                Platform.runLater(() -> loadOfferByName(offerName, false));
            }
        });
        moveOnEnter(txt_sectionID, txt_mainUnit);
        moveOnEnter(txt_mainUnit, txt_addUnit);
        moveOnEnter(txt_addUnit, txt_hourDiscount);
        moveOnEnter(txt_hourDiscount, startDate);
        startDate.setOnAction((event) -> endDate.requestFocus());
        endDate.setOnAction((event) -> saveCurrentForm());
    }

    private void loadOfferByName(String offerName, boolean moveFocusAfterLoad) {
        if (offerName.isEmpty()) {
            showError("اكتب اسم العرض للبحث");
            txt_offerName.requestFocus();
            return;
        }

        offerClass summaryOffer = findSummaryOffer(offerName);
        if (summaryOffer != null) {
            fillOfferFromSummary(summaryOffer, moveFocusAfterLoad);
            return;
        }

        try {
            String[] offerData = dataBase.getOfferByName(offerName);
            if (offerData == null) {
                offerId = 0;
                loadedOfferName = "";
                btn_edit.setDisable(true);
                clearOfferFields();
                lbl_message.setText("العرض غير موجود، يمكنك إضافته كعرض جديد");
                txt_sectionID.requestFocus();
                return;
            }

            fillOfferFields(
                    Integer.parseInt(offerData[0]),
                    offerData[2],
                    offerData[3],
                    offerData[4],
                    offerData[5],
                    offerData[6],
                    offerData[7],
                    offerData[8],
                    moveFocusAfterLoad
            );
        } catch (SQLException ex) {
            showError(ex.getMessage());
        } catch (RuntimeException ex) {
            showError("تعذر قراءة بيانات العرض");
        }
    }

    private offerClass findSummaryOffer(String offerName) {
        if (offerTable.getItems() == null) {
            return null;
        }
        for (offerClass currentOffer : offerTable.getItems()) {
            if (clean(currentOffer.getOfferName()).equals(offerName)) {
                return currentOffer;
            }
        }
        return null;
    }

    private boolean isKnownOffer(String offerName) {
        if (offerName.isEmpty()) {
            return false;
        }
        for (String currentOffer : allOffers) {
            if (offerName.equals(clean(currentOffer))) {
                return true;
            }
        }
        return false;
    }

    private void fillOfferFromSummary(offerClass offer, boolean moveFocusAfterLoad) {
        fillOfferFields(
                offer.getID(),
                offer.getSectionName(),
                Float.toString(offer.getMainUnit()),
                Float.toString(offer.getAadUnit()),
                Float.toString(offer.getHourDiscount()),
                offer.getStartDate(),
                offer.getEndDate(),
                offer.getOfferName(),
                moveFocusAfterLoad
        );
    }

    private void fillOfferFields(int id, String sectionName, String mainUnit, String addUnit, String hourDiscount,
            String startDateValue, String endDateValue, String offerName, boolean moveFocusAfterLoad) {
        try {
            System.out.println("========== OFFER DATA ==========");
            System.out.println("ID: " + id);
            System.out.println("Offer Name: " + offerName);
            System.out.println("Section Name: " + sectionName);
            System.out.println("Main Unit: " + mainUnit);
            System.out.println("Additional Unit: " + addUnit);
            System.out.println("Hour Discount: " + hourDiscount);
            System.out.println("Start Date String: " + startDateValue);
            System.out.println("End Date String: " + endDateValue);
            System.out.println("Move Focus: " + moveFocusAfterLoad);
            System.out.println("================================");
            loadingOffer = true;
            offerId = id;
            String cleanedOfferName = clean(offerName);
            String cleanedSectionName = clean(sectionName);
            String cleanedMainUnit = clean(mainUnit);
            String cleanedAddUnit = clean(addUnit);
            String cleanedHourDiscount = clean(hourDiscount);
            LocalDate parsedStartDate = parseDateValue(startDateValue);
            LocalDate parsedEndDate = parseDateValue(endDateValue);

            loadedOfferName = cleanedOfferName;
            writeOfferToForm(cleanedOfferName, cleanedSectionName, cleanedMainUnit, cleanedAddUnit, cleanedHourDiscount, parsedStartDate, parsedEndDate);
            btn_edit.setDisable(false);
            lbl_message.setText("تم تحميل بيانات العرض، يمكنك التعديل");
            Platform.runLater(() -> {
                writeOfferToForm(cleanedOfferName, cleanedSectionName, cleanedMainUnit, cleanedAddUnit, cleanedHourDiscount, parsedStartDate, parsedEndDate);
                printCurrentFieldValues();
            });
            if (moveFocusAfterLoad) {
                txt_sectionID.requestFocus();
            }
        } catch (DateTimeParseException ex) {
            showError("تاريخ العرض غير صحيح");
        } finally {
            loadingOffer = false;
        }
    }

    private LocalDate parseDateValue(String value) {
        String dateValue = clean(value);
        return dateValue.isEmpty() ? null : LocalDate.parse(dateValue);
    }

    private void configureVisibleInputs() {
        txt_offerName.setStyle(VISIBLE_INPUT_STYLE);
        txt_sectionID.setStyle(VISIBLE_INPUT_STYLE);
        txt_mainUnit.setStyle(VISIBLE_INPUT_STYLE);
        txt_addUnit.setStyle(VISIBLE_INPUT_STYLE);
        txt_hourDiscount.setStyle(VISIBLE_INPUT_STYLE);
        startDate.getEditor().setStyle(VISIBLE_INPUT_STYLE);
        endDate.getEditor().setStyle(VISIBLE_INPUT_STYLE);
    }

    private void configureOfferTypeChoice() {
        chk_extraTimeOffer.setOnAction((event) -> {
            if (!changingOfferType) {
                selectOfferType(false, chk_extraTimeOffer.isSelected());
            }
        });
        chk_hourDiscountOffer.setOnAction((event) -> {
            if (!changingOfferType) {
                selectOfferType(true, chk_hourDiscountOffer.isSelected());
            }
        });
        selectOfferType(false, false);
    }

    private void selectOfferTypeForValues(String mainUnit, String addUnit, String hourDiscount) {
        boolean discountOffer = parseOptionalFloat(hourDiscount) > 0;
        selectOfferType(discountOffer, false);
    }

    private void selectOfferType(boolean discountOffer, boolean clearOtherFields) {
        changingOfferType = true;
        chk_extraTimeOffer.setSelected(!discountOffer);
        chk_hourDiscountOffer.setSelected(discountOffer);
        changingOfferType = false;
        updateOfferTypeFields(discountOffer, clearOtherFields);
    }

    private void updateOfferTypeFields(boolean discountOffer, boolean clearOtherFields) {
        txt_mainUnit.setDisable(discountOffer);
        txt_addUnit.setDisable(discountOffer);
        txt_hourDiscount.setDisable(!discountOffer);

        if (clearOtherFields) {
            if (discountOffer) {
                txt_mainUnit.clear();
                txt_addUnit.clear();
            } else {
                txt_hourDiscount.setText("0");
            }
        }
    }

    private void writeOfferToForm(String offerName, String sectionName, String mainUnit, String addUnit, String hourDiscount,
            LocalDate startDateValue, LocalDate endDateValue) {
        txt_offerName.setText(offerName);
        txt_sectionID.setText(sectionName);
        txt_mainUnit.setText(mainUnit);
        txt_addUnit.setText(addUnit);
        txt_hourDiscount.setText(hourDiscount);
        startDate.setValue(startDateValue);
        endDate.setValue(endDateValue);
        selectOfferTypeForValues(mainUnit, addUnit, hourDiscount);
    }

    private void printCurrentFieldValues() {
        System.out.println("========== OFFER TEXTFIELDS AFTER SET ==========");
        System.out.println("txt_offerName: " + txt_offerName.getText());
        System.out.println("txt_sectionID: " + txt_sectionID.getText());
        System.out.println("txt_mainUnit: " + txt_mainUnit.getText());
        System.out.println("txt_addUnit: " + txt_addUnit.getText());
        System.out.println("txt_hourDiscount: " + txt_hourDiscount.getText());
        System.out.println("startDate: " + startDate.getValue());
        System.out.println("endDate: " + endDate.getValue());
        System.out.println("===============================================");
    }

    private void moveOnEnter(TextField textField, Node nextNode) {
        textField.setOnAction((event) -> nextNode.requestFocus());
    }

    private void saveCurrentForm() {
        if (offerId > 0) {
            editButton();
        } else {
            addBtn();
        }
    }

    private OfferForm readAndValidateForm() {
        String offerName = clean(txt_offerName.getText());
        String sectionName = clean(txt_sectionID.getText());

        if (offerName.isEmpty()) {
            showError("ادخل اسم العرض");
            txt_offerName.requestFocus();
            return null;
        }
        if (sectionName.isEmpty()) {
            showError("ادخل اسم القسم");
            txt_sectionID.requestFocus();
            return null;
        }
        if (startDate.getValue() == null || endDate.getValue() == null) {
            showError("ادخل تاريخ البداية والنهاية");
            startDate.requestFocus();
            return null;
        }
        if (endDate.getValue().isBefore(startDate.getValue())) {
            showError("تاريخ النهاية يجب أن يكون بعد أو يساوي تاريخ البداية");
            endDate.requestFocus();
            return null;
        }

        try {
            String[] sectionData = dataBase.getSectionByName(sectionName);
            if (sectionData == null) {
                showError("القسم غير موجود");
                txt_sectionID.requestFocus();
                return null;
            }

            float mainUnit = parseOptionalFloat(txt_mainUnit.getText());
            float addUnit = parseOptionalFloat(txt_addUnit.getText());
            float hourDiscount = parseOptionalFloat(txt_hourDiscount.getText());
            boolean discountOfferMode = chk_hourDiscountOffer.isSelected();

            if (discountOfferMode) {
                mainUnit = 0;
                addUnit = 0;
            } else {
                hourDiscount = 0;
            }

            if (discountOfferMode && hourDiscount <= 0) {
                showError("Enter pounds discount greater than zero");
                txt_hourDiscount.requestFocus();
                return null;
            }

            if (!discountOfferMode && (mainUnit <= 0 || addUnit <= 0)) {
                showError("Enter main unit and added unit greater than zero");
                txt_mainUnit.requestFocus();
                return null;
            }

            boolean hasExtraTimeOffer = mainUnit > 0 || addUnit > 0;
            boolean hasHourDiscountOffer = hourDiscount > 0;

            if (!hasExtraTimeOffer && !hasHourDiscountOffer) {
                showError("Enter extra hours or hour discount for the offer");
                txt_mainUnit.requestFocus();
                return null;
            }

            if (hasExtraTimeOffer && (mainUnit <= 0 || addUnit <= 0)) {
                showError("الوحدات يجب أن تكون أكبر من صفر");
                txt_mainUnit.requestFocus();
                return null;
            }

            if (hourDiscount < 0) {
                showError("Ø®ØµÙ… Ø§Ù„Ø³Ø§Ø¹Ø© ÙŠØ¬Ø¨ Ø£Ù„Ø§ ÙŠÙƒÙˆÙ† Ø£Ù‚Ù„ Ù…Ù† ØµÙØ±");
                txt_hourDiscount.requestFocus();
                return null;
            }

            if (hasExtraTimeOffer && hasHourDiscountOffer) {
                showError("Choose extra time or hour discount, not both");
                txt_hourDiscount.requestFocus();
                return null;
            }

            return new OfferForm(
                    offerName,
                    Integer.parseInt(sectionData[0]),
                    mainUnit,
                    addUnit,
                    hourDiscount,
                    startDate.getValue().toString(),
                    endDate.getValue().toString()
            );
        } catch (SQLException ex) {
            showError(ex.getMessage());
            return null;
        } catch (NumberFormatException ex) {
            showError("ادخل الوحدات بشكل صحيح");
            txt_mainUnit.requestFocus();
            return null;
        }
    }

    private void resetForm() {
        offerId = 0;
        loadedOfferName = "";
        txt_offerName.clear();
        clearOfferFields();
        btn_edit.setDisable(true);
        txt_offerName.requestFocus();
    }

    private void clearOfferFields() {
        txt_sectionID.clear();
        txt_mainUnit.clear();
        txt_addUnit.clear();
        txt_hourDiscount.setText("0");
        selectOfferType(false, false);
        startDate.setValue(null);
        endDate.setValue(null);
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

    private float parseOptionalFloat(String value) {
        String cleanedValue = clean(value);
        return cleanedValue.isEmpty() ? 0 : Float.parseFloat(cleanedValue);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private static class OfferForm {

        private final String offerName;
        private final int sectionId;
        private final float mainUnit;
        private final float addUnit;
        private final float hourDiscount;
        private final String startDate;
        private final String endDate;

        private OfferForm(String offerName, int sectionId, float mainUnit, float addUnit, float hourDiscount, String startDate, String endDate) {
            this.offerName = offerName;
            this.sectionId = sectionId;
            this.mainUnit = mainUnit;
            this.addUnit = addUnit;
            this.hourDiscount = hourDiscount;
            this.startDate = startDate;
            this.endDate = endDate;
        }
    }
}
