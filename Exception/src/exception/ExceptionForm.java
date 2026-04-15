/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package exception;

import javax.swing.JOptionPane;
import java.text.ParseException;

public class ExceptionForm extends javax.swing.JFrame {

    public ExceptionForm() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnNullPointer = new javax.swing.JButton();
        btnNumberFormat = new javax.swing.JButton();
        btnIllegalArgument = new javax.swing.JButton();
        btnRuntime = new javax.swing.JButton();
        btnIllegalState = new javax.swing.JButton();
        btnNoSuchMethod = new javax.swing.JButton();
        btnClassCast = new javax.swing.JButton();
        btnException = new javax.swing.JButton();
        btnParse = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnNullPointer.setText("Null Pointer Exception");
        btnNullPointer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNullPointerActionPerformed(evt);
            }
        });

        btnNumberFormat.setText("Number Format Exception");
        btnNumberFormat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNumberFormatActionPerformed(evt);
            }
        });

        btnIllegalArgument.setText("Illegal Argument Exception");
        btnIllegalArgument.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIllegalArgumentActionPerformed(evt);
            }
        });

        btnRuntime.setText("Runtime Exception");
        btnRuntime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRuntimeActionPerformed(evt);
            }
        });

        btnIllegalState.setText("Illegal State Exception");
        btnIllegalState.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIllegalStateActionPerformed(evt);
            }
        });

        btnNoSuchMethod.setText("No Such Method Exception");
        btnNoSuchMethod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoSuchMethodActionPerformed(evt);
            }
        });

        btnClassCast.setText("Class Cast Exception");
        btnClassCast.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClassCastActionPerformed(evt);
            }
        });

        btnException.setText("Exception");
        btnException.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExceptionActionPerformed(evt);
            }
        });

        btnParse.setText("Parse Exception");
        btnParse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnParseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnParse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnClassCast, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnIllegalState, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnIllegalArgument, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNullPointer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnNumberFormat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRuntime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNoSuchMethod, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                    .addComponent(btnException, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNullPointer)
                    .addComponent(btnNumberFormat))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRuntime)
                    .addComponent(btnIllegalArgument))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIllegalState)
                    .addComponent(btnNoSuchMethod))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnClassCast)
                    .addComponent(btnException))
                .addGap(18, 18, 18)
                .addComponent(btnParse)
                .addContainerGap(107, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNullPointerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNullPointerActionPerformed
        try{
            Object obj = null;
            obj.toString();
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnNullPointerActionPerformed

    private void btnNumberFormatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNumberFormatActionPerformed
        try{
            String symbol = "%";
            int val = Integer.parseInt(symbol);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnNumberFormatActionPerformed

    private void btnIllegalArgumentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIllegalArgumentActionPerformed
        try{
            String strValue = null;
            if(strValue == null)
                throw new IllegalArgumentException();
        }catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnIllegalArgumentActionPerformed

    private void btnRuntimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRuntimeActionPerformed
        try{
            String value = null;
            if(value == null)
                throw new RuntimeException();
        }catch(RuntimeException e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnRuntimeActionPerformed

    private void btnIllegalStateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIllegalStateActionPerformed
        try{
            String value = null;
            if(value == null)
                throw new IllegalStateException();
        }catch(IllegalStateException e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnIllegalStateActionPerformed

    private void btnNoSuchMethodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoSuchMethodActionPerformed
        Class clss;
        try{
            clss = Class.forName("java.lang.String");
            try{
                Class[] arr = new Class[5];
                java.lang.reflect.Method m = clss.getDeclaredMethod("String Does Not Exist", arr);
            }catch(NoSuchMethodException e){
                JOptionPane.showMessageDialog(null, e);
            }
        }catch(ClassNotFoundException e){
            JOptionPane.showMessageDialog(null, e);
        }
        /*Observe a class has been declared inside the button, this class has no meaning. The name of the class is 
        'clss', a 'forName()' method would load a class dynamically at runtime. A new class array named 'arr' has 
        been declared and will be used. With this exception, a method from the reflect JRE has been declared and 
        inside of this method the 'clss.getDeclaredMethod' method has been called with string and the declared class
        array. All of this code has no meaning, but to demonstrate how a method in another class can be called that
        does not exist and how this caught by the 'NoSuchException' method. All of this code has been wrapped in the 
        main 'try-catch' statement*/
    }//GEN-LAST:event_btnNoSuchMethodActionPerformed

    private void btnClassCastActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClassCastActionPerformed
        try{
            Object obj = Integer.valueOf(55);
            String val;
            val = (String)obj;
        }catch(ClassCastException e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnClassCastActionPerformed

    private void btnExceptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExceptionActionPerformed
        try{
            String hi = "Hello";
            int val;
            val = Integer.parseInt(hi);
            val++;
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnExceptionActionPerformed

    private void btnParseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnParseActionPerformed
        try{
            String val = null;
            if(val == null)
                throw new ParseException(val, 1);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
        /*Observe that there is one declared variable and this variable contains null and is placed inside the
        'Parse Exception' and this is compared with a number one. This will create a parse error automatically.*/
    }//GEN-LAST:event_btnParseActionPerformed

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
            java.util.logging.Logger.getLogger(ExceptionForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ExceptionForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ExceptionForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ExceptionForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ExceptionForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClassCast;
    private javax.swing.JButton btnException;
    private javax.swing.JButton btnIllegalArgument;
    private javax.swing.JButton btnIllegalState;
    private javax.swing.JButton btnNoSuchMethod;
    private javax.swing.JButton btnNullPointer;
    private javax.swing.JButton btnNumberFormat;
    private javax.swing.JButton btnParse;
    private javax.swing.JButton btnRuntime;
    // End of variables declaration//GEN-END:variables
}
