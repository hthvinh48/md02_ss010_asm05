public class Mammal extends Animal {
    private boolean hasFur = false;

    public Mammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Has Fur: " + hasFur);
    }
}
