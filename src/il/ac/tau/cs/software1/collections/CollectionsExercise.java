package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> auxMap = new HashMap<Character,Integer>(); 
		Map<Character, Map<String, Integer>> counts = new HashMap<>(); // 
		for(Map<Character,Set<String>> m: mapsList){
			for(Map.Entry<Character,Set<String>> entry: m.entrySet()){
				Character key = entry.getKey();
				Set<String> s = entry.getValue();
				if(!auxMap.containsKey(key)){
					auxMap.put(key, 0);
					counts.put(key, new HashMap<>());  
				}
				Map<String, Integer> strCounts = counts.get(key); 
           		 for (String str : s) {                         
             	   int newCount = strCounts.getOrDefault(str, 0) + 1;
             	   strCounts.put(str, newCount);
             	   if (newCount > auxMap.get(key)) {            
              	      auxMap.put(key, newCount);
					}
				}
			}

				
		}
		return auxMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> comp = new Comparator<Integer>(){
			@Override
			public int compare(Integer a, Integer b){
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, comp);

		return result;
	}
		
	}



