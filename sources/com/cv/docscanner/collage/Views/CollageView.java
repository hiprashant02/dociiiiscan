package com.cv.docscanner.collage.Views;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.collage.CollageActivity;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.p;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class CollageView extends RelativeLayout {
    public static int F = 60;
    public boolean A;
    private boolean B;
    float[] C;
    boolean D;
    float[] E;

    /* renamed from: a */
    public int f11859a;

    /* renamed from: b */
    public int f11860b;

    /* renamed from: c */
    public boolean f11861c;

    /* renamed from: d */
    private CollageActivity f11862d;

    /* renamed from: e */
    private final String f11863e;

    /* renamed from: f */
    public int f11864f;

    /* renamed from: g */
    public int f11865g;

    /* renamed from: h */
    Paint f11866h;

    /* renamed from: i */
    Rect f11867i;

    /* renamed from: j */
    Rect f11868j;

    /* renamed from: k */
    Rect f11869k;

    /* renamed from: l */
    RectF f11870l;

    /* renamed from: m */
    private float f11871m;

    /* renamed from: n */
    private float f11872n;

    /* renamed from: o */
    boolean f11873o;

    /* renamed from: p */
    public boolean f11874p;

    /* renamed from: q */
    Bitmap f11875q;

    /* renamed from: r */
    Bitmap f11876r;

    /* renamed from: s */
    public float f11877s;

    /* renamed from: t */
    public float f11878t;

    /* renamed from: u */
    public float f11879u;

    /* renamed from: v */
    public float f11880v;

    /* renamed from: w */
    public float f11881w;

    /* renamed from: x */
    Matrix f11882x;

    /* renamed from: y */
    private int f11883y;

    /* renamed from: z */
    Paint f11884z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
            CollageView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CollageView.this.k();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ x4.a f11887a;

        /* renamed from: b */
        final /* synthetic */ RelativeLayout.LayoutParams f11888b;

        c(x4.a aVar, RelativeLayout.LayoutParams layoutParams) {
            CollageView.this = r1;
            this.f11887a = aVar;
            this.f11888b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            CollageView.this.addView(this.f11887a, this.f11888b);
            if (CollageView.this.f11861c) {
                this.f11887a.setEditMode(true);
                CollageView.this.f11861c = false;
            }
        }
    }

    public CollageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        g(context);
    }

    public static Bitmap b(Bitmap bitmap, float f10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private void g(Context context) {
        this.f11875q = new dh.c(getContext()).c(-1).v(CommunityMaterial.Icon.cmd_close).f(com.lufick.globalappsmodule.theme.b.f30219c).i(4).G(getIconSizePX() / 2).k(com.lufick.globalappsmodule.theme.b.f30219c).D(8).M(getIconSizePX()).R();
        Bitmap R = new dh.c(getContext()).c(-1).v(CommunityMaterial.Icon.cmd_arrow_expand).G(getIconSizePX() / 2).f(com.lufick.globalappsmodule.theme.b.f30219c).i(4).k(com.lufick.globalappsmodule.theme.b.f30219c).M(getIconSizePX()).D(8).R();
        this.f11876r = R;
        this.f11876r = b(R, 90.0f);
        this.f11866h = new Paint();
        this.f11862d = (CollageActivity) context;
        setMotionEventSplittingEnabled(true);
        setOnClickListener(new a());
        setBackgroundColor(this.f11883y);
    }

    public static int getIconSizePX() {
        return (int) (28 * com.cv.lufick.common.helper.c.d().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void h(Activity activity, String str) {
        Toast.makeText(activity, str, 1).show();
    }

    public void k() {
        try {
            CollageActivity collageActivity = (CollageActivity) getContext();
            int width = getWidth() / this.f11860b;
            int height = getHeight() / this.f11859a;
            if (width > 0 && height > 0) {
                int i10 = 0;
                for (int i11 = 1; i11 <= this.f11859a; i11++) {
                    for (int i12 = 1; i12 <= this.f11860b && i10 < collageActivity.f11821c.size(); i12++) {
                        String path = collageActivity.f11821c.get(i10).Q().getPath();
                        int i13 = F;
                        Bitmap q12 = w4.q1(path, width - i13, height - i13);
                        if (q12 != null) {
                            x4.a aVar = new x4.a(getContext());
                            aVar.setCollageView(this);
                            aVar.setImagePath(path);
                            aVar.setFileDataModel(collageActivity.f11821c.get(i10));
                            aVar.setImageBitmap(q12);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(q12.getWidth(), q12.getHeight());
                            aVar.setTranslationX(((i12 - 1) * width) + ((width / 2) - (q12.getWidth() / 2)));
                            aVar.setTranslationY(((i11 - 1) * height) + ((height / 2) - (q12.getHeight() / 2)));
                            collageActivity.runOnUiThread(new c(aVar, layoutParams));
                            i10++;
                        } else {
                            throw new DSException(q3.e(R.string.unable_to_decode_image_file), true);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            String h10 = o6.a.h(th2);
            Activity l10 = e0.l(this);
            if (l10 != null) {
                l10.runOnUiThread(new x4.b(l10, h10));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0 && getChildCount() - 1 != indexOfChild) {
            removeView(view);
            addView(view);
        }
    }

    public boolean d(MotionEvent motionEvent) {
        if (getSelectedView() == null) {
            return false;
        }
        Rect rect = new Rect(this.f11869k);
        Rect rect2 = new Rect();
        getGlobalVisibleRect(rect2);
        rect.offset(rect2.left, rect2.top);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        f(canvas);
    }

    public void e(x4.a aVar) {
        aVar.setEditMode(false);
        invalidate();
    }

    public void f(Canvas canvas) {
        x4.a aVar;
        for (int i10 = 0; i10 < getChildCount() && (aVar = (x4.a) getChildAt(i10)) != null; i10++) {
            if (aVar.d()) {
                this.f11866h.setAntiAlias(true);
                this.f11866h.setStyle(Paint.Style.STROKE);
                this.f11866h.setColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f11866h.setStrokeWidth(5.0f);
                this.f11884z.setAntiAlias(true);
                this.f11884z.setFilterBitmap(true);
                this.f11884z.setDither(true);
                int i11 = ((RelativeLayout.LayoutParams) aVar.getLayoutParams()).leftMargin;
                int i12 = ((RelativeLayout.LayoutParams) aVar.getLayoutParams()).topMargin;
                this.f11867i.set(0, 0, aVar.getWidth(), aVar.getHeight());
                Rect rect = this.f11867i;
                int i13 = rect.left;
                int i14 = rect.top;
                int i15 = rect.right;
                int i16 = rect.bottom;
                float[] fArr = {i13, i14, i15, i14, i13, i14, i13, i16, i15, i14, i15, i16, i13, i16, i15, i16};
                aVar.getMatrix().mapPoints(fArr);
                this.C = fArr;
                canvas.drawLines(fArr, this.f11866h);
                int iconSizePX = ((int) fArr[2]) - (getIconSizePX() / 2);
                int iconSizePX2 = ((int) fArr[3]) - (getIconSizePX() / 2);
                this.f11877s = fArr[2] - (getIconSizePX() / 2.0f);
                this.f11880v = fArr[3] - (getIconSizePX() / 2.0f);
                this.f11878t = fArr[14] - (getIconSizePX() / 2.0f);
                this.f11879u = fArr[15] - (getIconSizePX() / 2.0f);
                this.f11881w = (int) (fArr[0] + i11);
                this.f11868j.set(iconSizePX, iconSizePX2, getIconSizePX() + iconSizePX, getIconSizePX() + iconSizePX2);
                Rect rect2 = this.f11869k;
                float f10 = this.f11878t;
                rect2.set((int) f10, (int) this.f11879u, (int) (f10 + getIconSizePX()), (int) (this.f11879u + getIconSizePX()));
                b(this.f11875q, 90.0f);
                canvas.drawBitmap(this.f11875q, this.f11877s, this.f11880v, this.f11884z);
                canvas.drawBitmap(this.f11876r, this.f11878t, this.f11879u, this.f11884z);
                return;
            }
        }
    }

    public Bitmap getBitmap() {
        setDrawingCacheEnabled(true);
        buildDrawingCache();
        Bitmap createBitmap = Bitmap.createBitmap(getDrawingCache());
        setDrawingCacheEnabled(false);
        return createBitmap;
    }

    public x4.a getSelectedView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            x4.a aVar = (x4.a) getChildAt(i10);
            if (aVar.d()) {
                return aVar;
            }
        }
        return null;
    }

    public void i(String str, View view) {
        CollageActivity collageActivity = (CollageActivity) getContext();
        if (collageActivity == null && str == null) {
            return;
        }
        ArrayList<p> arrayList = collageActivity.f11821c;
        int i10 = 0;
        while (true) {
            if (i10 > arrayList.size()) {
                break;
            } else if (arrayList.get(i10).B() == Long.parseLong(str)) {
                collageActivity.f11821c.remove(i10);
                break;
            } else {
                i10++;
            }
        }
        removeView(view);
    }

    public void j() {
        x4.a aVar;
        for (int i10 = 0; i10 < getChildCount() && (aVar = (x4.a) getChildAt(i10)) != null; i10++) {
            aVar.setEditMode(false);
        }
    }

    public void l() {
        if (!((CollageActivity) getContext()).f11821c.isEmpty() && !this.A) {
            new Thread(new b()).start();
            this.A = true;
        }
    }

    public void m(int i10, int i11) {
        this.f11860b = i10;
        this.f11859a = i11;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f11864f == 0 && this.f11865g == 0) {
            this.f11864f = i12;
            this.f11865g = i13;
        }
        CollageActivity collageActivity = (CollageActivity) getContext();
        if (this.f11874p) {
            collageActivity.a0();
            this.f11874p = false;
        }
        if (this.f11873o && this.f11865g != 0 && this.f11864f != 0) {
            this.f11874p = true;
            collageActivity.f0(collageActivity.f11830l);
            this.f11873o = false;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0032, code lost:
        if (r2 != 3) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.collage.Views.CollageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public CollageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11861c = true;
        this.f11863e = "#FFFFFFFF";
        this.f11867i = new Rect();
        this.f11868j = new Rect();
        this.f11869k = new Rect();
        this.f11870l = new RectF();
        this.f11873o = true;
        this.f11874p = false;
        this.f11882x = new Matrix();
        this.f11883y = -1;
        this.f11884z = new Paint();
        this.A = false;
        this.B = false;
        this.D = false;
        this.E = new float[2];
        g(context);
    }

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
            CollageView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
