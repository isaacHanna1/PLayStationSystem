package classes;

public class Room {
    
    private int id ; 
    private String roomNumber ; 
    private String roomName ; 
    private int isVip ;
    private float vipHourPrice ;
    private float vipPriceMulti ;
    private int numberOfDevices;
    private float workingHours;
    public Room(String roomNumber, String roomName ,int isVip, float vipHourPrice, float vipPriceMulti) {
        this.roomNumber = roomNumber;
        this.roomName = roomName;
        this.isVip = isVip;
        this.vipHourPrice = vipHourPrice;
        this.vipPriceMulti = vipPriceMulti;
    }

    public Room(String roomNumber, String roomName, int isVip, int numberOfDevices) {
        this.roomNumber = roomNumber;
        this.roomName = roomName;
        this.isVip = isVip;
        this.numberOfDevices = numberOfDevices;
    }

    public Room(int id, String roomNumber, String roomName, int isVip, float vipHourPrice, float vipPriceMulti, int numberOfDevices, float workingHours) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.roomName = roomName;
        this.isVip = isVip;
        this.vipHourPrice = vipHourPrice;
        this.vipPriceMulti = vipPriceMulti;
        this.numberOfDevices = numberOfDevices;
        this.workingHours = workingHours;
    }

    
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public int getIsVip() {
        return isVip;
    }

    public void setIsVip(int isVip) {
        this.isVip = isVip;
    }

    public float getVipHourPrice() {
        return vipHourPrice;
    }

    public void setVipHourPrice(float vipHourPrice) {
        this.vipHourPrice = vipHourPrice;
    }

    public float getVipPriceMulti() {
        return vipPriceMulti;
    }

    public void setVipPriceMulti(float vipPriceMulti) {
        this.vipPriceMulti = vipPriceMulti;
    }

    public int getNumberOfDevices() {
        return numberOfDevices;
    }

    public void setNumberOfDevices(int numberOfDevices) {
        this.numberOfDevices = numberOfDevices;
    }

    public float getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(float workingHours) {
        this.workingHours = workingHours;
    }
    
    
    
    
}
