//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Ordinamento ord;
        int[] array = {5, 8, 7, 9, 3, 9, 2, 1, 6};
        int dl = array.length;

        ord = new Ordinamento(array);

        System.out.println( "Array non ordinato:\n   " + ord.toStringArray() ); //Stampa array disordinato
        ord.selectionSort(); //Chiamata metodo selectionSort()
        System.out.println( "Array ordinato con selection sort:\n   " + ord.toStringArray() ); //Stampa array ordinato

        ord.setArrayEsempio();
        System.out.println( "\nArray non ordinato:\n   " + ord.toStringArray() );
        ord.bubbleSort();
        System.out.println( "Array ordinato con bubble sort:\n   " + ord.toStringArray() );

        ord.setArrayEsempio();
        System.out.println( "\nArray non ordinato:\n   " + ord.toStringArray() );
        ord.insertionSortCrescente();
        System.out.println( "Array ordinato con insertion sort:\n   " + ord.toStringArray() );

    }

}