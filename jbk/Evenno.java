package com.jbk;

public class Evenno {

	public static void main(String[] args) {

		int[] arr = { 10, 15, 20, 25, 30, 35 };

		int count = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] % 2 == 0) {

				count++;

			}

		}

		System.out.println("Total Even Numbers = " + count);

	}
}
