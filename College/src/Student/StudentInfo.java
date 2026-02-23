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
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author R-Creation
 */
public class StudentInfo extends javax.swing.JFrame {

    Connection DBCon;
    String gender, status;

    public StudentInfo() {
        initComponents();
        try {
            DBCon = DBConnection.DatabaseConnection.methodDatabaseConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentInfo.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        DepartmentName();
    }
    
         public void DeleteData() {
        try {
            String sqlSTR = "DELETE from addemployee where EmployeeID =?";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, txtEmployeeID.getText());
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
            String sqlSTR = "UPDATE addemployee SET EmployeeName =?,Gender = ?,Religion = ?,MaritalStatus = ?,Designation = ?,Department = ? where EmployeeID =?";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            
            PS.setString(1, txtName.getText());
            PS.setString(2, gender);
            PS.setString(3, ComboReligion.getSelectedItem().toString());
            PS.setString(4, status);
            PS.setString(5, ComboDesignation.getSelectedItem().toString());
            PS.setString(6, ComboBoxDepartment.getSelectedItem().toString());
            PS.setString(7, txtEmployeeID.getText());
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
       
       
        public void DepartmentName() {

        try {
            

            String SQLStr = "SELECT DISTINCT(Department) AS Dept FROM department";
          //  String SQLStr = "SELECT Department AS Dept FROM department";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);        
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {  
                String deptname = resultQuery.getString("Dept");
                ComboBoxDepartment.addItem(deptname);
            }
            
           

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void cleardata() {
        txtEmployeeID.setText("");
        txtName.setText("");

        RadioMale.setSelected(false);
        RadioFemale.setSelected(false);
        RadioOthers.setSelected(false);

        ComboReligion.setSelectedItem("Select Religion");

        CheckBoxSingle.setSelected(false);
        CheckBoxMarried.setSelected(false);

        ComboDesignation.setSelectedItem("Select Designation");

        ComboBoxDepartment.setSelectedItem("Select Department");
        txtSearch.setText("");

    }

    public void SaveData() {
        try {
            String sqlSTR = "INSERT INTO addemployee(EmployeeID,EmployeeName,Gender,Religion,MaritalStatus,Designation,Department) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, txtEmployeeID.getText());
            PS.setString(2, txtName.getText());
            PS.setString(3, gender);
            PS.setString(4, ComboReligion.getSelectedItem().toString());
            PS.setString(5, status);
            PS.setString(6, ComboDesignation.getSelectedItem().toString());
            PS.setString(7, ComboBoxDepartment.getSelectedItem().toString());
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

    public void SearchData() {

        try {
            int f=1;

            String SQLStr = "SELECT * FROM addemployee WHERE EmployeeID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String id = resultQuery.getString("EmployeeID");
                txtEmployeeID.setText(id);

                txtName.setText(resultQuery.getString("EmployeeName"));
                
                ComboDesignation.setSelectedItem(resultQuery.getString("Designation"));
                ComboBoxDepartment.setSelectedItem(resultQuery.getString("Department"));
                ComboReligion.setSelectedItem(resultQuery.getString("Religion"));

                if ("Male".equals(resultQuery.getString("Gender"))) {
                    gender = "Male";
                    RadioMale.setSelected(true);
                    RadioFemale.setSelected(false);
                    RadioOthers.setSelected(false);
                } else if ("Female".equals(resultQuery.getString("Gender"))) {
                    gender = "Female";
                    RadioMale.setSelected(false);
                    RadioFemale.setSelected(true);
                    RadioOthers.setSelected(false);
                } else {
                    gender = "Others";
                    RadioMale.setSelected(false);
                    RadioFemale.setSelected(false);
                    RadioOthers.setSelected(true);
                }

                
                
                if ("Single".equals(resultQuery.getString("MaritalStatus"))) {
                    status = "Single";
                    CheckBoxSingle.setSelected(true);
                    CheckBoxMarried.setSelected(false);

                } else if ("Married".equals(resultQuery.getString("MaritalStatus"))) {
                    status = "Married";
                    CheckBoxMarried.setSelected(true);
                    CheckBoxSingle.setSelected(false);
                }
                


                f=0;
                break;
            }
            
            if(f==1){
                JOptionPane.showMessageDialog(this, "Data Not Found!!!");
            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }
    
    
    public void AdvancedSearch() {

        try {
            

            String SQLStr = "SELECT * FROM addemployee WHERE EmployeeID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String id = resultQuery.getString("EmployeeID");
                txtEmployeeID.setText(id);

                txtName.setText(resultQuery.getString("EmployeeName"));
                
                ComboDesignation.setSelectedItem(resultQuery.getString("Designation"));
                ComboBoxDepartment.setSelectedItem(resultQuery.getString("Department"));
                ComboReligion.setSelectedItem(resultQuery.getString("Religion"));

                if ("Male".equals(resultQuery.getString("Gender"))) {
                    gender = "Male";
                    RadioMale.setSelected(true);
                    RadioFemale.setSelected(false);
                    RadioOthers.setSelected(false);
                } else if ("Female".equals(resultQuery.getString("Gender"))) {
                    gender = "Female";
                    RadioMale.setSelected(false);
                    RadioFemale.setSelected(true);
                    RadioOthers.setSelected(false);
                } else {
                    gender = "Others";
                    RadioMale.setSelected(false);
                    RadioFemale.setSelected(false);
                    RadioOthers.setSelected(true);
                }

                
                
                if ("Single".equals(resultQuery.getString("MaritalStatus"))) {
                    status = "Single";
                    CheckBoxSingle.setSelected(true);
                    CheckBoxMarried.setSelected(false);

                } else if ("Married".equals(resultQuery.getString("MaritalStatus"))) {
                    status = "Married";
                    CheckBoxMarried.setSelected(true);
                    CheckBoxSingle.setSelected(false);
                }
                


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
        txtEmployeeID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        RadioMale = new javax.swing.JRadioButton();
        RadioFemale = new javax.swing.JRadioButton();
        RadioOthers = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        ComboReligion = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        CheckBoxSingle = new javax.swing.JCheckBox();
        CheckBoxMarried = new javax.swing.JCheckBox();
        jLabel6 = new javax.swing.JLabel();
        ComboDesignation = new javax.swing.JComboBox<>();
        ComboDepartment = new javax.swing.JLabel();
        ComboBoxDepartment = new javax.swing.JComboBox<>();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Add Employee", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 14))); // NOI18N

        jLabel1.setText("Employee ID");

        jLabel2.setText("Name");

        jLabel3.setText("Gender");

        RadioMale.setText("Male");
        RadioMale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RadioMaleActionPerformed(evt);
            }
        });

        RadioFemale.setText("Female");
        RadioFemale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RadioFemaleActionPerformed(evt);
            }
        });

        RadioOthers.setText("Others");
        RadioOthers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RadioOthersActionPerformed(evt);
            }
        });

        jLabel4.setText("Religion");

        ComboReligion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Religion", "Muslim", "Hindu", "Others" }));
        ComboReligion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboReligionActionPerformed(evt);
            }
        });

        jLabel5.setText("Status");

        CheckBoxSingle.setText("Single");
        CheckBoxSingle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxSingleActionPerformed(evt);
            }
        });

        CheckBoxMarried.setText("Married");
        CheckBoxMarried.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxMarriedActionPerformed(evt);
            }
        });

        jLabel6.setText("Designation");

        ComboDesignation.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Designation", "Managing Director", "Chip Engineer", "Assistant Engineer" }));
        ComboDesignation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboDesignationActionPerformed(evt);
            }
        });

        ComboDepartment.setText("Department");

        ComboBoxDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department" }));

        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        txtSearch.setToolTipText("Search By Employee ID");
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel3))
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(ComboDepartment))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(RadioMale)
                                        .addGap(18, 18, 18)
                                        .addComponent(RadioFemale)
                                        .addGap(18, 18, 18)
                                        .addComponent(RadioOthers))
                                    .addComponent(txtEmployeeID)
                                    .addComponent(txtName)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(CheckBoxSingle)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(CheckBoxMarried))
                                    .addComponent(ComboDesignation, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(ComboReligion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(ComboBoxDepartment, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnSave)
                                .addGap(18, 18, 18)
                                .addComponent(btnUpdate)
                                .addGap(18, 18, 18)
                                .addComponent(btnRefresh)
                                .addGap(28, 28, 28)
                                .addComponent(btnDelete))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(228, 228, 228)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtEmployeeID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(RadioMale)
                    .addComponent(RadioFemale)
                    .addComponent(RadioOthers))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(ComboReligion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(CheckBoxSingle)
                    .addComponent(CheckBoxMarried))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(ComboDesignation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ComboDepartment)
                    .addComponent(ComboBoxDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnUpdate)
                    .addComponent(btnRefresh)
                    .addComponent(btnDelete))
                .addGap(31, 31, 31))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // form open in center
        this.setLocationRelativeTo(null);

    }//GEN-LAST:event_formWindowOpened

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // save
        SaveData();

    }//GEN-LAST:event_btnSaveActionPerformed

    private void RadioMaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RadioMaleActionPerformed
        // male
        if (RadioMale.isSelected()) {
            gender = "Male";
            RadioMale.setSelected(true);
            RadioFemale.setSelected(false);
            RadioOthers.setSelected(false);
        }
    }//GEN-LAST:event_RadioMaleActionPerformed

    private void RadioFemaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RadioFemaleActionPerformed
        // female
        if (RadioFemale.isSelected()) {
            gender = "Female";
            RadioMale.setSelected(false);
            RadioFemale.setSelected(true);
            RadioOthers.setSelected(false);
        }
    }//GEN-LAST:event_RadioFemaleActionPerformed

    private void RadioOthersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RadioOthersActionPerformed
        // others
        if (RadioOthers.isSelected()) {
            gender = "Others";
            RadioMale.setSelected(false);
            RadioFemale.setSelected(false);
            RadioOthers.setSelected(true);
        }
    }//GEN-LAST:event_RadioOthersActionPerformed

    private void CheckBoxSingleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckBoxSingleActionPerformed
        // single
        if (CheckBoxSingle.isSelected()) {
            status = "Single";
            CheckBoxSingle.setSelected(true);
            CheckBoxMarried.setSelected(false);
        }
    }//GEN-LAST:event_CheckBoxSingleActionPerformed

    private void CheckBoxMarriedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckBoxMarriedActionPerformed
        // married
        if (CheckBoxSingle.isSelected()) {
            status = "Married";
            CheckBoxSingle.setSelected(false);
            CheckBoxMarried.setSelected(true);
        }
    }//GEN-LAST:event_CheckBoxMarriedActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // clear
        cleardata();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // Search
        SearchData();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void ComboDesignationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboDesignationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboDesignationActionPerformed

    private void ComboReligionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboReligionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboReligionActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        UpdateData();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        DeleteData();
        cleardata();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        //advanced search
        AdvancedSearch();
    }//GEN-LAST:event_txtSearchKeyReleased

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
            java.util.logging.Logger.getLogger(StudentInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentInfo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox CheckBoxMarried;
    private javax.swing.JCheckBox CheckBoxSingle;
    private javax.swing.JComboBox<String> ComboBoxDepartment;
    private javax.swing.JLabel ComboDepartment;
    private javax.swing.JComboBox<String> ComboDesignation;
    private javax.swing.JComboBox<String> ComboReligion;
    private javax.swing.JRadioButton RadioFemale;
    private javax.swing.JRadioButton RadioMale;
    private javax.swing.JRadioButton RadioOthers;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtEmployeeID;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
