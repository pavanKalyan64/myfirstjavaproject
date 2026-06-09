package com.oops;

class Deep implements Cloneable {
    String name;
    int age;
    Address addr;

    public Deep(String name, int age, Address addr) {
        this.name = name;
        this.age = age;
        this.addr = addr;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Deep s = (Deep) super.clone();

        // ✅ Deep copy
        s.addr = (Address) addr.clone();

        return s;
    }
}

class Address implements Cloneable {
    String city;

    public Address(String city) {
        this.city = city;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

public class DeepCopyDemo {

    public static void main(String[] args) throws CloneNotSupportedException {

        Address a = new Address("Andhra");
        Deep s1 = new Deep("Pavan", 18, a);

        System.out.println("******** Before Deep Copy ********");
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.addr.city);

        System.out.println("----------------------");

        Deep s2 = (Deep) s1.clone();

        System.out.println("******** After Cloning ********");
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.addr.city);

        System.out.println("------ Modifying Clone ------");

        s2.name = "Kalyan";
        s2.age = 22;
        s2.addr.city = "Hyderabad";

        // 🔍 Original object
        System.out.println("Original Object:");
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.addr.city);

        System.out.println("----------------------");

        // 🔍 Cloned object
        System.out.println("Cloned Object:");
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.addr.city);
    }
}