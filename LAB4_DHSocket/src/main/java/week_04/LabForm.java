package week_04;
import javax.swing.*;import java.awt.*;
class LabForm extends JFrame {
 final JPanel panel=new JPanel(); final JLabel status=new JLabel("Sẵn sàng");
 LabForm(String title){super(title);setDefaultCloseOperation(DISPOSE_ON_CLOSE);panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));add(panel); JLabel h=new JLabel(title);h.setFont(h.getFont().deriveFont(Font.BOLD,18));panel.add(h);}
 interface Task{void run() throws Exception;}
 void button(String name,Task t){JButton b=new JButton(name);panel.add(b);b.addActionListener(e->{try{t.run();}catch(Exception x){status.setText(x.getMessage());JOptionPane.showMessageDialog(this,x.getMessage());}});}
 JTextField field(String label,String value){panel.add(new JLabel(label));JTextField f=new JTextField(value,40);panel.add(f);return f;}
 JTextArea area(String label,int rows,boolean edit){panel.add(new JLabel(label));JTextArea a=new JTextArea(rows,55);a.setLineWrap(true);a.setEditable(edit);panel.add(new JScrollPane(a));return a;}
 void finish(){panel.add(status);pack();setLocationRelativeTo(null);}
 void event(String actor,String action){status.setText(action+" "+HistoryDao.tryInsert(actor,action,"SUCCESS"));}
}
