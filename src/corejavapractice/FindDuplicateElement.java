package corejavapractice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateElement {

	public static void main(String[] args) {
		//1.Brute Force
		//2.HashSet
		//3.HashMap<k,v>
		//4.Stream
		//Amazon ,GCP,Azure,Ali baba,SauceLabs
		
		String[] str= {"Amazon","GCP","Azure","Amazon","Ali baba","SauceLabs","Azure","GCP"};
		
		System.out.println("-------Brute Force-------");
		for(int i=0;i<str.length;i++) {
			for(int j=i+1;j<str.length;j++) {
				if(str[i].equals(str[j])) {
					System.out.println(str[i]);
				}
				
			}
		}
		
		System.out.println("-------Hash Set-------");
		
		Set<String> data = new HashSet<String>();
		
		for(String e:str) {
			if(data.add(e)==false) {
				System.out.println(e);
			}
		}
		
		System.out.println("-------Hash Map-------");
		
		Map<String,Integer> mapdata= new HashMap<String,Integer>();
		
		for(String e: str) {
			Integer count=mapdata.get(e);
			if(count == null) {
				mapdata.put(e, 1);
			}else {
				mapdata.put(e,++count);
			}
		}
		
		// Print All Duplicate Element
		
		Set<Entry<String,Integer>> enrtyset=mapdata.entrySet();
		
		for(Entry<String,Integer> enrty:enrtyset) {
			if(enrty.getValue()> 1) {
				System.out.println(enrty.getKey());
			}
		}
		System.out.println("-------Stream & Filter-------");
		Set<String> setdata = new HashSet<String>();
		Set<String> duset= Arrays.asList(str).stream().filter(e->!setdata.add(e)).collect(Collectors.toSet());
		System.out.println(duset);
	}

}
