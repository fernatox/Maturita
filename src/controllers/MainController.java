package controllers;

import models.Order;
import models.OrderList;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MainController {
    OrderList orderList = new OrderList();


    public void scanFile(Path path) {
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
}
