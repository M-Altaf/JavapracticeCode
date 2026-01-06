package collection_framwork;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

//        *********** Arrays sorting with comparetor implementation **********
//class  StringLangthComparetor  implements Comparator<Integer>{
//
//    @Override
//    public int compare(Integer o1, Integer o2) {
//        return o1-o2 ;
//    }
//}
public class CollectionFramwork {
   public static void main(String[] args){
//       ArrayList<Integer>  list = new ArrayList<>();
//       list.add(1);
//       list.add(30);
//       list.add(60);
//       System.out.println(list.get(1));
//       System.out.println(list.get(0));
//       System.out.println(list.get(2));
//       List<Integer> word= Arrays.asList(4,5,6,7);
//       word.sort(new StringLangthComparetor());
//       System.out.println(word);

//         ************* linkedLIist in java *************
//       LinkedList<Integer> linkedList =new LinkedList<>();
//       linkedList.add(1);
//       linkedList.add(2);
//       linkedList.add(3);
//
//       linkedList.addFirst(0);
//       linkedList.addLast(4);
//       System.out.println(linkedList);
//       linkedList.removeIf(x-> x % 2 ==0);
//       System.out.println(linkedList);

//     ********* VECTOR INT LIST *************

//       Vector<Integer> vector = new Vector<>(5, 3);
//
//       vector.add(1);
//       vector.add(2);
//       vector.add(4);
//       System.out.println(vector.capacity());
//       vector.add(5);
//       vector.add(1);
//       vector.add(2);
//       vector.add(4);
//       System.out.println(vector.capacity());

//        *************** STACK IN LIST **************
//      Stack<Integer> stack = new Stack<>();
//      stack.push(1);
//      stack.push(2);
//      stack.push(3);
//      stack.pop();
//      System.out.println(stack);

//      *************** COPYWRITEARRAYLIST IN LIST ******************

//      CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
//       copyOnWriteArrayList.add("milk");
//       copyOnWriteArrayList.add("eggs");
//      copyOnWriteArrayList.add("fruits");
//      System.out.println("Initiol Shoping list" + copyOnWriteArrayList);
//       for (String itoms : copyOnWriteArrayList){
//          if (itoms.equals("eggs")){
//             copyOnWriteArrayList.add("butter bread");
//             System.out.println("added butter bread wihle ");
//             System.out.println(copyOnWriteArrayList);
//
//          }
//       }

//        ***************  HASHMAP IN LIST **************
//       HashMap< Integer,String> map= new HashMap<>();
//       map.put( 3, "Altaf");
//       map.put(2,"Tahir");
//       map.put(1,"Inam");
//       String student = map.get(1);
//      System.out.println(student);


//       *************  SOREDMAP IN TRRESORT IMPLIMENTSSTION ***********8

       SortedMap<Integer, String>  map = new TreeMap<>();
       map.put(92,"altaf" );
       map.put(82 , "inam");
       map.put(54 ,"Tahir");
       System.out.println(map);


   }
   }
