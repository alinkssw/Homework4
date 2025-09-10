import java.util.ArrayList;
import java.util.HashMap;


public class Zadanie2 {
    public static void main(String[] args) {
        HashMap<String, ArrayList<Integer>> stateHolidays = new HashMap<>();
        ArrayList<Integer> date = new ArrayList<>();
        date.add(1);
        date.add(7);
        stateHolidays.put("january", date);
        date = new ArrayList<>();
        date.add(23);
        stateHolidays.put("february", date);
        date = new ArrayList<>();
        date.add(8);
        stateHolidays.put("march", date);
        date = new ArrayList<>();
        date.add(1);
        date.add(9);
        stateHolidays.put("may", date);
        date = new ArrayList<>();
        date.add(12);
        stateHolidays.put("june", date);
        date = new ArrayList<>();
        date.add(4);
        stateHolidays.put("november", date);
        System.out.println(stateHolidays);
    }
}