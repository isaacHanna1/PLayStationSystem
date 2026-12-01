package playstation.controller;

import classes.newDevice;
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
import org.controlsfx.control.textfield.TextFields;
import playstation.dataBase;

public class newDeviceController implements Initializable {

    @FXML
    private TextField txt_sectionID;

    @FXML
    private TextField txt_deviceNumber;

    @FXML
    private TextField txt_deviceName;

    @FXML
    private TableView<newDevice> receiptTable;

    @FXML
    private TableColumn<newDevice, String> col_section;

    @FXML
    private TableColumn<newDevice, String> col_deviceNumber;

    @FXML
    private TableColumn<newDevice, String> col_deviceName;

    @FXML
    private TableColumn<newDevice, String> txt_roomID;

    @FXML
    private TableColumn<newDevice, String> col_note;

    @FXML
    private TextField txt_roomId;

    @FXML
    private TextField txt_notice;

    @FXML
    private Label lbl_message;

    @FXML
    private Button btn_edit;

    @FXML
    private Button btn_search;

    private String[] allSections = {};
    private String[] allRooms = {};
    private String[] allDevices = {};
    private int deviceId = 0;

    private static final String VISIBLE_INPUT_STYLE = "-fx-text-fill:#111827;"
            + "-fx-prompt-text-fill:#64748b;"
            + "-fx-highlight-fill:#bfdbfe;"
            + "-fx-highlight-text-fill:#0f172a;";

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureVisibleInputs();
        configureTable();
        refreshAutoComplete();
        connectEnterNavigation();
        gettingAllDevice();
        btn_edit.setDisable(true);
        txt_deviceName.requestFocus();
    }

    public void addBtn() {
        clearMessageStyle();
        DeviceForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        String result = dataBase.insertNewDevice(
                form.sectionId,
                form.deviceNumber,
                form.deviceName,
                form.roomId,
                form.price,
                form.note
        );

        if (result.contains("Duplicate") || result.contains("Duplicate entry")) {
            showError("هناك جهاز بنفس الاسم أو نفس الرقم");
            txt_deviceNumber.requestFocus();
            return;
        }
        if (!result.contains("Ø¨Ù†Ø¬Ø§Ø­") && !result.contains("بنجاح")) {
            showError(result);
            return;
        }

        lbl_message.setText(result);
        dataBase.inserActions(loginController.loginUser.getUserName() + " قام بإضافة جهاز جديد " + form.deviceName);
        gettingAllDevice();
        resetForm();
        refreshAutoComplete();
    }

    public void searchBtn() {
        clearMessageStyle();
        String deviceName = clean(txt_deviceName.getText());

        if (deviceName.isEmpty()) {
            showError("اكتب اسم الجهاز للبحث");
            txt_deviceName.requestFocus();
            return;
        }

        try {
            String[] row = dataBase.getDeviceByName(deviceName);
            if (row == null) {
                deviceId = 0;
                clearDeviceDetailsForNewDevice(deviceName);
                btn_edit.setDisable(true);
                lbl_message.setText("الجهاز غير موجود، يمكنك إضافته كجهاز جديد");
                txt_sectionID.requestFocus();
                return;
            }

            loadDeviceToForm(createDeviceFromRow(row));
            lbl_message.setText("تم تحميل بيانات الجهاز، يمكنك التعديل");
            txt_sectionID.requestFocus();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    public void edit() {
        clearMessageStyle();
        if (deviceId <= 0) {
            showError("اختر الجهاز من الجدول قبل التعديل");
            receiptTable.requestFocus();
            return;
        }

        DeviceForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        try {
            int updatedRows = dataBase.updateNewDevice(
                    deviceId,
                    form.sectionId,
                    form.deviceNumber,
                    form.deviceName,
                    form.roomId,
                    form.price,
                    form.note
            );

            if (updatedRows == 0) {
                showError("لم يتم العثور على الجهاز للتعديل");
                return;
            }

            lbl_message.setText("تم تعديل بيانات الجهاز");
            dataBase.inserActions(loginController.loginUser.getUserName() + " قام بتعديل بيانات الجهاز " + form.deviceName);
            gettingAllDevice();
            resetForm();
            refreshAutoComplete();
        } catch (SQLException ex) {
            if (ex.getMessage() != null && ex.getMessage().contains("Duplicate")) {
                showError("هناك جهاز بنفس الاسم أو نفس الرقم");
            } else {
                showError(ex.getMessage());
            }
        }
    }

    public void gettingAllDevice() {
        try {
            ObservableList<newDevice> allDevice = FXCollections.observableArrayList();
            Object[] table = dataBase.getDeviceSummaryRows();

            for (Object rowObject : table) {
                allDevice.add(createDeviceFromRow((String[]) rowObject));
            }

            receiptTable.setItems(allDevice);
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    public void showDeviceToText() {
        newDevice selected = receiptTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        deviceId = selected.getId();
        txt_deviceName.setText(selected.getDeviceName());
        txt_deviceNumber.setText(selected.getDeviceNumber());
        txt_notice.setText(selected.getNote());

        try {
            txt_roomId.setText(dataBase.gettingOnvalueFromTableByAggregatefunction("SELECT roomName FROM rooms where Id = '" + selected.getRoom_id() + "'"));
            txt_sectionID.setText(dataBase.gettingOnvalueFromTableByAggregatefunction("SELECT sectionName FROM section WHERE id = '" + selected.getSection_id() + "'"));
            btn_edit.setDisable(false);
            lbl_message.setText("تم تحميل بيانات الجهاز، يمكنك التعديل");
            txt_sectionID.requestFocus();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    private void configureTable() {
        col_section.setCellValueFactory(new PropertyValueFactory<>("sectionName"));
        col_deviceNumber.setCellValueFactory(new PropertyValueFactory<>("deviceNumber"));
        col_deviceName.setCellValueFactory(new PropertyValueFactory<>("deviceName"));
        txt_roomID.setCellValueFactory(new PropertyValueFactory<>("roomName"));
        col_note.setCellValueFactory(new PropertyValueFactory<>("note"));
    }

    private newDevice createDeviceFromRow(String[] row) {
        return new newDevice(
                Integer.parseInt(row[0]),
                Integer.parseInt(row[1]),
                row[2],
                row[3],
                row[4],
                Integer.parseInt(row[5]),
                row[6],
                Float.parseFloat(row[7]),
                row[8]
        );
    }

    private void loadDeviceToForm(newDevice device) {
        deviceId = device.getId();
        txt_sectionID.setText(device.getSectionName());
        txt_roomId.setText(device.getRoomName());
        txt_deviceNumber.setText(device.getDeviceNumber());
        txt_deviceName.setText(device.getDeviceName());
        txt_notice.setText(device.getNote());
        btn_edit.setDisable(false);
    }

    private void clearDeviceDetailsForNewDevice(String deviceName) {
        txt_sectionID.clear();
        txt_roomId.clear();
        txt_deviceNumber.clear();
        txt_notice.clear();
        txt_deviceName.setText(deviceName);
        receiptTable.getSelectionModel().clearSelection();
    }

    private void configureVisibleInputs() {
        txt_sectionID.setStyle(VISIBLE_INPUT_STYLE);
        txt_roomId.setStyle(VISIBLE_INPUT_STYLE);
        txt_deviceNumber.setStyle(VISIBLE_INPUT_STYLE);
        txt_deviceName.setStyle(VISIBLE_INPUT_STYLE);
        txt_notice.setStyle(VISIBLE_INPUT_STYLE);
    }

    private void connectEnterNavigation() {
        txt_deviceName.setOnAction((event) -> searchBtn());
        moveOnEnter(txt_sectionID, txt_roomId);
        moveOnEnter(txt_roomId, txt_deviceNumber);
        moveOnEnter(txt_deviceNumber, txt_notice);
        txt_notice.setOnAction((event) -> {
            if (deviceId > 0) {
                edit();
            } else {
                addBtn();
            }
        });
    }

    private void moveOnEnter(TextField textField, Node nextNode) {
        textField.setOnAction((event) -> nextNode.requestFocus());
    }

    private void refreshAutoComplete() {
        try {
            allSections = dataBase.gettingColumnFromDatabaseIntoArray("section", "sectionName", "id");
            TextFields.bindAutoCompletion(txt_sectionID, allSections);
            allRooms = dataBase.gettingColumnFromDatabaseIntoArray("rooms", "roomName", "id");
            TextFields.bindAutoCompletion(txt_roomId, allRooms);
            allDevices = dataBase.gettingColumnFromDatabaseIntoArray("newdevice", "deviceName", "id");
            TextFields.bindAutoCompletion(txt_deviceName, allDevices);
        } catch (RuntimeException ex) {
            showError(ex.getMessage());
        }
    }

    private DeviceForm readAndValidateForm() {
        String sectionName = clean(txt_sectionID.getText());
        String roomName = clean(txt_roomId.getText());
        String deviceNumber = clean(txt_deviceNumber.getText());
        String deviceName = clean(txt_deviceName.getText());
        String note = clean(txt_notice.getText());

        if (sectionName.isEmpty()) {
            showError("ادخل اسم القسم");
            txt_sectionID.requestFocus();
            return null;
        }
        if (roomName.isEmpty()) {
            showError("ادخل اسم الغرفة");
            txt_roomId.requestFocus();
            return null;
        }
        if (deviceNumber.isEmpty()) {
            showError("ادخل رقم الجهاز");
            txt_deviceNumber.requestFocus();
            return null;
        }
        if (deviceName.isEmpty()) {
            showError("ادخل اسم الجهاز");
            txt_deviceName.requestFocus();
            return null;
        }
        int sectionId = findID(sectionName, "section", "sectionName");
            if (sectionId == 0) {
                showError("القسم غير موجود");
                txt_sectionID.requestFocus();
                return null;
            }

            int roomId = findID(roomName, "rooms", "roomName");
            if (roomId == 0) {
                showError("الغرفة غير موجودة");
                txt_roomId.requestFocus();
                return null;
            }

        return new DeviceForm(
                    sectionId,
                    roomId,
                    deviceNumber,
                    deviceName,
                    0,
                    note
        );
    }

    private int findID(String data, String tableName, String columnName) {
        try {
            String sql = "SELECT id from " + tableName + " WHERE " + columnName + " = '" + data + "'";
            String value = dataBase.gettingOnvalueFromTableByAggregatefunction(sql);
            return clean(value).isEmpty() ? 0 : Integer.parseInt(value);
        } catch (SQLException | NumberFormatException ex) {
            return 0;
        }
    }

    private void resetForm() {
        deviceId = 0;
        txt_sectionID.clear();
        txt_deviceNumber.clear();
        txt_deviceName.clear();
        txt_roomId.clear();
        txt_notice.clear();
        btn_edit.setDisable(true);
        receiptTable.getSelectionModel().clearSelection();
        txt_sectionID.requestFocus();
    }

    private void clearMessageStyle() {
        lbl_message.setStyle("");
    }

    private void showError(String message) {
        lbl_message.setStyle("-fx-text-fill:#E64848");
        lbl_message.setText(message);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private static class DeviceForm {
        private final int sectionId;
        private final int roomId;
        private final String deviceNumber;
        private final String deviceName;
        private final float price;
        private final String note;

        private DeviceForm(int sectionId, int roomId, String deviceNumber, String deviceName, float price, String note) {
            this.sectionId = sectionId;
            this.roomId = roomId;
            this.deviceNumber = deviceNumber;
            this.deviceName = deviceName;
            this.price = price;
            this.note = note;
        }
    }
}
