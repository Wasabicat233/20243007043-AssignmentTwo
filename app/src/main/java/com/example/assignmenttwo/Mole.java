
package com.example.assignmenttwo;

import android.widget.ImageView;

// Represents a mole and stores its position, image and visibility state.
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    // Initialize the mole with its index and corresponding ImageView.
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    // Return the mole's position index.
    public int getIndex() {
        return index;
    }

    // Return the ImageView associated with this mole.
    public ImageView getImageView() {
        return imageView;
    }

    // Check whether the mole is currently visible.
    public boolean isVisible() {
        return isVisible;
    }

    // Update the mole's visibility state.
    public void setVisible(boolean visible) {
        isVisible = visible;
    }
}
