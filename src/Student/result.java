/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Student;

import Student.StudentInfo;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author Eftial Hossain
 */
public class result extends javax.swing.JFrame {

    Connection DBCon;
    String gender, status;

    String FileName;
    byte[] PersonImage;
    private ImageIcon imagedata;

    Date now = new Date(); //….current date
    SimpleDateFormat SDF = new SimpleDateFormat("dd-MM-yyyy");

    public result() {
        initComponents();
        try {
            DBCon = DBConnection.DatabaseConnection.methodDatabaseConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentInfo.class.getName()).log(Level.SEVERE, null, ex);
        }

        DepartmentName();
        SESSION();

        DateChooser.setDate(now);
    }

    public void SaveResult() {

        java.sql.Date ChooseDate = new java.sql.Date(DateChooser.getDate().getTime());
        try {
            String sqlSTR = "INSERT INTO result(StudentID,ChooseDate,Rsltfirst,Rsltsecond,Rsltthird,Rsltfourth,Rsltfifth,Rsltsixth,Rsltseventh,Rsltfinal,Rslttotal,Rsltcgpa) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, txtStudentID.getText());
            PS.setDate(2, ChooseDate);
            PS.setString(3, txtRsltfirst.getText());
            PS.setString(4, txtRsltsecond.getText());
            PS.setString(5, txtRsltthird.getText());
            PS.setString(6, txtRsltfourth.getText());
            PS.setString(7, txtRsltfifth.getText());
            PS.setString(8, txtRsltsixth.getText());
            PS.setString(9, txtRsltseventh.getText());
            PS.setString(10, txtRsltfinal.getText());
            PS.setString(11, txtRslttotal.getText());
            PS.setString(12, txtRsltcgpa.getText());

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

    public void DeleteData() {
        try {
            String sqlSTR = "DELETE from result where StudentID =?";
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

    public void UpdateResult() {
        try {
            String sqlSTR = "UPDATE result SET Rsltfirst = ? Rsltsecond = ? Rsltthird = ? Rsltfourth = ? Rsltfifth = ? Rsltsixth = ? Rsltseventh = ? Rsltfinal = ? Rslttotal = ? Rsltcgpa = ? where StudentID = ?";
            PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
            PS.setString(1, txtRsltfirst.getText());
            PS.setString(2, txtRsltsecond.getText());
            PS.setString(3, txtRsltthird.getText());
            PS.setString(4, txtRsltfourth.getText());
            PS.setString(5, txtRsltfifth.getText());
            PS.setString(6, txtRsltsixth.getText());
            PS.setString(7, txtRsltseventh.getText());
            PS.setString(8, txtRsltfinal.getText());
            PS.setString(9, txtRslttotal.getText());
            PS.setString(10, txtRsltcgpa.getText());
            PS.setString(11, txtStudentID.getText());

            int i = PS.executeUpdate();

            if (i != 0) {
                JOptionPane.showMessageDialog(this, "Result Updated Succesfully!!");
            } else {
                JOptionPane.showMessageDialog(this, "Result Not Updated!!!");
            }

        } catch (HeadlessException | SQLException e) {
            System.out.println("Update Error:" + e);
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

    public void SESSION() {

        try {

            String SQLStr = "SELECT DISTINCT(Session) AS Session FROM session";
            //  String SQLStr = "SELECT Department AS Dept FROM department";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String session = resultQuery.getString("Session");
                ComboSession.addItem(session);
            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void Refreshdata() {

        txtStudentID.setText("");
        txtStudentName.setText("");
        ComboDepartment.setSelectedItem("Select Department");
        ComboSemester.setSelectedItem("Select Semester");
        ComboSession.setSelectedItem("Select Session");
        txtSearch.setText("");
        txtRsltfirst.setText("");
        txtRsltsecond.setText("");
        txtRsltthird.setText("");
        txtRsltfourth.setText("");
        txtRsltfifth.setText("");
        txtRsltsixth.setText("");
        txtRsltseventh.setText("");
        txtRsltfinal.setText("");
        txtRslttotal.setText("");
        txtRsltcgpa.setText("");
    }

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
                ComboSemester.setSelectedItem(resultQuery.getString("Semester"));
                ComboSession.setSelectedItem(resultQuery.getString("Session"));
                ComboDepartment.setSelectedItem(resultQuery.getString("Department"));
                txtRsltfirst.setText(resultQuery.getString("Rsltfirst"));
                txtRsltsecond.setText(resultQuery.getString("Rsltsecond"));
                txtRsltthird.setText(resultQuery.getString("Rsltthird"));
                txtRsltfourth.setText(resultQuery.getString("Rsltfourth"));
                txtRsltfifth.setText(resultQuery.getString("Rsltfifth"));
                txtRsltsixth.setText(resultQuery.getString("Rsltsixth"));
                txtRsltseventh.setText(resultQuery.getString("Rsltseventh"));
                txtRsltfinal.setText(resultQuery.getString("Rsltfinal"));
                txtRslttotal.setText(resultQuery.getString("Rslttotal"));
                txtRsltcgpa.setText(resultQuery.getString("Rsltcgpa"));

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
            PreparedStatement PS = DBCon.prepareStatement(SQLStr);
            PS.setString(1, txtSearch.getText());
            ResultSet resultQuery = PS.executeQuery();

            if (resultQuery.next()) {
                String id = resultQuery.getString("StudentID");
                txtStudentID.setText(id);

                txtStudentName.setText(resultQuery.getString("StudentName"));
                ComboSemester.setSelectedItem(resultQuery.getString("Semester"));
                ComboSession.setSelectedItem(resultQuery.getString("Session"));
                ComboDepartment.setSelectedItem(resultQuery.getString("Department"));
                txtRsltfirst.setText(resultQuery.getString("Rsltfirst"));
                txtRsltsecond.setText(resultQuery.getString("Rsltsecond"));
                txtRsltthird.setText(resultQuery.getString("Rsltthird"));
                txtRsltfourth.setText(resultQuery.getString("Rsltfourth"));
                txtRsltfifth.setText(resultQuery.getString("Rsltfifth"));
                txtRsltsixth.setText(resultQuery.getString("Rsltsixth"));
                txtRsltseventh.setText(resultQuery.getString("Rsltseventh"));
                txtRsltfinal.setText(resultQuery.getString("Rsltfinal"));
                txtRslttotal.setText(resultQuery.getString("Rslttotal"));
                txtRsltcgpa.setText(resultQuery.getString("Rsltcgpa"));

            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void SearchResult() {

        try {
            int f = 1;

            String SQLStr = "SELECT * FROM result WHERE StudentID = ?";

            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            PreSta.setString(1, txtSearch.getText());
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String id = resultQuery.getString("StudentID");
                txtStudentID.setText(id);

                txtRsltfirst.setText(resultQuery.getString("Rsltfirst"));
                txtRsltsecond.setText(resultQuery.getString("Rsltsecond"));
                txtRsltthird.setText(resultQuery.getString("Rsltthird"));
                txtRsltfourth.setText(resultQuery.getString("Rsltfourth"));
                txtRsltfifth.setText(resultQuery.getString("Rsltfifth"));
                txtRsltsixth.setText(resultQuery.getString("Rsltsixth"));
                txtRsltseventh.setText(resultQuery.getString("Rsltseventh"));
                txtRsltfinal.setText(resultQuery.getString("Rsltfinal"));
                txtRslttotal.setText(resultQuery.getString("Rslttotal"));
                txtRsltcgpa.setText(resultQuery.getString("Rsltcgpa"));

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

    public void AdvancedSearchResult() {

        try {

            String SQLStr = "SELECT * FROM result WHERE StudentID = ?";
            PreparedStatement PS = DBCon.prepareStatement(SQLStr);
            PS.setString(1, txtSearch.getText());
            ResultSet resultQuery = PS.executeQuery();

            if (resultQuery.next()) {
                String id = resultQuery.getString("StudentID");
                txtStudentID.setText(id);

                txtRsltfirst.setText(resultQuery.getString("Rsltfirst"));
                txtRsltsecond.setText(resultQuery.getString("Rsltsecond"));
                txtRsltthird.setText(resultQuery.getString("Rsltthird"));
                txtRsltfourth.setText(resultQuery.getString("Rsltfourth"));
                txtRsltfifth.setText(resultQuery.getString("Rsltfifth"));
                txtRsltsixth.setText(resultQuery.getString("Rsltsixth"));
                txtRsltseventh.setText(resultQuery.getString("Rsltseventh"));
                txtRsltfinal.setText(resultQuery.getString("Rsltfinal"));
                txtRslttotal.setText(resultQuery.getString("Rslttotal"));
                txtRsltcgpa.setText(resultQuery.getString("Rsltcgpa"));

            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void ResultcalculationTotal() {

        try {

            String Rsltfirst = txtRsltfirst.getText();
            String Rsltsecond = txtRsltsecond.getText();
            String Rsltthird = txtRsltthird.getText();
            String Rsltfourth = txtRsltfourth.getText();
            String Rsltfifth = txtRsltfifth.getText();
            String Rsltsixth = txtRsltsixth.getText();
            String Rsltseventh = txtRsltseventh.getText();
            String Rsltfinal = txtRsltfinal.getText();

            double first = Double.parseDouble(Rsltfirst);
            double second = Double.parseDouble(Rsltsecond);
            double third = Double.parseDouble(Rsltthird);
            double fourth = Double.parseDouble(Rsltfourth);
            double fifth = Double.parseDouble(Rsltfifth);
            double sixth = Double.parseDouble(Rsltsixth);
            double seventh = Double.parseDouble(Rsltseventh);
            double last = Double.parseDouble(Rsltfinal);

            double total = (first + second + third + fourth + fifth + sixth + seventh + last);

            double CGPA1 = (first * 5) / 100;
            double CGPA2 = (second * 5) / 100;
            double CGPA3 = (third * 5) / 100;
            double CGPA4 = (fourth * 10) / 100;
            double CGPA5 = (fifth * 15) / 100;
            double CGPA6 = (sixth * 15) / 100;
            double CGPA7 = (seventh * 25) / 100;
            double CGPA8 = (last * 20) / 100;
            double CGPA = (CGPA1 + CGPA2 + CGPA3 + CGPA4 + CGPA5 + CGPA6 + CGPA7 + CGPA8);

            txtRsltcgpa.setText(CGPA + "");

            txtRslttotal.setText(total + "");

        } catch (NumberFormatException e) {
            System.out.println("Calculation Error:" + e);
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

        jPanel2 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        txtRsltsecond = new javax.swing.JTextField();
        txtRsltfourth = new javax.swing.JTextField();
        txtRsltcgpa = new javax.swing.JTextField();
        txtRsltsixth = new javax.swing.JTextField();
        txtRsltfifth = new javax.swing.JTextField();
        txtRsltseventh = new javax.swing.JTextField();
        txtRsltthird = new javax.swing.JTextField();
        txtRsltfirst = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        txtRslttotal = new javax.swing.JTextField();
        btnCalculation = new javax.swing.JButton();
        jLabel26 = new javax.swing.JLabel();
        txtRsltfinal = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        ComboSession = new javax.swing.JComboBox<>();
        Semester = new javax.swing.JLabel();
        ComboSemester = new javax.swing.JComboBox<>();
        Department = new javax.swing.JLabel();
        ComboDepartment = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        txtStudentID = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        DateChooser = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Student's Result Sheet");
        setName("Student's Result Sheet"); // NOI18N
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Date");
        jLabel14.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Result Sheet", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel15.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("First");
        jLabel15.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel21.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Second");
        jLabel21.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel22.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("Third");
        jLabel22.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel23.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("Fourth");
        jLabel23.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel24.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("Fifth");
        jLabel24.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel25.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("Seventh");
        jLabel25.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel27.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("Sixth");
        jLabel27.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel28.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("CGPA");
        jLabel28.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRsltsecond.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltsecond.setText("0");
        txtRsltsecond.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltsecondActionPerformed(evt);
            }
        });

        txtRsltfourth.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltfourth.setText("0");
        txtRsltfourth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltfourthActionPerformed(evt);
            }
        });

        txtRsltcgpa.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltcgpa.setText("0");
        txtRsltcgpa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltcgpaActionPerformed(evt);
            }
        });

        txtRsltsixth.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltsixth.setText("0");
        txtRsltsixth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltsixthActionPerformed(evt);
            }
        });

        txtRsltfifth.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltfifth.setText("0");
        txtRsltfifth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltfifthActionPerformed(evt);
            }
        });

        txtRsltseventh.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltseventh.setText("0");
        txtRsltseventh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltseventhActionPerformed(evt);
            }
        });

        txtRsltthird.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltthird.setText("0");
        txtRsltthird.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltthirdActionPerformed(evt);
            }
        });

        txtRsltfirst.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltfirst.setText("0");
        txtRsltfirst.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltfirstActionPerformed(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("Total");
        jLabel30.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRslttotal.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRslttotal.setText("0");
        txtRslttotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRslttotalActionPerformed(evt);
            }
        });

        btnCalculation.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnCalculation.setText("Calculate");
        btnCalculation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculationActionPerformed(evt);
            }
        });

        jLabel26.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("Final");
        jLabel26.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRsltfinal.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtRsltfinal.setText("0");
        txtRsltfinal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRsltfinalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRsltfourth, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRsltfinal, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtRslttotal))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtRsltcgpa)))
                                .addGap(10, 10, 10)
                                .addComponent(btnCalculation)))
                        .addGap(15, 15, 15))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRsltfirst))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRsltsecond))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRsltthird, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtRsltseventh, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRsltsixth, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRsltfifth, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtRsltfirst))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21)
                            .addComponent(txtRsltsecond, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel22)
                            .addComponent(txtRsltthird, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(6, 6, 6))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(txtRsltfifth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtRsltsixth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtRsltseventh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRsltfourth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23)
                    .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtRsltfinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtRslttotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtRsltcgpa, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE)
                            .addComponent(jLabel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(btnCalculation)))
                .addContainerGap())
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Student Information", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel9.setText("Session");
        jLabel9.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboSession.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboSession.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Session" }));
        ComboSession.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboSessionActionPerformed(evt);
            }
        });

        Semester.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        Semester.setText("Semester");
        Semester.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboSemester.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Semester", "First Semester", "Second Semester", "Third Semester", "Fourth Semester", "Fifth Semester", "Sixth Semester", "Seventh Semester", "Final Semester" }));

        Department.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        Department.setText("Department");
        Department.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboDepartment.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department" }));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel8.setText("Student Name");
        jLabel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtStudentName.setEditable(false);
        txtStudentName.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtStudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentNameActionPerformed(evt);
            }
        });

        txtStudentID.setEditable(false);
        txtStudentID.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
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

        jLabel7.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel7.setText("Student ID");
        jLabel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Semester, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Department, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(ComboDepartment, 0, 168, Short.MAX_VALUE)
                        .addComponent(txtStudentName)
                        .addComponent(txtStudentID))
                    .addComponent(ComboSemester, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ComboSession, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(1, 11, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStudentID, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Department)
                    .addComponent(ComboDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Semester, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ComboSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(ComboSession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Action Pan", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 3, 18), new java.awt.Color(0, 204, 204))); // NOI18N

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

        btnRefresh.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnDelete.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnSearch.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        txtSearch.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        txtSearch.setToolTipText("Search By Student ID");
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

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUpdate)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRefresh)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete)
                    .addComponent(btnRefresh)
                    .addComponent(btnSearch)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        txtSearch.getAccessibleContext().setAccessibleName("");

        jLabel1.setBackground(new java.awt.Color(102, 255, 102));
        jLabel1.setFont(new java.awt.Font("Monotype Corsiva", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 204, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Student's Result Calculation");
        jLabel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 0, 51), 2, true));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(200, 200, 200)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(DateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(11, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtRsltsecondActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltsecondActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltsecondActionPerformed

    private void txtRsltfourthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltfourthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltfourthActionPerformed

    private void txtRsltcgpaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltcgpaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltcgpaActionPerformed

    private void txtRsltsixthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltsixthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltsixthActionPerformed

    private void txtRsltfifthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltfifthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltfifthActionPerformed

    private void txtRsltseventhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltseventhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltseventhActionPerformed

    private void txtRsltthirdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltthirdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltthirdActionPerformed

    private void txtRsltfirstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltfirstActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltfirstActionPerformed

    private void txtRslttotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRslttotalActionPerformed

    }//GEN-LAST:event_txtRslttotalActionPerformed

    private void txtStudentIDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtStudentIDKeyReleased
        //RollSelect

    }//GEN-LAST:event_txtStudentIDKeyReleased

    private void txtStudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentNameActionPerformed

    private void ComboSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboSessionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboSessionActionPerformed

    private void txtStudentIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentIDActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // save
        SaveResult();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // Update 
        UpdateResult();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // clear
        Refreshdata();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        DeleteData();
        Refreshdata();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // Advance Search
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        // AdvancedSearch
        AdvancedSearch();
        AdvancedSearchResult();
    }//GEN-LAST:event_txtSearchKeyReleased

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // SearchData
        SearchData();
        SearchResult();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnCalculationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculationActionPerformed
        // Result Calculation:
        ResultcalculationTotal();
    }//GEN-LAST:event_btnCalculationActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // Open Window In Center
        this.setLocationRelativeTo(null);
    }//GEN-LAST:event_formWindowOpened

    private void txtRsltfinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRsltfinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRsltfinalActionPerformed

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
            java.util.logging.Logger.getLogger(result.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(result.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(result.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(result.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new result().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboDepartment;
    private javax.swing.JComboBox<String> ComboSemester;
    private javax.swing.JComboBox<String> ComboSession;
    private com.toedter.calendar.JDateChooser DateChooser;
    private javax.swing.JLabel Department;
    private javax.swing.JLabel Semester;
    private javax.swing.JButton btnCalculation;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField txtRsltcgpa;
    private javax.swing.JTextField txtRsltfifth;
    private javax.swing.JTextField txtRsltfinal;
    private javax.swing.JTextField txtRsltfirst;
    private javax.swing.JTextField txtRsltfourth;
    private javax.swing.JTextField txtRsltsecond;
    private javax.swing.JTextField txtRsltseventh;
    private javax.swing.JTextField txtRsltsixth;
    private javax.swing.JTextField txtRsltthird;
    private javax.swing.JTextField txtRslttotal;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtStudentID;
    private javax.swing.JTextField txtStudentName;
    // End of variables declaration//GEN-END:variables
}
