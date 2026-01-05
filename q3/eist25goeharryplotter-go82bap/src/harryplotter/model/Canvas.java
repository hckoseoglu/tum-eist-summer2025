package model;

import java.util.Arrays;

public class Canvas {
    /* Sets the canvas dimensions in characters.
     * Note that the x-dimension is stretched by 2 when plotting, such that line height and width match optically.
     */
    private static final double X_SECTOR = 8, Y_SECTOR = 8;

    private int lengthX, lengthY;
    private double xScaling, yScaling;
    private char[][] drawingSurface;

    public Canvas() {
        clearCanvas();
    }

    public Canvas(int lengthX, int lengthY) {
        this.lengthX = lengthX;
        this.lengthY = lengthY;
        this.xScaling = (double) lengthX / X_SECTOR;
        this.yScaling = (double) lengthY / Y_SECTOR;

       clearCanvas();
    }

    public void placePixelAt(int x, int y, char symbol) {
        if (y < -lengthY || y > lengthY || x < -lengthX || x > lengthX) {
            return;
        } else if (drawingSurface[lengthY - y][x + lengthX] != ' ') {
            return;
        }

        drawingSurface[lengthY - y][x + lengthX] = symbol;
    }

    public char readPixelAt(int x, int y) {
        if (y < -lengthY || y > lengthY || x < -lengthX || x > lengthX) {
            return Character.MIN_VALUE;
        } else if (drawingSurface[lengthY - y][x + lengthX] != ' ') {
            return Character.MIN_VALUE;
        }
        return drawingSurface[lengthY - y][x + lengthX];
    }

    public double getXScaling() {
        return xScaling;
    }

    public double getYScaling() {
        return yScaling;
    }

    public double X_SECTOR() {
        return X_SECTOR;
    }

    public double Y_SECTOR() {
        return Y_SECTOR;
    }

    public int getLengthX() {
        return lengthX;
    }

    public int getLengthY() {
        return lengthY;
    }

    public void setLengthX(int lengthX) {
        this.lengthX = lengthX;
        xScaling = (double) lengthX / X_SECTOR;
        clearCanvas();
    }

    public void setLengthY(int lengthY) {
        this.lengthY = lengthY;
        yScaling = (double) lengthY / Y_SECTOR;
        clearCanvas();
    }

    public void setXScaling(double xScaling) {
        this.xScaling = xScaling;
    }

    public void setYScaling(double yScaling) {
        this.yScaling = yScaling;
    }

    public void setDrawingSurface(char[][] drawingSurface) {
        this.drawingSurface = drawingSurface;
    }

    public void clearCanvas() {
        drawingSurface = new char[lengthY * 2 + 1][lengthX * 2 + 1];
        for (char[] cc : drawingSurface) {
            Arrays.fill(cc, ' ');
        }
    }

    /**
     * @return a single prinbtable String representation of the canvas, each row succeeded by \n
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (char[] cc : drawingSurface) {
            for (char c : cc) {
                sb.append(c).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
