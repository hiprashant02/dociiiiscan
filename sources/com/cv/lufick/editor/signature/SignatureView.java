package com.cv.lufick.editor.signature;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.docscanner.R$styleable;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class SignatureView extends View {

    /* renamed from: a  reason: collision with root package name */
    public Canvas f14918a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f14919b;

    /* renamed from: c  reason: collision with root package name */
    private c8.a f14920c;

    /* renamed from: d  reason: collision with root package name */
    private c8.a f14921d;

    /* renamed from: e  reason: collision with root package name */
    private c8.a f14922e;

    /* renamed from: f  reason: collision with root package name */
    private float f14923f;

    /* renamed from: g  reason: collision with root package name */
    private float f14924g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f14925h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f14926i;

    /* renamed from: j  reason: collision with root package name */
    private Bitmap f14927j;

    /* renamed from: k  reason: collision with root package name */
    private int f14928k;

    /* renamed from: l  reason: collision with root package name */
    private int f14929l;

    /* renamed from: m  reason: collision with root package name */
    private int f14930m;

    /* renamed from: n  reason: collision with root package name */
    private int f14931n;

    /* renamed from: o  reason: collision with root package name */
    private Rect f14932o;

    /* renamed from: p  reason: collision with root package name */
    private int f14933p;

    /* renamed from: q  reason: collision with root package name */
    private int f14934q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f14935r;

    /* renamed from: s  reason: collision with root package name */
    private float f14936s;

    /* renamed from: t  reason: collision with root package name */
    private Context f14937t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList<a> f14938u;

    public SignatureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14938u = new ArrayList<>();
        this.f14937t = context;
        setWillNotDraw(false);
        setDrawingCacheEnabled(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.signature, 0, 0);
        try {
            this.f14934q = obtainStyledAttributes.getColor(0, context.getResources().getColor(R.color.white));
            this.f14933p = obtainStyledAttributes.getColor(2, context.getResources().getColor(R.color.penRoyalBlue));
            this.f14936s = obtainStyledAttributes.getDimension(3, context.getResources().getDimension(R.dimen.pen_size));
            this.f14935r = obtainStyledAttributes.getBoolean(1, true);
            obtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            this.f14925h = paint;
            paint.setColor(this.f14933p);
            this.f14925h.setAntiAlias(true);
            this.f14925h.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f14925h.setStrokeJoin(Paint.Join.ROUND);
            this.f14925h.setStrokeCap(Paint.Cap.ROUND);
            this.f14925h.setStrokeWidth(this.f14936s);
            Paint paint2 = new Paint(1);
            this.f14926i = paint2;
            paint2.setAntiAlias(true);
            this.f14926i.setStyle(Paint.Style.STROKE);
            this.f14926i.setStrokeJoin(Paint.Join.ROUND);
            this.f14926i.setStrokeCap(Paint.Cap.ROUND);
            this.f14926i.setColor(-16777216);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private void b(c8.a aVar, c8.a aVar2, c8.a aVar3, float f10, float f11, float f12) {
        float f13;
        if (this.f14918a != null) {
            if (f12 > 1.6f && f12 < 15.0f) {
                f13 = 0.0085f - (f12 * 5.0E-4f);
            } else {
                f13 = 0.01f;
            }
            float f14 = 0.0f;
            while (true) {
                float f15 = 1.0f;
                if (f14 < 1.0f) {
                    float d10 = d(aVar.f7971a, aVar2.f7971a, f14);
                    float d11 = d(aVar.f7972b, aVar2.f7972b, f14);
                    float d12 = d(aVar2.f7971a, aVar3.f7971a, f14);
                    float d13 = d(aVar2.f7972b, aVar3.f7972b, f14);
                    float d14 = d(d10, d12, f14);
                    float d15 = d(d11, d13, f14);
                    float f16 = ((f11 - f10) * f14) + f10;
                    if (f16 >= 1.0f) {
                        f15 = f16;
                    }
                    this.f14938u.add(new a(d14, d15, f15));
                    this.f14925h.setStrokeWidth(f15);
                    this.f14918a.drawPoint(d14, d15, this.f14925h);
                    f14 += f13;
                } else {
                    return;
                }
            }
        }
    }

    private void c(float f10, float f11, float f12) {
        b(i(this.f14920c, this.f14921d), this.f14920c, i(this.f14922e, this.f14920c), f10, f11, f12);
    }

    private float d(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    private float e(float f10) {
        return this.f14936s - (f10 * 1.0f);
    }

    private c8.a i(c8.a aVar, c8.a aVar2) {
        return new c8.a((aVar.f7971a + aVar2.f7971a) / 2.0f, (aVar.f7972b + aVar2.f7972b) / 2.0f, (aVar.f7973c + aVar2.f7973c) / 2);
    }

    private void j(int i10, int i11, int i12, int i13) {
        int i14;
        this.f14927j = null;
        this.f14918a = null;
        int i15 = i12 - i10;
        if (i15 > 0 && (i14 = i13 - i11) > 0) {
            this.f14927j = Bitmap.createBitmap(i15, i14, Bitmap.Config.ARGB_8888);
            this.f14918a = new Canvas(this.f14927j);
        }
    }

    private void k(float f10, float f11) {
        this.f14920c = null;
        this.f14921d = null;
        this.f14922e = null;
        this.f14923f = 0.0f;
        this.f14924g = this.f14936s;
        c8.a aVar = new c8.a(f10, f11, System.currentTimeMillis());
        this.f14922e = aVar;
        this.f14920c = aVar;
        this.f14921d = aVar;
        postInvalidate();
    }

    private void l(float f10, float f11) {
        c8.a aVar = this.f14920c;
        if (aVar == null) {
            return;
        }
        this.f14921d = aVar;
        this.f14920c = this.f14922e;
        c8.a aVar2 = new c8.a(f10, f11, System.currentTimeMillis());
        this.f14922e = aVar2;
        float b10 = (aVar2.b(this.f14920c) * 0.2f) + (this.f14923f * 0.8f);
        float e10 = e(b10);
        c(this.f14924g, e10, b10);
        this.f14923f = b10;
        this.f14924g = e10;
        postInvalidate();
    }

    private void m(float f10, float f11) {
        c8.a aVar = this.f14920c;
        if (aVar == null) {
            return;
        }
        this.f14921d = aVar;
        this.f14920c = this.f14922e;
        this.f14922e = new c8.a(f10, f11, System.currentTimeMillis());
        c(this.f14924g, 0.0f, this.f14923f);
        postInvalidate();
    }

    public void a() {
        this.f14920c = null;
        this.f14921d = null;
        this.f14922e = null;
        this.f14923f = 0.0f;
        this.f14924g = 0.0f;
        if (this.f14938u.size() > 0) {
            this.f14938u.clear();
        }
        j(this.f14928k, this.f14929l, this.f14930m, this.f14931n);
        postInvalidate();
    }

    public void f(float f10) {
        Canvas canvas = this.f14918a;
        if (canvas != null) {
            try {
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                if (this.f14938u.size() > 0) {
                    for (int i10 = 0; i10 < this.f14938u.size(); i10++) {
                        a aVar = this.f14938u.get(i10);
                        float f11 = aVar.f14941c;
                        this.f14925h.setStrokeWidth((f10 - f11) + f11);
                        this.f14918a.drawPoint(aVar.f14939a, aVar.f14940b, this.f14925h);
                    }
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public boolean g() {
        Bitmap bitmap = this.f14927j;
        if (bitmap != null) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), this.f14927j.getHeight(), this.f14927j.getConfig());
            new Canvas(createBitmap);
            if (this.f14927j.sameAs(createBitmap)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int getBackgroundColor() {
        return this.f14934q;
    }

    public int getPenColor() {
        return this.f14933p;
    }

    public float getPenSize() {
        return this.f14936s;
    }

    public Bitmap getSignatureBitmap() {
        Bitmap bitmap = this.f14927j;
        if (bitmap != null) {
            return Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), this.f14927j.getHeight(), true);
        }
        return null;
    }

    public boolean h() {
        return this.f14935r;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawBitmap(this.f14927j, 0.0f, 0.0f, this.f14926i);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f14928k = i10;
        this.f14929l = i11;
        this.f14930m = i12;
        this.f14931n = i13;
        if (this.f14927j == null) {
            j(i10, i11, i12, i13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r0 != 3) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.h()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r7.getPointerCount()
            r2 = 2
            if (r0 <= r2) goto L10
            return r1
        L10:
            int r0 = r7.getAction()
            r3 = 1
            if (r0 == 0) goto L78
            if (r0 == r3) goto L6c
            if (r0 == r2) goto L20
            r1 = 3
            if (r0 == r1) goto L6c
            goto L9c
        L20:
            android.graphics.Rect r0 = r6.f14932o
            int r2 = r6.getLeft()
            float r4 = r7.getX()
            int r4 = (int) r4
            int r2 = r2 + r4
            int r4 = r6.getTop()
            float r5 = r7.getY()
            int r5 = (int) r5
            int r4 = r4 + r5
            boolean r0 = r0.contains(r2, r4)
            if (r0 != 0) goto L4e
            boolean r0 = r6.f14919b
            if (r0 != 0) goto L9c
            r6.f14919b = r3
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.m(r0, r7)
            goto L9c
        L4e:
            boolean r0 = r6.f14919b
            if (r0 == 0) goto L60
            r6.f14919b = r1
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.k(r0, r7)
            goto L9c
        L60:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.l(r0, r7)
            goto L9c
        L6c:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.m(r0, r7)
            goto L9c
        L78:
            r6.f14919b = r1
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r6.getLeft()
            int r2 = r6.getTop()
            int r4 = r6.getRight()
            int r5 = r6.getBottom()
            r0.<init>(r1, r2, r4, r5)
            r6.f14932o = r0
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.k(r0, r7)
        L9c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.signature.SignatureView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f14934q = i10;
    }

    public void setBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            this.f14927j = bitmap;
            this.f14918a = new Canvas(bitmap);
            postInvalidate();
        }
    }

    public void setEnableSignature(boolean z10) {
        this.f14935r = z10;
    }

    public void setPenColor(int i10) {
        this.f14933p = i10;
        this.f14925h.setColor(i10);
    }

    public void setPenSize(float f10) {
        this.f14936s = f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0297a();

        /* renamed from: a  reason: collision with root package name */
        float f14939a;

        /* renamed from: b  reason: collision with root package name */
        float f14940b;

        /* renamed from: c  reason: collision with root package name */
        float f14941c;

        /* renamed from: com.cv.lufick.editor.signature.SignatureView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0297a implements Parcelable.Creator<a> {
            C0297a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(float f10, float f11, float f12) {
            this.f14939a = f10;
            this.f14940b = f11;
            this.f14941c = f12;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f14939a);
            parcel.writeFloat(this.f14940b);
            parcel.writeFloat(this.f14941c);
        }

        protected a(Parcel parcel) {
            this.f14939a = parcel.readFloat();
            this.f14940b = parcel.readFloat();
            this.f14941c = parcel.readFloat();
        }
    }
}
