import java.util.ArrayList;
import java.util.Arrays;

public class searchMatrix {
    public static boolean searchmatrix(ArrayList<ArrayList<Integer>> matrix, int target){
        int n = matrix.size();
        int m = matrix.get(0).size();
        for(int i = 0; i<n ; i++){
            for(int j = 0 ; j<m ; j++){
                if(matrix.get(i).get(j) == target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        matrix.add(new ArrayList<>(Arrays.asList(1,2,3)));
        matrix.add(new ArrayList<>(Arrays.asList(4,5,6)));
        matrix.add(new ArrayList<>(Arrays.asList(7,8,9)));

        boolean result = searchmatrix(matrix, 8);
        System.out.println(result? "true" : "false");
    }
}
