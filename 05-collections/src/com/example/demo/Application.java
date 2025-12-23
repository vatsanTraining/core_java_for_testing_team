package com.example.demo;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;
public class Application {

	
	public static void print(Collection<Player> objects) {
		
		for(Player eachPlayer :objects) {
			System.out.println(eachPlayer);
		}
	}
	
	public static void arrayListDemo() {
		
		List<Player> list = new ArrayList<>();
		
		list.add(new Player(1010, "Dravid", (short)27, LocalDate.of(1989, Month.OCTOBER, 12)));
		list.add(new Player(2010, "Dhurani", (short)37, LocalDate.of(1987, Month.OCTOBER, 1)));
		list.add(new Player(3010, "Dinesh", (short)47, LocalDate.of(1988, Month.OCTOBER, 21)));
		
		
		print(list);
				
	}
	
public static void hashSetDemo() {
		
		Set<Player> list = new HashSet<>();
		
		list.add(new Player(1010, "Dravid", (short)27, LocalDate.of(1989, Month.OCTOBER, 12)));
		list.add(new Player(2010, "Dhurani", (short)37, LocalDate.of(1987, Month.OCTOBER, 1)));
		list.add(new Player(3010, "Dinesh", (short)47, LocalDate.of(1988, Month.OCTOBER, 21)));
		list.add(new Player(3010, "Dinesh", (short)47, LocalDate.of(1988, Month.OCTOBER, 21)));
		
		
		System.out.println("Size"+ list.size());
		
		print(list);
		
	}

public static void treeSetDemo() {
	
	Set<Player> list = new TreeSet<>();
	
	list.add(new Player(1010, "Cheran", (short)27, LocalDate.of(1989, Month.OCTOBER, 12)));
	list.add(new Player(2010, "Dhurani", (short)37, LocalDate.of(1987, Month.OCTOBER, 1)));
	list.add(new Player(3010, "Anand", (short)47, LocalDate.of(1988, Month.OCTOBER, 21)));
	list.add(new Player(3010, "Anand", (short)47, LocalDate.of(1988, Month.OCTOBER, 21)));
	
	
	System.out.println("Size"+ list.size());
	
    print(list);
	
	
	
}

public static void mapDemo() {
	
	Map<Integer,Player> list = new HashMap<>();
	
	list.put(100,new Player(1010, "Dravid", (short)27, LocalDate.of(1989, Month.OCTOBER, 12)));
	list.put(101,new Player(2010, "Dhurani", (short)37, LocalDate.of(1987, Month.OCTOBER, 1)));
	list.put(102,new Player(3010, "Dinesh", (short)47, LocalDate.of(1988, Month.OCTOBER, 21)));
	list.put(102,new Player(3020, "Karthik", (short)57, LocalDate.of(1986, Month.MARCH, 21)));
	
	
  System.out.println(list.get(102));
  
	 Set<Integer> keys=list.keySet();
	 
	 for(Integer key: keys) {
		 
		 System.out.println(list.get(key));
	 }
}


	public static void main(String[] args) {
		
		arrayListDemo();
		
		hashSetDemo();
		
		treeSetDemo();
		
		mapDemo();
	}
}
