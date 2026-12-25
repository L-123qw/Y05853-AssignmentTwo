package com.example.whackamole;

import android.widget.ImageView;

/**
 * One hole in the 3x3 grid. The Mole keeps track of which ImageView it is
 * drawn in and whether the mole is currently sticking out of it.
 */
public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
