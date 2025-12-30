import java.util.ArrayList;
import java.util.List;

public class WildCard {
    public void wildCard(List<?> myList){
        System.out.println(myList);
    }
    public static void main(String[] args){
        WildCard wildCard = new WildCard();
        List<Integer> myList = new ArrayList<>();
        myList.add(21);
        myList.add(43);
        List<String> StringList = new ArrayList<>();
        StringList.add("hello");
        StringList.add("happy people");
        wildCard.wildCard(myList);;
        wildCard.wildCard(StringList);
    }
}
