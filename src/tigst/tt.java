
package tigst;


public class tt extends javax.swing.JFrame {
   String history="";
   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(tt.class.getName());

 
    public tt() {
        initComponents();
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jbtndiv = new javax.swing.JButton();
        jbtn1 = new javax.swing.JButton();
        jbtn9 = new javax.swing.JButton();
        jbtn2 = new javax.swing.JButton();
        jbtn6 = new javax.swing.JButton();
        jbtnplu = new javax.swing.JButton();
        jbtn7 = new javax.swing.JButton();
        jbtn5 = new javax.swing.JButton();
        jbtnba = new javax.swing.JButton();
        jbtnmsub = new javax.swing.JButton();
        jbtnc = new javax.swing.JButton();
        jbtn3 = new javax.swing.JButton();
        jbtnmul = new javax.swing.JButton();
        jbtnd = new javax.swing.JButton();
        jbtnx = new javax.swing.JButton();
        jbtnneg = new javax.swing.JButton();
        jbtn4 = new javax.swing.JButton();
        jbtn0 = new javax.swing.JButton();
        jbtn8 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txtDisplay = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jbtndiv.setBackground(new java.awt.Color(0, 204, 204));
        jbtndiv.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtndiv.setText("/");
        jbtndiv.addActionListener(this::jbtndivActionPerformed);

        jbtn1.setBackground(new java.awt.Color(204, 204, 255));
        jbtn1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn1.setText("1");
        jbtn1.addActionListener(this::jbtn1ActionPerformed);

        jbtn9.setBackground(new java.awt.Color(204, 204, 255));
        jbtn9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn9.setText("9");
        jbtn9.addActionListener(this::jbtn9ActionPerformed);

        jbtn2.setBackground(new java.awt.Color(204, 204, 255));
        jbtn2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn2.setText("2");
        jbtn2.addActionListener(this::jbtn2ActionPerformed);

        jbtn6.setBackground(new java.awt.Color(204, 204, 255));
        jbtn6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn6.setText("6");
        jbtn6.addActionListener(this::jbtn6ActionPerformed);

        jbtnplu.setBackground(new java.awt.Color(255, 153, 153));
        jbtnplu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnplu.setText("+");
        jbtnplu.addActionListener(this::jbtnpluActionPerformed);

        jbtn7.setBackground(new java.awt.Color(204, 204, 255));
        jbtn7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn7.setText("7");
        jbtn7.addActionListener(this::jbtn7ActionPerformed);

        jbtn5.setBackground(new java.awt.Color(204, 204, 255));
        jbtn5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn5.setText("5");
        jbtn5.addActionListener(this::jbtn5ActionPerformed);

        jbtnba.setBackground(new java.awt.Color(204, 255, 255));
        jbtnba.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnba.setForeground(new java.awt.Color(0, 51, 153));
        jbtnba.setText("CE");
        jbtnba.addActionListener(this::jbtnbaActionPerformed);

        jbtnmsub.setBackground(new java.awt.Color(102, 255, 204));
        jbtnmsub.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnmsub.setText("-");
        jbtnmsub.addActionListener(this::jbtnmsubActionPerformed);

        jbtnc.setBackground(new java.awt.Color(255, 153, 255));
        jbtnc.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnc.setText("c");
        jbtnc.addActionListener(this::jbtncActionPerformed);

        jbtn3.setBackground(new java.awt.Color(204, 204, 255));
        jbtn3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn3.setText("3");
        jbtn3.addActionListener(this::jbtn3ActionPerformed);

        jbtnmul.setBackground(new java.awt.Color(204, 255, 153));
        jbtnmul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnmul.setText("*");
        jbtnmul.addActionListener(this::jbtnmulActionPerformed);

        jbtnd.setBackground(new java.awt.Color(255, 255, 204));
        jbtnd.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnd.setText(".");
        jbtnd.addActionListener(this::jbtndActionPerformed);

        jbtnx.setBackground(new java.awt.Color(0, 153, 153));
        jbtnx.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnx.setText("x");
        jbtnx.addActionListener(this::jbtnxActionPerformed);

        jbtnneg.setBackground(new java.awt.Color(255, 255, 204));
        jbtnneg.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtnneg.setText("(-)");
        jbtnneg.addActionListener(this::jbtnnegActionPerformed);

        jbtn4.setBackground(new java.awt.Color(204, 204, 255));
        jbtn4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn4.setText("4");
        jbtn4.addActionListener(this::jbtn4ActionPerformed);

        jbtn0.setBackground(new java.awt.Color(255, 255, 204));
        jbtn0.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn0.setText("0");
        jbtn0.addActionListener(this::jbtn0ActionPerformed);

        jbtn8.setBackground(new java.awt.Color(204, 204, 255));
        jbtn8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbtn8.setText("8");
        jbtn8.addActionListener(this::jbtn8ActionPerformed);

        jButton17.setBackground(new java.awt.Color(204, 102, 0));
        jButton17.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton17.setText("=");
        jButton17.addActionListener(this::jButton17ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 255, 204));
        jLabel2.setText("SIMPLE CALCULATORE");

        txtDisplay.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtDisplay.addActionListener(this::txtDisplayActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jbtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtn8, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtn9, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtndiv, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jbtn7, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(12, 12, 12)
                            .addComponent(jbtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(12, 12, 12)
                            .addComponent(jbtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtnmsub, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jbtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtnplu, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jbtnneg, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(12, 12, 12)
                            .addComponent(jbtn0, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(12, 12, 12)
                            .addComponent(jbtnd, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jButton17, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jbtnba, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtnc, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtnx, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jbtnmul, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(txtDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtnba, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnc, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnx, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnmul, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtn8, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtn9, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtndiv, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtn7, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnmsub, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnplu, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtn0, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnneg, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbtnd, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton17, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtndivActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtndivActionPerformed
        String current = txtDisplay.getText();
        // ምልክቱ ከመታየቱ በፊት ስክሪኑ ባዶ አለመሆኑን እርግጠኛ እንሁን
        if(!current.isEmpty()) {
            txtDisplay.setText(current + " / ");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jbtndivActionPerformed

    private void jbtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn1ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "1");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn1ActionPerformed

    private void jbtn9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn9ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "9");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn9ActionPerformed

    private void jbtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn2ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "2");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn2ActionPerformed

    private void jbtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn6ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "6");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn6ActionPerformed

    private void jbtnpluActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnpluActionPerformed
        String current = txtDisplay.getText();
        // ምልክቱ ከመታየቱ በፊት ስክሪኑ ባዶ አለመሆኑን እርግጠኛ እንሁን
        if(!current.isEmpty()) {
            txtDisplay.setText(current + " + ");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnpluActionPerformed

    private void jbtn7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn7ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "7");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn7ActionPerformed

    private void jbtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn5ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "5");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn5ActionPerformed

    private void jbtnbaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnbaActionPerformed
        txtDisplay.setText(history);        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnbaActionPerformed

    private void jbtnmsubActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnmsubActionPerformed
        String current = txtDisplay.getText();
        // ምልክቱ ከመታየቱ በፊት ስክሪኑ ባዶ አለመሆኑን እርግጠኛ እንሁን
        if(!current.isEmpty()) {
            txtDisplay.setText(current + " - ");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnmsubActionPerformed

    private void jbtncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtncActionPerformed
        history = txtDisplay.getText();
        txtDisplay.setText("");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtncActionPerformed

    private void jbtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn3ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "3");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn3ActionPerformed

    private void jbtnmulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnmulActionPerformed
        String current = txtDisplay.getText();
        // ምልክቱ ከመታየቱ በፊት ስክሪኑ ባዶ አለመሆኑን እርግጠኛ እንሁን
        if(!current.isEmpty()) {
            txtDisplay.setText(current + " * ");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnmulActionPerformed

    private void jbtndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtndActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + ".");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtndActionPerformed

    private void jbtnxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnxActionPerformed
        String str = txtDisplay.getText();
        if (str.length() > 0) {
            // ምልክት ከሆነ (በዙሪያው ስፔስ ስላለው) 3 character ያጠፋል፣ ቁጥር ከሆነ 1
            if (str.endsWith(" ")) {
                txtDisplay.setText(str.substring(0, str.length() - 3));
            } else {
                txtDisplay.setText(str.substring(0, str.length() - 1));
            }
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnxActionPerformed

    private void jbtnnegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnnegActionPerformed
        String current = txtDisplay.getText();

        // ስክሪኑ ባዶ ከሆነ ወይም መጨረሻው ምልክት (+, -, *, /) ከሆነ ኔጋቲቭ ምልክት ይጨምራል
        if (current.isEmpty() || current.endsWith(" ")) {
            txtDisplay.setText(current + "-");
        }
        // ቀድሞ ቁጥር ካለ ግን ምልክቱን መቀየር ከፈለግህ (Optional)
        else {
            // እዚህ ጋር በቁጥሩ መጀመሪያ ላይ - መጨመር ትችላለህ
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnnegActionPerformed

    private void jbtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn4ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "4");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn4ActionPerformed

    private void jbtn0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn0ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "0");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn0ActionPerformed

    private void jbtn8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn8ActionPerformed
        String current = txtDisplay.getText();
        txtDisplay.setText(current + "8");        // TODO add your handling code here:
    }//GEN-LAST:event_jbtn8ActionPerformed

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        try {
            String data = txtDisplay.getText();

            // በባዶ ቦታ (space) አማካኝነት ቁጥሮችን እና ምልክቶችን መለየት
            String[] parts = data.split(" ");
            double total = Double.parseDouble(parts[0]);

            for (int i = 1; i < parts.length; i += 2) {
                String op = parts[i];
                double nextNum = Double.parseDouble(parts[i+1]);

                if (op.equals("+")) total += nextNum;
                else if (op.equals("-")) total -= nextNum;
                else if (op.equals("*")) total *= nextNum;
                else if (op.equals("/")) total /= nextNum;
            }

            history = data; // ለ CE መመለሻ እንዲሆን ታሪኩን እንይዛለን
            txtDisplay.setText(String.valueOf(total)); // ውጤቱን ማሳየት

        } catch (Exception e) {
            txtDisplay.setText("Error");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton17ActionPerformed

    private void txtDisplayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDisplayActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDisplayActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new tt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton jbtn0;
    private javax.swing.JButton jbtn1;
    private javax.swing.JButton jbtn2;
    private javax.swing.JButton jbtn3;
    private javax.swing.JButton jbtn4;
    private javax.swing.JButton jbtn5;
    private javax.swing.JButton jbtn6;
    private javax.swing.JButton jbtn7;
    private javax.swing.JButton jbtn8;
    private javax.swing.JButton jbtn9;
    private javax.swing.JButton jbtnba;
    private javax.swing.JButton jbtnc;
    private javax.swing.JButton jbtnd;
    private javax.swing.JButton jbtndiv;
    private javax.swing.JButton jbtnmsub;
    private javax.swing.JButton jbtnmul;
    private javax.swing.JButton jbtnneg;
    private javax.swing.JButton jbtnplu;
    private javax.swing.JButton jbtnx;
    private javax.swing.JTextField txtDisplay;
    // End of variables declaration//GEN-END:variables
}
