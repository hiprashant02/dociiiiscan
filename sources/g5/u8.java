package g5;

import android.graphics.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.view.ScaleGestureDetector;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: ScaleListener.java */
/* loaded from: classes2.dex */
public class u8 extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* renamed from: d */
    public static boolean f43518d = false;

    /* renamed from: a */
    private final RecyclerView f43519a;

    /* renamed from: b */
    private final Matrix f43520b = new Matrix();

    /* renamed from: c */
    private float f43521c = 1.0f;

    public u8(RecyclerView recyclerView) {
        this.f43519a = recyclerView;
    }

    private int f() {
        return com.cv.lufick.common.helper.c.d().f().f("layerCount", 2);
    }

    public /* synthetic */ void g() {
        int f10 = f();
        if (f10 <= 1) {
            return;
        }
        l(f10 - 1, false);
    }

    public /* synthetic */ void h() {
        int f10 = f();
        if (f10 >= 4) {
            return;
        }
        l(f10 + 1, true);
    }

    public /* synthetic */ void i() {
        this.f43519a.setAnimationMatrix(this.f43520b);
    }

    public /* synthetic */ void j() {
        while (true) {
            try {
                float f10 = this.f43521c;
                if (f10 != 1.0f) {
                    if (f10 > 1.0f) {
                        this.f43521c = Math.max(1.0f, f10 - 0.05f);
                    } else {
                        this.f43521c = Math.min(1.0f, f10 + 0.05f);
                    }
                    Matrix matrix = this.f43520b;
                    float f11 = this.f43521c;
                    matrix.setScale(f11, f11, this.f43519a.getWidth() / 2.0f, this.f43519a.getHeight() / 2.0f);
                    this.f43519a.post(new t8(this));
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException unused) {
                    }
                } else {
                    return;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
    }

    private void l(int i10, boolean z10) {
        try {
            RecyclerView recyclerView = this.f43519a;
            if (recyclerView == null) {
                return;
            }
            f43518d = true;
            new ma(recyclerView).c(com.cv.lufick.common.helper.w4.O0(i10), z10);
            com.cv.lufick.common.helper.c.d().f().l("layerCount", i10);
            new Handler(Looper.getMainLooper()).postDelayed(new s8(), 1400L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (f43518d) {
            return true;
        }
        float scaleFactor = this.f43521c * scaleGestureDetector.getScaleFactor();
        this.f43521c = scaleFactor;
        this.f43521c = Math.max(0.5f, Math.min(scaleFactor, 2.0f));
        Matrix matrix = this.f43520b;
        float f10 = this.f43521c;
        matrix.setScale(f10, f10, this.f43519a.getWidth() / 2.0f, this.f43519a.getHeight() / 2.0f);
        this.f43519a.setAnimationMatrix(this.f43520b);
        float f11 = this.f43521c;
        if (f11 <= 0.6d) {
            com.cv.lufick.common.helper.w4.f13631g.b(new p8(this), 1400L);
        } else if (f11 >= 1.5d) {
            com.cv.lufick.common.helper.w4.f13631g.b(new q8(this), 1400L);
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        new Thread(new r8(this)).start();
    }
}
