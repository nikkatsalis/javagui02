/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaappgui02;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class PictureFrame extends JDialog implements ActionListener {
    JComboBox picSelect;
    JLabel jlbPic;
    JButton bClose;
    
    String path, prevImg;
    
    PictureFrame(MainFrame mf) {
        super(mf, true);
        createGUI();
    }
    
    PictureFrame(MainFrame mf, String t) {
        super(mf, t, true);
        createGUI();
    }
    
    private void createGUI() {
        path = System.getProperty("user.dir");
        setSize(250, 350);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        DefaultComboBoxModel dlm = new DefaultComboBoxModel();
        dlm.addElement("Bird.gif");
        dlm.addElement("Cat.gif");
        dlm.addElement("Dog.gif");
        dlm.addElement("Pig.gif");
        dlm.addElement("Rabbit.gif");
        
        picSelect = new JComboBox(dlm);
        jlbPic = new JLabel("");
        java.net.URL imgURL = getClass().getResource("images/Bird.gif");
        ImageIcon im = new ImageIcon(imgURL);

        //ImageIcon im = new ImageIcon(path+"/resources/images/Bird.gif");
        ImageIcon imscaled = new ImageIcon(im.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH));
        jlbPic.setIcon(imscaled);
        prevImg = "Bird.gif";
        
        bClose = new JButton("Κλείσιμο");
        
        
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.PAGE_START;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        add(picSelect, c);
        
        
        
        c.gridx = 0;
        c.gridy = 1;
        c.anchor = GridBagConstraints.CENTER;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1.0;
        c.weighty = 1.0;
        c.gridheight = 3;
        add(jlbPic, c);
        
        
        c.gridx = 0;
        c.gridy = 4;
        c.anchor = GridBagConstraints.LINE_END;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.gridheight = 1;
        add(bClose, c);
        
        picSelect.addActionListener(this);
        bClose.addActionListener(this);
        
    }
    
    public void actionPerformed(ActionEvent e) {
        // Δες αν πατήθηκε το κουμπί "Κλείσιμο"
        if (e.getSource() instanceof JButton) {
            //dispose();
            int answer = JOptionPane.showConfirmDialog(this, "Θέλεις σίγουρα να κλείσεις το παράθυρο", "Επιβεβαίωση", JOptionPane.YES_NO_OPTION);
            if (answer==JOptionPane.YES_OPTION)
                setVisible(false);
        }
        else { //Επιλέχθηκε το ComboBox
            //Πάρε το String που επιλέχθηκε
            String s = (String)picSelect.getSelectedItem();
            //Αν δεν ήταν το ίδιο με πριν άλλαξε την εικόνα και φύλαξε
            //την επιλογή στην μεταβλητή prevImg
            if (!s.equals(prevImg)) {
                java.net.URL imgURL = getClass().getResource("images/"+s);
                ImageIcon im = new ImageIcon(imgURL);
                //ImageIcon im = new ImageIcon(path+"/resources/images/"+s);
                ImageIcon imscaled = new ImageIcon(im.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH));
                jlbPic.setIcon(imscaled);
                prevImg = s;
            }
        }
    }
}
