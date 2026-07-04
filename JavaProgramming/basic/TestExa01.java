package basic;

import java.util.Arrays;
import java.util.stream.Collector;

import jdk.javadoc.internal.tool.Start;

public class TestExa01 {
	
	
	/*
	 * find the longest common prefix string amongst an array of strings. If there
	 * is no common prefix, return an empty string "".
	 * 
	 * Example 1:Input: strs = ["flower","flow","flight"] Output: "fl"
	 * 
	 * Example 2:Input: strs = ["dog","racecar","car"] Output: "" Explanatio
	 */
	public static void main(String[] args) {
		
		String[] strs={"flower","flow","flight"};
		Arrays.asList(strs).stream().filter(collect(Collectrs(Start(""))))
		
	}
}
