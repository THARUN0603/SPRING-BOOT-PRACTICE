package in.main.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Acc {

	@Id
    private int id;
    private String name;
    private int balance;

    public Acc() {
    }

    public Acc(int id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
