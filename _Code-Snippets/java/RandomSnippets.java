import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class RandomSnippets {
    public static void main(String[] args) {
        Random rand = new Random();

        // Random index in the array
        int[] list = {1, 2, 3, 4, 5};
        int v = list[rand.nextInt(list.length)];

        // [0, 1)
        System.out.println(Math.random());
        System.out.println(rand.nextDouble());

        // 0 to 9
        int randomInt = rand.nextInt(10);

        // 1 to 10
        randomInt = rand.nextInt(10) + 1;

        // N to M (inclusive)
        int N = 20, M = 30;
        randomInt = rand.nextInt(M - N + 1) + N;

        // ThreadLocalRandom is preferred in concurrent code and supports bounds directly
        randomInt = ThreadLocalRandom.current().nextInt(N, M + 1); // [N, M]
    }
}
