/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Student;

import java.awt.HeadlessException;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import net.coobird.thumbnailator.Thumbnails;

public class StudentInfo extends javax.swing.JFrame {

    Connection DBCon;
    String gender, status;

    String FileName;
    byte[] PersonImage;
    private ImageIcon imagedata;

    Date now = new Date(); //….current date
    SimpleDateFormat SDF = new SimpleDateFormat("dd-MM-yyyy");

    public StudentInfo() {
        initComponents();
        try {
            DBCon = DBConnection.DatabaseConnection.methodDatabaseConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentInfo.class.getName()).log(Level.SEVERE, null, ex);
        }

        DepartmentName();
        SESSION();
        Probidhan();

        DateChooser.setDate(now);
    }

    public void SaveData() {

        java.sql.Date ChooseDate = new java.sql.Date(DateChooser.getDate().getTime());
        try {
            if ("".equals(txtStudentID.getText())) {
                JOptionPane.showMessageDialog(this, "Student ID is Missing...!!!!");
            } else if ("".equals(txtStudentName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Student Name");
            } else if ("".equals(txtFatherName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Father's Name");
            } else if ("".equals(txtMotherName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Mother's Name");
            } else if ("".equals(txtGuardianName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Guardian's Name");
            } else if ("".equals(txtAddress.getText())) {
                JOptionPane.showMessageDialog(this, "Type Prsent Address");
            } else if ("".equals(txtStudentCell.getText())) {
                JOptionPane.showMessageDialog(this, "Type Student Cell Number");
            } else if ("".equals(txtGuardianCell.getText())) {
                JOptionPane.showMessageDialog(this, "Type Guardian Cell Number");
            } else if ("Select Religion".equals(ComboReligion.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Religion");
            } else if ("Select Qualification".equals(ComboQualification.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Qualification");
            } else if ("Select Department".equals(ComboDept.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Department");
            } else if ("".equals(txtGpaSsc.getText())) {
                JOptionPane.showMessageDialog(this, "Type Grade Point");
            } else if ("".equals(txtReg.getText())) {
                JOptionPane.showMessageDialog(this, "Type Registration Number");
            } else if ("Select Probidhan".equals(ComboProbidhan.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Probidhan");
            } else if ("Select Department".equals(ComboDepartment.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Department");
            } else if ("Select Semester".equals(ComboSemester.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Semester");
            } else if ("Select Session".equals(ComboSession.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Session");
            } else {
                String sqlSTR = "INSERT INTO studentinfo(StudentID,StudentName,FatherName,MotherName,GuardianName,Address,StudentCell,GuardianCell,Gender,Religion,MaritalStatus,Qualification,DeptSSC,SscGpa,Roll,Registration,Probidhan,Department,Semester,Session,StudentPhoto,PhotoLocation,ChooseDate) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
                PS.setString(1, txtStudentID.getText());
                PS.setString(2, txtStudentName.getText());
                PS.setString(3, txtFatherName.getText());
                PS.setString(4, txtMotherName.getText());
                PS.setString(5, txtGuardianName.getText());
                PS.setString(6, txtAddress.getText());
                PS.setString(7, txtStudentCell.getText());
                PS.setString(8, txtGuardianCell.getText());
                PS.setString(9, gender);
                PS.setString(10, ComboReligion.getSelectedItem().toString());
                PS.setString(11, status);
                PS.setString(12, ComboQualification.getSelectedItem().toString());
                PS.setString(13, ComboDept.getSelectedItem().toString());
                PS.setString(14, txtGpaSsc.getText());
                PS.setString(15, txtRoll.getText());
                PS.setString(16, txtReg.getText());
                PS.setString(17, ComboProbidhan.getSelectedItem().toString());
                PS.setString(18, ComboDepartment.getSelectedItem().toString());
                PS.setString(19, ComboSemester.getSelectedItem().toString());
                PS.setString(20, ComboSession.getSelectedItem().toString());
                PS.setBytes(21, PersonImage);
                PS.setString(22, txtLocation.getText());
                PS.setDate(23, ChooseDate);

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
            String sqlSTR = "DELETE from studentinfo where StudentID =?";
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
            } else if ("".equals(txtStudentName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Student Name");
            } else if ("".equals(txtFatherName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Father's Name");
            } else if ("".equals(txtMotherName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Mother's Name");
            } else if ("".equals(txtGuardianName.getText())) {
                JOptionPane.showMessageDialog(this, "Type Guardian's Name");
            } else if ("".equals(txtAddress.getText())) {
                JOptionPane.showMessageDialog(this, "Type Prsent Address");
            } else if ("".equals(txtStudentCell.getText())) {
                JOptionPane.showMessageDialog(this, "Type Student Cell Number");
            } else if ("".equals(txtGuardianCell.getText())) {
                JOptionPane.showMessageDialog(this, "Type Guardian Cell Number");
            } else if ("Select Religion".equals(ComboReligion.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Religion");
            } else if ("Select Qualification".equals(ComboQualification.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Qualification");
            } else if ("Select Department".equals(ComboDept.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Department");
            } else if ("".equals(txtGpaSsc.getText())) {
                JOptionPane.showMessageDialog(this, "Type Grade Point");
            } else if ("".equals(txtReg.getText())) {
                JOptionPane.showMessageDialog(this, "Type Registration Number");
            } else if ("Select Probidhan".equals(ComboProbidhan.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Probidhan");
            } else if ("Select Department".equals(ComboDepartment.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Department");
            } else if ("Select Semester".equals(ComboSemester.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Semester");
            } else if ("Select Session".equals(ComboSession.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Select Session");
            } else {

                String sqlSTR = "UPDATE studentinfo SET StudentName = ?,FatherName = ?,MotherName = ?,GuardianName = ?,Address = ?,StudentCell = ?,GuardianCell = ?,Gender = ?,Religion = ?,MaritalStatus = ?,Qualification = ?,DeptSSC = ?,SscGpa = ?,Roll = ?,Registration = ?,Probidhan = ?,Department = ?,Semester = ?,Session = ?,StudentPhoto = ?,PhotoLocation = ?, ChooseDate = ? where StudentID = ?";
                PreparedStatement PS = DBCon.prepareStatement(sqlSTR);
                PS.setString(1, txtStudentName.getText());
                PS.setString(2, txtFatherName.getText());
                PS.setString(3, txtMotherName.getText());
                PS.setString(4, txtGuardianName.getText());
                PS.setString(5, txtAddress.getText());
                PS.setString(6, txtStudentCell.getText());
                PS.setString(7, txtGuardianCell.getText());
                PS.setString(8, gender);
                PS.setString(9, ComboReligion.getSelectedItem().toString());
                PS.setString(10, status);
                PS.setString(11, ComboQualification.getSelectedItem().toString());
                PS.setString(12, ComboDept.getSelectedItem().toString());
                PS.setString(13, txtGpaSsc.getText());
                PS.setString(14, txtRoll.getText());
                PS.setString(15, txtReg.getText());
                PS.setString(16, ComboProbidhan.getSelectedItem().toString());
                PS.setString(17, ComboDepartment.getSelectedItem().toString());
                PS.setString(18, ComboSemester.getSelectedItem().toString());
                PS.setString(19, ComboSession.getSelectedItem().toString());
                PS.setBytes(20, PersonImage);
                PS.setString(21, txtLocation.getText());
                //PS.setDate(16, AddDate); AddDate = CURDATE(),
                PS.setDate(22, ChooseDate);
                PS.setString(23, txtStudentID.getText());

                int i = PS.executeUpdate();

                if (i != 0) {
                    JOptionPane.showMessageDialog(this, "Data Updated Succesfully!!");
                } else {
                    JOptionPane.showMessageDialog(this, "Data Not Updated!!!");
                }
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

    public void Probidhan() {

        try {

            String SQLStr = "SELECT DISTINCT(Probidhan) AS Probidhan FROM probidhan";
            //  String SQLStr = "SELECT Department AS Dept FROM department";
            PreparedStatement PreSta = DBCon.prepareStatement(SQLStr);
            ResultSet resultQuery = PreSta.executeQuery();

            while (resultQuery.next()) {
                String probidhan = resultQuery.getString("Probidhan");
                ComboProbidhan.addItem(probidhan);
            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void Refreshdata() {

        lblPhoto.setIcon(null);
        txtStudentID.setText("");
        txtStudentName.setText("");

        txtFatherName.setText("");
        txtMotherName.setText("");
        txtGuardianName.setText("");
        txtAddress.setText("");
        txtStudentCell.setText("");
        txtGuardianCell.setText("");
        RadioMale.setSelected(false);
        RadioFemale.setSelected(false);
        RadioOthers.setSelected(false);
        ComboReligion.setSelectedItem("Select Religion");
        CheckBoxSingle.setSelected(false);
        CheckBoxMarried.setSelected(false);
        ComboQualification.setSelectedItem("Select Qualification");
        ComboDept.setSelectedItem("Select Department Of S.S.C");
        txtGpaSsc.setText("");
        txtRoll.setText("");
        txtReg.setText("");
        ComboDepartment.setSelectedItem("Select Department");
        ComboSemester.setSelectedItem("Select Semester");
        ComboSession.setSelectedItem("Select Session");
        ComboProbidhan.setSelectedItem("Select Providan");
        txtLocation.setText("");
        txtSearch.setText("");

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
                txtFatherName.setText(resultQuery.getString("FatherName"));
                txtMotherName.setText(resultQuery.getString("MotherName"));
                txtGuardianName.setText(resultQuery.getString("GuardianName"));
                txtAddress.setText(resultQuery.getString("Address"));
                txtStudentCell.setText(resultQuery.getString("StudentCell"));
                txtGuardianCell.setText(resultQuery.getString("GuardianCell"));
                ComboQualification.setSelectedItem(resultQuery.getString("Qualification"));
                ComboDept.setSelectedItem(resultQuery.getString("DeptSSC"));
                txtGpaSsc.setText(resultQuery.getString("SscGpa"));
                txtRoll.setText(resultQuery.getString("Roll"));
                txtReg.setText(resultQuery.getString("Registration"));
                ComboProbidhan.setSelectedItem("Providan");

                ComboSemester.setSelectedItem(resultQuery.getString("Semester"));
                ComboSession.setSelectedItem(resultQuery.getString("Session"));
                ComboProbidhan.setSelectedItem(resultQuery.getString("Probidhan"));
                ComboDepartment.setSelectedItem(resultQuery.getString("Department"));
                ComboReligion.setSelectedItem(resultQuery.getString("Religion"));

                if (!"Male".equals(resultQuery.getString("Gender"))) {
                    if ("Female".equals(resultQuery.getString("Gender"))) {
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
                } else {
                    gender = "Male";
                    RadioMale.setSelected(true);
                    RadioFemale.setSelected(false);
                    RadioOthers.setSelected(false);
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

                byte[] imaged = resultQuery.getBytes("StudentPhoto");
                imagedata = new ImageIcon(imaged);
                lblPhoto.setIcon(imagedata);
                txtLocation.setText(resultQuery.getString("PhotoLocation"));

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
                txtFatherName.setText(resultQuery.getString("FatherName"));
                txtMotherName.setText(resultQuery.getString("MotherName"));
                txtGuardianName.setText(resultQuery.getString("GuardianName"));
                txtAddress.setText(resultQuery.getString("Address"));
                txtStudentCell.setText(resultQuery.getString("StudentCell"));
                txtGuardianCell.setText(resultQuery.getString("GuardianCell"));
                ComboQualification.setSelectedItem(resultQuery.getString("Qualification"));
                ComboDept.setSelectedItem(resultQuery.getString("DeptSSC"));
                txtGpaSsc.setText(resultQuery.getString("SscGpa"));
                txtRoll.setText(resultQuery.getString("Roll"));
                txtReg.setText(resultQuery.getString("Registration"));
                ComboProbidhan.setSelectedItem("Providan");

                ComboSemester.setSelectedItem(resultQuery.getString("Semester"));
                ComboSession.setSelectedItem(resultQuery.getString("Session"));
                ComboProbidhan.setSelectedItem(resultQuery.getString("Probidhan"));
                ComboDepartment.setSelectedItem(resultQuery.getString("Department"));
                ComboReligion.setSelectedItem(resultQuery.getString("Religion"));

                if (!"Male".equals(resultQuery.getString("Gender"))) {
                    if ("Female".equals(resultQuery.getString("Gender"))) {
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
                } else {
                    gender = "Male";
                    RadioMale.setSelected(true);
                    RadioFemale.setSelected(false);
                    RadioOthers.setSelected(false);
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

                byte[] imaged = resultQuery.getBytes("StudentPhoto");
                imagedata = new ImageIcon(imaged);
                lblPhoto.setIcon(imagedata);
                txtLocation.setText(resultQuery.getString("PhotoLocation"));

            }

        } catch (SQLException e) {
            System.out.println("Search Error:" + e);
        }

    }

    public void RollSelect() {
        String StuID = txtStudentID.getText();
        txtRoll.setText(StuID);
    }

    public void GuardineSelect() {

        String FN = txtFatherName.getText();
        String MN = txtMotherName.getText();

        if ("F".equals(txtGuardianName.getText())) {
            txtGuardianName.setText(FN);
        } else if ("M".equals(txtGuardianName.getText())) {
            txtGuardianName.setText(MN);
        } else {
            JOptionPane.showMessageDialog(this, "Type Guardian Name");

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
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        Department = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        txtFatherName = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtMotherName = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtRoll = new javax.swing.JTextField();
        txtReg = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        ComboReligion = new javax.swing.JComboBox<>();
        ComboDepartment = new javax.swing.JComboBox<>();
        ComboSession = new javax.swing.JComboBox<>();
        CheckBoxMarried = new javax.swing.JCheckBox();
        CheckBoxSingle = new javax.swing.JCheckBox();
        RadioMale = new javax.swing.JRadioButton();
        RadioFemale = new javax.swing.JRadioButton();
        RadioOthers = new javax.swing.JRadioButton();
        Semester = new javax.swing.JLabel();
        ComboSemester = new javax.swing.JComboBox<>();
        txtStudentID = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        txtStudentCell = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        txtGuardianCell = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtGuardianName = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtGpaSsc = new javax.swing.JTextField();
        ComboQualification = new javax.swing.JComboBox<>();
        ComboDept = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAddress = new javax.swing.JTextArea();
        jLabel14 = new javax.swing.JLabel();
        ComboProbidhan = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        lblPhoto = new javax.swing.JLabel();
        txtLocation = new javax.swing.JTextField();
        btnPhoto = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, null, null, null, new java.awt.Font("Times New Roman", 3, 18), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel7.setText("Student ID");
        jLabel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel8.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel8.setText("Student Name");
        jLabel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        Department.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        Department.setText("Department");
        Department.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel9.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel9.setText("Session");
        jLabel9.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtStudentName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        txtFatherName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtFatherName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFatherNameActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel10.setText("Address");
        jLabel10.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel11.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel11.setText("Father's Name");
        jLabel11.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel12.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel12.setText("Mother's Name");
        jLabel12.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtMotherName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel13.setText("Roll");
        jLabel13.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel16.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel16.setText("Registration");
        jLabel16.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtRoll.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtRoll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRollActionPerformed(evt);
            }
        });

        txtReg.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        jLabel17.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel17.setText("Gender");
        jLabel17.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel18.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel18.setText("Religion");
        jLabel18.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel19.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel19.setText("Marital Status");
        jLabel19.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboReligion.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboReligion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Religion", "Muslim", "Hindu", "Others" }));
        ComboReligion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboReligionActionPerformed(evt);
            }
        });

        ComboDepartment.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department" }));

        ComboSession.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboSession.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Session" }));
        ComboSession.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboSessionActionPerformed(evt);
            }
        });

        CheckBoxMarried.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        CheckBoxMarried.setText("Married");
        CheckBoxMarried.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxMarriedActionPerformed(evt);
            }
        });

        CheckBoxSingle.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        CheckBoxSingle.setText("Single");
        CheckBoxSingle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxSingleActionPerformed(evt);
            }
        });

        RadioMale.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        RadioMale.setText("Male");
        RadioMale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RadioMaleActionPerformed(evt);
            }
        });

        RadioFemale.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        RadioFemale.setText("Female");
        RadioFemale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RadioFemaleActionPerformed(evt);
            }
        });

        RadioOthers.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        RadioOthers.setText("Others");
        RadioOthers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RadioOthersActionPerformed(evt);
            }
        });

        Semester.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        Semester.setText("Semester");
        Semester.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboSemester.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Semester", "First Semester", "Second Semester", "Third Semester", "Fourth Semester", "Fifth Semester", "Sixth Semester", "Seventh Semester", "Final Semester" }));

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

        jLabel31.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel31.setText("Student Cell No");
        jLabel31.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtStudentCell.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtStudentCell.setText("+880");
        txtStudentCell.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentCellActionPerformed(evt);
            }
        });

        jLabel32.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel32.setText("Guardian Cell No");
        jLabel32.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtGuardianCell.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtGuardianCell.setText("+880");
        txtGuardianCell.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGuardianCellActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel20.setText("Guardian's Name");
        jLabel20.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtGuardianName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtGuardianName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGuardianNameActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel15.setText("Pribidhan");
        jLabel15.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, null, null, null, new java.awt.Font("Times New Roman", 3, 14), new java.awt.Color(0, 204, 204))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Qualification");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Department");

        jLabel3.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Gread Point");

        txtGpaSsc.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        ComboQualification.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboQualification.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Qualification", "S.S.C.", "H.S.C.", "Honers", "Degree" }));

        ComboDept.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboDept.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department", "Science", "Humanities", "Business Studies" }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtGpaSsc)
                    .addComponent(ComboDept, 0, 148, Short.MAX_VALUE)
                    .addComponent(ComboQualification, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ComboQualification, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ComboDept, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtGpaSsc))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        txtAddress.setColumns(20);
        txtAddress.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtAddress.setRows(5);
        jScrollPane1.setViewportView(txtAddress);

        jLabel14.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Date");
        jLabel14.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        ComboProbidhan.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        ComboProbidhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Probidhan" }));
        ComboProbidhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboProbidhanActionPerformed(evt);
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
                        .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(RadioMale, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(RadioFemale, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(RadioOthers, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtGuardianName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
                            .addComponent(txtStudentName, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFatherName, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMotherName, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtStudentID, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CheckBoxSingle, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(CheckBoxMarried, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtGuardianCell, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtStudentCell, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(4, 4, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(157, 157, 157))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(Semester, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE)
                                .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE)
                                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Department, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ComboProbidhan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ComboSemester, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ComboDepartment, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtRoll)
                            .addComponent(ComboSession, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ComboReligion, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtReg))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtStudentID, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFatherName, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtMotherName, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtGuardianName, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(1, 1, 1))))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtStudentCell, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtGuardianCell, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(RadioMale)
                            .addComponent(RadioFemale)
                            .addComponent(RadioOthers))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CheckBoxSingle)
                            .addComponent(CheckBoxMarried))
                        .addGap(5, 5, 5))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboReligion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRoll, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtReg, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboProbidhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Department, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Semester, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(5, 5, 5)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboSession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Monotype Corsiva", 3, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 204, 204));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Student Management System");
        jLabel4.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(153, 153, 255)));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, null, null, null, new java.awt.Font("Times New Roman", 3, 18), new java.awt.Color(0, 204, 204))); // NOI18N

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

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(btnSave)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUpdate)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDelete)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRefresh)
                .addGap(17, 17, 17))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, null, null, null, new java.awt.Font("Times New Roman", 3, 18), new java.awt.Color(0, 204, 204))); // NOI18N

        lblPhoto.setFont(new java.awt.Font("Times New Roman", 3, 12)); // NOI18N
        lblPhoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPhoto.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtLocation.setEditable(false);
        txtLocation.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        btnPhoto.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnPhoto.setText("Browse");
        btnPhoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhotoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtLocation)
                .addContainerGap())
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(lblPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 71, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addComponent(btnPhoto)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(lblPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnPhoto))
        );

        txtLocation.getAccessibleContext().setAccessibleDescription("");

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

        btnSearch.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch))
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSearch))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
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
//        SaveResult();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // clear
        Refreshdata();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        UpdateData();

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed

        int input = JOptionPane.showConfirmDialog(null, "Do you want to delete this?", "Clear", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (input == 0) {
            DeleteData();
            Refreshdata();
        }else{
            
        }


    }//GEN-LAST:event_btnDeleteActionPerformed


    private void RadioOthersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RadioOthersActionPerformed
        // others
        if (RadioOthers.isSelected()) {
            gender = "Others";
            RadioMale.setSelected(false);
            RadioFemale.setSelected(false);
            RadioOthers.setSelected(true);
        }
    }//GEN-LAST:event_RadioOthersActionPerformed

    private void RadioFemaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RadioFemaleActionPerformed
        // female
        if (RadioFemale.isSelected()) {
            gender = "Female";
            RadioMale.setSelected(false);
            RadioFemale.setSelected(true);
            RadioOthers.setSelected(false);
        }
    }//GEN-LAST:event_RadioFemaleActionPerformed

    private void RadioMaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RadioMaleActionPerformed
        // male
        if (RadioMale.isSelected()) {
            gender = "Male";
            RadioMale.setSelected(true);
            RadioFemale.setSelected(false);
            RadioOthers.setSelected(false);
        }
    }//GEN-LAST:event_RadioMaleActionPerformed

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

    private void ComboSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboSessionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboSessionActionPerformed

    private void ComboReligionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboReligionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboReligionActionPerformed

    private void txtRollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRollActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRollActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // SearchData
        SearchData();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // Advance Search

    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtFatherNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFatherNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFatherNameActionPerformed


    private void btnPhotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhotoActionPerformed
        // Add Photo

        try {
            JFileChooser chooser = new JFileChooser();
            chooser.showOpenDialog(this);
            File f = chooser.getSelectedFile();
            FileName = f.getAbsolutePath();
            txtLocation.setText(FileName);

            File imgFile = new File(FileName);
            BufferedImage bufferedImage = ImageIO.read(imgFile);
            BufferedImage thumbnail = Thumbnails.of(bufferedImage).size(139, 138).asBufferedImage();

            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ImageIO.write(thumbnail, "jpg", bos);
            ByteArrayInputStream is = new ByteArrayInputStream(bos.toByteArray());
            byte[] buf = new byte[1024];
            for (int readNum; (readNum = is.read(buf)) != -1;) {
                bos.write(buf, 0, readNum);
                System.out.println("Read " + readNum + " bytes");
            }
            PersonImage = bos.toByteArray();

            ImageIcon icon = new ImageIcon(thumbnail);
            lblPhoto.setIcon(icon);

        } catch (IOException ex) {
            Logger.getLogger(StudentInfo.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnPhotoActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        // AdvancedSearch
        AdvancedSearch();
    }//GEN-LAST:event_txtSearchKeyReleased

    private void txtStudentCellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentCellActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentCellActionPerformed

    private void txtGuardianCellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGuardianCellActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtGuardianCellActionPerformed

    private void txtStudentIDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtStudentIDKeyReleased
        //RollSelect
        RollSelect();

    }//GEN-LAST:event_txtStudentIDKeyReleased

    private void ComboProbidhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboProbidhanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboProbidhanActionPerformed

    private void txtStudentIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentIDActionPerformed

    private void txtGuardianNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGuardianNameActionPerformed
        // GuardineSelect
        GuardineSelect();
    }//GEN-LAST:event_txtGuardianNameActionPerformed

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
    private javax.swing.JComboBox<String> ComboDepartment;
    private javax.swing.JComboBox<String> ComboDept;
    private javax.swing.JComboBox<String> ComboProbidhan;
    private javax.swing.JComboBox<String> ComboQualification;
    private javax.swing.JComboBox<String> ComboReligion;
    private javax.swing.JComboBox<String> ComboSemester;
    private javax.swing.JComboBox<String> ComboSession;
    private javax.swing.JLabel Department;
    private javax.swing.JRadioButton RadioFemale;
    private javax.swing.JRadioButton RadioMale;
    private javax.swing.JRadioButton RadioOthers;
    private javax.swing.JLabel Semester;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnPhoto;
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
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblPhoto;
    private javax.swing.JTextArea txtAddress;
    private javax.swing.JTextField txtFatherName;
    private javax.swing.JTextField txtGpaSsc;
    private javax.swing.JTextField txtGuardianCell;
    private javax.swing.JTextField txtGuardianName;
    private javax.swing.JTextField txtLocation;
    private javax.swing.JTextField txtMotherName;
    private javax.swing.JTextField txtReg;
    private javax.swing.JTextField txtRoll;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtStudentCell;
    private javax.swing.JTextField txtStudentID;
    private javax.swing.JTextField txtStudentName;
    // End of variables declaration//GEN-END:variables
}
