package org.example;

import java.util.*;

public class FloodFill {

    public static int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int original = image[sr][sc];
        if (original == newColor) return image;
        dfs(image, sr, sc, original, newColor);
        return image;
    }

    private static void dfs(int[][] image, int r, int c, int original, int newColor) {
        if (r < 0 || c < 0 || r >= image.length || c >= image[0].length || image[r][c] != original)
            return;

        image[r][c] = newColor;

        dfs(image, r + 1, c, original, newColor);
        dfs(image, r - 1, c, original, newColor);
        dfs(image, r, c + 1, original, newColor);
        dfs(image, r, c - 1, original, newColor);
    }

    public static void main(String[] args) {
        int[][] image = {
                {1,1,1},
                {1,1,0},
                {1,0,1}
        };

        int sr = 1, sc = 1, newColor = 2;

        int[][] result = floodFill(image, sr, sc, newColor);

        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}

