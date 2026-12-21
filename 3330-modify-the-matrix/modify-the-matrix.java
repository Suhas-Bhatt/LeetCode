import java.util.*;
class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
        int m=matrix[0].length;
        int n=matrix.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==-1){
                    int max=-1;
                    for(int k=0;k<n;k++){
                        max=Math.max(max,matrix[k][j]);
                    }
                    matrix[i][j]=max;
                }
            }
        }
        return matrix;
    }
}