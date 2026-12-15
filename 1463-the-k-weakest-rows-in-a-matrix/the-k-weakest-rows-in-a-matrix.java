class Solution {
    public static class Row implements Comparable<Row>{
        int soliderCount;
        int idx;
        public Row(int soliderCount, int idx){
            this.soliderCount = soliderCount;
            this.idx = idx;
        }

        @Override
        public int compareTo(Row r2){
            if(this.soliderCount == r2.soliderCount){
                return this.idx - r2.idx;
            }
            else{
                return this.soliderCount - r2.soliderCount;
            }
        }
    }
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<Row> pq = new PriorityQueue<>();

        for(int i= 0 ; i<mat.length; i++){
            int count = 0;
            for(int j=0 ; j<mat[0].length ; j++){
                count += mat[i][j] == 1? 1 :0;
            }
            pq.add(new Row(count,i));
        }

        int result[] = new int[k];

        for(int i = 0 ; i<k ; i++){
            result[i] = pq.remove().idx;
        }

        return result;
        
    }
}