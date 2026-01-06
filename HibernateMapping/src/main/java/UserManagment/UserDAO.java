package UserManagment;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

public class UserDAO {
	
	static EntityManager em = Connection.getConnection();
	static EntityTransaction et = em.getTransaction();
	
	public static void insertUser(User u, UserProfile up) {
		et.begin();
		em.persist(u);
		em.persist(up);
		et.commit();
	}
	
	public static void updatebyID(int id) {
		String jpql = "update UserProfile set user_id = null where id = ?1";
		Query query = em.createNativeQuery(jpql);
		query.setParameter(1, id);
		et.begin();
		query.executeUpdate();
		et.commit();
	}
	
	public static void fetchData() {
		String jpql = "select u from UserProfile u";
		Query query = em.createQuery(jpql);
		List list = query.getResultList();
		list.stream().forEach(System.out::println);
	}
	
	public static void findbyID(int id) {
		String jpql = "select up from UserProfile up where up.id = ?1";
		Query query = em.createQuery(jpql);
		query.setParameter(1, id);
		List list = query.getResultList();
		list.stream().forEach(System.out::println);
	}
}
