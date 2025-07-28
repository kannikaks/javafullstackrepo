package com.training.basic;

public class Greater {

	public static void main(String[] args) {

		int[] array = { 34, 12, 45, 98, 87 };

		// System.out.println(array.length);

		int max = array[0];
		for (int i = 0; i < array.length; i++) {

			// System.out.println(array[i]);
			if (max < array[i]) {
				max = array[i];

			}

		}
		System.out.println("Maximum Value " +max);

	}

}
