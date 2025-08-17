import java.util.ArrayList;
import java.util.Arrays;
public class rowWithMax1s {

public static int rowwithMax1s(ArrayList<ArrayList<Integer>> matrix, int n, int m){
    int cnt_max = 0;
    int index = -1;

    for(int i = 0; i<n; i++){
        int cnt_ones = 0;
        for(int j = 0; j<m; j++){
            cnt_ones = cnt_ones + matrix.get(i).get(j);
            if(cnt_ones > cnt_max){
                cnt_max = cnt_ones;
                index = i;
            }
        }
    }
    return index;
}

public static void main(String[] args){
    ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
    matrix.add(new ArrayList<>(Arrays.asList(0,0,0)));
    matrix.add(new ArrayList<>(Arrays.asList(0,0,1)));
    matrix.add(new ArrayList<>(Arrays.asList(1,1,0)));
    int n = 3;
    int m = 3;
    System.out.println("The row with maximum number of 1's is: "+rowwithMax1s(matrix, n, m));
}
}
