package com.example.laboratory_work_1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity_individual_3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Заголовок приложения
        setTitle("Автор - Андрей");

        // Основной контейнер
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);

        // Дата рождения
        TextView textView = new TextView(this);
        textView.setText("Дата рождения: 06.10.2004");
        textView.setTextSize(20);
        textView.setTextColor(Color.BLACK);
        textView.setPadding(50, 50, 50, 50);
        mainLayout.addView(textView);

        // Добавляем кастомную View
        DrawView drawView = new DrawView(this);
        mainLayout.addView(drawView);

        setContentView(mainLayout);
    }

    class DrawView extends View {
        Paint paint;

        public DrawView(Context context) {
            super(context);
            paint = new Paint();
            paint.setColor(Color.parseColor("#FF69B4")); // Розовый цвет
            paint.setAntiAlias(true);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            // Получаем ширину и высоту экрана
            int width = getWidth();
            int height = getHeight();

            // Вычисляем радиус круга так, чтобы его площадь была в 3 раза меньше площади экрана
            double radius = Math.sqrt((width * height) / (3 * Math.PI));

            // Центр экрана
            float cx = width / 2f;
            float cy = height / 2f;

            // Фон
            canvas.drawColor(Color.WHITE);

            // Рисуем круг
            canvas.drawCircle(cx, cy, (float) radius, paint);
        }
    }
}