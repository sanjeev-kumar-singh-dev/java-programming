package java_interview;

import java.util.ArrayList;
import java.util.List;

//Creating an immutable class in java insures that instances of the class can not be modified
//once they are created .
//Step 1: Take final so can not override
final class ImmutableClassInJava {
//Step 2: make the field private and final
private final String name;
private final int age;
private final List<String> hobbies;

//Step 3: Initalize fields through a parametrize constructor
public ImmutableClassInJava(String name,int age,List<String> hobbies) {
	this.name = name;
	this.age=age;
	this.hobbies=new ArrayList<>(hobbies);	
}
// Step 4: provides only Getters not the setters

public String getName() {
	return name;
}

public int getAge() {
	return age;
}

public List<String> getHobbies() {
	
	//Step 5: Return a defensive copy of the list
	return hobbies;
}


}
