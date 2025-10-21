package com.example.laboratory_work_1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity_individual_4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Заголовок приложения
        setTitle("Автор - Андрей");

        // Основной контейнер
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);

        // Текстовая часть
        TextView textView = new TextView(this);
        textView.setText("Дата рождения: 06.10.2004");
        textView.setTextSize(20);
        textView.setTextColor(Color.BLACK);
        textView.setPadding(50, 50, 50, 50);

        // Добавляем элементы в контейнер
        mainLayout.addView(textView);
        mainLayout.addView(new DrawView(this));

        // Устанавливаем контейнер
        setContentView(mainLayout);
    }

    class DrawView extends View {
        Paint paint;

        public DrawView(Context context) {
            super(context);
            paint = new Paint();
            paint.setAntiAlias(true);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            // Фон
            canvas.drawColor(Color.LTGRAY);

            int width = getWidth();
            int height = getHeight();

            // Центрируем телефон
            float phoneWidth = width * 0.6f;
            float phoneHeight = height * 0.8f;
            float left = (width - phoneWidth) / 2;
            float top = (height - phoneHeight) / 2;
            float right = left + phoneWidth;
            float bottom = top + phoneHeight;

            // --- 1. Корпус телефона ---
            paint.setColor(Color.DKGRAY);
            canvas.drawRoundRect(new RectF(left, top, right, bottom), 60, 60, paint);

            // --- 2. Экран ---
            paint.setColor(Color.BLACK);
            float screenMargin = phoneWidth * 0.1f;
            float screenTop = top + 80;
            float screenBottom = top + phoneHeight * 0.4f;
            canvas.drawRect(left + screenMargin, screenTop, right - screenMargin, screenBottom, paint);

            // --- 3. Кнопки ---
            paint.setColor(Color.WHITE);
            int rows = 4;
            int cols = 3;
            float buttonRadius = phoneWidth * 0.07f;
            float startY = screenBottom + 100;
            float startX = left + phoneWidth / (cols + 1);
            float dx = phoneWidth / (cols + 1);
            float dy = phoneHeight * 0.1f;

            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    float cx = startX + col * dx;
                    float cy = startY + row * dy;
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(Color.WHITE);
                    canvas.drawCircle(cx, cy, buttonRadius, paint);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(3);
                    paint.setColor(Color.BLACK);
                    canvas.drawCircle(cx, cy, buttonRadius, paint);
                }
            }

            // --- 4. Динамик (ломаная линия) ---
            paint.setColor(Color.CYAN);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(8);

            Path path = new Path();
            float speakerY = top + 40;
            float speakerLeft = left + phoneWidth * 0.3f;
            float speakerRight = right - phoneWidth * 0.3f;

            // Ломаная в виде "волны" динамика
            path.moveTo(speakerLeft, speakerY);
            path.lineTo(speakerLeft + 30, speakerY - 10);
            path.lineTo(speakerLeft + 60, speakerY + 10);
            path.lineTo(speakerLeft + 90, speakerY - 10);
            path.lineTo(speakerRight, speakerY);
            canvas.drawPath(path, paint);

            // --- 5. Кнопка включения (ломаная рамка) ---
            paint.setColor(Color.RED);
            paint.setStrokeWidth(6);
            Path powerPath = new Path();
            float px = right - 30;
            float py = top + phoneHeight * 0.3f;
            powerPath.moveTo(px, py - 40);
            powerPath.lineTo(px + 20, py - 40);
            powerPath.lineTo(px + 20, py + 40);
            powerPath.lineTo(px, py + 40);
            canvas.drawPath(powerPath, paint);

            // --- 6. Надпись "PHONE" под экраном ---
            paint.setStyle(Paint.Style.FILL);
            paint.setTextSize(50);
            paint.setColor(Color.YELLOW);
            canvas.drawText("PHONE", left + phoneWidth / 3, screenBottom + 60, paint);
        }
    }
}