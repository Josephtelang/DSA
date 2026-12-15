class Solution {
    public static class Points implements Comparable<Points>{
        int x;
        int y;
        int sqrDis;
        int idx;

        public Points(int x,int y ,int sqrDis,int idx){
            this.x=x;
            this.y=y;
            this.sqrDis = sqrDis;
            this.idx = idx;
        }

        @Override
        public int compareTo(Points p2){
            return Integer.compare(this.sqrDis,p2.sqrDis);
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Points> pq = new PriorityQueue<>();
        for(int i = 0 ; i< points.length ; i++){
            int sqrDis = points[i][0] * points[i][0] + points[i][1] * points[i][1];
            pq.add(new Points(points[i][0],points[i][1], sqrDis,i));
        }

        int result[][] = new int[k][2];

        for(int i=0 ; i<k; i++){
            result[i] = new int[]{pq.peek().x , pq.peek().y};
            pq.remove();
        }

        return result;
    }
}