package kj;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import io.github.douglasjunior.androidSimpleTooltip.R$integer;
/* compiled from: OverlayView.java */
/* loaded from: classes5.dex */
public class b extends View {

    /* renamed from: g  reason: collision with root package name */
    private static final int f47794g = R$integer.simpletooltip_overlay_alpha;

    /* renamed from: a  reason: collision with root package name */
    private View f47795a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f47796b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47797c;

    /* renamed from: d  reason: collision with root package name */
    private final int f47798d;

    /* renamed from: e  reason: collision with root package name */
    private final float f47799e;

    /* renamed from: f  reason: collision with root package name */
    private final int f47800f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, View view, int i10, float f10, int i11) {
        super(context);
        this.f47797c = true;
        this.f47795a = view;
        this.f47799e = f10;
        this.f47798d = i10;
        this.f47800f = i11;
    }

    private void a() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            Bitmap bitmap = this.f47796b;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f47796b.recycle();
            }
            this.f47796b = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f47796b);
            RectF rectF = new RectF(0.0f, 0.0f, measuredWidth, measuredHeight);
            Paint paint = new Paint(1);
            paint.setColor(this.f47800f);
            paint.setAntiAlias(true);
            paint.setAlpha(getResources().getInteger(f47794g));
            canvas.drawRect(rectF, paint);
            paint.setColor(0);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
            RectF a10 = d.a(this.f47795a);
            RectF a11 = d.a(this);
            float f10 = a10.left - a11.left;
            float f11 = a10.top - a11.top;
            float f12 = this.f47799e;
            RectF rectF2 = new RectF(f10 - f12, f11 - f12, f10 + this.f47795a.getMeasuredWidth() + this.f47799e, f11 + this.f47795a.getMeasuredHeight() + this.f47799e);
            if (this.f47798d == 1) {
                canvas.drawRect(rectF2, paint);
            } else {
                canvas.drawOval(rectF2, paint);
            }
            this.f47797c = false;
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        if (this.f47797c || (bitmap = this.f47796b) == null || bitmap.isRecycled()) {
            a();
        }
        Bitmap bitmap2 = this.f47796b;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            canvas.drawBitmap(this.f47796b, 0.0f, 0.0f, (Paint) null);
        }
    }

    public View getAnchorView() {
        return this.f47795a;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f47797c = true;
    }

    public void setAnchorView(View view) {
        this.f47795a = view;
        invalidate();
    }
}
