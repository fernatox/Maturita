package models;

import java.util.ArrayList;
import java.util.List;

public class OrderList {
    private ArrayList<Order> orderList;

    public OrderList() {
        this.orderList = new ArrayList<>();
    }

    public void add(Order order) {
        orderList.add(order);
    }

    public ArrayList<Order> getOrderList() {
        return orderList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Order o : orderList) {
            sb.append(o);
        }
        return sb.toString();
    }
}
