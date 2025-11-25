import java.io.IOException;
import java.util.*;
import java.nio.file.*;
import java.util.stream.Collectors;

public class FirstClass {
    public static abstract class Product{
        protected Date created_at;
        protected int id;
        protected String name;
        protected int quantity;
        abstract public void show();
    }
    public static class ProductComparator implements Comparator<Product> {
        @Override
        public int compare(Product o1, Product o2) {
            int type = o1.getClass().getSimpleName().compareTo(o2.getClass().getSimpleName());
            if (type == 0) {
                return o1.id - o2.id;
            }
            return type;
        }
    }
    public static class Detail extends Product implements Comparable<Detail> {
        private String material;
        public Detail(int id, String material, int quantity, String name) {
            this.id = id;
            this.material = material;
            this.name = name;
            this.quantity = quantity;
            this.created_at = new Date();
        }
        @Override
        public void show() {
            IO.println(String.format("ID: %d", id));
            IO.println(String.format("Name: %s", name));
            IO.println(String.format("Material: %S", material));
            IO.println(String.format("Quantity: %d", quantity));
            IO.println(String.format("Created at: %s", created_at));
        }
        @Override
        public int compareTo(Detail o) {
            return this.material.compareTo(o.material);
        }
    }
    public static class Mechanism extends Product implements Comparable<Mechanism> {
        private String type;
        public Mechanism(int id, String name, int quantity, String type) {
            this.id = id;
            this.name = name;
            this.created_at = new Date();
            this.quantity = quantity;
            this.type = type;
        }
        @Override
        public void show() {
            IO.println(String.format("ID: %d", id));
            IO.println(String.format("Name: %s", name));
            IO.println(String.format("Type: %s", type));
            IO.println(String.format("Quantity: %d", quantity));
            IO.println(String.format("Created at: %s", created_at));
        }
        @Override
        public int compareTo(Mechanism o) {
            return this.type.compareTo(o.type);
        }

    }
    public static class MechanicalUnit extends Product implements Comparable<MechanicalUnit> {
        private int count_of_connections;
        public MechanicalUnit(int id, String name, int quantity,  int count_of_connections) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.count_of_connections = count_of_connections;
            this.created_at = new Date();
        }
        @Override
        public void show() {
            IO.println(String.format("ID: %d", id));
            IO.println(String.format("Name: %s", name));
            IO.println(String.format("Quantity: %d", quantity));
            IO.println(String.format("Created at: %s", created_at));
            IO.println(String.format("Count of connections: %d", count_of_connections));
        }
        @Override
        public int compareTo(MechanicalUnit o) {
            return this.count_of_connections - o.count_of_connections;
        }
    }


    public static void test1() {
        List<Detail> details = new ArrayList<>();
        List<Mechanism> mechanisms = new ArrayList<>();
        List<MechanicalUnit> units = new ArrayList<>();

        try {
            Files.lines(Paths.get("details.txt")).forEach(line -> {
                String[] p = line.split(",");
                if (p.length == 4) {
                    details.add(new Detail(
                            Integer.parseInt(p[0]),
                            p[1],
                            Integer.parseInt(p[2]),
                            p[3]
                    ));
                }
            });
        } catch (IOException e) {
            System.err.println("Error reading details.txt");
        }

        try {
            Files.lines(Paths.get("mechanisms.txt")).forEach(line -> {
                String[] p = line.split(",");
                if (p.length == 4) {
                    mechanisms.add(new Mechanism(
                            Integer.parseInt(p[0]),
                            p[1],
                            Integer.parseInt(p[2]),
                            p[3]
                    ));
                }
            });
        } catch (IOException e) {
            System.err.println("Error reading mechanisms.txt");
        }

        try {
            Files.lines(Paths.get("mechanical_units.txt")).forEach(line -> {
                String[] p = line.split(",");
                if (p.length == 4) {
                    units.add(new MechanicalUnit(
                            Integer.parseInt(p[0]),
                            p[1],
                            Integer.parseInt(p[2]),
                            Integer.parseInt(p[3])
                    ));
                }
            });
        } catch (IOException e) {
            System.err.println("Error reading mechanical_units.txt");
        }

        Collections.sort(details);
        Collections.sort(mechanisms);
        Collections.sort(units);

        Scanner scanner = new Scanner(System.in);
        String[] input;

        System.out.print("Detail (id,material,quantity,name): ");
        input = scanner.nextLine().split(",");
        if (input.length == 4) {
            details.add(new Detail(
                    Integer.parseInt(input[0]),
                    input[1],
                    Integer.parseInt(input[2]),
                    input[3]
            ));
        }

        System.out.print("Mechanism (id,name,quantity,type): ");
        input = scanner.nextLine().split(",");
        if (input.length == 4) {
            mechanisms.add(new Mechanism(
                    Integer.parseInt(input[0]),
                    input[1],
                    Integer.parseInt(input[2]),
                    input[3]
            ));
        }

        System.out.print("MechanicalUnit (id,name,quantity,count): ");
        input = scanner.nextLine().split(",");
        if (input.length == 4) {
            units.add(new MechanicalUnit(
                    Integer.parseInt(input[0]),
                    input[1],
                    Integer.parseInt(input[2]),
                    Integer.parseInt(input[3])
            ));
        }
        scanner.close();

        Collections.sort(details);
        Collections.sort(mechanisms);
        Collections.sort(units);

        List<Product> all = new ArrayList<>();
        all.addAll(details);
        all.addAll(mechanisms);
        all.addAll(units);

        Collections.sort(all, new ProductComparator());

        List<String> outputLines = new ArrayList<>();
        for (Product p : all) {
            if (p instanceof Detail) {
                Detail d = (Detail) p;
                outputLines.add(String.format("Detail,%d,%s,%d,%s", d.id, d.material, d.quantity, d.name));
            } else if (p instanceof Mechanism) {
                Mechanism m = (Mechanism) p;
                outputLines.add(String.format("Mechanism,%d,%s,%d,%s", m.id, m.name, m.quantity, m.type));
            } else if (p instanceof MechanicalUnit) {
                MechanicalUnit u = (MechanicalUnit) p;
                outputLines.add(String.format("MechanicalUnit,%d,%s,%d,%d", u.id, u.name, u.quantity, u.count_of_connections));
            }
        }

        try {
            Files.write(Paths.get("all_products_sorted.txt"), outputLines);
        } catch (IOException e) {
            System.err.println("Error writing file");
        }
    }
}
