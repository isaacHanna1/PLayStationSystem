/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package playstation.db;

import classes.CafeSection;
import classes.User;
import classes.cafeItem;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javax.swing.JOptionPane;


public class Database {
    
    public static final String ACCOUNT_KEY_CUSTOMER_DEBT = "CUSTOMER_DEBT";
    public static final String ACCOUNT_KEY_MAIN_REVENUE = "MAIN_REVENUE";
    public static final String ACCOUNT_KEY_SESSION_REVENUE = "SESSION_REVENUE";
    public static final String ACCOUNT_KEY_DIRECT_PRODUCT_SALES = "DIRECT_PRODUCT_SALES";
    public static final String ACCOUNT_KEY_CASH_ON_HAND = "CASH_ON_HAND";
    public static final String ACCOUNT_KEY_DEVICE_PREFIX = "DEVICE_";
    public static final String ACCOUNT_STATUS_ACTIVE = "ACTIVE";
    public static final String PAYMENT_METHOD_CASH = "CASH";
    public static final String PAYMENT_METHOD_CREDIT = "CREDIT";
    public static final String PAYMENT_STATUS_PAID = "PAID";
    public static final String PAYMENT_STATUS_UNPAID = "UNPAID";
    public static final String PAYMENT_STATUS_PARTIALLY_PAID = "PARTIALLY_PAID";
    
    private static String url                 = ""; // to contain the url for date base
        private static String database_name = "playstation";//to contain database name
    private static final String database_user = "root";
    private static final String database_password = "sehaJesus@2022";
    private static Connection connection;  // the variable that is make connection between database and java

    private static void setUrl() {//to initialize the url of date base
        String configuredDatabase = System.getProperty("playstation.database");
        if (configuredDatabase != null && !configuredDatabase.trim().isEmpty()) {
            database_name = configuredDatabase.trim();
        }
        url = "jdbc:mysql://localhost:3306/" + database_name
                + "?useUnicode=true&characterEncoding=UTF-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    }

    private static Connection createConnection() {
        try {
            setUrl();
            Driver driver = (Driver) Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();
            Properties properties = new Properties();
            properties.setProperty("user", database_user);
            properties.setProperty("password", database_password);
            return driver.connect(url, properties);
        } catch (SQLException ex) {
            String message = "Cannot connect to database '" + database_name
                    + "' at localhost:3306 with user '" + database_user + "'. " + ex.getMessage();
            JOptionPane.showMessageDialog(null, message, "Database connection error", JOptionPane.ERROR_MESSAGE);
            throw new IllegalStateException(message, ex);
        } catch (ReflectiveOperationException ex) {
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, null, ex);
            throw new IllegalStateException("MySQL Connector/J 8 or newer was not found.", ex);
        }
    }
    // to set new database 
    public void setDatabaseName(String databaseName) {
        database_name = databaseName;
    }
    
    public  static Connection getConnection (){
    
        return  connection ;
    
    }
    public static void setConection() {//to initialize my connection for date base using url , username , password

        connection = createConnection();
    }
       public static Connection setConnectionReport() {//to initialize my connection for date base using url , username , password

        connection = createConnection();
        return connection;
    }
    
    
    public static void executeNonQuery(String sqlStatment) throws SQLException {

        setConection();

        Statement state;

        state = connection.createStatement();
        state.execute(sqlStatment);
        connection.close();

    }
    
  // function for show message box by new attribute (big font size)
    public static void showMessageJOP(String message ){
    
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(" تحذير");
        alert.setHeaderText("تحذير");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    
    // function return the largest value in column to make auto number by add one to the largest value 
    public static String autoNumber(String tableName, String columnName) throws SQLException {

        setConection();

        Statement statement = connection.createStatement();
        String sqlStatement = "select max(" + columnName + ")+1 "
                + "as 'auto_number' from " + tableName;
        ResultSet resultSet = statement.executeQuery(sqlStatement);
        String autoNumber = "";
        while (resultSet.next()) {
            autoNumber = resultSet.getString(1);
        }
        connection.close();
        if (autoNumber != null) {
            return autoNumber;
        } else {
            return "1";
        }

    }
     public static String autoTranscation(String tableName, String columnName) throws SQLException {

        setConection();

        Statement statement = connection.createStatement();
        String sqlStatement = "select max(" + columnName + ")+1 "
                + "as 'auto_number' from " + tableName;
        ResultSet resultSet = statement.executeQuery(sqlStatement);
        String autoNumber = "";
        while (resultSet.next()) {
            autoNumber = resultSet.getString(1);
        }
        connection.close();
        if (autoNumber != null) {
            return autoNumber;
        } else {
            return "1000";
        }

    }
     
     public static String autoTranscationForLiveReceipt(String tableName, String columnName) throws SQLException {

        setConection();

        Statement statement = connection.createStatement();
        String sqlStatement = "select min(" + columnName + ")-1 "
                + "as 'auto_number' from " + tableName;
        ResultSet resultSet = statement.executeQuery(sqlStatement);
        String autoNumber = "";
        while (resultSet.next()) {
            autoNumber = resultSet.getString(1);
        }
        connection.close();
        if (autoNumber != null) {
            return autoNumber;
        } else {
            return "-1000";
        }

    }
     public static void putingColumnFromDataBaseIntoCombox(String sql , ComboBox <String>CombName) throws SQLException {

        setConection();

        Statement statement = connection.createStatement();
        
        ResultSet resultSet = statement.executeQuery(sql);

        String item = "";

        while (resultSet.next()) {

            item = resultSet.getString(1);
            CombName.getItems().add(item);

        }
        connection.close();

    }
     public static Object[] retrievingTableInArrayOfObject(String Sqlstatement) throws SQLException {

        setConection();// set connection to data base 

        Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);  // create statment 
        ResultSet resultSet = statement.executeQuery(Sqlstatement); // result set point to result table 

        java.sql.ResultSetMetaData rsmd = resultSet.getMetaData(); // meta data have information about result table 

        // getting the each row of table in array 
        //ResultSet resultSet2 = statement.executeQuery("select count(*) from "+tableName); // to get the number of row in column
        resultSet.last();// set the pointer to the end of table to get the number of row by getRow method 

        Object[] ArrayOfEachRow = new Object[resultSet.getRow()]; // create array of object to hold each row in table as array
        resultSet.beforeFirst();
        int indexNumberForArrayOfEachRow = 0;

        while (resultSet.next()) { // have another row ?
            String[] row = new String[rsmd.getColumnCount()];
            for (int i = 0; i < rsmd.getColumnCount(); i++) {
                row[i] = resultSet.getString((i + 1));
                
            }

            ArrayOfEachRow[indexNumberForArrayOfEachRow] = row.clone();

            indexNumberForArrayOfEachRow++;
            
        }
        

        connection.close();
        
        return ArrayOfEachRow;

    }
     public static String[] retrievingRowIntableInArray(String Sqlstatement) throws SQLException{
          
          setConection();
             
            Statement statement                    = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet resultSet                    = statement.executeQuery(Sqlstatement);
            java.sql.ResultSetMetaData rsmd =  resultSet.getMetaData();
            String [] row                              = new String[rsmd.getColumnCount()];
            resultSet.first();
                    for (int i = 0 ; i < rsmd.getColumnCount(); i++) {
                        row [i] = resultSet.getString((i+1));
                  }
            connection.close();
            return  row ;
      
      }
     
      public static String [] gettingColumnFromDatabaseIntoArray(String table,String columnName , String orderedBy){
      
          
            
        setConection();
        String [] column = {};
           try {
               
               PreparedStatement ps = connection.prepareStatement("select "+columnName+" FROM " + table +" ORDER by "+orderedBy,
                       ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
               ResultSet resultSet = ps.executeQuery();
               resultSet.last();
                column = new String [resultSet.getRow()];
               resultSet.beforeFirst();
               int count = 0 ;
               while (resultSet.next()) {                   
                   column[count] = resultSet.getString(1);
                   count++;
               }
               connection.close();
           } catch (SQLException ex) {
               showMessageJOP(ex.getMessage());
           }
                   return  column;

          
          
      }
      
      public static String [] retrivingColumnFromDataBase(String sql){
      
          
            
        setConection();
        String [] column = {};
           try {
               
               PreparedStatement ps = connection.prepareStatement(sql,
                       ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);;
               ResultSet resultSet = ps.executeQuery();
               resultSet.last();
                column = new String [resultSet.getRow()];
               resultSet.beforeFirst();
               int count = 0 ;
               while (resultSet.next()) {                   
                   column[count] = resultSet.getString(1);
                   count++;
               }
               connection.close();
           } catch (SQLException ex) {
               showMessageJOP(ex.getMessage());
           }
           
           
                   return  column;

          
          
      }
      public static String [] gettingColumnFromDatabaseIntoArray(String table,String columnName ,String join,String where){
      
          
            
        setConection();
        String [] column = {};
           try {
               
               PreparedStatement ps = connection.prepareStatement("select  "+columnName+" FROM " + table +" JOIN "+join+"  where "+where,
                       ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
               ResultSet resultSet = ps.executeQuery();
               resultSet.last();
                column = new String [resultSet.getRow()];
               resultSet.beforeFirst();
               int count = 0 ;
               while (resultSet.next()) {                   
                   column[count] = resultSet.getString(1);
                   count++;
               }
               connection.close();
           } catch (SQLException ex) {
               showMessageJOP(ex.getMessage());
           }
                   return  column;

          
          
      }
  public static String gettingOnvalueFromTableByAggregatefunction(String sql) throws SQLException{
    
              setConection();

        Statement statement = connection.createStatement();
        
        ResultSet resultSet = statement.executeQuery(sql);
        String value = "";
        while (resultSet.next()) {
            value = resultSet.getString(1);
        }
        connection.close();
        if (value != null) {
            return value;
        } else {
            return "0";
        }

    }
   

    public static User checkUserNameAndPassword(String userName , String password ) throws SQLException{

        
            Object [] allUsers =  retrievingTableInArrayOfObject("SELECT * FROM `users` ");
            
            for (int i = 0; i < allUsers.length; i++) {
                String [] newUser = (String[]) allUsers[i];
             
                if(newUser[1].equals(userName)&& newUser[2].equals(password)){
                
                    return  new User(Integer.parseInt(newUser[0]), newUser[1], newUser[2], Integer.parseInt(newUser[3])) ;
                    }
                
            }
        
     return new User("not found ");
    }
    
    //insert action happened in system 
    
    public static void inserActions(String details){
        setConection();
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select max(id)+1 as auto_number from actions");
            int ID = 1;
            if (resultSet.next() && resultSet.getString(1) != null) {
                ID = resultSet.getInt(1);
            }
            resultSet.close();
            statement.close();
            PreparedStatement stmt=connection.prepareStatement("insert into actions values(?,?,?,?)");
            
            stmt.setInt(1, ID);
            
                Date today = Calendar.getInstance().getTime();  
                DateFormat dateFormat = new SimpleDateFormat("YYYY-MM-dd hh:mm:ss");  
                String strDate = dateFormat.format(today).substring(0,10);  
                
                stmt.setString(2,strDate);
                String strTime = dateFormat.format(today).substring(11,19);  
                stmt.setString(3,strTime);
                stmt.setString(4, details);
                
                System.out.println(strDate + "  " +strTime);
                stmt.executeUpdate();
          connection.close();
        }catch(SQLException ex){
        
            System.out.println(ex.getMessage());
        }

    
    }
 
    
    // INSERT data into users table 
    
    public static int insertIntoUserTable(String userName , String Password , int permission){
    
        setConection();
        try {
            PreparedStatement stmt=connection.prepareStatement("insert into users values(?,?,?,?)");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT COALESCE(MAX(id), 0) + 1 FROM users");
            resultSet.next();
            int ID = resultSet.getInt(1);

            stmt.setInt(1, ID);
            stmt.setString(2, userName);
            stmt.setString(3, Password);
            stmt.setInt(4, permission);
            stmt.executeUpdate();
            return 1 ;
        } catch (SQLException ex) {
            return  0 ;
        } finally {
            try {
                connection.close();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    
    }

  public static int getSonAccountIdBySystemKey(String systemAccountKey) throws SQLException {
      String value = gettingOnvalueFromTableByAggregatefunction(
              "SELECT Id FROM son WHERE system_account_key = '" + systemAccountKey
                      + "' AND account_status = '" + ACCOUNT_STATUS_ACTIVE + "'"
      );
      if (value == null || value.trim().isEmpty() || value.equals("0")) {
          throw new SQLException("System account is missing or archived: " + systemAccountKey);
      }
      return Integer.parseInt(value);
  }

  public static int getFatherAccountIdBySystemKey(String systemAccountKey) throws SQLException {
      String value = gettingOnvalueFromTableByAggregatefunction(
              "SELECT ID FROM father WHERE system_account_key = '" + systemAccountKey
                      + "' AND account_status = '" + ACCOUNT_STATUS_ACTIVE + "'"
      );
      if (value == null || value.trim().isEmpty() || value.equals("0")) {
          throw new SQLException("Parent account is missing or archived: " + systemAccountKey);
      }
      return Integer.parseInt(value);
  }

  public static int getSonAccountIdByName(String accountName) throws SQLException {
      String value = gettingOnvalueFromTableByAggregatefunction(
              "SELECT Id FROM son WHERE name = '" + accountName + "' AND account_status = '" + ACCOUNT_STATUS_ACTIVE + "'"
      );
      if (value == null || value.trim().isEmpty() || value.equals("0")) {
          throw new SQLException("Account is missing or archived: " + accountName);
      }
      return Integer.parseInt(value);
  }

  public static int resolveCustomerAccountId(String playerName, int fallbackAccountId) throws SQLException {
      if (fallbackAccountId > 0) {
          String category = gettingOnvalueFromTableByAggregatefunction(
                  "SELECT account_category FROM son WHERE Id = " + fallbackAccountId
                          + " AND account_status = '" + ACCOUNT_STATUS_ACTIVE + "'"
          );
          if ("CUSTOMER".equals(category)) {
              return fallbackAccountId;
          }
      }
      if (playerName != null && !playerName.trim().isEmpty()) {
          String linkedAccount = gettingOnvalueFromTableByAggregatefunction(
                  "SELECT p.customer_account_id FROM players p JOIN son s ON s.Id = p.customer_account_id "
                          + "WHERE p.playerName = '" + playerName + "' AND s.account_category = 'CUSTOMER' "
                          + "AND s.account_status = '" + ACCOUNT_STATUS_ACTIVE + "' LIMIT 1"
          );
          if (linkedAccount != null && !linkedAccount.trim().isEmpty() && !linkedAccount.equals("0")) {
              return Integer.parseInt(linkedAccount);
          }
          String directAccount = gettingOnvalueFromTableByAggregatefunction(
                  "SELECT Id FROM son WHERE name = '" + playerName + "' AND account_category = 'CUSTOMER' "
                          + "AND account_status = '" + ACCOUNT_STATUS_ACTIVE + "' LIMIT 1"
          );
          if (directAccount != null && !directAccount.trim().isEmpty() && !directAccount.equals("0")) {
              return Integer.parseInt(directAccount);
          }
      }
      throw new SQLException("Valid customer account is required for credit transactions.");
  }

  public static float getCustomerBalance(int customerAccountId) throws SQLException {
      String balance = gettingOnvalueFromTableByAggregatefunction(
              "SELECT COALESCE(SUM(addMoney), 0) - COALESCE(SUM(minsMoney), 0) FROM lifeofcustomer WHERE customerAccountId = "
                      + customerAccountId
      );
      if (balance == null || balance.trim().isEmpty()) {
          return 0;
      }
      return Float.parseFloat(balance);
  }

  public static int getDeviceAccountId(int deviceId) throws SQLException {
      String accountId = gettingOnvalueFromTableByAggregatefunction(
              "SELECT s.Id FROM newdevice d JOIN son s ON s.Id = d.device_account_id "
                      + "WHERE d.id = " + deviceId + " AND s.account_status = '" + ACCOUNT_STATUS_ACTIVE + "'"
      );
      if (accountId != null && !accountId.trim().isEmpty() && !accountId.equals("0")) {
          return Integer.parseInt(accountId);
      }
      return ensureDeviceAccount(deviceId);
  }

  public static int ensureDeviceAccount(int deviceId) throws SQLException {
      String[] device = retrievingRowIntableInArray("SELECT deviceName, device_account_id FROM newdevice WHERE id = " + deviceId);
      if (device.length == 0) {
          throw new SQLException("Device not found: " + deviceId);
      }
      if (device.length > 1 && device[1] != null && !device[1].trim().isEmpty() && !device[1].equals("0")) {
          return Integer.parseInt(device[1]);
      }

      String existingByName = gettingOnvalueFromTableByAggregatefunction(
              "SELECT Id FROM son WHERE name = '" + device[0] + "' AND account_status = '" + ACCOUNT_STATUS_ACTIVE + "' LIMIT 1"
      );
      if (existingByName != null && !existingByName.trim().isEmpty() && !existingByName.equals("0")) {
          executeNonQuery("UPDATE son SET father_id = " + getFatherAccountIdBySystemKey(ACCOUNT_KEY_MAIN_REVENUE)
                  + ", account_category = 'DEVICE_REVENUE', description = 'Device revenue account' WHERE Id = " + existingByName);
          executeNonQuery("UPDATE newdevice SET device_account_id = " + existingByName + " WHERE id = " + deviceId);
          return Integer.parseInt(existingByName);
      }

      int fatherId = getFatherAccountIdBySystemKey(ACCOUNT_KEY_MAIN_REVENUE);
      int accountId = Integer.parseInt(autoNumber("son", "Id"));
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement(
                  "INSERT INTO son (Id, father_id, name, account_code, account_category, account_status, system_account_key, display_order, description, is_transaction_account) "
                          + "VALUES (?, ?, ?, ?, 'DEVICE_REVENUE', 'ACTIVE', ?, ?, 'Device revenue account', 1)"
          );
          stmt.setInt(1, accountId);
          stmt.setInt(2, fatherId);
          stmt.setString(3, device[0]);
          stmt.setString(4, "D" + deviceId);
          stmt.setString(5, ACCOUNT_KEY_DEVICE_PREFIX + deviceId);
          stmt.setInt(6, 100 + deviceId);
          stmt.executeUpdate();
      } finally {
          connection.close();
      }
      executeNonQuery("UPDATE newdevice SET device_account_id = " + accountId + " WHERE id = " + deviceId);
      return accountId;
  }

  public static int createCustomerAccount(String accountName) throws SQLException {
      if (accountName == null || accountName.trim().isEmpty()) {
          throw new SQLException("Account name is required.");
      }
      int fatherId = getFatherAccountIdBySystemKey(ACCOUNT_KEY_CUSTOMER_DEBT);
      int accountId = Integer.parseInt(autoNumber("son", "Id"));
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement(
                  "INSERT INTO son (Id, father_id, name, account_code, account_category, account_status, display_order, description, is_transaction_account) "
                          + "VALUES (?, ?, ?, ?, 'CUSTOMER', 'ACTIVE', ?, 'حساب عميل', 1)"
          );
          stmt.setInt(1, accountId);
          stmt.setInt(2, fatherId);
          stmt.setString(3, accountName);
          stmt.setString(4, "12" + accountId);
          stmt.setInt(5, accountId);
          stmt.executeUpdate();
          return accountId;
      } finally {
          connection.close();
      }
  }
    
    public static String[] getUserByUserName(String userName) throws SQLException {
        setConection();
        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT id, userName, password, permission FROM users WHERE userName = ?");
            stmt.setString(1, userName);
            ResultSet resultSet = stmt.executeQuery();
            if (!resultSet.next()) {
                return null;
            }
            return new String[]{
                resultSet.getString("id"),
                resultSet.getString("userName"),
                resultSet.getString("password"),
                resultSet.getString("permission")
            };
        } finally {
            connection.close();
        }
    }
    
    public static int updateUserPasswordAndPermission(int userId, String password, int permission) throws SQLException {
        setConection();
        try {
            PreparedStatement stmt = connection.prepareStatement("UPDATE users SET password = ?, permission = ? WHERE id = ?");
            stmt.setString(1, password);
            stmt.setInt(2, permission);
            stmt.setInt(3, userId);
            return stmt.executeUpdate();
        } finally {
            connection.close();
        }
    }
    
    public static String insertMainData(String companyName , String address , String tel , String welcomMess ,String tail , String path , String face , String insta , int userId ){
    
        try {
            setConection();
            PreparedStatement stmt=connection.prepareStatement("UPDATE `companydata` SET `company_name`= (?),`address`=(?),`tel`=(?),`welcomeMessage`=(?),`tailMessage`=(?),`logoPicturePAth`=(?),`facebookLink`=(?),`instgramLink`=(?),`user_id`=(?)  WHERE id = 1");
            stmt.setString(1, companyName);
            stmt.setString(2, address);
            stmt.setString(3, tel);
            stmt.setString(4, welcomMess);
            stmt.setString(5, tail);
            stmt.setString(6, path);
            stmt.setString(7, face);
            stmt.setString(8, insta);
            stmt.setInt(9, userId);
            
            stmt.executeUpdate();
            connection.close();
            return "تمت تعديل بنجاح";
        } catch (SQLException ex) {
            return "حدث خطأ عن الاتصال والاضافة "+ex.getMessage();
        }
    
    }
  
    public static String insertDataOfRoom (  String roomNumber,String roomName , int isVIp , float vipPriceSingle , float vipPriceMulti){
        
        setConection();
        try {
            PreparedStatement stmt=connection.prepareStatement("INSERT INTO `rooms` values (?,?,?,?,?,?)");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT COALESCE(MAX(Id), 0) + 1 FROM rooms");
            resultSet.next();
            int ID = resultSet.getInt(1);

            stmt.setInt(1, ID);
            stmt.setString(2, roomNumber);
            stmt.setString(3, roomName);
            stmt.setInt(4, isVIp);
            stmt.setFloat(5, vipPriceSingle);
            stmt.setFloat(6, vipPriceMulti);
            stmt.executeUpdate();
            return "تمت الاضافة بنجاح";
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ ex.getMessage();
        } finally {
            try {
                connection.close();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    
    }
    
    public static String[] getRoomByName(String roomName) throws SQLException {
        setConection();
        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT Id, roomNumber, roomName, isVIB, vibHourPrice, vipPriceMulti FROM rooms WHERE roomName = ?");
            stmt.setString(1, roomName);
            ResultSet resultSet = stmt.executeQuery();
            if (!resultSet.next()) {
                return null;
            }
            return new String[]{
                resultSet.getString("Id"),
                resultSet.getString("roomNumber"),
                resultSet.getString("roomName"),
                resultSet.getString("isVIB"),
                resultSet.getString("vibHourPrice"),
                resultSet.getString("vipPriceMulti")
            };
        } finally {
            connection.close();
        }
    }
    
    public static int updateRoom(int roomId, String roomNumber, String roomName, int isVip, float vipHourPrice, float vipPriceMulti) throws SQLException {
        setConection();
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "UPDATE rooms SET roomNumber = ?, roomName = ?, isVIB = ?, vibHourPrice = ?, vipPriceMulti = ? WHERE Id = ?"
            );
            stmt.setString(1, roomNumber);
            stmt.setString(2, roomName);
            stmt.setInt(3, isVip);
            stmt.setFloat(4, vipHourPrice);
            stmt.setFloat(5, vipPriceMulti);
            stmt.setInt(6, roomId);
            return stmt.executeUpdate();
        } finally {
            connection.close();
        }
    }
    
    public static Object[] getRoomSummaryRows() throws SQLException {
        setConection();
        try {
            String sql = "SELECT r.Id, r.roomNumber, r.roomName, r.isVIB, r.vibHourPrice, r.vipPriceMulti, "
                    + "COALESCE(d.device_count, 0) AS device_count, COALESCE(h.working_hours, 0) AS working_hours "
                    + "FROM rooms r "
                    + "LEFT JOIN (SELECT room_id, COUNT(*) AS device_count FROM newdevice GROUP BY room_id) d ON d.room_id = r.Id "
                    + "LEFT JOIN (SELECT roomName, TRUNCATE(SUM(totalHour + (totalMinutes / 60)), 2) AS working_hours FROM receiptinformation GROUP BY roomName) h ON h.roomName = r.roomName "
                    + "ORDER BY r.Id";
            PreparedStatement stmt = connection.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet resultSet = stmt.executeQuery();
            resultSet.last();
            Object[] rows = new Object[resultSet.getRow()];
            resultSet.beforeFirst();
            int rowIndex = 0;
            while (resultSet.next()) {
                rows[rowIndex] = new String[]{
                    resultSet.getString("Id"),
                    resultSet.getString("roomNumber"),
                    resultSet.getString("roomName"),
                    resultSet.getString("isVIB"),
                    resultSet.getString("vibHourPrice"),
                    resultSet.getString("vipPriceMulti"),
                    resultSet.getString("device_count"),
                    resultSet.getString("working_hours")
                };
                rowIndex++;
            }
            return rows;
        } finally {
            connection.close();
        }
    }
    
  public static String insertNewEquimpent(int code , String equimpentName){
        setConection();
        try {
            PreparedStatement stmt=connection.prepareStatement("INSERT INTO equimpent values(?,?,?)");
            int ID = Integer.parseInt(autoNumber("equimpent","id"));
            stmt.setInt(1, ID);
            stmt.setInt(2, code);
            stmt.setString(3,equimpentName );
            stmt.executeUpdate();
                        connection.close();

            return "تمت الاضافة بنجاح";
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ex.getMessage();
        }

  
  }
  public static String insertNewSection(String sectionName , float hourPrice , float multiHourPrice,float gamePrice ,String imagePath){
        try {
            setConection();
            PreparedStatement stmt=connection.prepareStatement("INSERT INTO section values(?,?,?,?,?,?)");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT COALESCE(MAX(id), 0) + 1 FROM section");
            resultSet.next();
            int ID = resultSet.getInt(1);
            stmt.setInt(1, ID);          
            stmt.setString(2,sectionName );
            stmt.setFloat(3, hourPrice);
            stmt.setFloat(4, multiHourPrice);
            stmt.setFloat(5, gamePrice);          
            stmt.setString(6, imagePath);          
            
            stmt.executeUpdate();
                    return "تمت الاضافة بنجاح";
                    
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ex.getMessage();
        } finally {
            try {
                connection.close();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

      }
  
  public static String[] getSectionByName(String sectionName) throws SQLException {
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement("SELECT * FROM section WHERE TRIM(sectionName) = ?");
          stmt.setString(1, sectionName);
          ResultSet resultSet = stmt.executeQuery();
          if (!resultSet.next()) {
              return null;
          }
          return new String[]{
              resultSet.getString("id"),
              resultSet.getString("sectionName"),
              resultSet.getString("sectionHourPrice"),
              resultSet.getString("multiHourPrice"),
              resultSet.getString("SectionGamePrice"),
              resultSet.getString("imagePath")
          };
      } finally {
          connection.close();
      }
  }
  
  public static int updateSection(int sectionId, String sectionName, float hourPrice, float multiHourPrice, float gamePrice, String imagePath) throws SQLException {
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement(
                  "UPDATE section SET sectionName = ?, sectionHourPrice = ?, multiHourPrice = ?, SectionGamePrice = ?, imagePath = ? WHERE id = ?"
          );
          stmt.setString(1, sectionName);
          stmt.setFloat(2, hourPrice);
          stmt.setFloat(3, multiHourPrice);
          stmt.setFloat(4, gamePrice);
          stmt.setString(5, imagePath);
          stmt.setInt(6, sectionId);
          return stmt.executeUpdate();
      } finally {
          connection.close();
      }
  }
  
  public static Object[] getPlayStationSectionSummaryRows() throws SQLException {
      setConection();
      try {
          String sql = "SELECT s.id, s.sectionName, s.sectionHourPrice, s.multiHourPrice, s.SectionGamePrice, s.imagePath, "
                  + "COALESCE(d.device_count, 0) AS device_count, COALESCE(h.working_hours, 0) AS working_hours "
                  + "FROM section s "
                  + "LEFT JOIN (SELECT section_id, COUNT(*) AS device_count FROM newdevice GROUP BY section_id) d ON d.section_id = s.id "
                  + "LEFT JOIN (SELECT sectionName, TRUNCATE(SUM(totalHour + (totalMinutes / 60)), 2) AS working_hours FROM receiptinformation GROUP BY sectionName) h ON h.sectionName = s.sectionName "
                  + "ORDER BY s.id";
          PreparedStatement stmt = connection.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
          ResultSet resultSet = stmt.executeQuery();
          resultSet.last();
          Object[] rows = new Object[resultSet.getRow()];
          resultSet.beforeFirst();
          int rowIndex = 0;
          while (resultSet.next()) {
              rows[rowIndex] = new String[]{
                  resultSet.getString("id"),
                  resultSet.getString("sectionName"),
                  resultSet.getString("sectionHourPrice"),
                  resultSet.getString("multiHourPrice"),
                  resultSet.getString("SectionGamePrice"),
                  resultSet.getString("imagePath"),
                  resultSet.getString("device_count"),
                  resultSet.getString("working_hours")
              };
              rowIndex++;
          }
          return rows;
      } finally {
          connection.close();
      }
  }
  
  public static String insertNewOffer(int sectionID , float mainuUnit , float addUnit , String startDate , String endDate , String offerName){
      return insertNewOffer(sectionID, mainuUnit, addUnit, 0, startDate, endDate, offerName);
  }

  public static String insertNewOffer(int sectionID , float mainuUnit , float addUnit , float hourDiscount, String startDate , String endDate , String offerName){
  
      
        try {
            setConection();
            PreparedStatement stmt=connection.prepareStatement("INSERT INTO offer (id, section_id, mainUnit, addUnit, hourDiscount, startDate, endDate, offerName) values(?,?,?,?,?,?,?,?)");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT COALESCE(MAX(id), 0) + 1 FROM offer");
            resultSet.next();
            int ID = resultSet.getInt(1);
            stmt.setInt(1, ID);     
            stmt.setInt(2, sectionID);
            stmt.setFloat(3, mainuUnit);
            stmt.setFloat(4, addUnit);
            stmt.setFloat(5, hourDiscount);
            stmt.setString(6, startDate);
            stmt.setString(7, endDate);
            stmt.setString(8, offerName);
            stmt.executeUpdate();
                    return "تمت الاضافة بنجاح";
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ex.getMessage();
        } finally {
            try {
                connection.close();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

      }
  
  public static String[] getOfferByName(String offerName) throws SQLException {
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement(
                  "SELECT o.id, o.section_id, s.sectionName, o.mainUnit, o.addUnit, o.hourDiscount, o.startDate, o.endDate, o.offerName "
                  + "FROM offer o LEFT JOIN section s ON s.id = o.section_id WHERE TRIM(o.offerName) = ?"
          );
          stmt.setString(1, offerName);
          ResultSet resultSet = stmt.executeQuery();
          if (!resultSet.next()) {
              return null;
          }
          return new String[]{
              resultSet.getString("id"),
              resultSet.getString("section_id"),
              resultSet.getString("sectionName"),
              resultSet.getString("mainUnit"),
              resultSet.getString("addUnit"),
              resultSet.getString("hourDiscount"),
              resultSet.getString("startDate"),
              resultSet.getString("endDate"),
              resultSet.getString("offerName")
          };
      } finally {
          connection.close();
      }
  }
  
  public static int updateOffer(int offerId, int sectionID, float mainUnit, float addUnit, String startDate, String endDate, String offerName) throws SQLException {
      return updateOffer(offerId, sectionID, mainUnit, addUnit, 0, startDate, endDate, offerName);
  }

  public static int updateOffer(int offerId, int sectionID, float mainUnit, float addUnit, float hourDiscount, String startDate, String endDate, String offerName) throws SQLException {
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement(
                  "UPDATE offer SET section_id = ?, mainUnit = ?, addUnit = ?, hourDiscount = ?, startDate = ?, endDate = ?, offerName = ? WHERE id = ?"
          );
          stmt.setInt(1, sectionID);
          stmt.setFloat(2, mainUnit);
          stmt.setFloat(3, addUnit);
          stmt.setFloat(4, hourDiscount);
          stmt.setString(5, startDate);
          stmt.setString(6, endDate);
          stmt.setString(7, offerName);
          stmt.setInt(8, offerId);
          return stmt.executeUpdate();
      } finally {
          connection.close();
      }
  }
  
  public static Object[] getOfferSummaryRows() throws SQLException {
      setConection();
      try {
          String sql = "SELECT o.id, o.section_id, COALESCE(s.sectionName, '') AS sectionName, o.mainUnit, o.addUnit, o.hourDiscount, o.startDate, o.endDate, o.offerName "
                  + "FROM offer o LEFT JOIN section s ON s.id = o.section_id ORDER BY o.id";
          PreparedStatement stmt = connection.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
          ResultSet resultSet = stmt.executeQuery();
          resultSet.last();
          Object[] rows = new Object[resultSet.getRow()];
          resultSet.beforeFirst();
          int rowIndex = 0;
          while (resultSet.next()) {
              rows[rowIndex] = new String[]{
                  resultSet.getString("id"),
                  resultSet.getString("section_id"),
                  resultSet.getString("sectionName"),
                  resultSet.getString("mainUnit"),
                  resultSet.getString("addUnit"),
                  resultSet.getString("hourDiscount"),
                  resultSet.getString("startDate"),
                  resultSet.getString("endDate"),
                  resultSet.getString("offerName")
              };
              rowIndex++;
          }
          return rows;
      } finally {
          connection.close();
      }
  }
  
  public static String insertNewDevice(int sectionID , String deviceNumber , String deviceName , int roomID , float devicePrice , String note  ){
    
        try {
            int ID = Integer.parseInt(autoNumber("newdevice","id"));
            int deviceAccountId = createDeviceAccount(ID, deviceName);
            try (Connection insertConnection = createConnection();
                 PreparedStatement stmt = insertConnection.prepareStatement("INSERT INTO newdevice (id, section_id, deviceNumber, deviceName, room_id, devicePrice, Note, device_account_id) values(?,?,?,?,?,?,?,?)")) {
                stmt.setInt(1, ID);
                stmt.setInt(2, sectionID);
                stmt.setString(3,deviceNumber);
                stmt.setString(4, deviceName);
                stmt.setInt(5, roomID);
                stmt.setFloat(6, devicePrice);
                stmt.setString(7, note);
                stmt.setInt(8, deviceAccountId);
                stmt.executeUpdate();
            }
            
            
                    return "تمت الاضافة بنجاح";
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ex.getMessage();
        }

      
  }

  private static int createDeviceAccount(int deviceId, String deviceName) throws SQLException {
      int fatherId = getFatherAccountIdBySystemKey(ACCOUNT_KEY_MAIN_REVENUE);
      int accountId = Integer.parseInt(autoNumber("son", "Id"));
      setConection();
      try {
          PreparedStatement stmt = connection.prepareStatement(
                  "INSERT INTO son (Id, father_id, name, account_code, account_category, account_status, system_account_key, display_order, description, is_transaction_account) "
                          + "VALUES (?, ?, ?, ?, 'DEVICE_REVENUE', 'ACTIVE', ?, ?, 'Device revenue account', 1)"
          );
          stmt.setInt(1, accountId);
          stmt.setInt(2, fatherId);
          stmt.setString(3, deviceName);
          stmt.setString(4, "D" + deviceId);
          stmt.setString(5, ACCOUNT_KEY_DEVICE_PREFIX + deviceId);
          stmt.setInt(6, 100 + deviceId);
          stmt.executeUpdate();
          return accountId;
      } finally {
          connection.close();
      }
  }

  public static int updateNewDevice(int deviceId, int sectionID, String deviceNumber, String deviceName, int roomID, float devicePrice, String note) throws SQLException {
      int updatedRows;
      try (Connection updateConnection = createConnection();
           PreparedStatement stmt = updateConnection.prepareStatement(
                   "UPDATE newdevice SET section_id = ?, deviceNumber = ?, deviceName = ?, room_id = ?, devicePrice = ?, Note = ? WHERE id = ?"
            )) {
          stmt.setInt(1, sectionID);
          stmt.setString(2, deviceNumber);
          stmt.setString(3, deviceName);
          stmt.setInt(4, roomID);
          stmt.setFloat(5, devicePrice);
          stmt.setString(6, note);
          stmt.setInt(7, deviceId);
          updatedRows = stmt.executeUpdate();
       }
      int deviceAccountId = getDeviceAccountId(deviceId);
      executeNonQuery("UPDATE son SET name = '" + deviceName + "' WHERE Id = " + deviceAccountId + " AND account_category = 'DEVICE_REVENUE'");
      return updatedRows;
   }

  public static Object[] getDeviceSummaryRows() throws SQLException {
      String sql = "SELECT d.id, d.section_id, COALESCE(s.sectionName, '') AS sectionName, d.deviceNumber, d.deviceName, "
              + "d.room_id, COALESCE(r.roomName, '') AS roomName, d.devicePrice, COALESCE(d.Note, '') AS Note "
              + "FROM newdevice d "
              + "LEFT JOIN section s ON s.id = d.section_id "
              + "LEFT JOIN rooms r ON r.Id = d.room_id "
              + "ORDER BY d.id";
      return retrievingTableInArrayOfObject(sql);
  }

  public static String[] getDeviceByName(String deviceName) throws SQLException {
      try (Connection deviceConnection = createConnection();
           PreparedStatement stmt = deviceConnection.prepareStatement(
                   "SELECT d.id, d.section_id, COALESCE(s.sectionName, '') AS sectionName, d.deviceNumber, d.deviceName, "
                           + "d.room_id, COALESCE(r.roomName, '') AS roomName, d.devicePrice, COALESCE(d.Note, '') AS Note "
                           + "FROM newdevice d "
                           + "LEFT JOIN section s ON s.id = d.section_id "
                           + "LEFT JOIN rooms r ON r.Id = d.room_id "
                           + "WHERE TRIM(d.deviceName) = ?"
           )) {
          stmt.setString(1, deviceName);
          ResultSet resultSet = stmt.executeQuery();
          if (!resultSet.next()) {
              return null;
          }
          return new String[]{
              resultSet.getString("id"),
              resultSet.getString("section_id"),
              resultSet.getString("sectionName"),
              resultSet.getString("deviceNumber"),
              resultSet.getString("deviceName"),
              resultSet.getString("room_id"),
              resultSet.getString("roomName"),
              resultSet.getString("devicePrice"),
              resultSet.getString("Note")
          };
      }
  }
  
  public static String addNewPlayer (String playerName ,String  tel , float points , String type){
      
        try {
            setConection();
            PreparedStatement stmt=connection.prepareStatement("INSERT INTO players (id, playerName, telPhone, points, type) values(?,?,?,?,?)");
            int ID = Integer.parseInt(autoNumber("players","id"));
            stmt.setInt(1, ID);
            stmt.setString(2, playerName);
            stmt.setString(3, tel);
            stmt.setFloat(4, points);
            stmt.setString(5, type);
            stmt.executeUpdate();
            connection.close();
                    return "تمت الاضافة بنجاح";
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ex.getMessage();
        }
            
  
  }
  
  public static String addNewSafe(String safeName){
  
      setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO safe values(?,?)");
            int ID = Integer.parseInt(autoNumber("safe","id"));
            stmt.setInt(1, ID);
            stmt.setString(2, safeName);
                  stmt.executeUpdate();
                  connection.close();
                    return "تمت الاضافة بنجاح";
        } catch (SQLException ex) {
            return "حدثت مشكلة عند الاضافة "+ex.getMessage();
        }
            
  
  }
  //هناجر جهاز جديد
  public static String addnewfollowingDeivce(int transationNumer,String startTime , String endTime , int timeType,int device_id , int isOffer , int offer_id ,int player_id , int user_id , Date dateToday){
    setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO followingdevice (id, transactionNumber, startTime, endTime, timeType, Device_id, isOffer, offer_id, player_id, user_id, stillRunning, dateToday, customer_account_id) values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
    int ID = Integer.parseInt(autoNumber("followingdevice","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2, transationNumer);
      stmt.setString(3, startTime);
      stmt.setString(4, endTime);
      stmt.setInt(5, timeType);
      stmt.setInt(6, device_id);
      stmt.setInt(7, isOffer);
      stmt.setInt(8, offer_id);
      stmt.setInt(9, player_id);
      stmt.setInt(10, user_id);
      stmt.setInt(11, 1);
      stmt.setDate(12, (java.sql.Date) dateToday);
      stmt.setInt(13, player_id);
      //String sql = "INSERT INTO followingdevice values("+ID+","+transationNumer+",'"+startTime+"','"+endTime+"',"+timeType+","+device_id+","+isOffer+","+offer_id+","+player_id+","+user_id+","+1+",'"+dateToday+"')";
        //  System.out.println(sql);
          //executeNonQuery(sql);
          stmt.execute();
       
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
                      showMessageJOP(ex.getMessage());

            return ex.getMessage();
      }
       
      
  }
  
  public static String insertNewCafeSection(String sectionName){
      
      setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO cafesection values(?,?)");
      int ID = Integer.parseInt(autoNumber("cafesection","id"));
      stmt.setInt(1, ID);
      stmt.setString(2, sectionName);
      stmt.executeUpdate();
      connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
          if(ex.getMessage().contains("Duplicate")){
            return "هناك قسم بهذا الاسم ";
          }else{
              return ex.getMessage();
          }
        }
  
  }
  
  public static String insertNewRepository(String repositoryName){
  
      setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO repository values(?,?)");
            int ID = Integer.parseInt(autoNumber("repository","id"));
      stmt.setInt(1, ID);
      stmt.setString(2, repositoryName);
      stmt.executeUpdate();
      connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
            return ex.getMessage();
        }
  }
  public static String insertNewCafeItem(long itemCode , int section_id, String itemName , float itemBuy , float itemPrice , int notificationNumber){
  
  setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO cafeItem values(?,?,?,?,?,?,?)");
      int ID = Integer.parseInt(autoNumber("cafeItem","id"));
      stmt.setInt(1, ID);
      stmt.setLong(2, itemCode);
      stmt.setInt(3, section_id);
      stmt.setString(4, itemName);
      stmt.setFloat(5, itemBuy);
      stmt.setFloat(6, itemPrice);
      stmt.setInt(7, notificationNumber);
      stmt.executeUpdate();

        connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
            return ex.getMessage();
        }
  
  }
  
  
    public static String saveMainBuyCafeReceipt( int transactionNumber, int receiptNumber , int user_id , java.sql.Date date,int supplierId){
    setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO cafebuymaininfo (id, receiptNumber, userId, date, transactionNumber, supplierId) values(?,?,?,?,?,?)");
      int ID = Integer.parseInt(autoNumber("cafebuymaininfo","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2,receiptNumber );
      stmt.setInt(3, user_id);
      stmt.setDate(4, date);
      stmt.setInt(5, transactionNumber);
      stmt.setInt(6, supplierId);
      
      
      stmt.executeUpdate();
        connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
          System.out.println(ex.getMessage());
            return ex.getMessage();
        }
  
  }
  
  
  public static String saveDetailedDataOFBuyReceipt(int receiptNumber , long itemCode , float quantit , float buyPrice , float payprice , int repositoryID ){
        
    setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO cafebuydetails (id, receiptNumber, itemCode, quantity, buyPrice, payPrice, repository_id) values(?,?,?,?,?,?,?)");
      int ID = Integer.parseInt(autoNumber("cafebuydetails","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2, receiptNumber);
      stmt.setLong(3, itemCode);
      stmt.setFloat(4,quantit);
      stmt.setFloat(5, buyPrice);
      stmt.setFloat(6, payprice);
      stmt.setInt(7, repositoryID);
       stmt.executeUpdate();

        connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
          System.out.println(ex.getMessage());
            return ex.getMessage();
        }
}
  
    public static String saveMainCustomerCafeReceipt(int receiptNumber ,int transactionNumber,  int user_id , java.sql.Date date , int player_id){
    setConection();
        try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO customerReceiptMAinInfo (id, receiptNumber, transactionNumber, user_id, date, player_id) values(?,?,?,?,?,?)");
      int ID = Integer.parseInt(autoNumber("customerReceiptMAinInfo","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2, receiptNumber);
      stmt.setInt(3, transactionNumber);
      stmt.setInt(4, user_id);
      stmt.setDate(5, date);
      stmt.setInt(6, player_id);
      stmt.executeUpdate();
        connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
          System.out.println(ex.getMessage());
            return ex.getMessage();
        }
  
  }
  
  
  public static String saveDetailedDataOFCustomerReceipt(int receiptNumber , long itemCode , float quantit ,float buyPrice ,float payPrice , int repositoryID ){
        
    setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO customerreceiptdetailedinfo (id, receiptNumber, itemCode, quantity, buyPrice, payPrice, repositiry_id) values(?,?,?,?,?,?,?)");
      int ID = Integer.parseInt(autoNumber("customerreceiptdetailedinfo","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2, receiptNumber);
      stmt.setLong(3, itemCode);
      stmt.setFloat(4,quantit);
      stmt.setFloat(5,buyPrice);
      stmt.setFloat(6, payPrice);
      stmt.setInt(7, repositoryID);
       stmt.executeUpdate();

        connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
          System.out.println(ex.getMessage());
            return ex.getMessage();
        }
}
  
  public static void deleteItemFromBill( int id  ,int billId  ){
   setConection();
           try {
   String sql = "delete FROM `customerreceiptdetailedinfo` WHERE id = ? and receiptNumber = ?";
   System.out.println(sql);
   PreparedStatement pst= connection.prepareStatement(sql);
   pst.setLong(1, id);
   pst.setInt(2, billId);
   pst.execute();
        } catch (SQLException ex) {
               showMessageJOP(ex.getMessage());
        }
   
  }
  public static void deleteBill(int billId ){
   setConection();
           try {
   String sql = "delete FROM `customerreceiptmaininfo` where  receiptNumber = ? ;";
   System.out.println(sql);
   PreparedStatement pst= connection.prepareStatement(sql);
   pst.setInt(1, billId);
   pst.execute();
        } catch (SQLException ex) {
               showMessageJOP(ex.getMessage());
        }
   
  }
  
  public static String enterAndOutMoney(int transactionNumber , float deviceMoneyOrCafeMoney , int safty_id , int userId ,java.sql.Date date, int account_id , String details , int id_lifeCustomerId){
      
      setConection();
      try{
      PreparedStatement stmt = connection.prepareStatement("insert into enteroutmoney (id, transactionNumber, total, safty_id, user_id, date, account_id, details, id_lifeCustomerId) VALUES (?,?,?,?,?,?,?,?,?)");
      int ID = Integer.parseInt(autoNumber("enteroutmoney","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2, transactionNumber);
      stmt.setFloat(3, deviceMoneyOrCafeMoney);
      stmt.setInt(4, safty_id);
      stmt.setInt(5, userId);
      stmt.setDate(6, date);
      stmt.setInt(7, account_id);
      stmt.setString(8, details);
      stmt.setInt(9, id_lifeCustomerId);
      stmt.executeUpdate(); 
      
     connection.close();
       return "تمت الاضافة بنجاح";
      } catch (SQLException ex) {
          System.out.println(ex.getMessage());
            return ex.getMessage();
        }
      
  }
  
  public  static int customerLife (int transcactionNumber , int type_of_transaction , float addMOney , float minsMoney , String details ,int  customer_account_ID , java.sql.Date date){
  
  setConection();
  int ID = 0;
      try{
      PreparedStatement stmt = connection.prepareStatement("insert into lifeofcustomer (id, transactionNumber, typeOfTransaction, addMoney, minsMoney, detailsOfTransaction, customerAccountId, dateOfTransaction) VALUES (?,?,?,?,?,?,?,?)");
      ID = Integer.parseInt(autoNumber("lifeofcustomer","id"));
      stmt.setInt(1, ID);
      stmt.setInt(2, transcactionNumber);
      
      
      //type of transction 
      //1   ==>  فاتورة بيع  من مخزن
      //2   ==>     فاتورة ايجار من بلايستيشن 
      //3   ==>      سداد فلوس 
      //4   ==>                فاتورة مرتجع
      //  5  ==> فاتورة شراء 
      
      stmt.setInt(3, type_of_transaction);
      stmt.setFloat(4, addMOney);
      stmt.setFloat(5, minsMoney);
      stmt.setString(6, details);
      stmt.setInt(7, customer_account_ID);
      stmt.setDate(8, date);
      stmt.executeUpdate(); 
      
     connection.close();
       
      } catch (SQLException ex) {
            
          showMessageJOP(ex.getMessage() );
        }
      //بص يا سيحا انا عامل انه يرجع 
      //id 
      //علشان لما يسجل انه في جدول دورة تفاصيل الفلوس يعني خد مننين وحط فيم
      //لما يدخل انه حط فلوس وسدد يرجع 
      //id
      // and use this id in enterAndOutMoney table
  return ID;
  }
  
  
  //enter father account 
  public static String addFatherAccout (String fatherAccountName){
  
      try{
      int ID = Integer.parseInt(autoNumber("father","ID"));
      setConection();
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO father (ID, Name, account_code, account_category, account_status, display_order, description) values(?,?,?,?,?,?,?)");
      stmt.setInt(1, ID);
      stmt.setString(2, fatherAccountName);
      stmt.setString(3, "F" + ID);
      stmt.setString(4, "GENERAL");
      stmt.setString(5, ACCOUNT_STATUS_ACTIVE);
      stmt.setInt(6, ID);
      stmt.setString(7, "");
      stmt.execute();
      connection.close();
      
      }
      catch(SQLException ex){
      return ex.getMessage();
      }
      return "تمت الاضافة ";
  }
  
    public static String addSonAccout (int fatherAccountId , String sonAccountName){
  
      try{
      int ID = Integer.parseInt(autoNumber("son","Id"));
      String category = gettingOnvalueFromTableByAggregatefunction("SELECT account_category FROM father WHERE ID = " + fatherAccountId);
      if (category == null || category.trim().isEmpty() || category.equals("0")) {
          category = "GENERAL";
      } else if (ACCOUNT_KEY_CUSTOMER_DEBT.equals(category)) {
          category = "CUSTOMER";
      }
      setConection();
      PreparedStatement stmt = connection.prepareStatement("INSERT INTO son (Id, father_id, name, account_code, account_category, account_status, display_order, description, is_transaction_account) values(?,?,?,?,?,?,?,?,?)");
      stmt.setInt(1, ID);
      stmt.setInt(2, fatherAccountId);
      stmt.setString(3, sonAccountName);
      stmt.setString(4, "S" + ID);
      stmt.setString(5, category);
      stmt.setString(6, ACCOUNT_STATUS_ACTIVE);
      stmt.setInt(7, ID);
      stmt.setString(8, "");
      stmt.setInt(9, 1);
      stmt.execute();
      connection.close();
      
      }
      catch(SQLException ex){
      return ex.getMessage();
      }
      return "تمت الاضافة ";
  }
    
    //اضافة البيانات في الجدول بتاع الفاتورة 
    
    public static void insertDataToReciptTable (int transactionNumber , String shopName , String playerName , String casherName , float hours , float minuts , String SectionName , float toatalOfDEvice , float totalOfStock , float paied , String startTime , String endTime , String mult , float hourPrice,String roomName, int deviceID, int period){
        
        setConection();
        try{
        PreparedStatement stm = connection.prepareStatement("INSERT INTO `receiptInformation` (id, transactionNumber, shopName, playerName, cacherName, totalHour, totalMinutes, sectionName, totalOfDevice, totalOfStock, paied, date, startTime, endTime, multi, hourPrice, roomName, deviceID, period) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
        int ID = Integer.parseInt(autoNumber("receiptInformation","id"));
        stm.setInt(1, ID);
        
        stm.setInt(2, transactionNumber);
        stm.setString(3, shopName);
        stm.setString(4,playerName);
        stm.setString(5, casherName);
        stm.setFloat(6, hours);
        stm.setFloat(7, minuts);
        stm.setString(8, SectionName);
        stm.setFloat(9, toatalOfDEvice);
        stm.setFloat(10, totalOfStock);
        stm.setFloat(11, paied);
        Date today = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
        String todayStr = sdf.format(today);
        java.util.Date dateStr = sdf.parse(todayStr);
        java.sql.Date dateDB = new java.sql.Date(dateStr.getTime());
        stm.setDate(12, (java.sql.Date) dateDB);
        stm.setString(13, startTime);
        stm.setString(14, endTime);
        stm.setString(15, mult);
        stm.setFloat(16, hourPrice);
        stm.setString(17, roomName);
        stm.setInt(18, deviceID);
        stm.setInt(19, period);
        stm.execute();
        }
        catch(SQLException ex ){
            showMessageJOP(ex.getMessage());
        } catch (ParseException ex) {
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, null, ex);
            showMessageJOP(ex.getMessage());
        }
    
    }
    
    public static boolean insertsupplierdata(String name , String address , String tel ){
        
        setConection();
        try{
        PreparedStatement stmt = connection.prepareStatement("insert into supplier VALUES (?,?,?,?)");
        int ID = Integer.parseInt(autoNumber("supplier","id"));
        stmt.setInt(1, ID);
        stmt.setString(2,name);
        stmt.setString(3,address);
        stmt.setString(4,tel);
        boolean result = stmt.execute();
        return true;
        }
        catch(SQLException ex){
                System.err.println(ex.getMessage());
                return false;
        }
    
    
    }
    
    public static boolean insertNewTable(String number){
    setConection();
        try{
        PreparedStatement stmt = connection.prepareStatement("insert into tables VALUES (?,?,?,?)");
        int ID = Integer.parseInt(autoNumber("tables","id"));
        stmt.setInt(1, ID);
        stmt.setString(2,number);
        stmt.setInt(3,0);
        stmt.setInt(4,47);
        boolean result = stmt.execute();
        return  true;
        }
        catch(SQLException ex){
            
        Alert alert = new  Alert(Alert.AlertType.WARNING);

        alert.setTitle(" تحذير");
        alert.setHeaderText("تحذير");
        alert.setContentText("خطأ في رقم الطاولة");
            System.out.println(ex.getMessage());
        alert.showAndWait();
            return  false;

        }
    

}
  // add new features 15/08/2023
  // cafe section 
    public static List<CafeSection> gettingAllSection(){
    
        List<CafeSection> allSection = new ArrayList<>();
        try{
            setConection();
            PreparedStatement pst = connection.prepareStatement("SELECT * FROM `cafesection` ");
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                int id = Integer.parseInt(rs.getString("id"));
                String section_name = rs.getString("cafeSectionName");
                CafeSection cafeSection = new CafeSection(id, section_name);
                allSection.add(cafeSection);
            }
        }catch(SQLException ex){
            showMessageJOP(ex.getMessage());
        }
        return allSection;
    } 
    
    
    public static List<cafeItem> gettingallItemsInSuchCafeSection(int sectionId ){
    List<cafeItem> allItemInSection = new ArrayList<>();
        try{
            setConection();
            PreparedStatement pst = connection.prepareStatement("SELECT * FROM `cafeitem` join cafesection WHERE secction_id =  ? and (cafeitem.secction_id = cafesection.id) ");
            pst.setInt(1, sectionId);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                int itemId = rs.getInt(1);
                long itemCode = rs.getLong(2);
                String itemName = rs.getString(4);
                float itemBuy = rs.getFloat(5);
                float itemPrice = rs.getFloat(6);
                float notificationNumber = rs.getFloat(7);
                String sectionName = rs.getString(9);
                cafeItem item = new cafeItem(itemId, itemCode, itemName, sectionName, itemBuy, itemPrice, sectionId);
                allItemInSection.add(item);
            }

        }catch(SQLException ex){
            showMessageJOP(ex.getMessage());
        }
        return allItemInSection;
    }
  // end cafe session 
  
    
    // Start Item cafe data 
    public static float getItemBuyPriceByItemCode(long ItemCode) throws SQLException{
        setConection();
        PreparedStatement pst = connection.prepareStatement("SELECT `itemBuy` from cafeitem where itemCode = ? ");
           pst.setLong(1, ItemCode);
           ResultSet rs     = pst.executeQuery();
           float itemBuy    = 0 ; 
            while(rs.next()){
              itemBuy = rs.getFloat(1);
            }
            return itemBuy;
    }
    // End cafe data
}
  
    

