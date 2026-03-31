import java.util.*;

public class CollectionDemo
{
    public static void printCollection(Collection<String> collectionOne)
    {
        for (String element : collectionOne)
        {
            System.out.println(element);
        }
    }

    public static void printInteger(Collection<Integer> collectionTwo) {

        for (Integer intElement : collectionTwo){
            System.out.println(intElement);
        }

    }

    public static void main(String[] args)
    {
        Collection<String> listOne = new ArrayList<>();
        listOne.add("Amit");
        listOne.add("Deepak");
        printCollection(listOne);

        System.out.println("-----------");

        Collection<String> setOne = new HashSet<>();
        setOne.add("Kamal");
        setOne.add("Rahul");
        printCollection(setOne);


        Collection<Integer> listTwo = new ArrayList<>();
        listTwo.add(20);
        listTwo.add(40);
        printInteger(listTwo);

        System.out.println("-----------");

        Collection<Integer> setTwo = new HashSet<>();
        setTwo.add(45);
        setTwo.add(75);
        printInteger(setTwo);



    }
}