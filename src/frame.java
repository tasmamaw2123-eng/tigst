import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
public class  frame extends javax.swing.JFrame {
    public static String loggedInUser = "";
   private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frame.class.getName());
//public static CardLayout cl = new CardLayout();
public static java.awt.CardLayout cl = new java.awt.CardLayout();
//public static frame3 mainPanel = new frame3(); // ፓናሎቹ የሚጨመሩበት 
    public frame() {
        initComponents();
          mainpan.setBounds(10, 30, 1000, 1000);
          mainpan.setLayout(cl);
          mainpan.add(new homep(cl,mainpan),"homep");
          mainpan.add(new login(cl,mainpan ),"login") ;
          mainpan.add(new homepe(),"homepe");
          mainpan.add(new votepan(), "votepan");
          mainpan.add(new signup(),  "signup");
          mainpan.add(new depselect(), "depselect");
          cl.show(mainpan,"homep");
          mainpan.add(new view(cl,mainpan), "view");
              mainpan.add(new votepage(), "votepage");
          mainpan.add(new adminbord(cl , mainpan ), "adminbord");
          mainpan.add(new result(cl , mainpan), "result");
          cl.show(mainpan,  "homep");
          //cl.show(mainpan,  "login");
         //cl.show(mainpan, "signup");
         //JOptionPane.showMessageDialog(null, "ተነክቷል!");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu9 = new javax.swing.JMenu();
        mainpan = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        jMenu10 = new javax.swing.JMenu();

        jMenu9.setText("jMenu9");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainpan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 102, 255), 6));
        mainpan.setLayout(new java.awt.CardLayout());

        jMenu2.setText("home");
        jMenu2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                homep(evt);
                result(evt);
            }
        });
        jMenuBar1.add(jMenu2);

        jMenu10.setText("About");
        jMenu10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                votepage(evt);
            }
        });
        jMenuBar1.add(jMenu10);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainpan, javax.swing.GroupLayout.PREFERRED_SIZE, 901, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(mainpan, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void homep(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homep
        CardLayout cl = (CardLayout) mainpan.getLayout();
        cl.show(mainpan, "homep"); // show home first
    }//GEN-LAST:event_homep

    private void result(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_result

    }//GEN-LAST:event_result

    private void votepage(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_votepage
     cl.show(mainpan, "votepage");
    }//GEN-LAST:event_votepage

    public static void main(String args[]) {    
    java.awt.EventQueue.invokeLater(() -> new frame().setVisible(true));
          try {
            Connection  conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/voiter", "root","");
            System.out .println("database secssfully"); 
           // String  sql = "create table stuuvot (id int,fname varchar(33),lname varchar(22),sex varchar(11),age int)";
            //Statement stm=conn.createStatement();
            //stm.executeUpdate(sql);
                  }
                  catch (SQLException ex) {
       // System.getLogger( tigst.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                  }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu10;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu9;
    private javax.swing.JMenuBar jMenuBar1;
    public static javax.swing.JPanel mainpan;
    // End of variables declaration//GEN-END:variables
}
