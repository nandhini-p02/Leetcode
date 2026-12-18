class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int startRow=0;
        int startCol=0;
        int endRow=matrix.length-1;
        int endCol=matrix[0].length-1;
        List <Integer> list = new ArrayList<>();

        while(startRow<=endRow && startCol<=endCol){
            //top
            for(int j=startCol;j<=endCol;j++){
                list.add(matrix[startRow][j]);
            }

            //right
            for(int i=startRow+1;i<=endRow;i++){
                 list.add(matrix[i][endCol]);
            }
            //bottom
            for(int j=endCol-1;j>=startCol;j--){
                if(startRow == endRow){ 
                    break;
                 }
                list.add(matrix[endRow][j]);
            }
            //left
            for(int i=endRow-1;i>startRow;i--){
                  if(startCol == endCol){ 
                    break;
                 }
                list.add(matrix[i][startCol]);
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    return list;
    }
}


//method 2:
//other way to apply condition
// bottom
// if (startRow < endRow) {
//     for (int j = endCol - 1; j >= startCol; j--) {
//         list.add(matrix[endRow][j]);
//     }
// }

// // left
// if (startCol < endCol) {
//     for (int i = endRow - 1; i > startRow; i--) {
//         list.add(matrix[i][startCol]);
//     }
// }
// - startRow < endRow: Ensures there is another row to traverse at the bottom.
// - startCol < endCol: Ensures there is another column to traverse on the left.