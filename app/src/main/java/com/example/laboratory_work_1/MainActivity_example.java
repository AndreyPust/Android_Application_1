package com.example.laboratory_work_1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity_example extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Устанавливаем заголовок приложения
        setTitle("Автор - Андрей");

        // Создаем основной контейнер
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);

        // Создаем TextView для отображения даты рождения
        TextView textView = new TextView(this);
        textView.setText("Дата рождения: 06.10.2004");
        textView.setTextSize(20);
        textView.setTextColor(Color.BLACK);
        textView.setPadding(150, 150, 150, 150);

        // Создаем нашу кастомную View для рисования
        DrawView drawView = new DrawView(this);

        // Добавляем элементы в контейнер
        mainLayout.addView(textView);
        mainLayout.addView(drawView);

        // Устанавливаем контейнер как корневой view
        setContentView(mainLayout);
    }

    class DrawView extends View {
        Paint p;
        Rect rect;

        public DrawView(Context context) {
            super(context);
            p = new Paint();
            rect = new Rect();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            canvas.drawARGB(80,102,104,255);
            p.setColor(Color.RED);
            canvas.drawRect(20,105,400,200,p);
            canvas.drawCircle(500,600,50,p);
            p.setStrokeWidth(10);
            float[] points = new float[] {400, 300, 500, 300};
            canvas.drawLines(points,p);
            Path path = new Path();
            path.moveTo(50, 50);
            path.lineTo(0, 100);
            path.lineTo(100, 100);
            path.lineTo(50, 50);
            canvas.drawPath(path, p);

            path.addArc(new RectF(700, 0, 800, 100), 0, 180);
            canvas.drawPath(path, p);
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            // Устанавливаем размер для DrawView
            setMeasuredDimension(800, 800);
        }
    }
}