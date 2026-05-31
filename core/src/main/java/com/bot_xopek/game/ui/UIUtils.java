package com.bot_xopek.game.ui;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.bot_xopek.game.MainGame;

public class UIUtils {
    float x; float y; float width; float height;
    Viewport viewport;
    public void getViewport(Viewport viewport){
        this.viewport = viewport;
    }
    private void setX (float x){
        this.x = viewport.getWorldWidth()/(viewport.getWorldWidth()/x);
    }
    private void setY (float y){
        this.y = viewport.getWorldHeight()/(viewport.getWorldHeight()/(width+(viewport.getWorldHeight()/(viewport.getWorldHeight()/y))));
    }
    private void setWidth (float width){
        this.width = viewport.getWorldWidth()/width;
    }
}
