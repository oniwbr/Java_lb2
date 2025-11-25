import graph.Graph;
import java.util.Scanner;

public class Main {

    private static Graph<String> graph;
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("1. Ориентированный");
        System.out.println("2. Неориентированный");
        System.out.println("Выберите тип графа: ");

        int type = readGraphType();
        graph = new Graph<>(type == 1);

        boolean run = true;

        while (run) {
            printMenu();
            int choice = readInt();

            switch (choice) {
                case 1 -> addVertexMenu();
                case 2 -> addEdgeMenu();
                case 3 -> removeVertexMenu();
                case 4 -> removeEdgeMenu();
                case 5 -> graph.printWholeListAdjacent();
                case 6 -> dfsMenu();
                case 7 -> bfsMenu();
                case 8 -> cycleMenu();
                case 9 -> run = false;
                default -> System.out.println("Неверный ввод.");
            }
        }

        System.out.println("Работа завершена.");
    }

    private static void printMenu() {
        System.out.println("\nМеню:");
        System.out.println("1. Добавить вершину");
        System.out.println("2. Добавить ребро");
        System.out.println("3. Удалить вершину");
        System.out.println("4. Удалить ребро");
        System.out.println("5. Показать граф");
        System.out.println("6. DFS");
        System.out.println("7. BFS");
        System.out.println("8. Проверить на цикл");
        System.out.println("9. Выход");
    }

    private static void addVertexMenu() {
        System.out.print("Введите имя вершины: ");
        graph.addVertex(input.next());
    }

    private static void addEdgeMenu() {
        System.out.print("От: ");
        String f = input.next();
        System.out.print("До: ");
        String t = input.next();
        System.out.print("Вес: ");
        int w = readInt();
        graph.addEdge(f, t, w);
    }

    private static void removeVertexMenu() {
        System.out.print("Введите вершину: ");
        graph.removeVertex(input.next());
    }

    private static void removeEdgeMenu() {
        System.out.print("От: ");
        String f = input.next();
        System.out.print("До: ");
        String t = input.next();
        graph.removeEdge(f, t);
    }

    private static void dfsMenu() {
        System.out.print("Начало DFS: ");
        graph.dfs(input.next());
    }

    private static void bfsMenu() {
        System.out.print("Начало BFS: ");
        graph.bfs(input.next());
    }

    private static void cycleMenu() {
        if (graph.cycleDirected())
            System.out.println("Цикл найден.");
        else
            System.out.println("Цикл не найден.");
    }

    private static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Ошибка, введите число: ");
            input.next();
        }
        return input.nextInt();
    }

    private static int readGraphType() {
        while (true) {
            System.out.println("Выберите тип графа");
            System.out.println("1. Ориентированный");
            System.out.println("2. Неориентированный");
            System.out.print("Ваш выбор: ");

            String s = input.nextLine().trim();
            if (s.equals("1") || s.equals("2")) {
                return Integer.parseInt(s);
            }

            System.out.println("Ошибка: вы можете ввести 1 или 2.\n");
        }
    }
}
