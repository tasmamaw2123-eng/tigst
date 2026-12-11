import java.sql.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.awt.CardLayout;
public class login extends javax.swing.JPanel {
    javax.swing.JPanel panle;
    CardLayout c;
    public login(CardLayout c,javax.swing.JPanel panle) {
        this.c=c;
        this.panle=panle;
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        com1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        gg = new javax.swing.JLabel();
        user1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        pass1 = new javax.swing.JPasswordField();
        login = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        signup = new java.awt.Button();

        com1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        com1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "student", "adimin" }));
        com1.addActionListener(this::com1ActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("role:");

        setBackground(new java.awt.Color(204, 204, 204));
        setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 153), 10));
        setName("login"); // NOI18N

        jLabel4.setBackground(new java.awt.Color(204, 255, 204));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(153, 153, 0));
        jLabel4.setText("Department Voting System");

        gg.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        gg.setText("username:");

        user1.addActionListener(this::user1ActionPerformed);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("password:");

        pass1.addActionListener(this::pass1ActionPerformed);

        login.setBackground(new java.awt.Color(51, 51, 255));
        login.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        login.setText("login");
        login.addActionListener(this::loginActionPerformed);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Login Form");

        jDesktopPane1.setLayout(new java.awt.CardLayout());

        signup.setActionCommand("signup");
        signup.setBackground(new java.awt.Color(51, 255, 0));
        signup.setLabel("signup");
        signup.addActionListener(this::signupActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(gg)
                                    .addComponent(jLabel6)))
                            .addComponent(signup, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(login, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(user1, javax.swing.GroupLayout.DEFAULT_SIZE, 128, Short.MAX_VALUE)
                                .addComponent(pass1))))
                    .addComponent(jDesktopPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(gg))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(user1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel6))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(pass1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(117, 117, 117)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(signup, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(login, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDesktopPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void user1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_user1ActionPerformed

    }//GEN-LAST:event_user1ActionPerformed

    private void pass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pass1ActionPerformed

    }//GEN-LAST:event_pass1ActionPerformed

    private void com1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_com1ActionPerformed

    }//GEN-LAST:event_com1ActionPerformed

    private void loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginActionPerformed
    String user = user1.getText();
   // char[] ን ወደ String ይቀይረዋል
    String pass = String.valueOf(pass1.getPassword());
    String role = com1.getSelectedItem().toString(); // ከኮምቦ ቦክሱ የተመረጠው ሚና

    
//    
//    String user = user1.getText(); 
//    String pass = new String(pass1.getPassword()); 
//    String role = com1.getSelectedItem().toString(); 

    if(user.isEmpty() || pass.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please fill all fields!");
        return;
    }

    
        // 1. Connection
      try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/voiter", "root", "");
            String sql = "SELECT * FROM stude WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, user);
            pst.setString(2, pass);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String roe =rs.getString("role");
                
                if ("admin".equals(roe)) {
                    JOptionPane.showMessageDialog(null, "Login Admin Success!");
                    // 📌 ገጹን ወደ adminbord ለመቀየር
                    c.show(panle, "adminbord"); 
                } 
              
        else if ("student".equals(roe) || "student".equalsIgnoreCase(roe)) {
            JOptionPane.showMessageDialog(null, "Login Student Success!");
            String name=rs.getString("username");
            // 🔥 ወሳኝ ማስተካከያ፦ የተማሪውን ስም በስታቲክ ተለዋዋጩ ላይ እናስቀምጣለን
            frame.loggedInUser = name; 
            // ለሆም ፔጁ ስሙን ማጋራት
            for (java.awt.Component comp : panle.getComponents()) {
                if (comp instanceof homepe) { 
                    homepe homePageObject = (homepe) comp;
                    homePageObject.setStudentName(name); 
                    break;
                
            }
            }
           c.show(panle, "homepe");
                // ገጹን አድሶ እንዲያሳይ (Refresh)
               panle.revalidate();
                panle.repaint();

            } else {
                JOptionPane.showMessageDialog(null, "የተሳሳተ መረጃ! እባክህ እንደገና ሞክር።");
            }

            conn.close();
        }
      }  
            catch (SQLException e) {

    JOptionPane.showMessageDialog(this,
            "Database connection failed!\n" + e.getMessage());
}
      catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
      
 
        
    
    
    
    }//GEN-LAST:event_loginActionPerformed

    private void signupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupActionPerformed

    // 1. የፓነሉን ወላጅ (Main Panel) ማግኘት
    java.awt.Container parent = this.getParent();
    
    // 1. የወላጅ ፓነሉን (Main Panel) ማግኘት
    //java.awt.Container parent = this.getParent();
    
    // 2. CardLayout በመጠቀም ወደ "signup" መቀየር
    if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
        java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
        
        // እዚህ ጋር "signup" የሚለው በዲዛይን የሰጠኸው Card Name መሆኑን አረጋግጥ
        cl.show(parent, "signup"); 
        // ገጹን ማደስ
        parent.revalidate();
        parent.repaint();
    }

    


    

    }//GEN-LAST:event_signupActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JComboBox<String> com1;
    private javax.swing.JLabel gg;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JButton login;
    private javax.swing.JPasswordField pass1;
    public java.awt.Button signup;
    private javax.swing.JTextField user1;
    // End of variables declaration//GEN-END:variables
}
