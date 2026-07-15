import java.util.Scanner;

public class ZooApp {
    public static void main(String[] args) {
        Animal[] animals = makeAnimals();

        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("================== ZOO MANAGEMENT MENU ==================");
                System.out.println("1. Tạo đối tượng và hiển thị thông tin (Kế thừa + super)");
                System.out.println("2. Kiểm tra Overriding: gọi makeSound() của từng con vật");
                System.out.println("3. Kiểm tra Overloading: gọi eat() và eat(String)");
                System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
                System.out.println("5. Gọi phương thức đặc trưng của từng loài");
                System.out.println("0. Thoát chương trình");
                System.out.println("==========================================================");
                System.out.print("Chọn chức năng: ");

                try {
                    int choice = Integer.parseInt(input.nextLine());

                    if  (choice < 0 || choice > 5) {
                        System.out.println("Vui lòng chọn các chức năng tương ứng 0 - 5");
                        continue;
                    }

                    switch (choice) {
                        case 1 -> {
                            System.out.println();
                            System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                            showInfo(animals);
                            System.out.println();
                        }
                        case 2 -> {
                            System.out.println();
                            System.out.println("--- OVERRIDING: makeSound() ---");
                            overridingCheck(animals);
                            System.out.println();
                        }
                        case 3 -> {
                            System.out.println();
                            System.out.println("--- OVERLOADING: eat() ---");
                            overloadingCheck(animals);
                            System.out.println();
                        }
                        case 4 -> {
                            System.out.println();
                            System.out.println("--- POLYMORPHISM RUNTIME ---");
                            overridingCheck(animals);
                            System.out.println();
                        }
                        case 5 -> {
                            System.out.println();
                            System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");
                            uniqueSpecieMethod(animals);
                            System.out.println();
                        }
                        case 0 -> {
                            System.out.println("Kết thúc chương trình...");
                            return;
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Vui lòng nhập giá trị số");
                    System.out.println();
                }
            }
        }
    }

    public static Animal[] makeAnimals() {
        Animal dog = new Dog("Buddy", 3, true);
        Animal cat = new Cat("Mimi", 2, true);
        Animal elephant = new Elephant("Dumbo", 10, false);

        Animal[] animals;
        animals = new Animal[]{dog, cat, elephant};

        return animals;
    }

    public static void showInfo(Animal[] animals) {
        for (Animal animal : animals) {
            animal.showInfo();
        }
    }

    public static void overridingCheck(Animal[] animals) {
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    public static void overloadingCheck(Animal[] animals) {
        String dogFood = "meat";
        String catFood = "fish";
        String elephantFood = "fruit";

        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                animal.eat();
                animal.eat(dogFood);
            }
            else if (animal instanceof Cat) {
                animal.eat();
                animal.eat(catFood);
            }
            else if (animal instanceof Elephant) {
                animal.eat();
                animal.eat(elephantFood);
            }
        }
    }

    public static void uniqueSpecieMethod(Animal[] animals) {
        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                ((Dog) animal).fetchBall();
            }
            if (animal instanceof Cat) {
                ((Cat) animal).climbTree();
            }
            if (animal instanceof Elephant) {
                ((Elephant) animal).sprayWater();
            }
        }
    }
}
