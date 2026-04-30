package controllers;

import com.sun.tools.javac.Main;
import models.Order;
import models.OrderList;
import view.MainForm;

import javax.swing.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MainController {
    OrderList orderList = new OrderList();
    MainForm mf;


    public MainController(MainForm mf) {
        this.mf = mf;
    }


    public void scanFile() {
        JFileChooser jfc = new JFileChooser();
        jfc.showOpenDialog(null);
        Path path = jfc.getSelectedFile().toPath();
        try{
            List<String> lines = Files.readAllLines(path);
            boolean firstLine = true;
            for (String line : lines) {
                if (firstLine) continue;
                else {
                    orderList.add(new Order(line));
                }
            }
        }
        catch(Exception e) {
            System.err.println(e.getMessage() + "idk");
        }
    }

    public void updateTable() {
        mf.updateTable(orderList.getOrderList());
    }
}
