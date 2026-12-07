package com.jbk;

public class Smallnpo {

	public static void main(String[] args) {

		int[] arr = { 36, 20, 60, 5, 9 };

		int min = arr[0];

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] < min) {

				min = arr[i];

			}

		}

		System.out.println("Minimum number is = " + min);

	}
}