package com.training.basic;

public class Smaller {

	public static void main(String[] args) {
		int[] array = { 34, 12, 45, 98, 87 };
		int min = array[0];
		for (int i = 0; i < array.length; i++) {

			if (min > array[i]) {
				min = array[i];

			}

		}
		System.out.println("Minimum value " + min);
	}

}
