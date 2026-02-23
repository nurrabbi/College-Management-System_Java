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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Eftial
 */
public class AccountManagement extends javax.swing.JFrame {

    Connection DBCon;

    Date now = new Date(); //….current date
    SimpleDateFormat SDF = new SimpleDateFormat("dd-MM-yyyy");

    /**
     * Creates new form AccountManagement
     */
    public AccountManagement() {
        initComponents();
        try {
            DBCon = DBConnection.DatabaseConnection.methodDatabaseConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentInfo.class.getName()).log(Level.SEVERE, null, ex);
        }
        DepartmentName();

        DateChooser.setDate(now);
    }

//    public void StudentID() {
//
//        try {
//
//            String SQLStr = "SELECT DISTINCT(StudentID) AS StudentID FROM studentinfo";
//            //  String SQLStr = "SELECT Department AS Dept FROM department";
//            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
//            ResultSet resultQuery = PreSta.executeQuery();
//
//            while (resultQuery.next()) {
//                String StudentID = resultQuery.getString("StudentID");
//                ComboStudentID.addItem(StudentID);
//            }
//
//        } catch (SQLException e) {
//            System.out.println("StudentID Error:" + e);
//        }
//
//    }
    public void SaveData() {

        java.sql.Date ChooseDate = new java.sql.Date(DateChooser.getDate().getTime());
        try {
            if ("".equals(txtStudentID.getText())) {
                JOptionPane.showMessageDialog(this, "Student ID is Missing...!!!!");
            } else if ("".equals(txtSemesterFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Semester Fee");
            } else if ("".equals(txtAddFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Addmission Fee ");
            } else if ("".equals(txtDevFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Development Fee");
            } else if ("".equals(txtRegFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Registration Fee");
            } else if ("".equals(txtTotalFee.getText())) {
                JOptionPane.showMessageDialog(this, "Total Calculating Error!!!\nCheck The Calculation");
            } else if ("".equals(txtGPAAllowance.getText())) {
                JOptionPane.showMessageDialog(this, "Add GPA Allowance");
            } else if ("".equals(txtResultAllowance.getText())) {
                JOptionPane.showMessageDialog(this, "Add ResultAllowance ");
            } else if ("".equals(txtAttendanceAllowance.getText())) {
                JOptionPane.showMessageDialog(this, "Add AttendanceAllowance");
            } else if ("".equals(txtNetPay.getText())) {
                JOptionPane.showMessageDialog(this, "NetPay Calculating Error!!!\nCheck The Calculation");
            } else if ("Select Pay Type".equals(ComboPayType.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Pay Type");
            } else if ("".equals(txtPaid.getText())) {
                JOptionPane.showMessageDialog(this, "Paid Amount is Missing");
            } else if ("".equals(txtRePay.getText())) {
                JOptionPane.showMessageDialog(this, "Re-pay Amount is Missing...\nCheck The Calculation");
            } else {
                String sqlSTR = "INSERT INTO accountmanagement(StudentID,SemesterFee,AddmissionFee,DevelopmentFee,RegistrationFee,TotalFee,GPAAllowance,ResultAllowance,AttendanceAllowance,NetPay,PayType,Term1st,Term2nd,Term3rd,Term4th,Term5th,Paid,RePay,Comment,AddDate,ChooseDate) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,CURDATE(),?)";
                PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
                PS.setString(1, txtStudentID.getText());
                PS.setString(2, txtSemesterFee.getText());
                PS.setString(3, txtAddFee.getText());
                PS.setString(4, txtDevFee.getText());
                PS.setString(5, txtRegFee.getText());
                PS.setString(6, txtTotalFee.getText());
                PS.setString(7, txtGPAAllowance.getText());
                PS.setString(8, txtResultAllowance.getText());
                PS.setString(9, txtAttendanceAllowance.getText());
                PS.setString(10, txtNetPay.getText());
                PS.setString(11, ComboPayType.getSelectedItem().toString());
                PS.setString(12, texPayingTerm1st.getText());
                PS.setString(13, texPayingTerm2nd.getText());
                PS.setString(14, texPayingTerm3rd.getText());
                PS.setString(15, texPayingTerm4th.getText());
                PS.setString(16, texPayingTerm5th.getText());
                PS.setString(17, txtPaid.getText());
                PS.setString(18, txtRePay.getText());
                PS.setString(19, txtComment.getText());
                PS.setDate(20, ChooseDate);

                int i = PS.executeUpdate();

                if (i != 0) {
                    JOptionPane.showMessageDialog(this, "Data Saved Succesfully!!");
                } else {
                    JOptionPane.showMessageDialog(this, "Data Not Saved!!!");
                }
            }
        } catch (HeadlessException | SQLException e) {
            System.out.println("Saved Error:" + e);
        }
    }

    public void DeleteData() {
        try {
            String sqlSTR = "DELETE from accountmanagement where StudentID =?";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, txtStudentID.getText());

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

        java.sql.Date ChooseDate = new java.sql.Date(DateChooser.getDate().getTime());
        try {
            if ("".equals(txtStudentID.getText())) {
                JOptionPane.showMessageDialog(this, "Student ID is Missing...!!!!");
            } else if ("".equals(txtSemesterFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Semester Fee");
            } else if ("".equals(txtAddFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Addmission Fee ");
            } else if ("".equals(txtDevFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Development Fee");
            } else if ("".equals(txtRegFee.getText())) {
                JOptionPane.showMessageDialog(this, "Add Registration Fee");
            } else if ("".equals(txtTotalFee.getText())) {
                JOptionPane.showMessageDialog(this, "Total Calculating Error!!!\nCheck The Calculation");
            } else if ("".equals(txtGPAAllowance.getText())) {
                JOptionPane.showMessageDialog(this, "Add GPA Allowance");
            } else if ("".equals(txtResultAllowance.getText())) {
                JOptionPane.showMessageDialog(this, "Add ResultAllowance ");
            } else if ("".equals(txtAttendanceAllowance.getText())) {
                JOptionPane.showMessageDialog(this, "Add AttendanceAllowance");
            } else if ("".equals(txtNetPay.getText())) {
                JOptionPane.showMessageDialog(this, "NetPay Calculating Error!!!\nCheck The Calculation");
            } else if ("Select Pay Type".equals(ComboPayType.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Pay Type");
            } else if ("".equals(txtPaid.getText())) {
                JOptionPane.showMessageDialog(this, "Paid Amount is Missing");
            } else if ("".equals(txtRePay.getText())) {
                JOptionPane.showMessageDialog(this, "Re-pay Amount is Missing...\nCheck The Calculation");
            } else {
                String sqlSTR = "UPDATE accountmanagement SET SemesterFee = ?,AddmissionFee = ?,DevelopmentFee = ?,RegistrationFee = ?,TotalFee = ?,GPAAllowance = ?,ResultAllowance = ?,AttendanceAllowance = ?,NetPay = ?,PayType = ?,Term1st = ?,Term2nd = ?,Term3rd = ?,Term4th = ?,Term5th = ?,Paid = ?,RePay = ?,Comment = ?,AddDate = CURDATE(),ChooseDate = ? where StudentID =?";
                PreparedStatement PS = DBCon.prepareStatement(sqlSTR);

                PS.setString(1, txtSemesterFee.getText());
                PS.setString(2, txtAddFee.getText());
                PS.setString(3, txtDevFee.getText());
                PS.setString(4, txtRegFee.getText());
                PS.setString(5, txtTotalFee.getText());
                PS.setString(6, txtGPAAllowance.getText());
                PS.setString(7, txtResultAllowance.getText());
                PS.setString(8, txtAttendanceAllowance.getText());
                PS.setString(9, txtNetPay.getText());
                PS.setString(10, ComboPayType.getSelectedItem().toString());
                PS.setString(11, texPayingTerm1st.getText());
                PS.setString(12, texPayingTerm2nd.getText());
                PS.setString(13, texPayingTerm3rd.getText());
                PS.setString(14, texPayingTerm4th.getText());
                PS.setString(15, texPayingTerm5th.getText());
                PS.setString(16, txtPaid.getText());
                PS.setString(17, txtRePay.getText());
                PS.setString(18, txtComment.getText());
                PS.setDate(19, ChooseDate);
                PS.setString(20, txtStudentID.getText());

                int i = PS.executeUpdate();

                if (i != 0) {
                    JOptionPane.showMessageDialog(this, "Data Updated Succesfully!!");
                } else {
                    JOptionPane.showMessageDialog(this, "Data Not Updated!!!");
                }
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
                ComboDepartment.addItem(deptname);
            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void Refreshdata() {

        txtStudentID.setText("");
        txtStudentName.setText("");
        txtSemesterFee.setText("");
        txtAddFee.setText("");
        txtDevFee.setText("");
        txtCell.setText("");
        txtgpaSSC.setText("");
        txtRoll.setText("");
        txtReg.setText("");
        CombosscGroup.setSelectedItem("Select S.S.C Group");
        txtComment.setText("");
        txtRegFee.setText("");
        txtTotalFee.setText("");
        ComboPayType.setSelectedItem("Select PayType");
        txtPaid.setText("");
        txtRePay.setText("");

        ComboDepartment.setSelectedItem("Select Department");
        ComboSemester.setSelectedItem("Select Semester");
        ComboSession.setSelectedItem("Select Session");

        txtGPAAllowance.setText("");
        txtResultAllowance.setText("");
        txtAttendanceAllowance.setText("");
        txtNetPay.setText("");

        texPayingTerm1st.setText("");
        texPayingTerm2nd.setText("");
        texPayingTerm3rd.setText("");
        texPayingTerm4th.setText("");
        texPayingTerm5th.setText("");

        txtSearch.setText("");

    }

//    public void payingtermselection() {
//        String payTerm = ComboPayTerm.getSelectedItem().toString();
//        try {
//            if ("First Term".equals(ComboPayTerm.getSelectedItem().toString())) {
//                texPayingTerm1st.setText(payTerm + "");
//            } else if ("Second Term".equals(ComboPayTerm.getSelectedItem().toString())) {
//                texPayingTerm2nd.setText(payTerm + "");
//            } else if ("Third Term".equals(ComboPayTerm.getSelectedItem().toString())) {
//                texPayingTerm3rd.setText(payTerm + "");
//            } else if ("Fourth Term".equals(ComboPayTerm.getSelectedItem().toString())) {
//                texPayingTerm4th.setText(payTerm + "");
//            } else if ("Fifth Term".equals(ComboPayTerm.getSelectedItem().toString())) {
//                texPayingTerm5th.setText(payTerm + "");
//            } else {
//                JOptionPane.showMessageDialog(this, "Select Paying Term");
//            }
//        } catch (HeadlessException e) {
//            System.out.println("Saved Error:" + e);
//        }
//    }
    public void SearchData() {

        try {
            int f = 1;

            String SQLStr = "SELECT * FROM studentinfo WHERE StudentID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String id = resultQuery.getString("StudentID");
                txtStudentID.setText(id);

                txtStudentName.setText(resultQuery.getString("StudentName"));
                txtCell.setText(resultQuery.getString("StudentCell"));
                CombosscGroup.setSelectedItem(resultQuery.getString("DeptSSC"));
                txtgpaSSC.setText(resultQuery.getString("SscGpa"));
                txtRoll.setText(resultQuery.getString("Roll"));
                txtReg.setText(resultQuery.getString("Registration"));

                ComboSemester.setSelectedItem(resultQuery.getString("Semester"));
                ComboSession.setSelectedItem(resultQuery.getString("Session"));
                ComboDepartment.setSelectedItem(resultQuery.getString("Department"));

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

    public void AdvancedSearch() {

        try {

            String SQLStr = "SELECT * FROM studentinfo WHERE StudentID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            if (resultQuery.next()) {
                String id = resultQuery.getString("StudentID");
                txtStudentID.setText(id);

                txtStudentName.setText(resultQuery.getString("StudentName"));
                txtCell.setText(resultQuery.getString("StudentCell"));
                ComboSemester.setSelectedItem(resultQuery.getString("Semester"));
                ComboSession.setSelectedItem(resultQuery.getString("Session"));
                ComboDepartment.setSelectedItem(resultQuery.getString("Department"));
                CombosscGroup.setSelectedItem(resultQuery.getString("DeptSSC"));
                txtgpaSSC.setText(resultQuery.getString("SscGpa"));
                txtRoll.setText(resultQuery.getString("Roll"));
                txtReg.setText(resultQuery.getString("Registration"));

            }
            
        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void SearchAccounts() {

        try {
            int f = 1;

            String SQLStr = "SELECT * FROM studentinfo WHERE StudentID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String id = resultQuery.getString("StudentID");
                txtStudentID.setText(id);
                txtSemesterFee.setText(resultQuery.getString("SemesterFee"));
                txtAddFee.setText(resultQuery.getString("AddmissionFee"));
                txtDevFee.setText(resultQuery.getString("DevelopmentFee"));
                txtRegFee.setText(resultQuery.getString("RegistrationFee"));
                txtTotalFee.setText(resultQuery.getString("TotalFee"));

                txtGPAAllowance.setText(resultQuery.getString("GPAAllowance"));
                txtResultAllowance.setText(resultQuery.getString("ResultAllowance"));
                txtAttendanceAllowance.setText(resultQuery.getString("AttendanceAllowance"));
                txtNetPay.setText(resultQuery.getString("NetPay"));

                ComboPayType.setSelectedItem(resultQuery.getString("PayType"));
                texPayingTerm1st.setText(resultQuery.getString("Term1st"));
                texPayingTerm2nd.setText(resultQuery.getString("Term2nd"));
                texPayingTerm3rd.setText(resultQuery.getString("Term3rd"));
                texPayingTerm4th.setText(resultQuery.getString("Term4th"));
                texPayingTerm5th.setText(resultQuery.getString("Term5th"));

                txtPaid.setText(resultQuery.getString("Paid"));
                txtRePay.setText(resultQuery.getString("RePay"));

                txtComment.setText(resultQuery.getString("Comment"));

                DateChooser.setDate(resultQuery.getDate("ChooseDate"));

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

    public void AdvancedSearchAcc() {

        try {

            String SQLStr = "SELECT * FROM Accountmanagement WHERE StudentID = ?";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String StudentID = resultQuery.getString("StudentID");
                txtStudentID.setText(StudentID);
                txtSemesterFee.setText(resultQuery.getString("SemesterFee"));
                txtAddFee.setText(resultQuery.getString("AddmissionFee"));
                txtDevFee.setText(resultQuery.getString("DevelopmentFee"));
                txtRegFee.setText(resultQuery.getString("RegistrationFee"));
                txtTotalFee.setText(resultQuery.getString("TotalFee"));

                txtGPAAllowance.setText(resultQuery.getString("GPAAllowance"));
                txtResultAllowance.setText(resultQuery.getString("ResultAllowance"));
                txtAttendanceAllowance.setText(resultQuery.getString("AttendanceAllowance"));
                txtNetPay.setText(resultQuery.getString("NetPay"));

                ComboPayType.setSelectedItem(resultQuery.getString("PayType"));
                texPayingTerm1st.setText(resultQuery.getString("Term1st"));
                texPayingTerm2nd.setText(resultQuery.getString("Term2nd"));
                texPayingTerm3rd.setText(resultQuery.getString("Term3rd"));
                texPayingTerm4th.setText(resultQuery.getString("Term4th"));
                texPayingTerm5th.setText(resultQuery.getString("Term5th"));

                txtPaid.setText(resultQuery.getString("Paid"));
                txtRePay.setText(resultQuery.getString("RePay"));

                txtComment.setText(resultQuery.getString("Comment"));

                DateChooser.setDate(resultQuery.getDate("ChooseDate"));

            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void SemFeecalculation() {

        String SemesterFee = txtSemesterFee.getText();
        String AddFee = txtAddFee.getText();
        String DevFee = txtDevFee.getText();
        String RegFee = txtRegFee.getText();
        
        double semesterfee = Double.parseDouble(SemesterFee);
        double Add = Double.parseDouble(AddFee);
        double Dev = Double.parseDouble(DevFee);
        double Reg = Double.parseDouble(RegFee);

        double totalFee = (semesterfee + Add + Dev + Reg);

        txtTotalFee.setText(totalFee + "");

    }

    public void TotalFeecalculation() {

        String GPA = txtGPAAllowance.getText();
        String Result = txtResultAllowance.getText();
        String Attendance = txtAttendanceAllowance.getText();
        String TotalFee = txtTotalFee.getText();

        double gpa = Double.parseDouble(GPA);
        double result = Double.parseDouble(Result);
        double attendance = Double.parseDouble(Attendance);

        double totalFee = Double.parseDouble(TotalFee);

        double NetPayFee = totalFee - (gpa + result + attendance);
        txtNetPay.setText(NetPayFee + "");

    }

    public void Paidcalculation() {

        String First = texPayingTerm1st.getText();
        String Second = texPayingTerm2nd.getText();
        String Third = texPayingTerm3rd.getText();
        String Fourth = texPayingTerm4th.getText();
        String Fifth = texPayingTerm5th.getText();

        double first = Double.parseDouble(First);
        double second = Double.parseDouble(Second);
        double third = Double.parseDouble(Third);
        double fourth = Double.parseDouble(Fourth);
        double fifth = Double.parseDouble(Fifth);

        double Paid = (first + second + third + fourth + fifth);
        txtPaid.setText(Paid + "");

    }

    public void RePaidcalculation() {

        String NetPay = txtNetPay.getText();
        String Paid = txtPaid.getText();

        double Net = Double.parseDouble(NetPay);
        double paid = Double.parseDouble(Paid);

        double RePayable = (Net - paid);
        txtRePay.setText(RePayable + "");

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
        btnSearch = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();
        txtSearch = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCell = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtgpaSSC = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        CombosscGroup = new javax.swing.JComboBox<>();
        ComboSession = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        ComboDepartment = new javax.swing.JComboBox<>();
        ComboSemester = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        txtRoll = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        txtReg = new javax.swing.JTextField();
        txtStudentID = new javax.swing.JTextField();
        DateChooser = new com.toedter.calendar.JDateChooser();
        jPanel3 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        txtSemesterFee = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtAddFee = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtDevFee = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtRegFee = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtTotalFee = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        ComboPayType = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        txtPaid = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtRePay = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        texPayingTerm1st = new javax.swing.JTextField();
        texPayingTerm2nd = new javax.swing.JTextField();
        texPayingTerm3rd = new javax.swing.JTextField();
        texPayingTerm4th = new javax.swing.JTextField();
        texPayingTerm5th = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        txtGPAAllowance = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        txtResultAllowance = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        txtAttendanceAllowance = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        txtNetPay = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Student Account Management");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Student Account Management", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        jLabel1.setText("Date");
        jLabel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnSearch.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        btnSearch.setText("Search");

        jLabel22.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel22.setText("Comments");
        jLabel22.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtComment.setColumns(20);
        txtComment.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtComment.setRows(5);
        jScrollPane1.setViewportView(txtComment);

        txtSearch.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Student Information", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel2.setText("Student ID");
        jLabel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel3.setText("Student Name");
        jLabel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtStudentName.setEditable(false);
        txtStudentName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel4.setText("Student Cell No.");
        jLabel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtCell.setEditable(false);
        txtCell.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtCell.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCellActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel5.setText("GPA (S.S.C.)");
        jLabel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtgpaSSC.setEditable(false);
        txtgpaSSC.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel7.setText("Group (S.S.C.)");
        jLabel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        CombosscGroup.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        CombosscGroup.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select S.S.C Group", "Science", "Humanities", "Business Studies", "Vocational" }));

        ComboSession.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        ComboSession.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Session", "2014-2015", "2015-2016", "2016-2017", "2017-2018", "2018-2019", "2019-2020" }));
        ComboSession.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboSessionActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel10.setText("Session");
        jLabel10.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel9.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel9.setText("Deparment");
        jLabel9.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboDepartment.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        ComboDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department", "" }));

        ComboSemester.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        ComboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Semester", "First Semester", "Second Semester", "Third Semester", "Fourth Semester", "Fifth Semester", "Sixth Semester", "Seventh Semester", "Final Semester" }));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel8.setText("Semester");
        jLabel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel28.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel28.setText("Roll");
        jLabel28.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRoll.setEditable(false);
        txtRoll.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtRoll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRollActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel29.setText("Registration");
        jLabel29.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtReg.setEditable(false);
        txtReg.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtReg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRegActionPerformed(evt);
            }
        });

        txtStudentID.setEditable(false);
        txtStudentID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtStudentID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentIDActionPerformed(evt);
            }
        });
        txtStudentID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtStudentIDKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(4, 4, 4)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(ComboDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ComboSemester, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ComboSession, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtgpaSSC)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtStudentID)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRoll, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtReg))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCell)
                                    .addComponent(CombosscGroup, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStudentID, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtReg, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtRoll, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtCell, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CombosscGroup, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtgpaSSC)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ComboSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ComboDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                    .addComponent(ComboSession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Account Informantion", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel23.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel23.setText("Semester Fee");
        jLabel23.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtSemesterFee.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtSemesterFee.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtSemesterFee.setText(".0");

        jLabel11.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel11.setText("Admission Fee");
        jLabel11.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtAddFee.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtAddFee.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtAddFee.setText(".0");

        jLabel12.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel12.setText("Development Fee");
        jLabel12.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtDevFee.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtDevFee.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtDevFee.setText(".0");
        txtDevFee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDevFeeActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel13.setText("Registrarion Fee");
        jLabel13.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRegFee.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtRegFee.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtRegFee.setText(".0");
        txtRegFee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRegFeeActionPerformed(evt);
            }
        });
        txtRegFee.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRegFeeKeyReleased(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel14.setText("Total Fee");
        jLabel14.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtTotalFee.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtTotalFee.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtTotalFee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalFeeActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel15.setText("Paying Type");
        jLabel15.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboPayType.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        ComboPayType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Paying Type", "Once", "Twice", "thrice", "Monthly" }));

        jLabel21.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Total Paid");
        jLabel21.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtPaid.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtPaid.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtPaid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPaidActionPerformed(evt);
            }
        });
        txtPaid.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPaidKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPaidKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPaidKeyTyped(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Re-Payable");
        jLabel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRePay.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtRePay.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtRePay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRePayActionPerformed(evt);
            }
        });

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Paying Term", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel16.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("1st Paid");
        jLabel16.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel17.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("2nd Paid");
        jLabel17.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel18.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("3rd Paid");
        jLabel18.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel19.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("4th Paid");
        jLabel19.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel20.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("5th Paid");
        jLabel20.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        texPayingTerm1st.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        texPayingTerm1st.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        texPayingTerm1st.setText(".0");
        texPayingTerm1st.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                texPayingTerm1stActionPerformed(evt);
            }
        });
        texPayingTerm1st.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                texPayingTerm1stKeyReleased(evt);
            }
        });

        texPayingTerm2nd.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        texPayingTerm2nd.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        texPayingTerm2nd.setText(".0");
        texPayingTerm2nd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                texPayingTerm2ndActionPerformed(evt);
            }
        });

        texPayingTerm3rd.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        texPayingTerm3rd.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        texPayingTerm3rd.setText(".0");
        texPayingTerm3rd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                texPayingTerm3rdActionPerformed(evt);
            }
        });

        texPayingTerm4th.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        texPayingTerm4th.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        texPayingTerm4th.setText(".0");
        texPayingTerm4th.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                texPayingTerm4thActionPerformed(evt);
            }
        });

        texPayingTerm5th.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        texPayingTerm5th.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        texPayingTerm5th.setText(".0");
        texPayingTerm5th.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                texPayingTerm5thActionPerformed(evt);
            }
        });
        texPayingTerm5th.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                texPayingTerm5thKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE))
                                .addGap(4, 4, 4)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(texPayingTerm5th)
                                    .addComponent(texPayingTerm4th)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(texPayingTerm3rd)
                                    .addComponent(texPayingTerm2nd))))
                        .addGap(10, 10, 10))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(texPayingTerm1st, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(texPayingTerm1st)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(texPayingTerm2nd))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(texPayingTerm3rd))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addComponent(texPayingTerm4th))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(texPayingTerm5th)
                    .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Allowances", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel24.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("GPA Allowance");
        jLabel24.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtGPAAllowance.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtGPAAllowance.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtGPAAllowance.setText(".0");

        jLabel25.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("Result Allowance");
        jLabel25.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtResultAllowance.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtResultAllowance.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtResultAllowance.setText(".0");

        jLabel26.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("Attendance Allowance");
        jLabel26.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtAttendanceAllowance.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtAttendanceAllowance.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtAttendanceAllowance.setText(".0");
        txtAttendanceAllowance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAttendanceAllowanceActionPerformed(evt);
            }
        });
        txtAttendanceAllowance.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtAttendanceAllowanceKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtResultAllowance, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                    .addComponent(txtGPAAllowance, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtAttendanceAllowance)))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtGPAAllowance, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtResultAllowance, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtAttendanceAllowance)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(""), "Action Panel", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        btnSave.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnUpdate.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnRefresh.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnUpdate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDelete)
                    .addComponent(btnRefresh))
                .addContainerGap())
        );

        txtNetPay.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtNetPay.setHorizontalAlignment(javax.swing.JTextField.RIGHT);

        jLabel27.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("Net Payable");
        jLabel27.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtDevFee)
                            .addComponent(txtSemesterFee)
                            .addComponent(ComboPayType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtTotalFee)
                            .addComponent(txtRegFee)
                            .addComponent(txtAddFee))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 1, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNetPay))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtRePay)
                                    .addComponent(txtPaid)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSemesterFee, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtDevFee)
                                .addGap(4, 4, 4)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtAddFee)
                                .addGap(5, 5, 5)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                            .addComponent(txtRegFee))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTotalFee))
                        .addGap(4, 4, 4))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNetPay, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ComboPayType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPaid, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtRePay, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSearch))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSearch, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(DateChooser, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCellActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCellActionPerformed

    private void txtDevFeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDevFeeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDevFeeActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // SaveData

        SaveData();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:

        UpdateData();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // DeleteData
        DeleteData();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // Refresh data
        Refreshdata();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void ComboSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboSessionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboSessionActionPerformed

    private void txtPaidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPaidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPaidActionPerformed

    private void texPayingTerm1stActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texPayingTerm1stActionPerformed
// Paidcalculation();
        Paidcalculation();
    }//GEN-LAST:event_texPayingTerm1stActionPerformed

    private void txtAttendanceAllowanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAttendanceAllowanceActionPerformed
        RePaidcalculation();
    }//GEN-LAST:event_txtAttendanceAllowanceActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        this.setLocationRelativeTo(null);
    }//GEN-LAST:event_formWindowOpened

    private void txtRollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRollActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRollActionPerformed

    private void txtRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRegActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRegActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // SearchData AdvancedSearch SearchAccounts AdvancedSearchAcc
        SearchData();
        SearchAccounts();
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
//AdvancedSearch  AdvancedSearchAcc
        AdvancedSearch();
        AdvancedSearchAcc();
    }//GEN-LAST:event_txtSearchKeyReleased

    private void txtTotalFeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalFeeActionPerformed
        // SemFeecalculation:
//        SemFeecalculation();
    }//GEN-LAST:event_txtTotalFeeActionPerformed

    private void txtAttendanceAllowanceKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAttendanceAllowanceKeyReleased
        // TotalFeecalculation
        TotalFeecalculation();
    }//GEN-LAST:event_txtAttendanceAllowanceKeyReleased

    private void txtRegFeeKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRegFeeKeyReleased
        // SemFeecalculation
        SemFeecalculation();
    }//GEN-LAST:event_txtRegFeeKeyReleased

    private void txtPaidKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPaidKeyReleased
        // TODO add your handling code here:
//        RePaidcalculation();
    }//GEN-LAST:event_txtPaidKeyReleased

    private void texPayingTerm1stKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_texPayingTerm1stKeyReleased

    }//GEN-LAST:event_texPayingTerm1stKeyReleased

    private void txtRegFeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRegFeeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRegFeeActionPerformed

    private void txtStudentIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentIDActionPerformed

    private void txtStudentIDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtStudentIDKeyReleased
        //R
    }//GEN-LAST:event_txtStudentIDKeyReleased

    private void texPayingTerm5thKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_texPayingTerm5thKeyReleased
        // Paidcalculation();
        Paidcalculation();
    }//GEN-LAST:event_texPayingTerm5thKeyReleased

    private void txtPaidKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPaidKeyTyped

    }//GEN-LAST:event_txtPaidKeyTyped

    private void txtPaidKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPaidKeyPressed

    }//GEN-LAST:event_txtPaidKeyPressed

    private void txtRePayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRePayActionPerformed
        // Paidcalculation();
        RePaidcalculation();
    }//GEN-LAST:event_txtRePayActionPerformed

    private void texPayingTerm2ndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texPayingTerm2ndActionPerformed
// Paidcalculation();
        Paidcalculation();
    }//GEN-LAST:event_texPayingTerm2ndActionPerformed

    private void texPayingTerm3rdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texPayingTerm3rdActionPerformed
// Paidcalculation();
        Paidcalculation();
    }//GEN-LAST:event_texPayingTerm3rdActionPerformed

    private void texPayingTerm4thActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texPayingTerm4thActionPerformed
// Paidcalculation();
        Paidcalculation();
    }//GEN-LAST:event_texPayingTerm4thActionPerformed

    private void texPayingTerm5thActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texPayingTerm5thActionPerformed
// Paidcalculation();
        Paidcalculation();
    }//GEN-LAST:event_texPayingTerm5thActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AccountManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboDepartment;
    private javax.swing.JComboBox<String> ComboPayType;
    private javax.swing.JComboBox<String> ComboSemester;
    private javax.swing.JComboBox<String> ComboSession;
    private javax.swing.JComboBox<String> CombosscGroup;
    private com.toedter.calendar.JDateChooser DateChooser;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField texPayingTerm1st;
    private javax.swing.JTextField texPayingTerm2nd;
    private javax.swing.JTextField texPayingTerm3rd;
    private javax.swing.JTextField texPayingTerm4th;
    private javax.swing.JTextField texPayingTerm5th;
    private javax.swing.JTextField txtAddFee;
    private javax.swing.JTextField txtAttendanceAllowance;
    private javax.swing.JTextField txtCell;
    private javax.swing.JTextArea txtComment;
    private javax.swing.JTextField txtDevFee;
    private javax.swing.JTextField txtGPAAllowance;
    private javax.swing.JTextField txtNetPay;
    private javax.swing.JTextField txtPaid;
    private javax.swing.JTextField txtRePay;
    private javax.swing.JTextField txtReg;
    private javax.swing.JTextField txtRegFee;
    private javax.swing.JTextField txtResultAllowance;
    private javax.swing.JTextField txtRoll;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtSemesterFee;
    private javax.swing.JTextField txtStudentID;
    private javax.swing.JTextField txtStudentName;
    private javax.swing.JTextField txtTotalFee;
    private javax.swing.JTextField txtgpaSSC;
    // End of variables declaration//GEN-END:variables
}
