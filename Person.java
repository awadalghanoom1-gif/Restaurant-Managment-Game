package phase1;

import java.io.Serializable;

public abstract class Person implements Serializable {

    private String name;
    private int age;
    private String phoneNumber;

    public Person(String name, int age, String phoneNumber) {
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() != 10 || !phoneNumber.matches("[0-9]+")) {
            System.out.println("Invalid number, must be 10 digits");
        } else {
            this.phoneNumber = phoneNumber;
        }
    }

    public abstract void displayInfo();
}