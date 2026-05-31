package com.bot_xopek.game.ui;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
public class Image {
    float x, y;
    float width, height;
    float alpha = 1;
    String path;
    Texture texture;

    // Картинка по x,y, ширина, высота, ПРОЗРАЧНОСТЬ, файл
    public Image(float x, float y, float width, float height, float alpha, String path) {
        this.x = x; this.y = y; this.width = width; this.height = height; this.path = path;
        this.alpha = alpha;
        texture = new Texture(path);
    }
    // Картинка по x,y, ширина, высота, файл
    public Image(float x, float y, float width, float height, String path) {
        this.x = x; this.y = y; this.width = width; this.height = height; this.path = path;
        texture = new Texture(path);
    }
    // Отрисовка картинки
    public void draw(SpriteBatch batch) {
        if (alpha != 1) {
            batch.setColor(1, 1, 1, alpha);
            batch.draw(texture, x, y, width, height);
            batch.setColor(1f, 1f, 1f, 1f);
        }   else  {
            batch.draw(texture, x, y, width, height);
        }
    }
}
