package com.assignment.ordermanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.assignment.ordermanagement.util.OrdermanagementUtil;

public class OrdersDAO {

	public void placeOrder(long prodId, int quantity) {

		Connection conn = null;
		PreparedStatement checkProductStmt = null;
		PreparedStatement recentOrderStmt = null;
		PreparedStatement updateStockStmt = null;
		PreparedStatement insertOrderStmt = null;
		ResultSet rs = null;

		try {

			conn = OrdermanagementUtil.getConnection();
			conn.setAutoCommit(false);

			String checkProductSql = "SELECT stock FROM product WHERE prodId = ? FOR UPDATE";

			checkProductStmt = conn.prepareStatement(checkProductSql);
			checkProductStmt.setLong(1, prodId);

			rs = checkProductStmt.executeQuery();

			if (!rs.next()) {
				System.out.println("Product does not exist.");
				conn.rollback();
				return;
			}

			int currentStock = rs.getInt("stock");

			String recentOrderSql = "SELECT 1 FROM orders " + "WHERE prodId = ? "
					+ "AND orderDate >= NOW() - INTERVAL '5 minutes'";

			recentOrderStmt = conn.prepareStatement(recentOrderSql);
			recentOrderStmt.setLong(1, prodId);

			ResultSet recentRs = recentOrderStmt.executeQuery();

			if (recentRs.next()) {
				System.out.println("Duplicate order detected within 5 minutes. Order rejected.");
				conn.rollback();
				return;
			}

			if (currentStock < quantity) {
				System.out.println("Insufficient stock.");
				conn.rollback();
				return;
			}

			int newStock = currentStock - quantity;

			if (newStock < 0) {
				System.out.println("Stock cannot go negative.");
				conn.rollback();
				return;
			}

			// Update stock
			String updateStockSql = "UPDATE product SET stock = ? WHERE prodId = ?";

			updateStockStmt = conn.prepareStatement(updateStockSql);
			updateStockStmt.setInt(1, newStock);
			updateStockStmt.setLong(2, prodId);
			updateStockStmt.executeUpdate();

			// Insert order
			String insertOrderSql = "INSERT INTO orders(orderDate, orderType, quantity, prodId) "
					+ "VALUES (NOW(), ?, ?, ?)";

			insertOrderStmt = conn.prepareStatement(insertOrderSql);
			insertOrderStmt.setString(1, "ONLINE");
			insertOrderStmt.setInt(2, quantity);
			insertOrderStmt.setLong(3, prodId);
			insertOrderStmt.executeUpdate();

			conn.commit();
			System.out.println("Order placed successfully.");

		} catch (Exception e) {

			try {
				if (conn != null)
					conn.rollback();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

			e.printStackTrace();

		} finally {
			try {
				if (conn != null) {
					conn.setAutoCommit(true);
					conn.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}