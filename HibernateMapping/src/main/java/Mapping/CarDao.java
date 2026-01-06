package Mapping;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

public class CarDao {
	static EntityManager em = Connection.getConnection();
	static EntityTransaction et = em.getTransaction();

	public static void insertCarAndEngine(int id, String brand, int eid, String cc, String mileage) {
		Car c = new Car();
		Engine e = new Engine();
		c.setId(id);
		c.setBrand(brand);
		e.setId(eid);
		e.setCc(cc);
		e.setMileage(mileage);
		c.setEngine(e);
		et.begin();
		em.persist(c);
		em.persist(e);
		et.commit();
		System.out.println("Car inserted : " + c.getBrand());
	}
	
	public static void updateAndDelete(int id) {
		String query1 = "update car set engine_id = null where id = ?1";
		Query q = em.createNativeQuery(query1);
		q.setParameter(1, id);
		String query2 = "delete from engine where id = ?1";
		Query q2 = em.createNativeQuery(query2);
		q2.setParameter(1, id);
		et.begin();
		q.executeUpdate();
		q2.executeUpdate();
		et.commit();
		System.out.println("Deleted");
	}

	public static void findByCarBrand(String brand) {
		String jpql = "select c from Car c where c.brand = ?1";
		Query query = em.createQuery(jpql);
		query.setParameter(1, brand);
		query.getResultList().forEach(System.out::println);
	}

	public static void updateByCarId(int id, String brand) {
		String jpql = "UPDATE Car c SET c.brand = :brand WHERE c.id = :id";
		et.begin();
		Query query = em.createQuery(jpql);
		query.setParameter("brand", brand);
		query.setParameter("id", id);
		int rowsUpdated = query.executeUpdate();
		et.commit();
		System.out.println(rowsUpdated + " record(s) updated");
	}

	public static void deleteCarAndEngine(int id) {
		Car c = em.find(Car.class, id);
		et.begin();
		em.remove(c);
		Engine e = c.getEngine();
		em.remove(e);
		et.commit();
		System.out.println("Car And Engine are Removed : " + c.getBrand());
	}

	public static void deleteByCarID(int id) {
		String jpql = "delete from Car c where c.id = ?1";
		et.begin();
		Query query = em.createQuery(jpql);
		query.setParameter(1, id);
		et.commit();
		System.out.println("Car deleted");
		Car car = (Car) query.getResultList().get(0);
		Engine e = car.getEngine();
		deleteByEngineID(e.getId());
	}

	public static void deleteByEngineID(int id) {
		String jpql = "delete from Engine e where e.id = ?1";
		et.begin();
		Query query = em.createQuery(jpql);
		query.setParameter(1, id);
		et.commit();
		System.out.println("Engine deleted");
	}

	public static void findByEngine() {
		String jpql = "select engine from Engine engine";
		et.begin();
		Query query = em.createQuery(jpql);
		query.getResultList().forEach(System.out::println);
	}
}