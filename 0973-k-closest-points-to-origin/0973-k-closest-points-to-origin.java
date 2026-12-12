
class Solution {

    class Pair implements Comparable<Pair> {
        int x, y;

        Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getDistance() {
            return x * x + y * y;
        }

        @Override
        public int compareTo(Pair that) {
            return that.getDistance() - this.getDistance();
        }
    }

    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for (int[] point : points) {

            int x = point[0];
            int y = point[1];

            pq.offer(new Pair(x, y));

            if (pq.size() > k) {
                pq.poll();
            }
        }

        int[][] ans = new int[k][2];
        int i = 0;

        while (!pq.isEmpty()) {
            Pair obj = pq.poll();

            ans[i][0] = obj.x;
            ans[i][1] = obj.y;

            i++;
        }

        return ans;
    }
}
