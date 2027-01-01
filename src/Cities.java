import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

/**
 * Task 2. Finds the minimum transportation cost between pairs of cities.
 *
 * Cities are vertices of a graph and direct connections are weighted edges.
 * All costs are positive, so Dijkstra's algorithm with a priority queue is used.
 * One query takes O((V + E) * log E) time, where V is the number of cities
 * and E is the number of connections.
 */
public class Cities {

    private static final long INFINITY = Long.MAX_VALUE;

    /** Returned when the destination cannot be reached (the task does not define this case). */
    private static final long NO_PATH = -1;

    /** A direct connection to the city with the given index. */
    private record Edge(int to, int cost) {
    }

    /** A queue entry: the city can be reached from the source with this total cost. */
    private record State(int city, long cost) {
    }

    public static void main(String[] args) throws IOException {
        try {
            System.out.print(solve(new InputReader(System.in)));
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
            // A non-zero exit code tells the caller that the program has failed.
            System.exit(1);
        }
    }

    /** Reads all tests and returns the answers, one per line. */
    private static String solve(InputReader input) throws IOException {
        StringBuilder output = new StringBuilder();

        int testCount = input.nextInt("number of tests", 0, Integer.MAX_VALUE);
        for (int test = 0; test < testCount; test++) {
            solveTest(input, output);
        }
        return output.toString();
    }

    /** Reads one test, answers all its queries and appends the answers to the output. */
    private static void solveTest(InputReader input, StringBuilder output) throws IOException {
        int cityCount = input.nextInt("number of cities", 0, Integer.MAX_VALUE);

        // Queries use city names while connections use indexes, so names are mapped to indexes.
        Map<String, Integer> indexByName = new HashMap<>();
        // connections.get(i) holds all direct connections of city i; index 0 is unused
        // because cities are numbered from 1 in the input.
        List<List<Edge>> connections = new ArrayList<>();
        connections.add(List.of());

        for (int city = 1; city <= cityCount; city++) {
            indexByName.put(input.nextToken(), city);

            int neighborCount = input.nextInt("number of neighbors", 0, Integer.MAX_VALUE);
            List<Edge> edges = new ArrayList<>();
            for (int i = 0; i < neighborCount; i++) {
                int neighbor = input.nextInt("neighbor index", 1, cityCount);
                // Dijkstra's algorithm would give wrong answers with negative costs.
                int cost = input.nextInt("transportation cost", 1, Integer.MAX_VALUE);
                edges.add(new Edge(neighbor, cost));
            }
            connections.add(edges);
        }

        int queryCount = input.nextInt("number of paths", 0, Integer.MAX_VALUE);
        for (int i = 0; i < queryCount; i++) {
            int source = findCity(indexByName, input.nextToken());
            int destination = findCity(indexByName, input.nextToken());
            output.append(findMinCost(connections, source, destination)).append('\n');
        }
    }

    /** Returns the index of the city, or throws IllegalArgumentException if it is not in the list. */
    private static int findCity(Map<String, Integer> indexByName, String name) {
        Integer index = indexByName.get(name);
        if (index == null) {
            throw new IllegalArgumentException("unknown city \"" + name + "\"");
        }
        return index;
    }

    /** Dijkstra's algorithm: returns the minimum path cost, or NO_PATH if there is no path. */
    private static long findMinCost(List<List<Edge>> connections, int source, int destination) {
        // minCost[i] is the lowest cost of reaching city i found so far.
        long[] minCost = new long[connections.size()];
        Arrays.fill(minCost, INFINITY);
        minCost[source] = 0;

        // The cheapest state is always taken first.
        PriorityQueue<State> queue = new PriorityQueue<>(Comparator.comparingLong(State::cost));
        queue.add(new State(source, 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();

            // Costs are positive, so once a city is taken from the queue its cost is final.
            // There is no need to process the rest of the graph.
            if (current.city() == destination) {
                return current.cost();
            }

            // PriorityQueue cannot update an entry in place, so a cheaper duplicate is added instead.
            // An outdated, more expensive entry is skipped here.
            if (current.cost() > minCost[current.city()]) {
                continue;
            }

            for (Edge edge : connections.get(current.city())) {
                // The sum is long: a single very expensive connection could overflow int.
                long newCost = current.cost() + edge.cost();
                if (newCost < minCost[edge.to()]) {
                    minCost[edge.to()] = newCost;
                    queue.add(new State(edge.to(), newCost));
                }
            }
        }
        return NO_PATH;
    }

    /**
     * Reads the input word by word, so line breaks and empty lines between tests do not matter.
     * BufferedReader is used because Scanner is much slower on large input.
     */
    private static final class InputReader {

        private final BufferedReader reader;
        private StringTokenizer tokenizer = new StringTokenizer("");

        InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        /** Returns the next word, or throws IllegalArgumentException if the input has ended. */
        String nextToken() throws IOException {
            while (!tokenizer.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) {
                    throw new IllegalArgumentException("unexpected end of input");
                }
                tokenizer = new StringTokenizer(line);
            }
            return tokenizer.nextToken();
        }

        /**
         * Returns the next word as an integer from min to max, or throws IllegalArgumentException.
         * The name describes the value in the error message.
         */
        int nextInt(String name, int min, int max) throws IOException {
            String token = nextToken();
            try {
                int value = Integer.parseInt(token);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Not an integer: reported below in the same way as a value out of range.
            }
            throw new IllegalArgumentException(
                    name + " must be an integer from " + min + " to " + max + ", but was \"" + token + "\"");
        }
    }
}
