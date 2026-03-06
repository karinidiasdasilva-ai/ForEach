public class ForEach {

    public static void main (String[] args) {
        String[] frutas = {"Banana","Laranja","Maça","Uva"};
        // for (int i = 0; 1 < frutas, length; 1++) 
        for (String fruta : frutas) {
            System.out.println("A fruta é: " + fruta);
        }
    }
}
