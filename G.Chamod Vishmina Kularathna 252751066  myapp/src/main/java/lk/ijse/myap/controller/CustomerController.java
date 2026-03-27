package lk.ijse.myap.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.myap.dto.CustomerDTO;
import lk.ijse.myap.model.CustomerModel;

public class CustomerController implements Initializable {

    @FXML
    private TextField idField;
    @FXML
    private TextField nameField;
    @FXML
    private TextArea addressField;
    @FXML
    private TextField telField;
    
    
    
    //Table id
    @FXML
    private TableView tblCustomer;
    @FXML
    private TableColumn  colId;
    @FXML
     private TableColumn  colName;
    @FXML
      private TableColumn  colAddress;
    @FXML
       private TableColumn  colTele;
    

    private final String CUSTOMER_ID_REGEX = "^[0-9]+$";
    private final String CUSTOMER_NAME_REGEX = "^[A-Za-z ]{3,}$";
    private final String CUSTOMER_ADDRESS_REGEX = "^[A-Za-z0-9 ]{5,}$";
    private final String CUSTOMER_TELE_REGEX = "^[0-9]{9,}$";
    
    private  final CustomerModel customerModel= new CustomerModel();

    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Customer is loaded");
        
        // dto and column mapping table
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
         colTele.setCellValueFactory(new PropertyValueFactory<>("tele"));
         
         loadCustomerTable(); // detalis load to table
    }

    
    
    
    //save button
    @FXML
    private void handleSaveCustomer() {

        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String tele = telField.getText().trim();

        if (!name.matches(CUSTOMER_NAME_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer name").show();
        
        }else  if (!address.matches(CUSTOMER_ADDRESS_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer address").show();
         
        }else  if (!tele.matches(CUSTOMER_TELE_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer tele").show();
           
        }else{

        try {
         
            
            /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
          CustomerDTO customerDTO=new CustomerDTO(name, address, tele);
          
         boolean result= customerModel.saveCustomer(customerDTO);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION, "Customer saved successfully!").show();
                cleanFields();
                loadCustomerTable();
                } else {
                new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
              }

            } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
         }
      }
    }

    
  
    
 @FXML
private void handleSearchCustomer(KeyEvent event) {
    if (event.getCode() == KeyCode.ENTER) {
        try {
            String id = idField.getText();

            if (!id.matches(CUSTOMER_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid ID!").show();
                return;
            }
            

            ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
            CustomerDTO customerDTO = customerModel.searchCustomer(id);

            if (customerDTO != null) {
                nameField.setText(customerDTO.getName());
                addressField.setText(customerDTO.getAddress());
                telField.setText(customerDTO.getTele());
            } else {
                new Alert(Alert.AlertType.ERROR, "Customer not found!").show();
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
}


    
    
    
    
    
    //Update button 
  @FXML
private void handleCustomerUpdate() {
    
    try {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String tele = telField.getText().trim();

        if (!id.matches(CUSTOMER_ID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer ID").show();
        } else if (!name.matches(CUSTOMER_NAME_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer Name").show();
        } else if (!address.matches(CUSTOMER_ADDRESS_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer Address").show();
        } else if (!tele.matches(CUSTOMER_TELE_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Customer Telephone").show();
        } else {

          ///////////////////////////////////////////////////////////////////////////////////////////////////
           CustomerDTO customerDTO=new CustomerDTO(Integer.parseInt(id), name, address, tele);
           boolean result=customerModel.updateCustomer(customerDTO);

            if (result ) {
                new Alert(Alert.AlertType.INFORMATION, "Customer updated successfully!").show();
                cleanFields();
                loadCustomerTable();
            } else {
                new Alert(Alert.AlertType.ERROR, "Customer ID not found!").show();
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
    }
}




// DElete button
@FXML
private void handleCustomerDelete(){
    
    try {
        
                   String id = idField.getText();

                if (!id.matches(CUSTOMER_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid ID!").show();
                   
                }else{
                    
                
                  ////////////////////////////////////////////////////////////////////////////////////////////////////////  
                     boolean result=customerModel.deleteCustomer(id);
                     
                    
                       if (result ) {
                             new Alert(Alert.AlertType.INFORMATION, "Customer Deleted successfully!").show();
                              cleanFields();
                              loadCustomerTable();
                         } else {
                           new Alert(Alert.AlertType.ERROR, "Customer ID not found!").show();
                              }
                      
                
                }
        
        
      } catch (Exception e) {
          e.printStackTrace();
             new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
      }
}
    
    //reset button
    @FXML
    private void handleReset() {
        cleanFields();
    }

    
    
    private void cleanFields() {
        idField.clear();
        nameField.clear();
        addressField.clear();
        telField.clear();
    }
    
    private void loadCustomerTable(){
        
        try {
            
           List<CustomerDTO>customerList= customerModel.getCustomer(); // get customers from model
           
            ObservableList<CustomerDTO>  obList=FXCollections.observableArrayList();
            
            for(CustomerDTO customerDTO:customerList){
                obList.add(customerDTO);
            }
            
            tblCustomer.setItems(obList);
            
        } catch (Exception e) {
            e.printStackTrace();
            
        }
    }
    
    // report print button
    
    @FXML
     void handlePrint(ActionEvent event){
        
        try {
            customerModel.printCustomerReport();
        } catch (Exception e) {
            
            e.printStackTrace();
        }
        
    }
    
}
