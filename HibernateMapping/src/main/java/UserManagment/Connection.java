package UserManagment;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

public class Connection {
	
	public static EntityManager getConnection() {
		return Persistence.createEntityManagerFactory("postgres").createEntityManager();
	}
}