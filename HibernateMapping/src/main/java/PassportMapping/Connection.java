package PassportMapping;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

public class Connection {

	public static EntityManager createConnection() {
		return Persistence.createEntityManagerFactory("postgres").createEntityManager();
	}
}