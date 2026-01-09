package o2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.core.view.g1;
/* compiled from: CircleView.java */
/* loaded from: classes.dex */
public class a extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final int f49324a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49325b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f49326c;

    /* renamed from: d  reason: collision with root package name */
    private final Paint f49327d;

    /* renamed from: e  reason: collision with root package name */
    private final Paint f49328e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49329f;

    public a(Context context) {
        this(context, null, 0);
    }

    private Drawable a(int i10) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(f(d(i10)));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, shapeDrawable);
        return stateListDrawable;
    }

    public static int b(int i10, float f10) {
        if (f10 == 1.0f) {
            return i10;
        }
        Color.colorToHSV(i10, r0);
        float[] fArr = {0.0f, 0.0f, fArr[2] * f10};
        return Color.HSVToColor(fArr);
    }

    public static int c(int i10) {
        return b(i10, 0.9f);
    }

    public static int d(int i10) {
        return b(i10, 1.1f);
    }

    private static int f(int i10) {
        return Color.argb(Math.round(Color.alpha(i10) * 0.7f), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    private void g(int i10) {
        this.f49328e.setColor(i10);
        this.f49326c.setColor(c(i10));
        setForeground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{16842919}}, new int[]{d(i10)}), a(i10), null));
    }

    public void e(int i10) {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        getLocationOnScreen(iArr);
        getWindowVisibleDisplayFrame(rect);
        Context context = getContext();
        int width = getWidth();
        int height = getHeight();
        int i11 = iArr[1] + (height / 2);
        int i12 = iArr[0] + (width / 2);
        if (g1.B(this) == 0) {
            i12 = context.getResources().getDisplayMetrics().widthPixels - i12;
        }
        Toast makeText = Toast.makeText(context, String.format("#%06X", Integer.valueOf(i10 & 16777215)), 0);
        if (i11 < rect.height()) {
            makeText.setGravity(8388661, i12, (iArr[1] + height) - rect.top);
        } else {
            makeText.setGravity(81, 0, height);
        }
        makeText.show();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth() / 2;
        if (this.f49329f) {
            int i10 = measuredWidth - this.f49325b;
            int i11 = i10 - this.f49324a;
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, this.f49326c);
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, i10, this.f49327d);
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, i11, this.f49328e);
            return;
        }
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, this.f49328e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i10);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredWidth());
    }

    @Override // android.view.View
    @Deprecated
    public void setActivated(boolean z10) {
        throw new IllegalStateException("Cannot use setActivated() on CircleView.");
    }

    @Override // android.view.View
    @Deprecated
    public void setBackground(Drawable drawable) {
        throw new IllegalStateException("Cannot use setBackground() on CircleView.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        g(i10);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        throw new IllegalStateException("Cannot use setBackgroundDrawable() on CircleView.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundColor(r2.a.c(getContext(), i10));
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        this.f49329f = z10;
        requestLayout();
        invalidate();
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = getResources();
        this.f49324a = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
        this.f49325b = (int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics());
        Paint paint = new Paint();
        this.f49327d = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        Paint paint2 = new Paint();
        this.f49328e = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f49326c = paint3;
        paint3.setAntiAlias(true);
        g(-12303292);
        setWillNotDraw(false);
    }
}
