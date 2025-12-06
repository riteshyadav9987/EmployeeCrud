package com.itvedant.emp.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.itvedant.emp.dao.EmployeeDao;
import com.itvedant.emp.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/T211_jdbc", "root", "root");
    }

    // ------------------- ADD EMPLOYEE -------------------
    @Override
    public boolean addEmployee(Employee e) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO employee(name, dept, salary) VALUES(?,?,?)")) {

            ps.setString(1, e.name);
            ps.setString(2, e.dept);
            ps.setInt(3, e.salary);

            return ps.executeUpdate() == 1;

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    // ------------------- UPDATE EMPLOYEE -------------------
    @Override
    public boolean updateEmployee(Employee e) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE employee SET name=?, dept=?, salary=? WHERE id=?")) {

            ps.setString(1, e.name);
            ps.setString(2, e.dept);
            ps.setInt(3, e.salary);
            ps.setInt(4, e.id);

            return ps.executeUpdate() == 1;

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    // ------------------- DELETE EMPLOYEE -------------------
    @Override
    public boolean deleteEmployee(Employee e) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM employee WHERE id=?")) {

            ps.setInt(1, e.id);
            return ps.executeUpdate() == 1;

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    // ------------------- GET EMPLOYEE BY ID -------------------
    @Override
    public Employee getEmployeeById(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM employee WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getInt("salary"),
                        rs.getString("name"),
                        rs.getString("dept")
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // ------------------- GET ALL EMPLOYEES -------------------
    @Override
    public List<Employee> getAllEmployee() {
        List<Employee> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM employee")) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getInt("salary"),
                        rs.getString("name"),
                        rs.getString("dept")
                ));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
