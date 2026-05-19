import model.Dog;

public class Main {
    static void main(String[] args) {
        System.out.println("--- KIỂM TRA KẾ THỪA ---");
        Dog d = new Dog("Buddy");

        // Mặc dù trong class Dog không hề viết hàm này, nhưng nó vẫn chạy được
        // vì nó đã được kế thừa từ class Animal
        d.makeSound();
    }
}
