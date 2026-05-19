package model;

public class Dog extends Animal {
    public Dog(String name) {
        // Có thể gọi trực tiếp this.name vì thuộc tính name ở class cha là protected
        this.name = name;
    }
}
