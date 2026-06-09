package View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

import static com.sun.org.apache.xerces.internal.util.DOMUtil.setVisible;

public class InterfaceVol  extends JFrame {

    JTextField txtNumero = new JTextField();
    JTextField txtDate = new JTextField();
    JTextField txtDepart = new JTextField();
    JTextField txtArrivee = new JTextField();
    JTextField txtPrix = new JTextField();

    DefaultTableModel model;

    public InterfaceVol() {

        setTitle("Gestion des vols");
        setSize(700,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(6,2));

        p.add(new JLabel("Numéro"));
        p.add(txtNumero);

        p.add(new JLabel("Date"));
        p.add(txtDate);

        p.add(new JLabel("Heure départ"));
        p.add(txtDepart);

        p.add(new JLabel("Heure arrivée"));
        p.add(txtArrivee);

        p.add(new JLabel("Prix"));
        p.add(txtPrix);

        JButton btnAjouter = new JButton("Ajouter");
        p.add(btnAjouter);

        add(p, BorderLayout.NORTH);

        model = new DefaultTableModel();
        model.addColumn("Numéro");
        model.addColumn("Date");
        model.addColumn("Départ");
        model.addColumn("Arrivée");
        model.addColumn("Prix");

        JTable table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAjouter.addActionListener(e -> {

            model.addRow(new Object[]{
                    txtNumero.getText(),
                    txtDate.getText(),
                    txtDepart.getText(),
                    txtArrivee.getText(),
                    txtPrix.getText()
            });

        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new InterfaceVol();
    }
}

