/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Student;

import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Eftial
 */
public class AccountManagement extends javax.swing.JFrame {

    Connection DBCon;

    /**
     * Creates new form SallaryManagement
     */
    public AccountManagement() {
        initComponents();
        try {
            DBCon = DBConnection.DatabaseConnection.methodDatabaseConnection();
        } catch (SQLException ex) {
            Logger.getLogger(AccountManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
        EmployeeID();
    }
    
    
         public void EmployeeID() {

        try {
            

            String SQLStr = "SELECT DISTINCT(EmployeeID) AS EmployeeID FROM addemployee";
          //  String SQLStr = "SELECT Department AS Dept FROM department";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);        
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {  
                String deptname = resultQuery.getString("EmployeeID");
                jComboEmployeeID.addItem(deptname);
            }
            
           

        } catch (SQLException e) {
            System.out.println("EmployeeID Error:" + e);
        }

    }

    public void SaveData() {
        try {
            String sqlSTR = "INSERT INTO salarymanagement(EmployeeID,EmployeeName,Department,Designation,BasicSalary,MadicalAllowance,HouseRent,Bonus,Deduction,GrossSalary,MonthlySalary,AddDate) VALUES(?,?,?,?,?,?,?,?,?,?,?,CURDATE())";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, jComboEmployeeID.getSelectedItem().toString());          
            PS.setString(2, txtEmployeeName.getText());
            PS.setString(3, txtDepartment.getText());
            PS.setString(4, txtDesignation.getText());
            PS.setString(5, txtBasicSalary.getText());
            PS.setString(6, txtMedicalAllowance.getText());
            PS.setString(7, txtHouseRent.getText());
            PS.setString(8, txtBonus.getText());
            PS.setString(9, txtDeduction.getText());
            PS.setString(10, txtGrossSalary.getText());
            PS.setString(11, txtNetPayable.getText());
            int i = PS.executeUpdate();

            if (i != 0) {
                JOptionPane.showMessageDialog(this, "Data Saved Succesfully!!");
            } else {
                JOptionPane.showMessageDialog(this, "Data Not Saved!!!");
            }

        } catch (HeadlessException | SQLException e) {
            System.out.println("Saved Error:" + e);
        }
    }
    
    public void SearchByEmployeeID() {

        try {
          //  int f = 1;

            String SQLStr = "SELECT * FROM addemployee WHERE EmployeeID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, jComboEmployeeID.getSelectedItem().toString());
            ResultSet resultQuery = PreSta.executeQuery();

            if (resultQuery.next()) {
              
                txtEmployeeName.setText(resultQuery.getString("EmployeeName"));
                txtDepartment.setText(resultQuery.getString("Department"));
                txtDesignation.setText(resultQuery.getString("Designation"));
                
               

                //f = 0;
               // break;
            }

            

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void SearchData() {

        try {
            int f = 1;

            String SQLStr = "SELECT * FROM salarymanagement WHERE EmployeeID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String EmployeeID = resultQuery.getString("EmployeeID");
                //String ID = resultQuery.getString("ID");
                jComboEmployeeID.setSelectedItem(EmployeeID);
               // txtEmployeeID.setText(EmployeeID);
                txtEmployeeName.setText(resultQuery.getString("EmployeeName"));
                txtDepartment.setText(resultQuery.getString("Department"));
                txtDesignation.setText(resultQuery.getString("Designation"));
                txtBasicSalary.setText(resultQuery.getString("BasicSalary"));
                txtMedicalAllowance.setText(resultQuery.getString("MadicalAllowance"));
                txtHouseRent.setText(resultQuery.getString("HouseRent"));
                txtBonus.setText(resultQuery.getString("Bonus"));
                txtDeduction.setText(resultQuery.getString("Deduction"));
                txtGrossSalary.setText(resultQuery.getString("GrossSalary"));

                f = 0;
                break;
            }

            if (f == 1) {
                JOptionPane.showMessageDialog(this, "Data Not Found!!!");
            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void RefreshData() {
        jComboEmployeeID.setSelectedItem("Select Employee ID");
//        txtEmployeeID.setText("");
        txtEmployeeName.setText("");
        txtDepartment.setText("");
        txtDesignation.setText("");
        txtBasicSalary.setText("");
        txtMedicalAllowance.setText("");
        txtHouseRent.setText("");
        txtBonus.setText("");
        txtDeduction.setText("");
        txtGrossSalary.setText("");
        txtSearch.setText("");

    }

    public void DeleteData() {
        try {
            String sqlSTR = "DELETE from salarymanagement where EmployeeID =?";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, jComboEmployeeID.getSelectedItem().toString());
            int i = PS.executeUpdate();

            if (i != 0) {
                JOptionPane.showMessageDialog(this, "Data Deleted Succesfully!!");
            } else {
                JOptionPane.showMessageDialog(this, "Data Not Deleted!!!");
            }

        } catch (HeadlessException | SQLException e) {
            System.out.println("Saved Error:" + e);
        }
    }

    public void UpdateData() {
        try {
            String sqlSTR = "UPDATE salarymanagement SET EmployeeName = ?,Department = ?,Designation = ?,BasicSalary = ?,MedicalAllowance = ?,HouseRent = ?,Bonus = ?,txtDeduction = ?,GrossSalary = ? where EmployeeID =?";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            
            //PS.setString(2, txtEmployeeID.getText());
            PS.setString(1, txtEmployeeName.getText());
            PS.setString(2, txtDepartment.getText());
            PS.setString(3, txtDesignation.getText());
            PS.setString(4, txtBasicSalary.getText());
            PS.setString(5, txtMedicalAllowance.getText());
            PS.setString(6, txtHouseRent.getText());
            PS.setString(7, txtBonus.getText());
            PS.setString(8, txtDeduction.getText());
            PS.setString(9, txtGrossSalary.getText());
            PS.setString(10, jComboEmployeeID.getSelectedItem().toString());

            int i = PS.executeUpdate();

            if (i != 0) {
                JOptionPane.showMessageDialog(this, "Data Updated Succesfully!!");
            } else {
                JOptionPane.showMessageDialog(this, "Data Not Updated!!!");
            }

        } catch (HeadlessException | SQLException e) {
            System.out.println("Saved Error:" + e);
        }
    }

    public void AdvancedSearch() {

        try {

            String SQLStr = "SELECT * FROM salarymanagement WHERE EmployeeID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String EmployeeID = resultQuery.getString("EmployeeID");
               // String ID = resultQuery.getString("ID");
                jComboEmployeeID.setSelectedItem(EmployeeID);
              //  txtEmployeeID.setText(EmployeeID);
                txtEmployeeName.setText(resultQuery.getString("EmployeeName"));
                txtDepartment.setText(resultQuery.getString("Department"));
                txtDesignation.setText(resultQuery.getString("Designation"));
                txtBasicSalary.setText(resultQuery.getString("BasicSalary"));
                txtMedicalAllowance.setText(resultQuery.getString("MadicalAllowance"));
                txtHouseRent.setText(resultQuery.getString("HouseRent"));
                txtBonus.setText(resultQuery.getString("Bonus"));
                txtDeduction.setText(resultQuery.getString("Deduction"));
                txtGrossSalary.setText(resultQuery.getString("GrossSalary"));
            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Department = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        txtEmployeeName = new javax.swing.JTextField();
        txtDepartment = new javax.swing.JTextField();
        txtDesignation = new javax.swing.JTextField();
        txtBasicSalary = new javax.swing.JTextField();
        txtMedicalAllowance = new javax.swing.JTextField();
        txtHouseRent = new javax.swing.JTextField();
        txtBonus = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtDeduction = new javax.swing.JTextField();
        txtGrossSalary = new javax.swing.JTextField();
        txtNetPayable = new javax.swing.JTextField();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jComboEmployeeID = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Salary Management", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Bell MT", 3, 18), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel1.setText("Employee ID");

        jLabel3.setText("Employee Name");

        Department.setText("Department");

        jLabel5.setText("Designation");

        jLabel6.setText("Basic Salary");

        jLabel7.setText("M/A");

        jLabel8.setText("House Rent");

        jLabel9.setText("Bonus");

        jLabel10.setText("Deduction");

        jLabel11.setText("Net Payable");

        jLabel14.setText("Date");

        txtEmployeeName.setEditable(false);

        txtDepartment.setEditable(false);
        txtDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDepartmentActionPerformed(evt);
            }
        });

        txtDesignation.setEditable(false);

        jLabel15.setText("Gross Salary");

        txtGrossSalary.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGrossSalaryActionPerformed(evt);
            }
        });

        txtNetPayable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNetPayableActionPerformed(evt);
            }
        });

        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnUpdate.setText("Update");

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        jComboEmployeeID.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Employee ID" }));
        jComboEmployeeID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboEmployeeIDActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(btnSave)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUpdate)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDelete)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRefresh)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(Department, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtNetPayable, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtDesignation, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(txtDepartment)
                                        .addComponent(txtEmployeeName, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel1Layout.createSequentialGroup()
                                                    .addComponent(txtDeduction, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(10, 10, 10)
                                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(jPanel1Layout.createSequentialGroup()
                                                    .addComponent(txtBasicSalary, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addComponent(txtHouseRent, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGap(10, 10, 10)
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtMedicalAllowance, javax.swing.GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)
                                                .addComponent(txtBonus)))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(btnSearch))))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtGrossSalary, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(227, 227, 227))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboEmployeeID, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboEmployeeID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(txtEmployeeName, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Department, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDesignation, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMedicalAllowance)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtBasicSalary, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHouseRent, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtGrossSalary, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtBonus, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 254, Short.MAX_VALUE)
                        .addComponent(txtDeduction, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNetPayable, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete)
                    .addComponent(btnRefresh))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // SearchData
        SearchData();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // SaveData
        SaveData();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // DeleteData
        DeleteData();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDepartmentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDepartmentActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // open in Center
        this.setLocationRelativeTo(null);

    }//GEN-LAST:event_formWindowOpened

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // Refresh data
        RefreshData();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // Advance Search
        AdvancedSearch();
    }//GEN-LAST:event_txtSearchActionPerformed

    private void jComboEmployeeIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboEmployeeIDActionPerformed
        // search bi emp id
        SearchByEmployeeID();
    }//GEN-LAST:event_jComboEmployeeIDActionPerformed

    private void txtNetPayableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNetPayableActionPerformed
      Salarycalculation();
    }//GEN-LAST:event_txtNetPayableActionPerformed

    private void txtGrossSalaryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGrossSalaryActionPerformed
        Salarycalculation();
    }//GEN-LAST:event_txtGrossSalaryActionPerformed

    
    public void Salarycalculation(){
        String basicSalary = txtBasicSalary.getText();
        String MA = txtMedicalAllowance.getText();
        String houserent = txtHouseRent.getText();
        String bonus = txtBonus.getText();
        String Deduction = txtDeduction.getText();
      
        
        double basicsal = Double.parseDouble(basicSalary);
        double MAs = Double.parseDouble(MA);
        double houserents = Double.parseDouble(houserent);
        
        double grosssal =  (basicsal+MAs+houserents);
        txtGrossSalary.setText(grosssal+"");
        
        
        
        double bonuss = Double.parseDouble(bonus);
        double Deductions = Double.parseDouble(Deduction);
        
        double netPayable = (grosssal+bonuss)-Deductions;
        
        txtNetPayable.setText(netPayable+"");
        
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AccountManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AccountManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AccountManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AccountManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AccountManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Department;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> jComboEmployeeID;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField txtBasicSalary;
    private javax.swing.JTextField txtBonus;
    private javax.swing.JTextField txtDeduction;
    private javax.swing.JTextField txtDepartment;
    private javax.swing.JTextField txtDesignation;
    private javax.swing.JTextField txtEmployeeName;
    private javax.swing.JTextField txtGrossSalary;
    private javax.swing.JTextField txtHouseRent;
    private javax.swing.JTextField txtMedicalAllowance;
    private javax.swing.JTextField txtNetPayable;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
