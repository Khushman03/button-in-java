import java.awt.*;
import java.awt.event.*;

public class butt {
    public static void main(String[] args) {

        Frame f = new Frame("display");

        Label lblName = new Label("oyee Name likh");
        TextField txtName = new TextField();
        Button btnshow = new Button("show krna");
        Label lblshow = new Label();

        lblName.setBounds(50, 80, 80, 20);
        txtName.setBounds(150, 80, 100, 20);
        btnshow.setBounds(150, 150, 60, 20);
        lblshow.setBounds(100, 200, 250, 20);

        f.setLayout(null);
        f.add(lblName);
        f.add(txtName);
        f.add(btnshow);
        f.add(lblshow);

        btnshow.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblshow.setText("Name = " + txtName.getText());
            }
        });

        f.setSize(400, 300);
        f.setVisible(true);
    }
}