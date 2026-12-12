import java.util.*;

public static void bfs (int start, ArrayList<ArrayList<Integer>> graph, int n) {

	boolean[] visited = new boolean[n];

	Queue<Integer> q = new LinkedList<>();

	q.add(start);

	visited[start] = true;

	while (!q.isEmpty()) {

		int curr = q.poll();

		System.out.print(curr + " ");

		for (int neighbour : graph.get(curr)) {

			if (!visited[neighbour]) {

				visited[neighbour] = true;
				q.add(neighbour);

			}

		}

	}

}

public static void main(Strings [] args) {
	
	Scanner sc = new Scanner(System.in);

int n = sc.nextInt();
int m = sc.nextInt();

ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

for(int i = 0; i < n; i++) {

    graph.add(new ArrayList<>());

}

for (int i = 0; i < m; i++) {

	int u = sc.nextInt();
	int v = sc.nextInt();

	graph.get(u).add(v);
	graph.get(v).add(u);

}


for (int i = 0; i < n; i++) {

	System.out.println(graph.get(i));

}

}
