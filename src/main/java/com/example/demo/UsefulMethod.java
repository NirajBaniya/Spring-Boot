package com.example.demo;

import java.security.SecureRandom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsefulMethod {
      static String sampleSpace = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
      static int SIZE = sampleSpace.length();
      
      @GetMapping("/generateRandom/{num}")
      public String getRandomString(@PathVariable("num") int len) {
    	  
    	  SecureRandom random = new SecureRandom();
    	 // int index = random.nextInt(SIZE);
    	  
    	              
    	  
    	  String ans = "";
    	  
    	   for(int i = 1; i<= len; i++) {
    		   int index1 = random.nextInt(SIZE);
    		   ans = ans + sampleSpace.charAt(index1);      // sampleSpace[index]
    	   }
    	  
    	  // len = 10;
    	  // Select 10 random characters from sampleSpace and form a string.
    	  // method body
    	  
    	  
    	  return ans;
      }
      
}
