import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();
        Cat cat1 = new Cat();
        Cat cat2 = new Cat();
        Dog dog1 = new Dog();
        animals.add(cat1);
        animals.add(cat2);
        animals.add(dog1);

        ArrayList<Cat> cats = new ArrayList<>();
        cats.add(cat1);
        cats.add(cat2);

        ArrayList<Pet> pets = new ArrayList<>();
        pets.add(cat1);
        pets.add(dog1);

        ArrayList<Object> objects = new ArrayList<>();
        objects.add(cat1);
        objects.add(dog1);

        f1(cat1);
        f1(animals);

        f2(cat1);
        f2(dog1);
//        f2(animals); // error
//        f2(new Rabbit()); // error

        f5(cat1);
        f5(animals);

        f7(animals);
        f7(cats);   // !!!! ошибки нет в лист с кошками добавляется собака
        cats = new ArrayList<>();
        cats.add(cat1);
        cats.add(cat2);


        f8(objects);
//        f8((List<Object>)  cats);  // ошибка невозможно преобразовать к List<Object> из List<Cat>
        f8(new ArrayList<Object>(cats));

        f9(pets);
        f9(cats);

        f10(animals);

//        f11(animals); // ошибка
        f11(cats);
        f11(pets);

        f12(animals);
        f12(pets);
//        f12(cats); // ошибка

        f13(cats);
        f13(pets);
//        f13(animals); // ошибка

    }

    static <T> void f1(T item) {
        List<T> list = new ArrayList<>();
        list.add(item);
        System.out.println("f1--------- " + item);
    }

    static <T extends Pet> void f2(T item) {
        List<T> list = new ArrayList<>();
        list.add(item);
        System.out.println("f2--------- " + item);
    }

//    static <T super Pet> void f3(T item) {}   // так нельзя

//    static  void f4(<? super Animal> item) {} // так нельзя <? super Animal> — это не тип, а модификатор типа


    static void f5(Object item) {
        List<Object> list = new ArrayList<>();
        list.add(item);
        System.out.println("f5--------- " + list);
    }

    static <T> void f7(List<T> animals) {
        animals.add((T) new Dog());
        System.out.println("f7--------- " + animals);
    }

    static void f8(ArrayList<Object> animals) {
        animals.add(new Dog());
        System.out.println("f8--------- " + animals);
    }

    static <T extends Pet> void f9(List<T> animals) {
        animals.add((T) new Dog());
        System.out.println("f9--------- " + animals);
    }


//    static <T super Pet> void f9(List<T> animals) {}  // так нельзя

    static void f10(List<?> animals) {
//        animals.add((Object) new Dog());  // добавить элемент нельзя
        System.out.println("f10--------- " + animals);
    }

    static void f11(List<? extends Pet> animals) {
//        animals.add(new Dog());  // ошибка
//            animals.add(new Animal()); // ошибка
        System.out.println("f11--------- " + animals);
    }

    static void f12(List<? super Pet> animals) {
        animals.add(new Dog());
        animals.add(new Pet());
//        animals.add(new Rabbit()); // ошибка
//        animals.add(new Animal()); // ошибка
        System.out.println("f12--------- " + animals);
    }

    static void f13(List<? extends Pet> animals) {
//        animals.add(new Dog());  // ошибка
//        animals.add(new Rabbit()); // ошибка
//        animals.add(new Animal()); // ошибка
        System.out.println("f12--------- " + animals);
    }
}


//------------------------------------------------------------------------

class Animal {
    private static int counter = 0;
    protected int id;
    {
        id = ++counter;
    }

    @Override
    public String toString() {
        return "Animal " + id;
    }
}

class Pet extends Animal {
    @Override
    public String toString() {
        return "Pet " + id;
    }
}

class Cat extends Pet {
    @Override
    public String toString() {
        return "Cat " + id;
    }
}

class Dog extends Pet {
    @Override
    public String toString() {
        return "Dog " + id;
    }
}


class Rabbit extends Animal {
    @Override
    public String toString() {
        return "Rabbit " + id;
    }
}


