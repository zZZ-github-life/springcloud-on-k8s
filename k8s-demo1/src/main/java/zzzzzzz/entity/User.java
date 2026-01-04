package zzzzzzz.entity;

import java.time.LocalDateTime;

/**
 * @author zZZ.... <br/>
 * @description <br/>
 * @date 2025/12/6$  <br/>
 */

public class User {
    private String name;
    private String age;
    private int a;
    private LocalDateTime dateTime;

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", a=" + a +
                '}';
    }
}
