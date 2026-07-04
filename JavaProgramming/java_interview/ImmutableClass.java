package java_interview;

import java.util.Collections;
import java.util.List;
        //Step:1  take the class as final 
public final  class ImmutableClass {
	     //Step:2
       private final List<String >strs;
       
       //Step:3
	    ImmutableClass(List<String> strs) {
			this.strs = Collections.unmodifiableList(strs);
}
	    
	    //Step:4
	    public List<String>getStrings(){
	    	
	    	return strs;
	    }
}