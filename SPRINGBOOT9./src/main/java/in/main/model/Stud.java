package in.main.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Stud {

	@NotBlank(message = "Name cannot be empty")
    private String name;

    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 50, message = "Age must not exceed 50")
    private int age;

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
}
