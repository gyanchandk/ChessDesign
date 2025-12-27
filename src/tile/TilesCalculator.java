package tile;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TilesCalculator extends JFrame implements ActionListener {
    JTextField lengthFt ,widthFt,lengthInch,widthInch;
    JTextField skirtingHeight;
    JButton calculate;
    JTable table;
    JLabel estimate;
    JLabel detail;
    DefaultTableModel tableModel;

    TilesCalculator(){

        String [] columns = {"Room detail","length x width ", " Area ", "Wall area "," Tile size " ," tiles"};
        tableModel = new DefaultTableModel(columns,0);
        table = new JTable(tableModel);


        tableModel.addRow(columns);
        tableModel.addRow(new Object[]{"Kitchen","10 x 15","150","100","2 x 2",50});
        setSize(500,300);

        //setPreferredSize(new Dimension(300,300));
        setLayout(new FlowLayout());
        //setLayout(new GridLayout(3,3));

        add(table);


        JLabel info = new JLabel("Note: Enter all dimensions in { Ft.inch } format.");
        add(info);

        JLabel lengthLabel = new JLabel("Length (ft.inch):");
        add(lengthLabel);
        lengthFt = new JTextField("10",20);
        add(lengthFt);


        JLabel widthLabel = new JLabel("Width (ft.inch):");
        add(widthLabel);
        widthFt = new JTextField("10",20);
        add(widthFt);


        JLabel sHeightLabel = new JLabel("Skirting Height (inch) :");
        add(sHeightLabel);
        skirtingHeight = new JTextField("4",10);
        add(skirtingHeight);

        estimate = new JLabel("Estimate: Not calculated");

        calculate = new JButton("CALCULATE");
        calculate.addActionListener(this);
        add(calculate);

        add(estimate);

        setVisible(true);
    }

    public static void main(String[] args) {
        new TilesCalculator();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {

        double length = Float.parseFloat(lengthFt.getText());
        double lFt = Math.floor(length);
        double lInch = length -lFt;
        length = lFt + (lInch/12);
        length = Math.round(length);


        double width = Float.parseFloat(widthFt.getText());
        double wFt = Math.floor(width);
        double wInch = width-wFt;
        width= wFt + (wInch/12);
        width = Math.round(width);

        double height = Float.parseFloat(skirtingHeight.getText());

        double area = length*width;
        Math.round(area);

        double wallArea = 2*(length+width)*height;


        estimate.setText("Floor area:"+length+"ft X "+width+"ft = "+Math.round(area)
                +", Wall area:"+Math.round(wallArea));
    }
}
