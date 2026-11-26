package leet.leet2352;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        System.out.println(m.equalPairs(new int[][]{{3,2,1},{1,7,6},{2,7,7}})); // 1
        System.out.println(m.equalPairs(new int[][]{{3,1,2,2},{1,4,4,5},{2,4,2,2},{2,4,2,2}})); // 3
        System.out.println(m.equalPairs(new int[][]{{13,13},{13,13}})); // 4
    }

    public int equalPairs(int[][] grid) {
        // map[key] = list of row
        HashMap<List<Integer>, Integer> row = new HashMap<>(){};
        for(int[] arr : grid){
            row.merge(Arrays.stream(arr).boxed().toList(), 1, Integer::sum);
        }
        // loop: list of column
        HashMap<List<Integer>, Integer> col = new HashMap<>();
        for(int i = 0; i < grid.length; i++){
            List<Integer> eachCol = new ArrayList<>();
            for(int j = 0; j < grid.length; j++){
                eachCol.add(grid[j][i]);
            }
            col.merge(eachCol, 1, Integer::sum);
        }

        // find equal r(i) -> c(i)
        int count = 0;
        for(List<Integer> r : row.keySet()) {
            for(List<Integer> c : col.keySet()) {
                if(r.equals(c)) {
                    count += row.get(r) * col.get(c);
                }
            }
        }
         return count;
    }
}
