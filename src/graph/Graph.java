package graph;

public class Graph<V> {
    private static class Edge {
        int to;
        int weight;
        Edge next;

        Edge(int to, int weight, Edge next) {
            this.to = to;
            this.weight = weight;
            this.next = next;
        }
    }

    private static class Vertex<V> {
        V value;
        Edge edges;

        Vertex(V value) {
            this.value = value;
            this.edges = null;
        }
    }

    private Vertex<V>[] vertices;
    private int size;
    private int capacity;
    private boolean isDirected;

    public Graph(boolean isDirected) {
        this.capacity = 10;
        this.size = 0;
        this.isDirected = isDirected;
        this.vertices = new Vertex[capacity];
    }

    public void addVertex(V v) {
        if (findIndexOfVertex(v) != -1) {
            System.out.println("Вершина уже существует.");
            return;
        }
        if (size == capacity) {
            resize();
        }
        vertices[size++] = new Vertex<>(v);
        System.out.println("Вершина добавлена.");
    }

    public void removeVertex(V v) {
        int idx = findIndexOfVertex(v);
        if (idx == -1) {
            System.out.println("Такой вершины нет.");
            return;
        }
        for (int i = 0; i < size; i++) {
            removeEdgeUtility(vertices[i].edges, idx);
        }
        for (int i = idx; i < size - 1; i++) {
            vertices[i] = vertices[i + 1];
        }
        size--;

        for (int i = 0; i < size; i++) {
            Edge e = vertices[i].edges;
            while (e != null) {
                if (e.to > idx) e.to--;
                e = e.next;
            }
        }
        System.out.println("Вершина удалена.");
    }

    public void addEdge(V from, V to, int weight) {
        int f = findIndexOfVertex(from);
        int t = findIndexOfVertex(to);

        if (f == -1 || t == -1) {
            System.out.println("Обе вершины должны существовать.");
            return;
        }

        if (edgeExists(f, t)) {
            System.out.println("Такое ребро уже существует.");
            return;
        }

        vertices[f].edges = new Edge(t, weight, vertices[f].edges);

        if (!isDirected) {
            vertices[t].edges = new Edge(f, weight, vertices[t].edges);
        }

        System.out.println("Ребро добавлено.");
    }

    public void removeEdge(V from, V to) {
        int frm = findIndexOfVertex(from);
        int t = findIndexOfVertex(to);

        if (frm == -1 || t == -1) {
            System.out.println("Обе вершины должны существовать.");
            return;
        }

        vertices[frm].edges = removeEdgeUtility(vertices[frm].edges, t);

        if (!isDirected) {
            vertices[t].edges = removeEdgeUtility(vertices[t].edges, frm);
        }

        System.out.println("Ребро удалено.");
    }

    public MyList<V> getAdjacent(V v) {
        int index = findIndexOfVertex(v);
        MyList<V> result = new MyList<>();

        if (index == -1) {
            System.out.println("Такой вершины нет.");
            return result;
        }

        Edge e = vertices[index].edges;
        while (e != null) {
            result.add(vertices[e.to].value);
            e = e.next;
        }

        return result;
    }

    public void printWholeListAdjacent() {
        if (size == 0) {
            System.out.println("Граф пуст.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(vertices[i].value + ": ");
            Edge e = vertices[i].edges;
            while (e != null) {
                System.out.print(vertices[e.to].value + "(" + e.weight + ") ");
                e = e.next;
            }
            System.out.println();
        }
    }

    public void bfs(V start) {
        int s = findIndexOfVertex(start);
        if (s == -1) {
            System.out.println("Такой вершины нет.");
            return;
        }

        boolean[] visited = new boolean[size];
        MyList<Integer> queue = new MyList<>();

        visited[s] = true;
        queue.add(s);
        System.out.print("BFS: ");
        int qpos = 0;
        while (qpos < queue.size()) {
            int cur = queue.get(qpos++);

            System.out.print(vertices[cur].value + " ");

            Edge e = vertices[cur].edges;
            while (e != null) {
                if (!visited[e.to]) {
                    visited[e.to] = true;
                    queue.add(e.to);
                }
                e = e.next;
            }
        }

        System.out.println();
    }

    public void dfs(V start) {
        int strt = findIndexOfVertex(start);
        if (strt == -1) {
            System.out.println("Такой вершины нет.");
            return;
        }

        boolean[] visited = new boolean[size];
        System.out.print("DFS: ");
        dfsUtility(strt, visited);
        System.out.println();
    }

    private void dfsUtility(int i, boolean[] visited) {
        visited[i] = true;
        System.out.print(vertices[i].value + " ");

        Edge e = vertices[i].edges;
        while (e != null) {
            if (!visited[e.to]) {
                dfsUtility(e.to, visited);
            }
            e = e.next;
        }
    }

    public boolean cycleDirected() {
        int[] state = new int[size];

        for (int i = 0; i < size; i++) {
            if (dfsCycleDir(i, state)) return true;
        }

        return false;
    }

    private boolean dfsCycleDir(int v, int[] state) {
        if (state[v] == 1) return true;
        if (state[v] == 2) return false;

        state[v] = 1;

        Edge e = vertices[v].edges;
        while (e != null) {
            if (dfsCycleDir(e.to, state)) return true;
            e = e.next;
        }

        state[v] = 2;
        return false;
    }

    public boolean CycleUndirected() {
        boolean[] visited = new boolean[size];

        for (int i = 0; i < size; i++) {
            if (!visited[i]) {
                if (dfsCycleUnd(i, -1, visited)) return true;
            }
        }
        return false;
    }

    private boolean dfsCycleUnd(int v, int parent, boolean[] visited) {
        visited[v] = true;

        Edge e = vertices[v].edges;
        while (e != null) {
            if (!visited[e.to]) {
                if (dfsCycleUnd(e.to, v, visited)) return true;
            } else if (e.to != parent) {
                return true;
            }
            e = e.next;
        }

        return false;
    }

    private int findIndexOfVertex(V v) {
        for (int i = 0; i < size; i++) {
            if (vertices[i].value.equals(v)) return i;
        }
        return -1;
    }

    private void resize() {
        capacity *= 2;
        Vertex[] newArr = new Vertex[capacity];
        for (int i = 0; i < size; i++) newArr[i] = vertices[i];
        vertices = newArr;
    }

    private boolean edgeExists(int from, int to) {
        Edge e = vertices[from].edges;
        while (e != null) {
            if (e.to == to) return true;
            e = e.next;
        }
        return false;
    }

    private Edge removeEdgeUtility(Edge head, int target) {
        if (head == null) return null;

        if (head.to == target) {
            return head.next;
        }

        Edge current = head;
        while (current.next != null) {
            if (current.next.to == target) {
                current.next = current.next.next;
                return head;
            }
            current = current.next;
        }

        return head;
    }
}