package com.bot_xopek.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.bot_xopek.game.MainGame;
import com.bot_xopek.game.ui.Button;
import com.bot_xopek.game.ui.Image;

import java.util.ArrayList;

public abstract class BaseScreen implements Screen {
    protected final MainGame game;
    protected final SpriteBatch batch;
    protected final OrthographicCamera camera;
    protected final Viewport viewport;

    public Vector3 mouse = new Vector3();

    public boolean mouseOnButton = false;

    public ArrayList<Button> buttons = new ArrayList<>();

    public ArrayList<Image> images = new ArrayList<>();

    public BaseScreen(MainGame game) {
        this.game = game;
        this.batch = game.getBatch();
        // Создаем камеру 🎥
        this.camera = new OrthographicCamera();

        // Привязываем её к FitViewport с разрешением FullHD 🌍
        this.viewport = new FitViewport(1920, 1080, camera);
    }
    @Override
    public void show() {

    }
    @Override
    public void render(float delta) {
        mouseOnButton = false;
        // Донастройка камеры
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        // Захват мыши
        mouse.set(
            Gdx.input.getX(),
            Gdx.input.getY(),
            0
        );
        viewport.unproject(mouse);
        // Загружаем кнопки
        for (Button button : buttons) {
            button.render(mouse, delta);
            // и смотрим наведен ли на одну из них
            if (!mouseOnButton && button.onMouse()) {
                mouseOnButton = true;
            }
        }
        //меняем курсор если наведен
        if (mouseOnButton) {
            Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Hand);
        } else {
            Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);
        }
        // ОТРИСОВКА
        batch.begin();
        for (Image image : images) {
            image.draw(batch);
        }
        for (Button button : buttons) {
            button.draw(batch);
        }

        batch.end();
    }
    @Override
    public void resize(int width, int height) {
        // Обновляем вьюпорт при изменении размеров окна 📐
        viewport.update(width, height, true);
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
        // Destroy screen's assets here.
    }
}
