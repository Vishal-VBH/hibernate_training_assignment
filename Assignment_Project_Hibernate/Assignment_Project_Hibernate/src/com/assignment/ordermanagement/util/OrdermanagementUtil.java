package com.assignment.ordermanagement.util;

import java.sql.Connection;
import java.sql.SQLException;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import org.hibernate.engine.spi.SessionFactoryImplementor;

public class OrdermanagementUtil {

	private static final SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public static Connection getConnection() throws SQLException {

		SessionFactoryImplementor factory = sessionFactory.unwrap(SessionFactoryImplementor.class);

		ConnectionProvider connectionProvider = factory.getServiceRegistry().getService(ConnectionProvider.class);

		return connectionProvider.getConnection();
	}

}