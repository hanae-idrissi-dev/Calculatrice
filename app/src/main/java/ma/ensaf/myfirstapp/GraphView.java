package ma.ensaf.myfirstapp;
import android.content.Context;
import android.view.View;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Color;

public class GraphView extends View {

    private Paint paint;
    private String function;

    private float scale = 40;

    public GraphView(Context context, String function) {
        super(context);

        this.function = function;

        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();

        float centerX = width / 2;
        float centerY = height / 2;

        canvas.drawColor(Color.WHITE);

        // Grille
        paint.setColor(Color.LTGRAY);
        paint.setStrokeWidth(1);

        for (float x = centerX; x < width; x += scale)
            canvas.drawLine(x, 0, x, height, paint);

        for (float x = centerX; x > 0; x -= scale)
            canvas.drawLine(x, 0, x, height, paint);

        for (float y = centerY; y < height; y += scale)
            canvas.drawLine(0, y, width, y, paint);

        for (float y = centerY; y > 0; y -= scale)
            canvas.drawLine(0, y, width, y, paint);

        // Axes X et Y
        paint.setColor(Color.BLACK);
        paint.setStrokeWidth(3);

        canvas.drawLine(0, centerY, width, centerY, paint);
        canvas.drawLine(centerX, 0, centerX, height, paint);

        // Courbe
        drawFunction(canvas, centerX, centerY, width);
    }

    private void drawFunction(Canvas canvas,
                              float centerX,
                              float centerY,
                              float width) {

        Path path = new Path();

        boolean firstPoint = true;

        paint.setColor(Color.BLUE);
        paint.setStrokeWidth(4);
        paint.setStyle(Paint.Style.STROKE);

        for (float px = 0; px < width; px++) {

            double x = (px - centerX) / scale;

            try {
                double y = new calculatrice(function).calculate(x);

                float py = centerY - (float) y * scale;

                if (!Double.isFinite(y) ||
                        Math.abs(py) > getHeight() * 5) {
                    firstPoint = true;
                    continue;
                }

                if (firstPoint) {
                    path.moveTo(px, py);
                    firstPoint = false;
                } else {
                    path.lineTo(px, py);
                }

            } catch (Exception e) {
                firstPoint = true;
            }
        }

        canvas.drawPath(path, paint);

        paint.setStyle(Paint.Style.FILL);
    }
}
