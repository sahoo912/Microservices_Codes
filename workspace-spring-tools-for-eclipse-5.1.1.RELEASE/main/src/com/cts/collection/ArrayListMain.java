package com.cts.collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public class ArrayListMain {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		//maintains insertion order
		//allows duplicate values
		//allows multiple null values
		list.add(10);
		list.add(10);
		list.add(20);
		list.add(null);
		list.add(null);
		list.add(30);
		list.add(30);
		System.out.println(list);//why not getting hashcode?
		
		//way 1:Iterator
		System.out.println("Iterating using iterator");
		Iterator<Integer> it = list.iterator();//iterator is method of list as arraylist is child it can also use i.e chil_obj.iterator()
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//way 2:(only for list based classes), AVG: both forward and backward
		//ListIterator
		ListIterator<Integer> itr = list.listIterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		while(itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
		
		//way 3: normal for loop
		System.out.println("Iterating using for loop: ");
		for(int i = 0 ; i<list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		//way 4: enhanced for loop
		System.out.println("Iterating using Enhanced for loop: ");
		for(Integer i : list) {
			System.out.println(i);
		}
		
		//way 5: for each
		System.out.println("Iterating using for each: ");
		list.forEach(i -> System.out.println(i));
		
		
	}

}
