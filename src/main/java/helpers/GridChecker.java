package helpers;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GridChecker {
    String[][] grid;
    public List<Point> pointList;

    public GridChecker(String[][] data) {
        this.grid = data;
    }

    public boolean checkUp(String s, int row, int col) {
       if(row == 0){
           return false;
       }
       return grid[row-1][col].equals(s);
    }

    public boolean checkDown(String s, int row, int col) {
        if(row == grid.length-1){
            return false;
        }
        return grid[row+1][col].equals(s);
    }

    public boolean checkLeft(String s, int row, int col) {
        if(col == 0){
            return false;
        }
        return grid[row][col-1].equals(s);
    }

    public boolean checkRight(String s, int row, int col) {
        if(col == grid[0].length-1){
            return false;
        }
        return grid[row][col+1].equals(s);
    }

    public boolean checkUpLeft(String s, int row, int col) {
        if(col == 0 || row == 0){
            return false;
        }
        return grid[row-1][col-1].equals(s);
    }

    public boolean checkUpRight(String s, int row, int col) {
        if(col == grid[row].length-1 || row == 0){
            return false;
        }
        return grid[row-1][col+1].equals(s);
    }

    public boolean checkDownLeft(String s, int row, int col) {
        if(col == 0 || row == grid.length-1){
            return false;
        }
        return grid[row+1][col-1].equals(s);
    }
    public boolean checkDownRight(String s, int row, int col) {
        if(col == grid[row].length-1 || row == grid.length-1){
            return false;
        }
        return grid[row+1][col+1].equals(s);
    }

    public boolean validate(String s, int row, int col, int num) {
        int i =0;
        if(checkUp(s, row, col)){i++;}
        if(checkDown(s, row, col)){ i++;}
        if(checkLeft(s, row, col)){ i++;}
        if(checkRight(s, row, col)){ i++;}
        if(checkUpLeft(s, row, col)){ i++;}
        if(checkUpRight(s, row, col)){ i++;}
        if(checkDownLeft(s, row, col)){ i++;}
        if(checkDownRight(s, row, col)){ i++;}
        return i < num;
    }

    public long traverseValidation(String s,int num){
        long count = 0;
        pointList = new ArrayList<>();
        for(int i = 0; i < this.grid.length; i++){
            for(int j = 0; j < this.grid[i].length; j++){
                if(this.grid[i][j].equals(s)){
                    if(validate(s,i,j,num)) {
                        count++;
                        pointList.add(new Point(i, j));
                    }
                }
            }
        }
        return count;
    }

    public boolean markPoints(){
        if(pointList.isEmpty()){
            return true;
        }
        for(Point p : pointList){
            this.grid[p.x][p.y] = ".";
        }
        pointList.clear();
        return false;
    }
}
