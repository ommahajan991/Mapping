package Mapping;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class Main {

	static EntityManager em = Connection.getConnection();
	static EntityTransaction et = em.getTransaction();
	
	public static void main(String[] args) {
		
		/**
		CarDao.insertCarAndEngine(100, "Skoda", 100, "2500", "16kmpl");
		CarDao.findByEngine();
		CarDao.updateByCarId(100, "Kia");
		CarDao.findByCarBrand("KIA");
		CarDao.deleteByCarID(100);
		CarDao.deleteByEngineID(100);
		CarDao.deleteCarAndEngine(100);
		CarDao.updateAndDelete(100);
		 **/
		
		Car c1 = new Car();
		c1.setId(400);
		c1.setBrand("Ferrari");
		
		Engine e1 = new Engine();
		e1.setId(400);
		e1.setCc("6000cc");
		e1.setMileage("8kmpl");
		
		c1.setEngine(e1);
		
		et.begin();
		em.persist(c1);
		et.commit();
		
		
	}
}