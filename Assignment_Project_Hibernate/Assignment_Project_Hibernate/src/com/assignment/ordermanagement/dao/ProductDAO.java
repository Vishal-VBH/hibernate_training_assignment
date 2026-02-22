package com.assignment.ordermanagement.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.assignment.ordermanagement.entity.Order;
import com.assignment.ordermanagement.entity.Product;
import com.assignment.ordermanagement.util.OrdermanagementUtil;

public class ProductDAO {

	public void addProduct(Product product) {
		Session session = OrdermanagementUtil.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(product);
		transaction.commit();
		session.clear();

	}

	public List<Product> getAllProducts() {
		Session session = OrdermanagementUtil.getSessionFactory().openSession();
		List<Product> list = session.createQuery("from Product", Product.class).getResultList();
		session.close();
		return list;
	}

	public Product getProductById(long id) {
		Session session = OrdermanagementUtil.getSessionFactory().openSession();
		Product product = session.get(Product.class, id);
		product.getOrders().size();
		session.close();
		return product;
	}

	public void delete(long id) {
		Session session = OrdermanagementUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		Product product = session.get(Product.class, id);

		if (product != null) {

			for (Order order : product.getOrders()) {
				order.setProduct(null);
				session.remove(product);
			}

			product.getOrders().clear();

			session.remove(product);
		}

		tx.commit();
		session.close();
	}

	public void updateProduct(long id, double newPrice) {
		Session session = OrdermanagementUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		Product product = session.get(Product.class, id);
		if (product != null) {
			product.setPrice(newPrice);
		}

		tx.commit();
		session.close();
	}
}