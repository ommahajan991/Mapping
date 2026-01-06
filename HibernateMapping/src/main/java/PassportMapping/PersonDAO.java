package PassportMapping;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import Mapping.Connection;

public class PersonDAO {

	static EntityManager em = Connection.getConnection();
	static EntityTransaction et = em.getTransaction();

	public static void insert(Person p, Passport pp) {
		et.begin();
		em.persist(p);
		em.persist(pp);
		et.commit();
	}

	public static void UpdateAndDelete(int person_Id, int pid) {
		String jpql = "update person set passport_pid = null where person_id = ?1";
		Query query = em.createNativeQuery(jpql);
		query.setParameter(1, person_Id);

		String spql = "delete from person p where person_id = ?2";
		Query query2 = em.createNativeQuery(spql);
		query2.setParameter(2, person_Id);

		String tpql = "delete from passport p where pid = ?3";
		Query query3 = em.createNativeQuery(tpql);
		query3.setParameter(3, pid);

		et.begin();
		query.executeUpdate();
		query2.executeUpdate();
		query3.executeUpdate();
		et.commit();
		System.out.println("Person Passport ID was Updated");
		System.out.println("Person Info of was Deleted");
		System.out.println("Passport Info of was Deleted");
	}

	public static void printDetails() {
		String jpql = "select p from Person p";
		Query query = em.createQuery(jpql);
		List<Person> list = query.getResultList();

		String pql = "select p from Passport p";
		Query query2 = em.createQuery(pql);
		List<Passport> list2 = query2.getResultList();
		
		try {
			FileWriter fw = new FileWriter("details.txt");
			BufferedWriter bw = new BufferedWriter(fw);
			for (Person p : list) {
				bw.write("Name : " + p.getName());
				bw.newLine();
				bw.write("Age : " + p.getAge());
				bw.newLine();
				bw.write("Gender : " + p.getGender());
				bw.newLine();
				bw.write("---------------------------");
				bw.newLine();
			}
			for (Passport ps : list2) {
				bw.write("Passport ID : " + ps.getPid());
				bw.newLine();
				bw.write("Passport Number : " + ps.getPassport_number());
				bw.newLine();
				bw.write("Issuing Country : " + ps.getIssuingCountry());
				bw.newLine();
				bw.write("Expiry Date : " + ps.getExpiryDate());
				bw.newLine();
				bw.write("---------------------------");
				bw.newLine();
			}
			bw.close();
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}