import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class SecondClass {

    public static abstract class Integer {
        public abstract ArrayList<Character> add(ArrayList<Character> other);
        public abstract ArrayList<Character> subtract(ArrayList<Character> other);
        public abstract ArrayList<Character> multiply(ArrayList<Character> other);
    }
    public static class IntegerComparator implements Comparator<Integer> {
        @Override
        public int compare(Integer o1, Integer o2) {
            int type = o1.getClass().getSimpleName().compareTo(o2.getClass().getSimpleName());
            if (type != 0) {
                return type;
            }
            if(o1 instanceof Binary b1 && o2 instanceof Binary b2){
                return b1.compareTo(b2);
            }
            if(o1 instanceof Heximal h1 && o2 instanceof Heximal h2){
                return h1.compareTo(h2);
            }
            return 0;
        }
    }
    public static class Binary extends Integer implements Comparable<Binary> {
        private ArrayList<Character> data;

        public Binary(ArrayList<Character> data) {
            for (char c : data) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            this.data = new ArrayList<>(data);
        }

        private String toBinaryString() {
            StringBuilder sb = new StringBuilder();
            for (char c : data) sb.append(c);
            return sb.toString();
        }

        private static ArrayList<Character> fromBinaryString(String s) {
            ArrayList<Character> list = new ArrayList<>();
            for (char c : s.toCharArray()) {
                list.add(c);
            }
            return list;
        }

        @Override
        public ArrayList<Character> add(ArrayList<Character> other) {
            for (char c : other) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            String num1 = toBinaryString();
            String num2 = String.valueOf(new StringBuilder().appendCodePoint(0).delete(0, 1)); // dummy
            // Перетворюємо other на рядок
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString();

            int a = java.lang.Integer.parseInt(num1, 2);
            int b = java.lang.Integer.parseInt(num2Str, 2);
            String result = java.lang.Integer.toBinaryString(a + b);
            return fromBinaryString(result);
        }

        @Override
        public ArrayList<Character> subtract(ArrayList<Character> other) {
            for (char c : other) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString();

            int a = java.lang.Integer.parseInt(toBinaryString(), 2);
            int b = java.lang.Integer.parseInt(num2Str, 2);
            int res = a - b;
            if (res < 0) {
                throw new ArithmeticException("Result is negative");
            }
            return fromBinaryString(java.lang.Integer.toBinaryString(res));
        }

        @Override
        public ArrayList<Character> multiply(ArrayList<Character> other) {
            for (char c : other) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString();

            int a = java.lang.Integer.parseInt(toBinaryString(), 2);
            int b = java.lang.Integer.parseInt(num2Str, 2);
            return fromBinaryString(java.lang.Integer.toBinaryString(a * b));
        }

        @Override
        public String toString() {
            return toBinaryString();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Binary binary = (Binary) o;
            return Objects.equals(data, binary.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public int compareTo(Binary o) {
            int a = java.lang.Integer.parseInt(toBinaryString(), 2);
            int b = java.lang.Integer.parseInt(o.toBinaryString(), 2);
            return a - b;
        }
    }

    public static class Heximal extends Integer implements Comparable<Heximal> {
        private ArrayList<Character> data;
        private static final String VALID = "0123456789ABCDEFabcdef";

        public Heximal(ArrayList<Character> data) {
            for (char c : data) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            this.data = new ArrayList<>(data);
        }

        private String toHexString() {
            StringBuilder sb = new StringBuilder();
            for (char c : data) sb.append(c);
            return sb.toString().toUpperCase();
        }

        private static ArrayList<Character> fromHexString(String s) {
            ArrayList<Character> list = new ArrayList<>();
            for (char c : s.toUpperCase().toCharArray()) {
                list.add(c);
            }
            return list;
        }

        @Override
        public ArrayList<Character> add(ArrayList<Character> other) {
            for (char c : other) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString().toUpperCase();

            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(num2Str, 16);
            return fromHexString(java.lang.Integer.toHexString(a + b));
        }

        @Override
        public ArrayList<Character> subtract(ArrayList<Character> other) {
            for (char c : other) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString().toUpperCase();

            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(num2Str, 16);
            int res = a - b;
            if (res < 0) {
                throw new ArithmeticException("Result is negative");
            }
            return fromHexString(java.lang.Integer.toHexString(res));
        }

        @Override
        public ArrayList<Character> multiply(ArrayList<Character> other) {
            for (char c : other) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString().toUpperCase();

            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(num2Str, 16);
            return fromHexString(java.lang.Integer.toHexString(a * b));
        }

        @Override
        public String toString() {
            return toHexString();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Heximal heximal = (Heximal) o;
            return Objects.equals(data, heximal.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public int compareTo(Heximal o) {
            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(o.toHexString(), 16);
            return a - b;
        }
    }

    // ✅ Приклад використання (єдиний зовнішній код)
    public static void test2() {
        List<Binary> binaries = new ArrayList<>();
        List<Heximal> heximals = new ArrayList<>();

        try {
            Files.lines(Paths.get("binary.txt")).forEach(line -> {
                ArrayList<Character> digits = new ArrayList<>();
                for (char c : line.trim().toCharArray()) {
                    digits.add(c);
                }
                binaries.add(new Binary(digits));
            });
        } catch (Exception e) {
            System.err.println("Error reading binary.txt");
        }

        try {
            Files.lines(Paths.get("heximal.txt")).forEach(line -> {
                ArrayList<Character> digits = new ArrayList<>();
                for (char c : line.trim().toCharArray()) {
                    digits.add(c);
                }
                heximals.add(new Heximal(digits));
            });
        } catch (Exception e) {
            System.err.println("Error reading heximal.txt");
        }

        Collections.sort(binaries);
        Collections.sort(heximals);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter binary number (e.g., 1011): ");
        String binInput = scanner.nextLine().trim();
        if (!binInput.isEmpty()) {
            ArrayList<Character> digits = new ArrayList<>();
            for (char c : binInput.toCharArray()) digits.add(c);
            binaries.add(new Binary(digits));
        }

        System.out.print("Enter hex number (e.g., A3F): ");
        String hexInput = scanner.nextLine().trim();
        if (!hexInput.isEmpty()) {
            ArrayList<Character> digits = new ArrayList<>();
            for (char c : hexInput.toCharArray()) digits.add(c);
            heximals.add(new Heximal(digits));
        }
        scanner.close();

        Collections.sort(binaries);
        Collections.sort(heximals);

        List<Integer> all = new ArrayList<>();
        all.addAll(binaries);
        all.addAll(heximals);

        Collections.sort(all, new IntegerComparator());

        List<String> output = new ArrayList<>();
        for (Integer num : all) {
            if (num instanceof Binary b) {
                output.add("Binary," + b.toString());
            } else if (num instanceof Heximal h) {
                output.add("Heximal," + h.toString());
            }
        }

        try {
            Files.write(Paths.get("all_numbers_sorted.txt"), output);
        } catch (IOException e) {
            System.err.println("Error writing file");
        }
    }
}