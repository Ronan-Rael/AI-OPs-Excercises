package com.lambda.person;

import java.util.Arrays;
import java.util.List;

public class UsePerson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  List<Person> personList= Arrays.asList(
					new Person(" Sams","DSouza",21),
					new Person(" Marry","James",22),
					new Person(" Maggi","Rouf",23));
		  
		  // Without lambda
		  for (Person p : personList) {
			  System.out.println(p);
		  }
		  
		  personList.forEach((x) -> System.out.println(x.getFirstName() + " " + x.getAge()));
	}

}
