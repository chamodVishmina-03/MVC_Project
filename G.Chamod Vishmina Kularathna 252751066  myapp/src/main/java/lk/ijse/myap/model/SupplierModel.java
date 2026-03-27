package lk.ijse.myap.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.myap.util.CrudUtil; 
import lk.ijse.myap.dto.SupplierDTO;

public class SupplierModel {
    

    // save Supplier
    public boolean saveSupplier(SupplierDTO supplier) throws SQLException {
       
        
        return CrudUtil.execute("INSERT INTO supplier(id, name, tele, ctId) VALUES (?, ?, ?, ?)",
               supplier.getId(), 
               supplier.getName(),
               supplier.getTele(),
              supplier.getCtId()
                
                
        );
    }
    
    
    
    
    // Search supplier
    public SupplierDTO searchSupplier(int id) throws SQLException {
        
        ResultSet rs = CrudUtil.execute("SELECT * FROM supplier WHERE id = ?", id);
        
        
        if (rs.next()) {
            
            return new SupplierDTO(
                rs.getInt("id"),
                 rs.getString("name"),
                rs.getString("tele"),
                rs.getInt("ctId")
                    
            );
        }
        
        return null;
    }

    
    
    // update  supplier
    public boolean updateSupplier(SupplierDTO supplier) throws SQLException {
        
        
        return CrudUtil.execute("UPDATE supplier SET name = ?, tele = ?, ctId = ? WHERE id = ?",
            supplier.getName(),
            supplier.getTele(),
            supplier.getCtId(),
            supplier.getId()
                
                
        );
    }

    // delete Supplier
    public boolean deleteSupplier(int id) throws SQLException {
        
        return CrudUtil.execute("DELETE FROM supplier WHERE id = ?", id);
    }

    
    
    
    // get all Suppliers
    public List<SupplierDTO> getAllSuppliers() throws SQLException {
        
        List<SupplierDTO> supplierList = new ArrayList<>();
        
           ResultSet rs = CrudUtil.execute("SELECT * FROM supplier");
        
        while (rs.next()) {
            
            
            supplierList.add(new SupplierDTO(
                rs.getInt("id"),
                 rs.getString("name"),
                rs.getString("tele"),
                rs.getInt("ctId")
                    
                    
            ));
        }
        return supplierList;
    }
}