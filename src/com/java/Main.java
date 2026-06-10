package com.java;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] stats = {10,8,15,3};
        int zelie = 5;
        System.out.println("Баффы до старта " + Arrays.toString(stats));

        applyPowerUp(zelie, stats);
        System.out.println("После " + Arrays.toString(stats));
    }
    static void applyPowerUp(int baff, int[] array){

        for (int i = 0; i < array.length; i++) {
            array[i] = baff * array[i];
        }
    }
}
