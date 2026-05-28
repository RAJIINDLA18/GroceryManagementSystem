package com.grocery;
	
	import java.sql.*;

	public class GroceryStore {

	    public GroceryStore() {
	        insertDefaultItems(); // automatically insert using JDBC
	    }

	    // Insert default items using JDBC
	    private void insertDefaultItems() {

	        try {
	            Connection con = DBConnection.getConnection();

	            // Check if table is empty
	            String checkQuery = "SELECT COUNT(*) FROM items";
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery(checkQuery);

	            rs.next();
	            int count = rs.getInt(1);

	            if (count == 0) {

	                String query = "INSERT INTO items (id, name, price, packaging) VALUES (?, ?, ?, ?)";
	                PreparedStatement ps = con.prepareStatement(query);

	                insertItem(ps, 1, "Rice", 50, "1 Kg Pack");
	                insertItem(ps, 2, "Sugar", 40, "1 Kg Pack");
	                insertItem(ps, 3, "Milk", 30, "1 L Pack");
	                insertItem(ps, 4, "Oil", 120, "1 L Bottle");
	                insertItem(ps, 5, "Tea Powder", 90, "500 g Pack");
	                insertItem(ps, 6, "Chocolate", 100, "500 g Pack");

	                System.out.println("Default items inserted into database successfully!");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    private void insertItem(PreparedStatement ps, int id, String name, double price, String packaging)
	            throws Exception {

	        ps.setInt(1, id);
	        ps.setString(2, name);
	        ps.setDouble(3, price);
	        ps.setString(4, packaging);
	        ps.executeUpdate();
	    }

	    // Fetch items from database
	    void viewItems() {

	        try {
	            Connection con = DBConnection.getConnection();
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery("SELECT * FROM items");

	            while (rs.next()) {
	                System.out.println(
	                        rs.getInt("id") + " "
	                                + rs.getString("name") + " "
	                                + rs.getDouble("price") + " "
	                                + rs.getString("packaging"));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public Item getItemById(int id) {

	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "SELECT * FROM items WHERE id=?";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setInt(1, id);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                return new Item(
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getInt("price"),
	                        rs.getString("packaging")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return null;
	    }
	}