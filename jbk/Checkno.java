package com.jbk;

public class Checkno {


	    public static void main(String[] args) {

	        int[] arr = {10, 20, 30, 40, 50};

	        int num = 11;

	        boolean found = false;

	        for (int i = 0; i < arr.length; i++) {

	            if (arr[i] == num) {

	                found = true;
	                break;

	            }

	        }

	        if (found == true) {

	            System.out.println("Number Found");

	        } else {

	            System.out.println("Number Not Found");

	        }

	    }
	}