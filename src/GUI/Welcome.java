package GUI;

import javax.swing.*;
import java.awt.*;


public class Welcome extends javax.swing.JFrame {
    Timer blinkTimer;
    Timer colorTimer;
    int a = 0;
     
    public Welcome() {
        initComponents();
        setLayout(null);
        
        startBlinking();
        startColorChange();
        
         
    }

     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lbleps = new javax.swing.JLabel();
        btnchtl = new javax.swing.JButton();
        lbleps1 = new javax.swing.JLabel();
        lbleps2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        lbleps.setFont(new java.awt.Font("Times New Roman", 1, 100)); // NOI18N
        lbleps.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbleps.setText("EMPLOYEE   ");

        btnchtl.setBackground(new java.awt.Color(0, 204, 204));
        btnchtl.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnchtl.setForeground(new java.awt.Color(255, 255, 255));
        btnchtl.setText("Click Here To Login");
        btnchtl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnchtlActionPerformed(evt);
            }
        });

        lbleps1.setFont(new java.awt.Font("Times New Roman", 1, 100)); // NOI18N
        lbleps1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbleps1.setText("PAYROLL");

        lbleps2.setFont(new java.awt.Font("Times New Roman", 1, 100)); // NOI18N
        lbleps2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbleps2.setText("SYSTEM");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnchtl)
                .addGap(529, 529, 529))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(270, 270, 270)
                .addComponent(lbleps, javax.swing.GroupLayout.PREFERRED_SIZE, 788, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 244, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(246, 246, 246)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbleps2, javax.swing.GroupLayout.PREFERRED_SIZE, 788, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbleps1, javax.swing.GroupLayout.PREFERRED_SIZE, 788, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lbleps)
                .addGap(34, 34, 34)
                .addComponent(lbleps1)
                .addGap(50, 50, 50)
                .addComponent(lbleps2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 105, Short.MAX_VALUE)
                .addComponent(btnchtl)
                .addGap(51, 51, 51))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnchtlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnchtlActionPerformed
         Login login = new Login();
         login.setVisible(true);
    }//GEN-LAST:event_btnchtlActionPerformed

     
    public static void main(String args[]) {
            
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Welcome().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnchtl;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lbleps;
    private javax.swing.JLabel lbleps1;
    private javax.swing.JLabel lbleps2;
    // End of variables declaration//GEN-END:variables

    private void startBlinking() {
        blinkTimer = new Timer(1000, e ->{
           lbleps.setVisible(!lbleps.isVisible());
        });
        blinkTimer.start();
    }

    private void startColorChange() {
        Color[] color ={
            Color.BLUE,
            Color.RED,
            Color.GREEN,
            Color.MAGENTA,
        };
        colorTimer = new Timer(600, e ->{
          lbleps.setForeground(color[a]);
          a++;
          
          if(a == color.length){
              a=0;
          }
        });
        colorTimer.start();
        
        colorTimer = new Timer(600, e ->{
          lbleps1.setForeground(color[a]);
          a++;
          
          if(a == color.length){
              a=0;
          }
        });
        colorTimer.start();
        
        colorTimer = new Timer(600, e ->{
          lbleps2.setForeground(color[a]);
          a++;
          
          if(a == color.length){
              a=0;
          }
        });
        colorTimer.start();
    }

     
}
