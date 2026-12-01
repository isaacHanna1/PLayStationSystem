/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

/**
 *
 * @author Seha
 */
public class newDevice {

private int id ; 
private int section_id ; 
private String sectionName;
private String  deviceNumber ;
private String deviceName ; 
private int room_id ; 
private String roomName;
private float devicePrice ; 
private String note ;

    public newDevice(int id, int section_id, String deviceNumber, String deviceName, int room_id, float devicePrice, String note) {
        this.id = id;
        this.section_id = section_id;
        this.deviceNumber = deviceNumber;
        this.deviceName = deviceName;
        this.room_id = room_id;
        this.devicePrice = devicePrice;
        this.note = note;
    }
    public newDevice(int id, int section_id, String sectionName, String deviceNumber, String deviceName, int room_id, String roomName, float devicePrice, String note) {
        this(id, section_id, deviceNumber, deviceName, room_id, devicePrice, note);
        this.sectionName = sectionName;
        this.roomName = roomName;
    }
    public newDevice(int id ,int section_id, String deviceNumber, String deviceName, int room_id ){
    
        this.id = id;
        this.section_id = section_id;
        this.deviceNumber = deviceNumber;
        this.deviceName = deviceName;
    
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSection_id() {
        return section_id;
    }

    public void setSection_id(int section_id) {
        this.section_id = section_id;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public String getDeviceNumber() {
        return deviceNumber;
    }

    public void setDeviceNumber(String deviceNumber) {
        this.deviceNumber = deviceNumber;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public int getRoom_id() {
        return room_id;
    }

    public void setRoom_id(int room_id) {
        this.room_id = room_id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public float getDevicePrice() {
        return devicePrice;
    }

    public void setDevicePrice(float devicePrice) {
        this.devicePrice = devicePrice;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }



}
