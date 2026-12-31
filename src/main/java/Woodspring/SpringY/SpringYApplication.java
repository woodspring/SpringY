package Woodspring.SpringY;

import Woodspring.SpringY.Entity.Test2;
import Woodspring.SpringY.Entity.TestDigit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringYApplication {

	public static void main(String[] args) {
		TestDigit td =  new TestDigit();
		System.out.println("check 227 :"+td.check( 227));
		System.out.println("check 114 :"+td.check( 114));
		Test2 test2 = new Test2();


		System.out.println( "Test 2 HELLO WORLD" + test2.add( "HELLO", " WORLD"));
		Integer int1 = 4, int2 = 5;
		System.out.println( "Test 2 : 4 and 5: " + test2.add( int1, int2));
		//SpringApplication.run(SpringYApplication.class, args);
	}

}
