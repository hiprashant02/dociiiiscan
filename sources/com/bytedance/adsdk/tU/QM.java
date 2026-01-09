package com.bytedance.adsdk.tU;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.tU.QlQ.kp;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.inmobi.commons.core.configs.CrashConfig;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class QM extends Drawable implements Animatable, Drawable.Callback {
    private com.bytedance.adsdk.tU.tU.tU AC;
    private boolean ACI;
    private final ArrayList<Ry> BOt;
    private boolean FtF;
    private vv Gn;
    private boolean ISU;
    private boolean KN;
    private ISU LbE;
    private Matrix MC;
    private Rect MSB;
    private RectF NpP;
    private tU QM;
    private final com.bytedance.adsdk.tU.KN.zJ QlQ;
    String Ry;
    private final Matrix VgX;

    /* renamed from: bi  reason: collision with root package name */
    private Bitmap f10582bi;
    private boolean cD;

    /* renamed from: cm  reason: collision with root package name */
    private Matrix f10583cm;
    private int eJ;
    private LbE fzd;
    private Rect gM;
    private Canvas iy;
    private boolean jC;
    private final ValueAnimator.AnimatorUpdateListener jOT;
    private RectF kV;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.adsdk.tU.tU.Ry f10584kj;

    /* renamed from: kp  reason: collision with root package name */
    private boolean f10585kp;
    private boolean pIU;
    private Map<String, Typeface> pjf;

    /* renamed from: qi  reason: collision with root package name */
    private Paint f10586qi;
    private boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.adsdk.tU.zJ.zJ.tU f10587ri;
    zJ tU;
    private RectF uV;
    private boolean utO;
    private boolean vv;

    /* renamed from: wb  reason: collision with root package name */
    private View f10588wb;
    private Rect xD;
    private String yN;
    ri zJ;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(ISU isu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum tU {
        NONE,
        PLAY,
        RESUME
    }

    public QM() {
        com.bytedance.adsdk.tU.KN.zJ zJVar = new com.bytedance.adsdk.tU.KN.zJ();
        this.QlQ = zJVar;
        this.KN = true;
        this.ISU = false;
        this.jC = false;
        this.QM = tU.NONE;
        this.BOt = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.tU.QM.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (QM.this.f10587ri != null) {
                    QM.this.f10587ri.Ry(QM.this.QlQ.KN());
                }
            }
        };
        this.jOT = animatorUpdateListener;
        this.ACI = false;
        this.vv = true;
        this.eJ = LoaderCallbackInterface.INIT_FAILED;
        this.Gn = vv.AUTOMATIC;
        this.utO = false;
        this.VgX = new Matrix();
        this.cD = false;
        zJVar.addUpdateListener(animatorUpdateListener);
    }

    private boolean MC() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
            return false;
        }
        return true;
    }

    private com.bytedance.adsdk.tU.tU.tU MSB() {
        com.bytedance.adsdk.tU.tU.tU tUVar = this.AC;
        if (tUVar != null && !tUVar.Ry(uV())) {
            this.AC = null;
        }
        if (this.AC == null) {
            this.AC = new com.bytedance.adsdk.tU.tU.tU(getCallback(), this.yN, this.fzd, this.LbE.pjf());
        }
        return this.AC;
    }

    private void NpP() {
        if (this.iy != null) {
            return;
        }
        this.iy = new Canvas();
        this.NpP = new RectF();
        this.MC = new Matrix();
        this.f10583cm = new Matrix();
        this.gM = new Rect();
        this.kV = new RectF();
        this.f10586qi = new com.bytedance.adsdk.tU.Ry.Ry();
        this.MSB = new Rect();
        this.xD = new Rect();
        this.uV = new RectF();
    }

    private void kV() {
        ISU isu = this.LbE;
        if (isu == null) {
            return;
        }
        this.utO = this.Gn.Ry(Build.VERSION.SDK_INT, isu.Ry(), isu.tU());
    }

    private boolean qi() {
        if (!this.KN && !this.ISU) {
            return false;
        }
        return true;
    }

    private Context uV() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    private com.bytedance.adsdk.tU.tU.Ry xD() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f10584kj == null) {
            com.bytedance.adsdk.tU.tU.Ry ry = new com.bytedance.adsdk.tU.tU.Ry(getCallback(), this.tU);
            this.f10584kj = ry;
            String str = this.Ry;
            if (str != null) {
                ry.Ry(str);
            }
        }
        return this.f10584kj;
    }

    @MainThread
    public void AC() {
        this.BOt.clear();
        this.QlQ.AC();
        if (!isVisible()) {
            this.QM = tU.NONE;
        }
    }

    public void ACI() {
        this.QlQ.removeAllListeners();
    }

    public void BOt() {
        if (this.QlQ.isRunning()) {
            this.QlQ.cancel();
            if (!isVisible()) {
                this.QM = tU.NONE;
            }
        }
        this.LbE = null;
        this.f10587ri = null;
        this.AC = null;
        this.QlQ.jC();
        invalidateSelf();
    }

    public void FtF() {
        this.QlQ.removeAllUpdateListeners();
        this.QlQ.addUpdateListener(this.jOT);
    }

    public boolean Gn() {
        if (this.pjf == null && this.zJ == null && this.LbE.fzd().size() > 0) {
            return true;
        }
        return false;
    }

    public boolean ISU() {
        return this.utO;
    }

    public vv KN() {
        return this.utO ? vv.SOFTWARE : vv.HARDWARE;
    }

    public String LbE() {
        return this.yN;
    }

    public boolean QM() {
        return this.qv;
    }

    public boolean QlQ() {
        return this.ACI;
    }

    public void VgX() {
        this.BOt.clear();
        this.QlQ.cancel();
        if (!isVisible()) {
            this.QM = tU.NONE;
        }
    }

    public void bi() {
        this.BOt.clear();
        this.QlQ.yN();
        if (!isVisible()) {
            this.QM = tU.NONE;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        QlQ.Ry("Drawable#draw");
        try {
            if (this.utO) {
                Ry(canvas, this.f10587ri);
            } else {
                Ry(canvas);
            }
        } catch (Throwable unused) {
        }
        this.cD = false;
        QlQ.tU("Drawable#draw");
    }

    public int eJ() {
        return this.QlQ.getRepeatCount();
    }

    public float fzd() {
        return this.QlQ.kj();
    }

    public RectF gM() {
        return this.NpP;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.eJ;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        ISU isu = this.LbE;
        if (isu == null) {
            return -1;
        }
        return isu.LbE().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        ISU isu = this.LbE;
        if (isu == null) {
            return -1;
        }
        return isu.LbE().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.cD) {
            return;
        }
        this.cD = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return kp();
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float iy() {
        return this.QlQ.KN();
    }

    public ACI jC() {
        ISU isu = this.LbE;
        if (isu != null) {
            return isu.zJ();
        }
        return null;
    }

    @MainThread
    public void jOT() {
        float kj2;
        if (this.f10587ri == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.6
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.jOT();
                }
            });
            return;
        }
        kV();
        if (qi() || eJ() == 0) {
            if (isVisible()) {
                this.QlQ.jOT();
                this.QM = tU.NONE;
            } else {
                this.QM = tU.PLAY;
            }
        }
        if (!qi()) {
            if (pjf() < 0.0f) {
                kj2 = fzd();
            } else {
                kj2 = kj();
            }
            zJ((int) kj2);
            this.QlQ.AC();
            if (!isVisible()) {
                this.QM = tU.NONE;
            }
        }
    }

    public float kj() {
        return this.QlQ.pjf();
    }

    public boolean kp() {
        com.bytedance.adsdk.tU.KN.zJ zJVar = this.QlQ;
        if (zJVar == null) {
            return false;
        }
        return zJVar.isRunning();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean pIU() {
        if (isVisible()) {
            return this.QlQ.isRunning();
        }
        tU tUVar = this.QM;
        if (tUVar != tU.PLAY && tUVar != tU.RESUME) {
            return false;
        }
        return true;
    }

    public float pjf() {
        return this.QlQ.BOt();
    }

    public ri qv() {
        return this.zJ;
    }

    public int ri() {
        return this.QlQ.getRepeatMode();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i10) {
        this.eJ = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean z12 = !isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            tU tUVar = this.QM;
            if (tUVar == tU.PLAY) {
                jOT();
            } else if (tUVar == tU.RESUME) {
                yN();
            }
        } else if (this.QlQ.isRunning()) {
            bi();
            this.QM = tU.RESUME;
        } else if (!z12) {
            this.QM = tU.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        jOT();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        AC();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public ISU utO() {
        return this.LbE;
    }

    public int vv() {
        return (int) this.QlQ.ISU();
    }

    @MainThread
    public void yN() {
        float kj2;
        if (this.f10587ri == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.7
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.yN();
                }
            });
            return;
        }
        kV();
        if (qi() || eJ() == 0) {
            if (isVisible()) {
                this.QlQ.fzd();
                this.QM = tU.NONE;
            } else {
                this.QM = tU.RESUME;
            }
        }
        if (!qi()) {
            if (pjf() < 0.0f) {
                kj2 = fzd();
            } else {
                kj2 = kj();
            }
            zJ((int) kj2);
            this.QlQ.AC();
            if (!isVisible()) {
                this.QM = tU.NONE;
            }
        }
    }

    public boolean zJ() {
        return this.vv;
    }

    public void ISU(boolean z10) {
        this.ISU = z10;
    }

    public void KN(boolean z10) {
        this.jC = z10;
    }

    public void LbE(boolean z10) {
        if (this.pIU == z10) {
            return;
        }
        this.pIU = z10;
        com.bytedance.adsdk.tU.zJ.zJ.tU tUVar = this.f10587ri;
        if (tUVar != null) {
            tUVar.Ry(z10);
        }
    }

    public void QlQ(boolean z10) {
        this.qv = z10;
    }

    public void Ry(View view) {
        this.f10588wb = view;
    }

    public com.bytedance.adsdk.tU.zJ.zJ.tU tU() {
        return this.f10587ri;
    }

    public void zJ(boolean z10) {
        this.f10585kp = z10;
        ISU isu = this.LbE;
        if (isu != null) {
            isu.tU(z10);
        }
    }

    public void ISU(String str) {
        this.Ry = str;
        com.bytedance.adsdk.tU.tU.Ry xD = xD();
        if (xD != null) {
            xD.Ry(str);
        }
    }

    public BOt KN(String str) {
        ISU isu = this.LbE;
        if (isu == null) {
            return null;
        }
        return isu.pjf().get(str);
    }

    public void QlQ(int i10) {
        this.QlQ.setRepeatCount(i10);
    }

    public View Ry() {
        return this.f10588wb;
    }

    public void jC(boolean z10) {
        this.QlQ.zJ(z10);
    }

    public void tU(boolean z10) {
        this.ACI = z10;
    }

    public Bitmap QlQ(String str) {
        com.bytedance.adsdk.tU.tU.tU MSB = MSB();
        if (MSB != null) {
            return MSB.Ry(str);
        }
        return null;
    }

    public void Ry(boolean z10, Context context) {
        if (this.FtF == z10) {
            return;
        }
        this.FtF = z10;
        if (this.LbE != null) {
            Ry(context);
        }
    }

    public void tU(final int i10) {
        if (this.LbE == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.10
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.tU(i10);
                }
            });
        } else {
            this.QlQ.tU(i10 + 0.99f);
        }
    }

    public void zJ(final String str) {
        ISU isu = this.LbE;
        if (isu == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.13
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu2) {
                    QM.this.zJ(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.tU.zJ.KN zJ = isu.zJ(str);
        if (zJ != null) {
            tU((int) (zJ.Ry + zJ.tU));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void LbE(final String str) {
        ISU isu = this.LbE;
        if (isu == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.2
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu2) {
                    QM.this.LbE(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.tU.zJ.KN zJ = isu.zJ(str);
        if (zJ != null) {
            int i10 = (int) zJ.Ry;
            Ry(i10, ((int) zJ.tU) + i10);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void tU(@FloatRange(from = 0.0d, to = 1.0d) final float f10) {
        ISU isu = this.LbE;
        if (isu == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.11
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu2) {
                    QM.this.tU(f10);
                }
            });
        } else {
            this.QlQ.tU(com.bytedance.adsdk.tU.KN.QlQ.Ry(isu.KN(), this.LbE.ISU(), f10));
        }
    }

    public void Ry(boolean z10) {
        if (z10 != this.vv) {
            this.vv = z10;
            com.bytedance.adsdk.tU.zJ.zJ.tU tUVar = this.f10587ri;
            if (tUVar != null) {
                tUVar.tU(z10);
            }
            invalidateSelf();
        }
    }

    public void tU(final String str) {
        ISU isu = this.LbE;
        if (isu == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.12
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu2) {
                    QM.this.tU(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.tU.zJ.KN zJ = isu.zJ(str);
        if (zJ != null) {
            Ry((int) zJ.Ry);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void zJ(float f10) {
        this.QlQ.zJ(f10);
    }

    public void zJ(final int i10) {
        if (this.LbE == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.4
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.zJ(i10);
                }
            });
        } else {
            this.QlQ.Ry(i10);
        }
    }

    public void LbE(@FloatRange(from = 0.0d, to = 1.0d) final float f10) {
        if (this.LbE == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.5
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.LbE(f10);
                }
            });
            return;
        }
        QlQ.Ry("Drawable#setProgress");
        this.QlQ.Ry(this.LbE.Ry(f10));
        QlQ.tU("Drawable#setProgress");
    }

    public void Ry(String str) {
        this.yN = str;
    }

    public boolean Ry(ISU isu, Context context) {
        if (this.LbE == isu) {
            return false;
        }
        this.cD = true;
        BOt();
        this.LbE = isu;
        Ry(context);
        this.QlQ.Ry(isu);
        LbE(this.QlQ.getAnimatedFraction());
        Iterator it2 = new ArrayList(this.BOt).iterator();
        while (it2.hasNext()) {
            Ry ry = (Ry) it2.next();
            if (ry != null) {
                ry.Ry(isu);
            }
            it2.remove();
        }
        this.BOt.clear();
        isu.tU(this.f10585kp);
        kV();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void tU(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.QlQ.removeUpdateListener(animatorUpdateListener);
    }

    public void tU(Animator.AnimatorListener animatorListener) {
        this.QlQ.removeListener(animatorListener);
    }

    private void tU(int i10, int i11) {
        Bitmap bitmap = this.f10582bi;
        if (bitmap != null && bitmap.getWidth() >= i10 && this.f10582bi.getHeight() >= i11) {
            if (this.f10582bi.getWidth() > i10 || this.f10582bi.getHeight() > i11) {
                Bitmap createBitmap = Bitmap.createBitmap(this.f10582bi, 0, 0, i10, i11);
                this.f10582bi = createBitmap;
                this.iy.setBitmap(createBitmap);
                this.cD = true;
                return;
            }
            return;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        this.f10582bi = createBitmap2;
        this.iy.setBitmap(createBitmap2);
        this.cD = true;
    }

    public void LbE(int i10) {
        this.QlQ.setRepeatMode(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void Ry(vv vvVar) {
        this.Gn = vvVar;
        kV();
    }

    private void Ry(Context context) {
        ISU isu = this.LbE;
        if (isu == null) {
            return;
        }
        com.bytedance.adsdk.tU.zJ.zJ.tU tUVar = new com.bytedance.adsdk.tU.zJ.zJ.tU(this, kp.Ry(isu), isu.yN(), isu, context);
        this.f10587ri = tUVar;
        if (this.pIU) {
            tUVar.Ry(true);
        }
        this.f10587ri.tU(this.vv);
    }

    public void Ry(final int i10) {
        if (this.LbE == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.8
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.Ry(i10);
                }
            });
        } else {
            this.QlQ.Ry(i10);
        }
    }

    public void Ry(final float f10) {
        ISU isu = this.LbE;
        if (isu == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.9
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu2) {
                    QM.this.Ry(f10);
                }
            });
        } else {
            Ry((int) com.bytedance.adsdk.tU.KN.QlQ.Ry(isu.KN(), this.LbE.ISU(), f10));
        }
    }

    public void Ry(final int i10, final int i11) {
        if (this.LbE == null) {
            this.BOt.add(new Ry() { // from class: com.bytedance.adsdk.tU.QM.3
                @Override // com.bytedance.adsdk.tU.QM.Ry
                public void Ry(ISU isu) {
                    QM.this.Ry(i10, i11);
                }
            });
        } else {
            this.QlQ.Ry(i10, i11 + 0.99f);
        }
    }

    public void Ry(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.QlQ.addUpdateListener(animatorUpdateListener);
    }

    public void Ry(Animator.AnimatorListener animatorListener) {
        this.QlQ.addListener(animatorListener);
    }

    public void Ry(Boolean bool) {
        this.KN = bool.booleanValue();
    }

    public void Ry(LbE lbE) {
        this.fzd = lbE;
        com.bytedance.adsdk.tU.tU.tU tUVar = this.AC;
        if (tUVar != null) {
            tUVar.Ry(lbE);
        }
    }

    public void Ry(zJ zJVar) {
        this.tU = zJVar;
        com.bytedance.adsdk.tU.tU.Ry ry = this.f10584kj;
        if (ry != null) {
            ry.Ry(zJVar);
        }
    }

    public void Ry(Map<String, Typeface> map) {
        if (map == this.pjf) {
            return;
        }
        this.pjf = map;
        invalidateSelf();
    }

    public void Ry(ri riVar) {
        this.zJ = riVar;
    }

    public Bitmap Ry(String str, Bitmap bitmap) {
        com.bytedance.adsdk.tU.tU.tU MSB = MSB();
        if (MSB == null) {
            return null;
        }
        Bitmap Ry2 = MSB.Ry(str, bitmap);
        invalidateSelf();
        return Ry2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface Ry(com.bytedance.adsdk.tU.zJ.zJ zJVar) {
        Map<String, Typeface> map = this.pjf;
        if (map != null) {
            String Ry2 = zJVar.Ry();
            if (map.containsKey(Ry2)) {
                return map.get(Ry2);
            }
            String tU2 = zJVar.tU();
            if (map.containsKey(tU2)) {
                return map.get(tU2);
            }
            String str = zJVar.Ry() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + zJVar.zJ();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.tU.tU.Ry xD = xD();
        if (xD != null) {
            return xD.Ry(zJVar);
        }
        return null;
    }

    private void Ry(Canvas canvas) {
        com.bytedance.adsdk.tU.zJ.zJ.tU tUVar = this.f10587ri;
        ISU isu = this.LbE;
        if (tUVar == null || isu == null) {
            return;
        }
        this.VgX.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.VgX.preScale(bounds.width() / isu.LbE().width(), bounds.height() / isu.LbE().height());
            this.VgX.preTranslate(bounds.left, bounds.top);
        }
        tUVar.Ry(canvas, this.VgX, this.eJ);
    }

    private void Ry(Canvas canvas, com.bytedance.adsdk.tU.zJ.zJ.tU tUVar) {
        if (this.LbE == null || tUVar == null) {
            return;
        }
        NpP();
        canvas.getMatrix(this.MC);
        canvas.getClipBounds(this.gM);
        Ry(this.gM, this.kV);
        this.MC.mapRect(this.kV);
        Ry(this.kV, this.gM);
        if (this.vv) {
            this.NpP.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            tUVar.Ry(this.NpP, (Matrix) null, false);
        }
        this.MC.mapRect(this.NpP);
        Rect bounds = getBounds();
        float width = bounds.width() / getIntrinsicWidth();
        float height = bounds.height() / getIntrinsicHeight();
        Ry(this.NpP, width, height);
        if (!MC()) {
            RectF rectF = this.NpP;
            Rect rect = this.gM;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int ceil = (int) Math.ceil(this.NpP.width());
        int ceil2 = (int) Math.ceil(this.NpP.height());
        if (ceil == 0 || ceil2 == 0) {
            return;
        }
        tU(ceil, ceil2);
        if (this.cD) {
            this.VgX.set(this.MC);
            this.VgX.preScale(width, height);
            Matrix matrix = this.VgX;
            RectF rectF2 = this.NpP;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f10582bi.eraseColor(0);
            tUVar.Ry(this.iy, this.VgX, this.eJ);
            this.MC.invert(this.f10583cm);
            this.f10583cm.mapRect(this.uV, this.NpP);
            Ry(this.uV, this.xD);
        }
        this.MSB.set(0, 0, ceil, ceil2);
        canvas.drawBitmap(this.f10582bi, this.MSB, this.xD, this.f10586qi);
    }

    private void Ry(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void Ry(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void Ry(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }
}
