package com.epam.rd.autocode.assessment.appliances.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Order implements Serializable {
    private long id;
    private Client client;
    private Employee employee;
    private Map<Appliance, BigDecimal> appliances;

    public Order() { }

    public Order(long id, Client client, Employee employee, Map<Appliance, BigDecimal> appliances) {
        this.id = id;
        this.client = client;
        this.employee = employee;
        this.appliances = appliances;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public Map<Appliance, BigDecimal> getAppliances() { return appliances; }
    public void setAppliances(Map<Appliance, BigDecimal> appliances) { this.appliances = appliances; }

    public BigDecimal getAmount() {
        if (appliances == null) return BigDecimal.ZERO;
        return appliances.values().stream()
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order order = (Order) o;
        return id == order.id &&
                Objects.equals(client, order.client) &&
                Objects.equals(employee, order.employee) &&
                Objects.equals(appliances, order.appliances);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, client, employee, appliances);
    }

    private static String mapToSquareBrackets(Map<Appliance, BigDecimal> map) {
        if (map == null) return "null";
        String inside = map.entrySet().stream()
                .map(e -> String.valueOf(e.getKey()) + "=" + String.valueOf(e.getValue()))
                .collect(Collectors.joining(", "));
        return "[" + inside + "]";
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", client=" + client +
                ", employee=" + employee +
                ", appliances=" + mapToSquareBrackets(appliances) +
                '}';
    }
}
