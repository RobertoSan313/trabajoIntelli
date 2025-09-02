import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int suma = 0;
        ArrayList<Integer> nums = new ArrayList<>();

        int a = 0;
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(3);
        nums.add(4);
        nums.add(5);

        /*for (int i = 0; i < nums.size(); i++) {
            suma = suma + nums.get(i);
        }
         */

        for (int num : nums) {
            suma = suma + num;
        }
        System.out.println(suma);

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Jul");
        nombres.add("AAgo");
        nombres.add("Sep");
        nombres.add("Oct");
        nombres.add("Nov");
        nombres.add("Dic");

        System.out.println("Forech");
        for(String nombre : nombres){
            System.out.println(nombre);
        }
        System.out.println("For indexado");

        for(int i = 0; i < nombres.size() ; i++) {
            System.out.println("* " + nombres.get(i));
        }

        System.out.println("While");
        while (a < nombres.size()){
            System.out.println("* " + nombres.get(a));
            a ++;
        }

    }
}
