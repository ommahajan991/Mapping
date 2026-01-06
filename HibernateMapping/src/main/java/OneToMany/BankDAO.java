package OneToMany;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

public class BankDAO {

	static EntityManager em = Connection.getConnection();
	static EntityTransaction et = em.getTransaction();

	public static void addCustomers(String location, int id, String name, String email, String phonenumber) {
		String jpql = "select b from Bank b where b.location = ?1";
		Query query = em.createQuery(jpql);
		query.setParameter(1, location);
		
		Bank bank = (Bank) query.getSingleResult();
		List<Customer> list = bank.getCustomer();
		
		Customer c = new Customer();
		c.setId(id);
		c.setName(name);
		c.setEmail(email);
		c.setPhonenumber(phonenumber);
		list.add(c);
		bank.setCustomer(list);
		et.begin();
		em.persist(c);
		em.merge(bank);
		et.commit();
	}

	public static void deleteByCustomerID(int c) {
		String jpql = "delete from bank_customer where customer_id = ?1";
		Query query1 = em.createNativeQuery(jpql);
		query1.setParameter(1, c);
		String spql = "delete from customer where id = ?1";
		Query query2 = em.createNativeQuery(spql);
		query2.setParameter(1, c);
		et.begin();
		query1.executeUpdate();
		query2.executeUpdate();
		et.commit();

	}

	public static void deleteByBankID(int c) {
		String jpql = "delete from bank where id = ?1";
		Query query1 = em.createNativeQuery(jpql);
		query1.setParameter(1, c);
		et.begin();
		query1.executeUpdate();
		et.commit();
	}

}