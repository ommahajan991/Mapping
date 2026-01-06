package PassportMapping;

public class Main {

	public static void main(String[] args) {

		PersonDAO.printDetails();
		PersonDAO.UpdateAndDelete(6, 106);

		/**
		Person p1 = new Person(); 
		p1.setPerson_Id(1); 
		p1.setName("Allen");
		p1.setAge(25); 
		p1.setGender("Male");
		Passport pass1 = new Passport(); 
		pass1.setPid(101);
		pass1.setPassport_number("H2345678"); 
		pass1.setNationality("Indian");
		pass1.setIssuingCountry("India"); 
		pass1.setExpiryDate(LocalDate.of(2032, 6, 15));
		p1.setPassport(pass1); 
		PersonDAO.insert(p1, pass1);
		 
		
		Person p2 = new Person();
		p2.setPerson_Id(2);
		p2.setName("Brian");
		p2.setAge(28);
		p2.setGender("Male");
		Passport pass2 = new Passport();
		pass2.setPid(102);
		pass2.setPassport_number("J3456789");
		pass2.setNationality("Indian");
		pass2.setIssuingCountry("India");
		pass2.setExpiryDate(LocalDate.of(2031, 4, 20));
		p2.setPassport(pass2);
		PersonDAO.insert(p2, pass2);
		
		Person p3 = new Person();
		p3.setPerson_Id(3);
		p3.setName("Clara");
		p3.setAge(24);
		p3.setGender("Female");
		Passport pass3 = new Passport();
		pass3.setPid(103);
		pass3.setPassport_number("K4567890");
		pass3.setNationality("Indian");
		pass3.setIssuingCountry("India");
		pass3.setExpiryDate(LocalDate.of(2030, 9, 18));
		p3.setPassport(pass3);
		PersonDAO.insert(p3, pass3);
		
		Person p4 = new Person();
		p4.setPerson_Id(4);
		p4.setName("David");
		p4.setAge(31);
		p4.setGender("Male");
		Passport pass4 = new Passport();
		pass4.setPid(104);
		pass4.setPassport_number("L5678901");
		pass4.setNationality("Indian");
		pass4.setIssuingCountry("India");
		pass4.setExpiryDate(LocalDate.of(2033, 1, 10));
		p4.setPassport(pass4);
		PersonDAO.insert(p4, pass4);
		
		Person p5 = new Person();
		p5.setPerson_Id(5);
		p5.setName("Eva");
		p5.setAge(27);
		p5.setGender("Female");
		Passport pass5 = new Passport();
		pass5.setPid(105);
		pass5.setPassport_number("M6789012");
		pass5.setNationality("Indian");
		pass5.setIssuingCountry("India");
		pass5.setExpiryDate(LocalDate.of(2032, 11, 5));
		p5.setPassport(pass5);
		PersonDAO.insert(p5, pass5);
		
		Person p6 = new Person();
		p6.setPerson_Id(6);
		p6.setName("Frank");
		p6.setAge(35);
		p6.setGender("Male");
		Passport pass6 = new Passport();
		pass6.setPid(106);
		pass6.setPassport_number("N7890123");
		pass6.setNationality("Indian");
		pass6.setIssuingCountry("India");
		pass6.setExpiryDate(LocalDate.of(2034, 7, 22));
		p6.setPassport(pass6);
		PersonDAO.insert(p6, pass6);
		 **/
	}
}
