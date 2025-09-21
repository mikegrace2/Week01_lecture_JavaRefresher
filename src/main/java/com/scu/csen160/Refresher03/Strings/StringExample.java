package com.scu.csen160.Refresher03.Strings;

public class StringExample {
	  public static void main(String[] args) {
		  String one="Hello!";
		  String two="Current Score: 100";
		  String three="5 % 3";
		  
		  String sa = "This is a string literal";
		  
		  String sb = new String("This is another string");
		  char[] charArray = {'J', 'u', 'l', 'y'};
		  String sc = new String(charArray);

		  String s1 = "A string";
		  String s2 = "A string";
		  s2 = s2 + " that has been modified";
		  System.out.println(s1); // prints out "A string"
		  System.out.println(s2); // prints out "A string that has been modified"
		  
		  String city = "New York";
		  System.out.println(city.length()); // prints out 8
		  
		  String str1 = new String("How now brown cow?");
		  String str2 = new String("How now brown cow?");
		  
		  if (str1.equals(str2))
			  System.out.println("true");
		  
		  if (str1 == str1)
			  System.out.println("true");
		  
		  String city1 = "New York";
		  char ch = city1.charAt(2); // ch is assigned the value "w"

		  String ocean = "Atlantic Ocean";
		  int index1 = ocean.indexOf('a');       // index1 = 3
		  int index2 = ocean.lastIndexOf('a');   // index2 = 12
		  int index3 = ocean.indexOf('a', 4);    // index3 = 12
		  int index4 = ocean.lastIndexOf('a', 0);// index4 = -1
		  
		  String city2 = "San Francisco";
		  city2.startsWith("San F");  		// returns true
		  city2.startsWith("Francisco");		// returns false
		  city2.endsWith("sco");			// returns true
		  city2.endsWith("esco");			// returns false
		  city2.startsWith("San Francisco");	// returns true
		  city2.endsWith("San Francisco"); 	// returns true

		  String word = "meteorological";

		  System.out.println(word.substring(7));	
		  System.out.println(word.substring(0, 6));	
		  System.out.println(word.substring(5, 0));
		  
		  String firstName = "Joan";
		  String lastName = "Wright";
		  String fullName = firstName + " " + lastName;
		  System.out.println(fullName);  // prints out: Joan Wright
		  
		  String fearOfLongWords = "Hippopotomonst" + "rosesquipedaliophobia";

		  String sa1 = "Par";
		  String sa2 = s1.concat("is");
		  System.out.println(sa2);  // prints out “Paris”
		  String sa3 = " is the capital of France.";
		  String sa4 = sa2.concat(sa3);
		  System.out.println(sa4); // prints “Paris is the capital of France”
		  
		  String word1 = "banyan".replace('a', 'i'); 
		  String word2 = word1.replace('b', 'p');
		  String pie = " apple pie  ".trim();

		  "frieNd".toLowerCase();	// returns the string "friend"
		  "frieNd".toUpperCase();   // returns the string "FRIEND"
	  }
}
