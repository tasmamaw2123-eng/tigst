import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
public class depselect extends javax.swing.JPanel {
    public depselect() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        soft = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        soft1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        soft2 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        select = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 255, 255));
        setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 255), 10));
        setName("depselect"); // NOI18N

        jLabel1.setBackground(new java.awt.Color(51, 51, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Department Selection Page");

        soft.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        soft.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Software Engineering", "", "Computer Science", "", "Information Technology", "", "Electrical Engineering", "", "Mechanical Engineering" }));
        soft.addActionListener(this::softActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("preferances1:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("preferances2:");

        soft1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        soft1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Agribusiness Management", " ", "Agro-Economics", " ", "Animal Science", " ", "Plant Science", " ", "Natural Resource Management", " " }));
        soft1.addActionListener(this::soft1ActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("preferances3:");

        soft2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        soft2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Biology", " ", "Chemistry", " ", "Physics", " ", "Mathematics", " ", "Statistics" }));
        soft2.addActionListener(this::soft2ActionPerformed);

        jButton1.setBackground(new java.awt.Color(153, 255, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setText("submit");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("BACK TO HOME");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        select.addActionListener(this::selectActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("select");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(145, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jButton2)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(soft1, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(soft2, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(select, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(soft, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(soft, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(soft1, javax.swing.GroupLayout.DEFAULT_SIZE, 55, Short.MAX_VALUE))
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(soft2, javax.swing.GroupLayout.DEFAULT_SIZE, 57, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(select, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addGap(35, 35, 35))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                            
  
                                        
    Connection conn = null;
    PreparedStatement pstmt = null;

    try {
        // 1. ሎጊን ያደረገውን ተማሪ ስም ከስታቲክ ተለዋዋጭ መውሰድ
        String studentName = frame.loggedInUser; 
        if (studentName == null || studentName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "please select selected");
            return;
        }

        // 2. ከኮምቦ ቦክሶች የተመረጡትን መረጃዎች ማንበብ
        String software  = (String) soft.getSelectedItem();
        String software1 = (String) soft1.getSelectedItem();
        String software2 = (String) soft2.getSelectedItem();
        
        String dep_name = "Computer Science"; // Default መነሻ

        // በ .equals() የትኛው ዲፓርትመንት እንደተመረጠ በትክክል መለየት
        if (software != null && software.equals("Software Engineering")) {
            dep_name = "Software Engineering";
        } else if (software != null && software.equals("Computer Science")) {
            dep_name = "Computer Science";
        } else if (software != null && software.equals("Information Technology")) {
            dep_name = "Information Technology";
        } else if (software1 != null && software1.equals("Agribusiness Management")) {
            dep_name = "Agribusiness Management";
        } else if (software1 != null && software1.equals("Agro-Economics")) {
            dep_name = "Agro-Economics";
        } else if (software1 != null && software1.equals("Animal Science")) {
            dep_name = "Animal Science";
        } else if (software1 != null && software1.equals("Plant Science")) {
            dep_name = "Plant Science";
        } else if (software1 != null && software1.equals("Natural Resource Management")) {
            dep_name = "Natural Resource Management";
        } else if (software2 != null && software2.equals("Biology")) { 
            dep_name = "Biology";
        } else if (software2 != null && software2.equals("Chemistry")) {
            dep_name = "Chemistry";
        } else if (software2 != null && software2.equals("Physics")) {
            dep_name = "Physics";
        } else if (software2 != null && software2.equals("Mathematics")) {
            dep_name = "Mathematics";
        } else if (software2 != null && software2.equals("Statistics")) {
            dep_name = "Statistics";
        }

        // 3. ዳታቤዝ ማገናኘት እና መረጃ ማስቀመጥ
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/voiter", "root", "");
        String sql = "INSERT INTO depart (stud_name, dep_name) VALUES (?, ?)";
        pstmt = conn.prepareStatement(sql);

        pstmt.setString(1, studentName);     
        pstmt.setString(2, dep_name); 
        
        int rowsInserted = pstmt.executeUpdate();
        if (rowsInserted > 0) {
            JOptionPane.showMessageDialog(this, "የመረጥሽው ዲፓርትመንት በስኬት ተመዝግቧል!");
            
            // 4. 🔥 ወሳኙ አዲስ ክፍል፦ ወደ ሪሰልት ገጽ ከመቀየሩ በፊት መረጃውን ማሻገር
            java.awt.Container parent = this.getParent();
            if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
                java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
                
                // በ CardLayout ውስጥ ያሉትን ፓነሎች በሙሉ አንድ በአንድ መፈለግ
                for (java.awt.Component comp : parent.getComponents()) {
                    // የክላስሽ ስም በትናንሽ ፊደል 'result' መሆኑን ያረጋግጣል
                    if (comp instanceof result) { 
                        result resultPageObject = (result) comp;
                        
                        // ባለፈው በ result.java ላይ የፈጠርነውን displaySelection ዘዴ እዚህ ጋ እንጠራዋለን!
                        resultPageObject.displaySelection(studentName, dep_name); 
                        break;
                    }
                }
                
                // ወደ "result" ገጽ መቀየር
                cl.show(parent, "result");
                parent.revalidate();
                parent.repaint();
            }
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        e.printStackTrace();
    } finally {
        try {
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    

    }//GEN-LAST:event_jButton1ActionPerformed

    private void softActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_softActionPerformed
  
    // 1. የተመረጠውን ዲፓርትመንት ስም ከ ComboBox ማግኘት
    String selectedDept = soft.getSelectedItem().toString();
    String duration;

    // 2. እንደ ዲፓርትመንቱ ዓይነት የዓመት ገደብ መወሰን
    if (selectedDept.equals("Software Engineering")) {
        duration = "5 Years";
    } 
    else{
        duration = "4 Years";
    }
    String message = "Department: " + selectedDept + "\nDuration: " + duration;
    JOptionPane.showMessageDialog(null, message, "Department Info", JOptionPane.INFORMATION_MESSAGE);
    select.setText(selectedDept + " - " + duration);

    }//GEN-LAST:event_softActionPerformed

    private void selectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectActionPerformed
       
    }//GEN-LAST:event_selectActionPerformed

    private void soft1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_soft1ActionPerformed
    String selectedDept = soft1.getSelectedItem().toString();
    String duration = selectedDept.equals("Agribusiness Management") ? "5 Years" : "4 Years";
    JOptionPane.showMessageDialog(null, "Selected: " + selectedDept + "\nDuration: " + duration);
    select.setText(selectedDept + " - " + duration);

    }//GEN-LAST:event_soft1ActionPerformed

    private void soft2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_soft2ActionPerformed
    String selectedDept = soft2.getSelectedItem().toString();
    String duration = selectedDept.equals("Biology") ? "5 Years" : "4 Years";

    JOptionPane.showMessageDialog(null, "Selected: " + selectedDept + "\nDuration: " + duration);

   select.setText(selectedDept + " - " + duration);
    }//GEN-LAST:event_soft2ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
         try{ frame.cl.show(frame.mainpan, "homepe");
        frame.mainpan.revalidate();
        frame.mainpan.repaint();
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error switching page: " + e.getMessage());}
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField select;
    private javax.swing.JComboBox<String> soft;
    private javax.swing.JComboBox<String> soft1;
    private javax.swing.JComboBox<String> soft2;
    // End of variables declaration//GEN-END:variables
}
