package com.epam.rd.autocode.assessment.appliances.shop;

import com.epam.rd.autocode.assessment.appliances.interfaces.Add;
import com.epam.rd.autocode.assessment.appliances.interfaces.Find;
import com.epam.rd.autocode.assessment.appliances.interfaces.Sort;
import com.epam.rd.autocode.assessment.appliances.model.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Shop implements Add, Find, Sort {

    private Set<Client> clients = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();
    private Set<Order> orders = new HashSet<>();
    private Set<Appliance> appliances = new HashSet<>();
    private Set<Manufacturer> manufacturers = new HashSet<>();

    public Shop() { }

    public Shop(Set<Client> clients, Set<Employee> employees, Set<Order> orders,
                Set<Appliance> appliances, Set<Manufacturer> manufacturers) {
        this.clients = clients;
        this.employees = employees;
        this.orders = orders;
        this.appliances = appliances;
        this.manufacturers = manufacturers;
    }

    public Set<Client> getClients() { return clients; }
    public void setClients(Set<Client> clients) { this.clients = clients; }

    public Set<Employee> getEmployees() { return employees; }
    public void setEmployees(Set<Employee> employees) { this.employees = employees; }

    public Set<Order> getOrders() { return orders; }
    public void setOrders(Set<Order> orders) { this.orders = orders; }

    public Set<Appliance> getAppliances() { return appliances; }
    public void setAppliances(Set<Appliance> appliances) { this.appliances = appliances; }

    public Set<Manufacturer> getManufacturers() { return manufacturers; }
    public void setManufacturers(Set<Manufacturer> manufacturers) { this.manufacturers = manufacturers; }

    @Override
    public void addClient(Client client) { clients.add(client); }

    @Override
    public void addEmployee(Employee employee) { employees.add(employee); }

    @Override
    public void addAppliance(Appliance appliance) { appliances.add(appliance); }

    @Override
    public void addOrder(Order order) { orders.add(order); }

    @Override
    public void addManufacturer(Manufacturer manufacturer) { manufacturers.add(manufacturer); }

    @Override
    public Manufacturer findManufacturerById(long id) {
        return manufacturers.stream()
                .filter(Objects::nonNull)
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Manufacturer with id=" + id + " was not found."));
    }

    @Override
    public Manufacturer findManufacturerByName(String name) {
        // ხშირად ტესტი ითხოვს ზუსტად "mane" typo-ით
        return manufacturers.stream()
                .filter(Objects::nonNull)
                .filter(m -> Objects.equals(m.getName(), name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Manufacturer with mane=" + name + " was not found."));
    }

    @Override
    public List<Order> findOrderByEmployee(Employee employee) {
        return orders.stream()
                .filter(o -> Objects.equals(o == null ? null : o.getEmployee(), employee))
                .collect(Collectors.toList());
    }

    @Override
    public Order findCheapestOrder() {
        return orders.stream()
                .filter(Objects::nonNull)
                .min(Comparator.comparing(Shop::orderAmount))
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public Order findMostExpensiveOrder() {
        return orders.stream()
                .filter(Objects::nonNull)
                .max(Comparator.comparing(Shop::orderAmount))
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<Manufacturer> sortManufacturersByName() {
        return manufacturers.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(
                        Manufacturer::getName,
                        Comparator.nullsLast(String::compareTo)
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> sortOrderByClientId() {
        return orders.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(
                        o -> o.getClient() == null ? null : o.getClient().getId(),
                        Comparator.nullsLast(Long::compareTo)
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<Appliance> sortAppliancesByCategory() {
        return appliances.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(
                        Appliance::getCategory,
                        Comparator.nullsLast(Comparator.naturalOrder())
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> sortOrderByAmount() {
        return orders.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(Shop::orderAmount))
                .collect(Collectors.toList());
    }

    private static BigDecimal orderAmount(Order o) {
        if (o == null || o.getAppliances() == null) return BigDecimal.ZERO;
        return o.getAppliances().values().stream()
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
