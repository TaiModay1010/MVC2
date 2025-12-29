package dao;

import model.Product;
import util.DBConnection;

import java.sql.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ProductDAO {

    private static final ConcurrentHashMap<Integer, Product> cache = new ConcurrentHashMap<>();

    public List<Product> findAll() throws Exception {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = map(rs);
                list.add(p);
                cache.put(p.getId(), p);
            }
        }
        return list;
    }

    public Product findById(int id) throws Exception {
        if (cache.containsKey(id)) return cache.get(id);

        String sql = "SELECT * FROM products WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Product p = map(rs);
                cache.put(id, p);
                return p;
            }
        }
        return null;
    }

    public void insert(Product p) throws Exception {
        String sql = "INSERT INTO products(name,price,description) VALUES(?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setString(3, p.getDescription());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                p.setId(rs.getInt(1));
                cache.put(p.getId(), p);
            }
        }
    }

    public void update(Product p) throws Exception {
        String sql = "UPDATE products SET name=?,price=?,description=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setString(3, p.getDescription());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
            cache.put(p.getId(), p);
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            cache.remove(id);
        }
    }

    private Product map(ResultSet rs) throws Exception {
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getString("description")
        );
    }
}
