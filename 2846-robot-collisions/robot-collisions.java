class Pair {
    int position, health, index;
    char direction;

    Pair(int position, int health, char direction, int index) {
        this.position = position;
        this.health = health;
        this.direction = direction;
        this.index = index;
    }
    
    public String toString() {
        return "(" + position + ", " + health + ", " + direction + ", " + index + ")";
    }
}

class Solution {

    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        Pair[] pair = new Pair[n];
        for (int i = 0; i < n; i++) {
            pair[i] = new Pair(positions[i], healths[i], directions.charAt(i), i);
        }
        Arrays.sort(pair, (a, b) -> a.position - b.position);
        Stack<Pair> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            Pair curr = pair[i];
            if (pair[i].direction == 'R') {
                stack.push(pair[i]);
            } else {
                while (!stack.isEmpty() && stack.peek().direction == 'R') {
                    Pair top = stack.peek();

                    if (top.health < curr.health) {
                        stack.pop();
                        curr.health--;
                    } else if (top.health == curr.health) {
                        stack.pop();
                        curr = null;
                        break;
                    } else {
                        top.health--;
                        curr = null;
                        break;
                    }
                }

                if (curr != null) {
                    stack.push(curr);
                }
            }
        }
        List<Pair> survivors = new ArrayList<>(stack);
        Collections.sort(survivors, (a, b) -> a.index - b.index);

        List<Integer> result = new ArrayList<>();
        for (Pair p : survivors) {
            result.add(p.health);
        }

        return result;

    }
}