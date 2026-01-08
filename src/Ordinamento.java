public class Ordinamento {

    private int[] array;
    private int dl;

    Ordinamento(int[] array){
        this.array = array;
        this.dl = array.length;
    }

    public void selectionSort(){
        int temp, pos_min;
        for(int i=0; i<dl-1; i++){
            pos_min = i;
            for(int j=i+1; j<dl; j++){
                if( array[pos_min] > array[j] ){
                    pos_min = j;
                }
            }
            if(pos_min != i){
                temp = array[i];
                array[i] = array[pos_min];
                array[pos_min] = temp;
            }
        }
    }

    public void bubbleSort(){
        boolean scambio;
        int j = this.dl;
        int temp;
        do{
            scambio = false;
            for(int i=0; i<j-1; i++){
                if( array[i] > array[i+1] ){
                    temp = array[i];
                    array[i] = array[i+1];
                    array[i+1] = temp;
                    scambio = true;
                }
            }
            j -= 1;
        }while(scambio);
    }

    public void insertionSortCrescente(){
        int temp, j;
        for( int i=1; i<dl; i++){
            j = i;
            while( j>0 && array[j-1] > array[j] ){
                temp = array[j];
                array[j] = array[j-1];
                array[j-1] = temp;
                j--;
            }
        }
    }

    public void setArrayEsempio(){
        this.array = new int[]{5, 8, 7, 9, 3, 9, 2, 1, 6};
        this.dl = array.length;
    }

    public String toStringArray(){
        String str = "";
        for(int i=0; i<dl; i++){
            str += " " + array[i];
        }
        return str;
    }

}
