/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaappgui02;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 *
 * @author Administrator
 */
public class MainFrame extends JFrame implements ActionListener, ListSelectionListener {
    JLabel jl1, jl2;
    JTextField tf1, tf2;
    JList listSports;
    DefaultListModel dlm;
    JRadioButton jrb1, jrb2;
    JLabel jl3, jl4;
    JCheckBox chk1, chk2, chk3, chk4;
    JButton b1, b2, b3;
    
    PictureFrame pf;
    
    JTextField tfListText;
    JButton bAddList, bDelList;
    
    MainFrame() {
        super();
        
        createGUI();
    }
    
    MainFrame(String t) {
        super(t);
        
        createGUI();
    }
    
    private void createGUI() {
        pf = null;
        setSize(500, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        //Δημιουργώ τα αντικείμενα που θ προσθέσω στο Frame
        JPanel upLeftP = new JPanel();
        upLeftP.setLayout(new GridLayout(2,2));
        
        jl1 = new JLabel("Ετικέτα 1");
        jl2 = new JLabel("Ετικέτα 2");
        tf1 = new JTextField(12);
        tf2 = new JTextField(12);
        
        upLeftP.add(jl1);
        upLeftP.add(tf1);
        upLeftP.add(jl2);
        upLeftP.add(tf2);
         
        dlm = new DefaultListModel();
        dlm.addElement("Κολύμβηση");
        dlm.addElement("Τρέξιμο");
        dlm.addElement("Άλμα εις μήκος");
        dlm.addElement("a1");
        dlm.addElement("a2");
        dlm.addElement("a3");
        
        listSports = new JList(dlm);
        listSports.setLayoutOrientation(JList.VERTICAL);
        listSports.setVisibleRowCount(4);
        ScrollPane sp = new ScrollPane();
        sp.add(listSports);
        
        
        tfListText = new JTextField();
        bAddList = new JButton("Προσθήκη");
        bDelList = new JButton("Διαγραφή");
        JPanel listControlP = new JPanel();
        listControlP.setLayout(new GridLayout(2,2));
        listControlP.add(new JLabel(""));
        listControlP.add(bDelList);
        listControlP.add(tfListText);
        listControlP.add(bAddList);
        
        
        JPanel fyloP = new JPanel();
        fyloP.setLayout(new GridLayout(2,2));
        
        jl3 = new JLabel("Φύλο");
        jrb1 = new JRadioButton("Άντρας");
        jrb2 = new JRadioButton("Γυναίκα");
        //Δημιουργώ ένα ButtonGroup και προσθέτω σε αυτό τα δύο JRadioButton
        //ώστε όταν πατάς το ένα να ξεεπιλέγεται το άλλο
        ButtonGroup bg = new ButtonGroup();
        bg.add(jrb1);
        bg.add(jrb2);
        jrb2.setSelected(true);
        
        fyloP.add(jl3);
        fyloP.add(jrb1);
        fyloP.add(new JLabel(" "));
        fyloP.add(jrb2);
        
        
        JPanel glossaP = new JPanel();
        glossaP.setLayout(new GridLayout(4,2));
        
        jl4 = new JLabel("Γλώσσα Πρ/σμού:");
        chk1 = new JCheckBox("Java");
        chk2 = new JCheckBox("Python");
        chk3 = new JCheckBox("PHP");
        chk4 = new JCheckBox("C++");
        
        glossaP.add(jl4);
        glossaP.add(chk1);
        glossaP.add(new JLabel(" "));
        glossaP.add(chk2);
        glossaP.add(new JLabel(" "));
        glossaP.add(chk3);
        glossaP.add(new JLabel(" "));
        glossaP.add(chk4);
        
        //Δημιούργησε ένα JPanel και εφάρμοσέ του gridLayout με 3 στήλες
        //και βάλε πάνω του τα κουμπιά
        JPanel downButtonP = new JPanel();
        downButtonP.setLayout(new GridLayout(1,3));
        b1 = new JButton("Φύλο");
        b2 = new JButton("Γλώσσα");
        b3 = new JButton("Εικόνες");
        downButtonP.add(b1);
        downButtonP.add(b2);
        downButtonP.add(b3);
        
        //τα προσθέτω
        //Να υπάρχει περιθώριο 5 pixels πάνω, αριστερά, κάτω και δεξιά
        //γύρω από το κάθε αντικείμενο
        c.insets = new Insets(5, 5, 5, 5);
        
        c.anchor = GridBagConstraints.LINE_START;
        c.fill = GridBagConstraints.HORIZONTAL;
        
        c.gridx = 0;
        c.gridy = 0;
        c.gridheight = 2;
        add(upLeftP, c);
        
        c.gridx = 1;
        c.gridy = 0;
        c.gridheight = 2;
        add(sp, c);
        
        c.gridx = 1;
        c.gridy = 2;
        c.gridheight = 2;
        add(listControlP, c);
        
                
        c.gridx = 0;
        c.gridy = 4;
        c.gridheight = 2;
        add(fyloP, c);
        
        c.gridx = 1;
        c.gridy = 4;
        c.gridheight = 2;
        add(glossaP, c);        
        
        c.gridx = 0;
        c.gridy = 6;
        c.gridwidth = 2;
        c.gridheight = 1;
        add(downButtonP, c);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        
        bAddList.addActionListener(this);
        bDelList.addActionListener(this);
        
        jrb1.addActionListener(this);
        jrb2.addActionListener(this);
        
        listSports.addListSelectionListener(this);
        //pack();
    }
    /*
    private void createGUIOld() {
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        //Δημιουργώ τα αντικείμενα που θ προσθέσω στο Frame
        jl1 = new JLabel("Ετικέτα 1");
        jl2 = new JLabel("Ετικέτα 2");
        tf1 = new JTextField(12);
        tf2 = new JTextField(12);
        
        String[] dm = {"Κολύμβηση", "Τρέξιμο", "Άλμα εις μήκος", "Κωπηλασία"}; 

        listSports = new JList(dm);

        
        jl3 = new JLabel("Φύλο");
        jrb1 = new JRadioButton("Άντρας");
        jrb2 = new JRadioButton("Γυναίκα");
        //Δημιουργώ ένα ButtonGroup και προσθέτω σε αυτό τα δύο JRadioButton
        //ώστε όταν πατάς το ένα να ξεεπιλέγεται το άλλο
        ButtonGroup bg = new ButtonGroup();
        bg.add(jrb1);
        bg.add(jrb2);
        jrb2.setSelected(true);
        
        
        jl4 = new JLabel("Γλώσσα Πρ/σμού:");
        chk1 = new JCheckBox("Java");
        chk2 = new JCheckBox("Python");
        chk3 = new JCheckBox("PHP");
        
        //Δημιούργησε ένα JPanel και εφάρμοσέ του gridLayout με 3 στήλες
        //και βάλε πάνω του τα κουμπιά
        JPanel downButtonP = new JPanel();
        downButtonP.setLayout(new GridLayout(1,3));
        b1 = new JButton("Φύλο");
        b2 = new JButton("Γλώσσα");
        b3 = new JButton("Κλείσιμο");
        downButtonP.add(b1);
        downButtonP.add(b2);
        downButtonP.add(b3);
        
        //τα προσθέτω
        //Να υπάρχει περιθώριο 5 pixels πάνω, αριστερά, κάτω και δεξιά
        //γύρω από το κάθε αντικείμενο
        c.insets = new Insets(5, 5, 5, 5);
        
        c.anchor = GridBagConstraints.LINE_START;
        
        c.gridx = 0;
        c.gridy = 0;
        add(jl1, c);
        
        c.gridx = 0;
        c.gridy = 1;
        add(jl2, c);
        
        c.gridx = 1;
        c.gridy = 0;
        add(tf1, c);
        
        c.gridx = 1;
        c.gridy = 1;
        add(tf2, c);
        
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.gridheight = 3;
        c.fill = GridBagConstraints.BOTH;
        add(listSports, c); 
        
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        add(jl3, c);
        
        c.gridx = 1;
        c.gridy = 5;
        add(jrb1, c);
        c.gridx = 1;
        c.gridy = 6;
        add(jrb2, c);
        
        c.gridx = 0;
        c.gridy = 7;
        add(jl4, c);
        
        c.gridx = 1;
        c.gridy = 7;
        add(chk1, c);
        
        c.gridx = 1;
        c.gridy = 8;
        add(chk2, c);
        
        c.gridx = 1;
        c.gridy = 9;
        add(chk3, c);
        
        
        c.gridx = 0;
        c.gridy = 10;
        c.gridwidth = 2;
        add(downButtonP, c);
        
        pack();
    }
    */
    
    public void actionPerformed(ActionEvent e) {
        JButton b;
        JRadioButton jrb;
        
        //Δες αν πατήθηκε κουμπί
        if (e.getSource() instanceof JButton) {
            b = (JButton)e.getSource();
            if (b==b1) {
                if (jrb1.isSelected())
                    System.out.println("Exeis epileksei Antra");
                else
                    System.out.println("Exeis epileksei gynaika");
            }
            else 
                if (b==b2) {
                    String s="";
                
                    if (chk1.isSelected())
                        s = (s.equals(""))? s + "Java":  s + ",Java";
                    if (chk2.isSelected())
                        s = (s.equals(""))? s + "Python":  s + ",Python";
                    if (chk3.isSelected())
                        s = (s.equals(""))? s + "PHP":  s + ",PHP";
                    if (chk4.isSelected())
                        s = (s.equals(""))? s + "C++":  s + ",C++";
                        
                    if (s.equals(""))
                        System.out.println("Δεν έχεις επιλέξει καμία γλώσσα");
                    else
                        System.out.println("Έχεις επιλέξει: "+s);
                }
                else if (b==bAddList) {
                    String a = JOptionPane.showInputDialog(this, "Δώσε κείμενο να προσθέσω στη λίστα", "Εισαγωγή", JOptionPane.QUESTION_MESSAGE);
                    if (a==null || a.trim().equals("")) { //Δεν έγραψε ή πάτησε Cancel
                        JOptionPane.showMessageDialog(this, "Πρέπει να πληκτρολογήσεις τη νέα τιμή και να πατήσεις ΟΚ!", "Ενημέρωση", JOptionPane.INFORMATION_MESSAGE);
                    } else { //Μου έγραψε κάτι
                        //System.out.println(a);
                        dlm.addElement(a);
                    }
                     
                }
                else if (b==bDelList) {
                    System.out.println("Πάτησες Διαγραφή από τη λίστα");
                    int i = listSports.getSelectedIndex();
                    if (i==-1) { //Δεν επιλέχθηκε τίποτα
                        JOptionPane.showMessageDialog(this, "Πρέπει να επιλέξεις κάτι από τη λίστα και μετά να πατήσεις Διαγραφή!", "Ενημέρωση", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else { //Επιλέχτηκε κάτι και πρέπει να το σβήσω
                        String a = (String)listSports.getSelectedValue();
                        int answer = JOptionPane.showConfirmDialog(this, "Θέλεις σίγουρα να διαγράψεις το στοιχείο \""+a+"\" από τη λίστα?", "Επιβεβαίωση", JOptionPane.YES_NO_OPTION);
                        if (answer==JOptionPane.YES_OPTION)
                            dlm.removeElementAt(i);
                    }
                }
                else if (b==b3) {
                    //Αν δεν έχει φτιαχτεί, δημιούργησέ το
                    if (pf==null) {
                        pf = new PictureFrame(this, "Εικόνες");
                        pf.setVisible(true);
                        pf.setResizable(false);
                    }
                    else { //Αν έχει φτιαχτεί, εμφάνισέ το
                        pf.setVisible(true);
                    }
                    //dispose();
                    //System.exit(0);
                }
        }
        else //Δες αν επιλέχθηκε κάποιο radio button
            if (e.getSource() instanceof JRadioButton) {
                jrb = (JRadioButton)e.getSource();
                if (jrb==jrb1)
                    System.out.println("Epelekses Gynaika");
                else
                    System.out.println("Epelekses antra");
            }
            else
                System.out.println("kati allo egine");
    }
    
    public void valueChanged(ListSelectionEvent e) {
        String s = (String)listSports.getSelectedValue();
        System.out.println(s);
        tfListText.setText(s);
    }
    
}
