class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        if (position.length == 1) return 1;

        HashMap<Integer, Integer> speedMap = new HashMap<>();

        for (int i = 0; i < position.length; i++) {
            speedMap.put(position[i], speed[i]);
        }

        int[] sortedPos = position;
        Arrays.sort(sortedPos);
        for (int i = 0; i < sortedPos.length / 2; i++) {
            int temp = sortedPos[i];
            sortedPos[i] = sortedPos[sortedPos.length - 1 - i];
            sortedPos[sortedPos.length - 1 - i] = temp;
        }
        Stack<Double> timeStack = new Stack<>();

        for (int i = 0; i < sortedPos.length; i++) {
            int carSpeed = speedMap.get(sortedPos[i]);
            double time = (double) (target - sortedPos[i]) / carSpeed;

            if (!timeStack.isEmpty() && timeStack.peek() >= time) {
                continue;
            }

            timeStack.push(time);
        }
        return timeStack.size();

    }
}
