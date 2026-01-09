package com.bytedance.adsdk.tU;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.tU.ISU;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;
/* loaded from: classes.dex */
public class KN extends ImageView {
    private static final String Ry = "KN";
    private static final jOT<Throwable> tU = new jOT<Throwable>() { // from class: com.bytedance.adsdk.tU.KN.1
        @Override // com.bytedance.adsdk.tU.jOT
        public void Ry(Throwable th2) {
            com.bytedance.adsdk.tU.KN.KN.Ry(th2);
        }
    };
    private boolean AC;
    private final Handler ACI;
    private com.bytedance.adsdk.ugeno.zJ BOt;
    private ISU FtF;
    private int Gn;
    private final QM ISU;
    private int KN;
    private final jOT<Throwable> LbE;
    @RawRes
    private int QM;
    private jOT<Throwable> QlQ;
    private String VgX;

    /* renamed from: bi  reason: collision with root package name */
    private JSONArray f10578bi;
    private long eJ;
    private final Set<LbE> fzd;
    private tU gM;
    private final Runnable iy;
    private String jC;
    private boolean jOT;
    private Ry kV;

    /* renamed from: kj  reason: collision with root package name */
    private final Set<Object> f10579kj;

    /* renamed from: kp  reason: collision with root package name */
    private com.bytedance.adsdk.tU.zJ.zJ.zJ f10580kp;
    private int pIU;
    private yN<ISU> pjf;
    private int qv;

    /* renamed from: ri  reason: collision with root package name */
    private Handler f10581ri;
    private int utO;
    private int vv;
    private boolean yN;
    private final jOT<ISU> zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.tU.KN$5  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            Ry = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum LbE {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* loaded from: classes.dex */
    public interface Ry {
    }

    /* loaded from: classes.dex */
    public interface tU {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zJ extends View.BaseSavedState {
        public static final Parcelable.Creator<zJ> CREATOR = new Parcelable.Creator<zJ>() { // from class: com.bytedance.adsdk.tU.KN.zJ.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: Ry */
            public zJ createFromParcel(Parcel parcel) {
                return new zJ(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: Ry */
            public zJ[] newArray(int i10) {
                return new zJ[i10];
            }
        };
        int ISU;
        int KN;
        boolean LbE;
        String QlQ;
        String Ry;
        int tU;
        float zJ;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.Ry);
            parcel.writeFloat(this.zJ);
            parcel.writeInt(this.LbE ? 1 : 0);
            parcel.writeString(this.QlQ);
            parcel.writeInt(this.KN);
            parcel.writeInt(this.ISU);
        }

        zJ(Parcelable parcelable) {
            super(parcelable);
        }

        private zJ(Parcel parcel) {
            super(parcel);
            this.Ry = parcel.readString();
            this.zJ = parcel.readFloat();
            this.LbE = parcel.readInt() == 1;
            this.QlQ = parcel.readString();
            this.KN = parcel.readInt();
            this.ISU = parcel.readInt();
        }
    }

    public KN(Context context) {
        super(context);
        this.zJ = new jOT<ISU>() { // from class: com.bytedance.adsdk.tU.KN.6
            @Override // com.bytedance.adsdk.tU.jOT
            public void Ry(ISU isu) {
                KN.this.setComposition(isu);
            }
        };
        this.LbE = new jOT<Throwable>() { // from class: com.bytedance.adsdk.tU.KN.7
            @Override // com.bytedance.adsdk.tU.jOT
            public void Ry(Throwable th2) {
                jOT jot;
                if (KN.this.KN != 0) {
                    KN kn2 = KN.this;
                    kn2.setImageResource(kn2.KN);
                }
                if (KN.this.QlQ != null) {
                    jot = KN.this.QlQ;
                } else {
                    jot = KN.tU;
                }
                jot.Ry(th2);
            }
        };
        this.KN = 0;
        this.ISU = new QM();
        this.jOT = false;
        this.AC = false;
        this.yN = true;
        this.fzd = new HashSet();
        this.f10579kj = new HashSet();
        this.ACI = new Handler(Looper.getMainLooper());
        this.vv = 0;
        this.eJ = 0L;
        this.iy = new Runnable() { // from class: com.bytedance.adsdk.tU.KN.4
            @Override // java.lang.Runnable
            public void run() {
                Log.i("TMe", "--==--- timer callback, timer: " + KN.this.pIU + ", " + KN.this.qv);
                if (KN.this.pIU > KN.this.qv) {
                    KN.ACI(KN.this);
                    com.bytedance.adsdk.tU.zJ.zJ.zJ zJVar = KN.this.f10580kp;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(KN.this.pIU);
                    zJVar.Ry(sb2.toString());
                    KN.this.invalidate();
                    KN.this.kj();
                    return;
                }
                if (KN.this.Gn >= 0 && KN.this.utO >= 0) {
                    Log.i("TMe", "--==--- timer end, play anim, startframe: " + KN.this.Gn);
                    KN.this.Ry();
                    KN kn2 = KN.this;
                    kn2.setFrame(kn2.Gn);
                    KN.this.Ry(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.tU.KN.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (KN.this.getFrame() >= KN.this.utO - 1 && KN.this.getFrame() < KN.this.utO + 2) {
                                Log.i("TMe", "--==--- timer end, play anim, endframe: " + KN.this.utO);
                                KN.this.tU(this);
                                KN.this.KN();
                            }
                        }
                    });
                } else {
                    Log.i("TMe", "--==--- timer end, frame invalid: " + KN.this.Gn + SchemaConstants.SEPARATOR_COMMA + KN.this.utO);
                }
                if ((!TextUtils.isEmpty(KN.this.VgX) || (KN.this.f10578bi != null && KN.this.f10578bi.length() > 0)) && KN.this.gM != null) {
                    tU unused = KN.this.gM;
                    String unused2 = KN.this.VgX;
                    JSONArray unused3 = KN.this.f10578bi;
                }
            }
        };
        jC();
    }

    static /* synthetic */ int ACI(KN kn2) {
        int i10 = kn2.pIU;
        kn2.pIU = i10 - 1;
        return i10;
    }

    static /* synthetic */ int QlQ(KN kn2) {
        int i10 = kn2.vv;
        kn2.vv = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ISU.Ry getGlobalConfig() {
        ISU utO;
        QM qm2 = this.ISU;
        if (qm2 != null && (utO = qm2.utO()) != null) {
            return utO.jOT();
        }
        return null;
    }

    private ISU.tU getGlobalEvent() {
        ISU utO;
        QM qm2 = this.ISU;
        if (qm2 != null && (utO = qm2.utO()) != null) {
            return utO.BOt();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        ISU utO;
        QM qm2 = this.ISU;
        if (qm2 != null && (utO = qm2.utO()) != null) {
            return utO.QM();
        }
        return null;
    }

    private void setCompositionTask(yN<ISU> yNVar) {
        this.fzd.add(LbE.SET_ANIMATION);
        FtF();
        yN();
        this.pjf = yNVar.Ry(this.zJ).zJ(this.LbE);
    }

    public boolean getClipToCompositionBounds() {
        return this.ISU.zJ();
    }

    public ISU getComposition() {
        return this.FtF;
    }

    public long getDuration() {
        ISU isu = this.FtF;
        if (isu != null) {
            return isu.QlQ();
        }
        return 0L;
    }

    public int getFrame() {
        return this.ISU.vv();
    }

    public String getImageAssetsFolder() {
        return this.ISU.LbE();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.ISU.QlQ();
    }

    public float getMaxFrame() {
        return this.ISU.kj();
    }

    public float getMinFrame() {
        return this.ISU.fzd();
    }

    public ACI getPerformanceTracker() {
        return this.ISU.jC();
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float getProgress() {
        return this.ISU.iy();
    }

    public vv getRenderMode() {
        return this.ISU.KN();
    }

    public int getRepeatCount() {
        return this.ISU.eJ();
    }

    public int getRepeatMode() {
        return this.ISU.ri();
    }

    public float getSpeed() {
        return this.ISU.pjf();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof QM) && ((QM) drawable).KN() == vv.SOFTWARE) {
            this.ISU.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        QM qm2 = this.ISU;
        if (drawable2 == qm2) {
            super.invalidateDrawable(qm2);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.AC) {
            this.ISU.jOT();
        }
        com.bytedance.adsdk.ugeno.zJ zJVar = this.BOt;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pjf();
        Handler handler = this.f10581ri;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        zJ();
        tU();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.BOt;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof zJ)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        zJ zJVar = (zJ) parcelable;
        super.onRestoreInstanceState(zJVar.getSuperState());
        this.jC = zJVar.Ry;
        Set<LbE> set = this.fzd;
        LbE lbE = LbE.SET_ANIMATION;
        if (!set.contains(lbE) && !TextUtils.isEmpty(this.jC)) {
            setAnimation(this.jC);
        }
        this.QM = zJVar.tU;
        if (!this.fzd.contains(lbE) && (i10 = this.QM) != 0) {
            setAnimation(i10);
        }
        if (!this.fzd.contains(LbE.SET_PROGRESS)) {
            Ry(zJVar.zJ, false);
        }
        if (!this.fzd.contains(LbE.PLAY_OPTION) && zJVar.LbE) {
            Ry();
        }
        if (!this.fzd.contains(LbE.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(zJVar.QlQ);
        }
        if (!this.fzd.contains(LbE.SET_REPEAT_MODE)) {
            setRepeatMode(zJVar.KN);
        }
        if (!this.fzd.contains(LbE.SET_REPEAT_COUNT)) {
            setRepeatCount(zJVar.ISU);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        zJ zJVar = new zJ(super.onSaveInstanceState());
        zJVar.Ry = this.jC;
        zJVar.tU = this.QM;
        zJVar.zJ = this.ISU.iy();
        zJVar.LbE = this.ISU.pIU();
        zJVar.QlQ = this.ISU.LbE();
        zJVar.KN = this.ISU.ri();
        zJVar.ISU = this.ISU.eJ();
        return zJVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.tU.zJ.zJ.Ry Ry2 = Ry(motionEvent);
        boolean z10 = true;
        if (Ry2 != null) {
            String QM = Ry2.QM();
            if (Ry2 instanceof com.bytedance.adsdk.tU.zJ.zJ.tU) {
                if (getGlobalConfig() != null && getGlobalConfig().Ry == 1) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            }
            if (QM != null && QM.startsWith("CSJCLOSE")) {
                pjf();
            }
            BOt Ry3 = Ry(Ry2.QlQ());
            if (Ry3 != null && motionEvent.getAction() == 1) {
                Ry(QM, Ry3.QlQ(), Ry3.ISU());
                int[][] KN = Ry3.KN();
                if (KN != null) {
                    Ry(KN);
                } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().tU) != null) {
                    Ry(iArr);
                }
            }
            if (QM == null || !QM.startsWith("CSJNTP")) {
                z10 = false;
            }
            if (z10) {
                return false;
            }
            return super.onTouchEvent(motionEvent);
        } else if (getGlobalConfig() != null && getGlobalConfig().Ry == 1) {
            return false;
        } else {
            return super.onTouchEvent(motionEvent);
        }
    }

    public void setAnimation(@RawRes int i10) {
        this.QM = i10;
        this.jC = null;
        setCompositionTask(Ry(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        Ry(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        yN<ISU> Ry2;
        if (this.yN) {
            Ry2 = jC.Ry(getContext(), str);
        } else {
            Ry2 = jC.Ry(getContext(), str, (String) null);
        }
        setCompositionTask(Ry2);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.ISU.QlQ(z10);
    }

    public void setCacheComposition(boolean z10) {
        this.yN = z10;
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.ISU.Ry(z10);
    }

    public void setComposition(ISU isu) {
        if (QlQ.Ry) {
            Log.v(Ry, "Set Composition \n".concat(String.valueOf(isu)));
        }
        this.ISU.setCallback(this);
        this.FtF = isu;
        this.jOT = true;
        boolean Ry2 = this.ISU.Ry(isu, getContext().getApplicationContext());
        this.jOT = false;
        if (getDrawable() == this.ISU && !Ry2) {
            return;
        }
        if (!Ry2) {
            ACI();
        }
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator<Object> it2 = this.f10579kj.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.ISU.ISU(str);
    }

    public void setFailureListener(jOT<Throwable> jot) {
        this.QlQ = jot;
    }

    public void setFallbackResource(int i10) {
        this.KN = i10;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.tU.zJ zJVar) {
        this.ISU.Ry(zJVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.ISU.Ry(map);
    }

    public void setFrame(int i10) {
        this.ISU.zJ(i10);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.ISU.ISU(z10);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.tU.LbE lbE) {
        this.ISU.Ry(lbE);
    }

    public void setImageAssetsFolder(String str) {
        this.ISU.Ry(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        yN();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        yN();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        yN();
        super.setImageResource(i10);
    }

    public void setLottieAnimListener(Ry ry) {
        this.kV = ry;
    }

    public void setLottieClicklistener(tU tUVar) {
        this.gM = tUVar;
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.ISU.tU(z10);
    }

    public void setMaxFrame(int i10) {
        this.ISU.tU(i10);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.ISU.tU(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.ISU.LbE(str);
    }

    public void setMinFrame(int i10) {
        this.ISU.Ry(i10);
    }

    public void setMinProgress(float f10) {
        this.ISU.Ry(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.ISU.LbE(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.ISU.zJ(z10);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        Ry(f10, true);
    }

    public void setRenderMode(vv vvVar) {
        this.ISU.Ry(vvVar);
    }

    public void setRepeatCount(int i10) {
        this.fzd.add(LbE.SET_REPEAT_COUNT);
        this.ISU.QlQ(i10);
    }

    public void setRepeatMode(int i10) {
        this.fzd.add(LbE.SET_REPEAT_MODE);
        this.ISU.LbE(i10);
    }

    public void setSafeMode(boolean z10) {
        this.ISU.KN(z10);
    }

    public void setSpeed(float f10) {
        this.ISU.zJ(f10);
    }

    public void setTextDelegate(ri riVar) {
        this.ISU.Ry(riVar);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.ISU.jC(z10);
    }

    public void setView(View view) {
        this.ISU.Ry(view);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        QM qm2;
        if (!this.jOT && drawable == (qm2 = this.ISU) && qm2.kp()) {
            KN();
        } else if (!this.jOT && (drawable instanceof QM)) {
            QM qm3 = (QM) drawable;
            if (qm3.kp()) {
                qm3.bi();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    private void AC() {
        Ry(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.tU.KN.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ri qv;
                final long elapsedRealtime = SystemClock.elapsedRealtime() - KN.this.eJ;
                KN.this.tU(this);
                String playDelayedELExpressTimeS = KN.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (qv = KN.this.ISU.qv()) != null) {
                    try {
                        int parseInt = Integer.parseInt(qv.Ry(playDelayedELExpressTimeS)) * 1000;
                        if (KN.this.eJ > 0) {
                            long elapsedRealtime2 = (KN.this.eJ + parseInt) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(elapsedRealtime2)));
                            if (elapsedRealtime2 > 0) {
                                KN.this.KN();
                                KN.this.setVisibility(8);
                                if (KN.this.f10581ri == null) {
                                    KN.this.f10581ri = new Handler(Looper.getMainLooper());
                                }
                                KN.this.f10581ri.removeCallbacksAndMessages(null);
                                KN.this.f10581ri.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.tU.KN.11.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        KN.this.setVisibility(0);
                                        KN.this.Ry();
                                        KN.this.Ry(elapsedRealtime);
                                    }
                                }, elapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                KN.this.Ry(elapsedRealtime);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void ACI() {
        boolean LbE2 = LbE();
        setImageDrawable(null);
        setImageDrawable(this.ISU);
        if (LbE2) {
            this.ISU.yN();
        }
    }

    private void BOt() {
        Ry(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.tU.KN.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i10;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= 0.98f) {
                    KN.QlQ(KN.this);
                    ISU.Ry globalConfig = KN.this.getGlobalConfig();
                    if (globalConfig != null && (i10 = globalConfig.LbE) > 0 && i10 > KN.this.vv) {
                        KN.this.fzd();
                        KN.this.Ry();
                        KN.this.setProgress(0.0f);
                        return;
                    }
                    KN.this.tU(this);
                    if (KN.this.kV != null) {
                        Ry unused = KN.this.kV;
                    }
                }
            }
        });
    }

    private void FtF() {
        this.FtF = null;
        this.ISU.BOt();
    }

    private void LbE(Matrix matrix, float f10, float f11, float f12, float f13) {
        if (f12 >= f10 || f13 >= f11) {
            if (f12 / f13 >= f10 / f11) {
                float f14 = f10 / f12;
                matrix.preScale(f14, f14);
                matrix.postTranslate(0.0f, (f11 - (f13 * f14)) / 2.0f);
                return;
            }
            float f15 = f11 / f13;
            matrix.preScale(f15, f15);
            matrix.postTranslate((f10 - (f12 * f15)) / 2.0f, 0.0f);
        } else if (f12 / f13 >= f10 / f11) {
            float f16 = f10 / f12;
            matrix.preScale(f16, f16);
            matrix.postTranslate(0.0f, (f11 - (f13 * f16)) / 2.0f);
        } else {
            float f17 = f11 / f13;
            matrix.preScale(f17, f17);
            matrix.postTranslate((f10 - (f12 * f17)) / 2.0f, 0.0f);
        }
    }

    private void QM() {
        Ry(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.tU.KN.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                KN.this.tU(this);
                KN.this.fzd();
                KN.this.jOT();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fzd() {
        QM qm2;
        int i10;
        int i11;
        final int i12;
        if (this.FtF == null || (qm2 = this.ISU) == null) {
            return;
        }
        ri qv = qm2.qv();
        ISU.zJ jC = this.FtF.jC();
        if (jC == null || qv == null) {
            return;
        }
        final int i13 = jC.Ry;
        if (i13 < 0) {
            Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i13)));
            return;
        }
        int[] iArr = jC.QlQ;
        final int i14 = -1;
        if (iArr == null || iArr.length < 2) {
            i10 = -1;
            i11 = -1;
        } else {
            i11 = iArr[0];
            i10 = iArr[1];
        }
        String Ry2 = qv.Ry(jC.zJ);
        String Ry3 = qv.Ry(jC.LbE);
        try {
            i12 = Integer.parseInt(Ry2);
            try {
                i14 = Integer.parseInt(Ry3);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i12 = -1;
        }
        Log.i("TMe", "--==--- prepare timer, startS: " + i12 + ", lenS: " + i14);
        if (!TextUtils.isEmpty(jC.tU)) {
            Log.i("TMe", "--==--- timer, id:" + jC.tU);
            com.bytedance.adsdk.tU.zJ.zJ.zJ zJ2 = zJ(jC.tU);
            if (zJ2 != null) {
                Log.i("TMe", "--==--- timer success");
                this.VgX = jC.KN;
                this.f10578bi = jC.ISU;
                this.f10580kp = zJ2;
                this.pIU = i12;
                this.qv = i12 - i14;
                this.Gn = i11;
                this.utO = i10;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.pIU);
                zJ2.Ry(sb2.toString());
                Ry(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.tU.KN.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (KN.this.getFrame() >= i13 - 1 && KN.this.getFrame() < i13 + 2) {
                            Log.i("TMe", "--==--- enter timer point, frame: " + KN.this.getFrame());
                            KN.this.tU(this);
                            if (i12 >= 0 && i14 >= 0) {
                                Log.i("TMe", "--==--- enter timer callback, start timer");
                                KN.this.kj();
                            } else {
                                Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                            }
                            KN.this.KN();
                        }
                    }
                });
                return;
            }
            return;
        }
        Log.i("TMe", "--==--- timer fail, id is invalid: " + jC.tU);
    }

    private void jC() {
        setSaveEnabled(false);
        this.yN = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        Ry(0.0f, false);
        Ry(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.ISU.Ry(Boolean.valueOf(com.bytedance.adsdk.tU.KN.KN.Ry(getContext()) != 0.0f));
        QM();
        BOt();
        AC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jOT() {
        final ISU.Ry globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.QlQ <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.KN) && globalConfig.ISU == null) {
            return;
        }
        int i10 = globalConfig.QlQ;
        if (i10 > getMaxFrame()) {
            i10 = (int) getMaxFrame();
        }
        final float maxFrame = i10 / getMaxFrame();
        Ry(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.tU.KN.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= maxFrame) {
                    KN.this.tU(this);
                    if (KN.this.gM != null) {
                        tU unused = KN.this.gM;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kj() {
        this.ACI.postDelayed(this.iy, 1000L);
    }

    private void pjf() {
        this.ACI.removeCallbacksAndMessages(null);
    }

    private void tU(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float width2 = this.ISU.getBounds().width();
        float height2 = this.ISU.getBounds().height();
        if (width == 0.0f || height == 0.0f || width2 == 0.0f || height2 == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i10 = AnonymousClass5.Ry[getScaleType().ordinal()];
        if (i10 == 1) {
            Ry(matrix, width, height, width2, height2);
        } else if (i10 == 2) {
            tU(matrix, width, height, width2, height2);
        } else if (i10 == 3) {
            zJ(matrix, width, height, width2, height2);
        } else if (i10 == 4) {
            LbE(matrix, width, height, width2, height2);
        }
        matrix.mapRect(rectF, rectF2);
    }

    private void yN() {
        yN<ISU> yNVar = this.pjf;
        if (yNVar != null) {
            yNVar.tU(this.zJ);
            this.pjf.LbE(this.LbE);
        }
    }

    private void zJ(Matrix matrix, float f10, float f11, float f12, float f13) {
        matrix.postTranslate((f10 - f12) / 2.0f, (f11 - f13) / 2.0f);
    }

    @MainThread
    public void KN() {
        this.AC = false;
        this.ISU.bi();
    }

    @MainThread
    public void QlQ() {
        this.fzd.add(LbE.PLAY_OPTION);
        this.ISU.VgX();
    }

    public void setMaxFrame(String str) {
        this.ISU.zJ(str);
    }

    public void setMinFrame(String str) {
        this.ISU.tU(str);
    }

    private com.bytedance.adsdk.tU.zJ.zJ.zJ zJ(String str) {
        com.bytedance.adsdk.tU.zJ.zJ.tU tU2;
        QM qm2 = this.ISU;
        if (qm2 == null || (tU2 = qm2.tU()) == null) {
            return null;
        }
        return Ry(tU2, str);
    }

    public void Ry(com.bytedance.adsdk.ugeno.zJ zJVar) {
        this.BOt = zJVar;
    }

    public void setAnimation(String str) {
        this.jC = str;
        this.QM = 0;
        setCompositionTask(tU(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(long j10) {
        Map<String, Object> map;
        ISU.Ry globalConfig = getGlobalConfig();
        if (this.kV != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10));
            if (globalConfig == null || (map = globalConfig.tU) == null || map.isEmpty()) {
                return;
            }
            hashMap.putAll(globalConfig.tU);
        }
    }

    public void zJ() {
        this.ISU.ACI();
    }

    public boolean LbE() {
        return this.ISU.kp();
    }

    private BOt Ry(String str) {
        QM qm2;
        ISU utO;
        Map<String, BOt> pjf;
        if (TextUtils.isEmpty(str) || (qm2 = this.ISU) == null || (utO = qm2.utO()) == null || (pjf = utO.pjf()) == null) {
            return null;
        }
        return pjf.get(str);
    }

    private void tU(Matrix matrix, float f10, float f11, float f12, float f13) {
        if (f12 < f10 && f13 < f11) {
            matrix.postTranslate((f10 - f12) / 2.0f, (f11 - f13) / 2.0f);
        } else if (f12 / f13 >= f10 / f11) {
            float f14 = f10 / f12;
            matrix.preScale(f14, f14);
            matrix.postTranslate(0.0f, (f11 - (f13 * f14)) / 2.0f);
        } else {
            float f15 = f11 / f13;
            matrix.preScale(f15, f15);
            matrix.postTranslate((f10 - (f12 * f15)) / 2.0f, 0.0f);
        }
    }

    private void Ry(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i10 = iArr2[0];
            final int i11 = iArr2[1];
            if (i10 < 0 || i11 < 0) {
                return;
            }
            Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i10)));
            pjf();
            Ry();
            setFrame(i10);
            Ry(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.tU.KN.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (KN.this.getFrame() >= i11 - 1 && KN.this.getFrame() < i11 + 2) {
                        Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i11 + ", realFrame: " + KN.this.getFrame());
                        KN.this.tU(this);
                        KN.this.KN();
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private yN<ISU> tU(final String str) {
        if (isInEditMode()) {
            return new yN<>(new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.KN.2
                @Override // java.util.concurrent.Callable
                /* renamed from: Ry */
                public AC<ISU> call() {
                    if (KN.this.yN) {
                        return jC.zJ(KN.this.getContext(), str);
                    }
                    return jC.zJ(KN.this.getContext(), str, null);
                }
            }, true);
        }
        return this.yN ? jC.tU(getContext(), str) : jC.tU(getContext(), str, (String) null);
    }

    public void tU(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ISU.tU(animatorUpdateListener);
    }

    public void tU() {
        this.ISU.FtF();
    }

    private void Ry(String str, String str2, JSONArray jSONArray) {
        ISU.tU globalEvent = getGlobalEvent();
        if (globalEvent != null && str != null) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.Ry;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.zJ;
            }
        }
        if (!TextUtils.isEmpty(str2) || jSONArray == null) {
            return;
        }
        jSONArray.length();
    }

    public void tU(Animator.AnimatorListener animatorListener) {
        this.ISU.tU(animatorListener);
    }

    private com.bytedance.adsdk.tU.zJ.zJ.Ry Ry(MotionEvent motionEvent) {
        com.bytedance.adsdk.tU.zJ.zJ.tU tU2;
        QM qm2 = this.ISU;
        if (qm2 == null || (tU2 = qm2.tU()) == null) {
            return null;
        }
        return Ry(tU2, motionEvent);
    }

    private com.bytedance.adsdk.tU.zJ.zJ.Ry Ry(com.bytedance.adsdk.tU.zJ.zJ.tU tUVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.tU.zJ.zJ.Ry Ry2;
        for (com.bytedance.adsdk.tU.zJ.zJ.Ry ry : tUVar.AC()) {
            if (ry instanceof com.bytedance.adsdk.tU.zJ.zJ.tU) {
                if (ry.jC() && ry.KN() > 0.0f) {
                    RectF rectF = new RectF();
                    ry.Ry(rectF, ry.LbE(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (Ry2 = Ry((com.bytedance.adsdk.tU.zJ.zJ.tU) ry, motionEvent)) != null) {
                        return Ry2;
                    }
                }
            } else if (ry.jC() && ry.KN() > 0.0f) {
                RectF rectF2 = new RectF();
                QM qm2 = this.ISU;
                if (qm2 != null && qm2.ISU()) {
                    ry.Ry(rectF2, ry.LbE(), true);
                    RectF gM = this.ISU.gM();
                    if (gM != null) {
                        Ry(rectF2, gM);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    ry.Ry(rectF3, ry.LbE(), true);
                    tU(rectF2, rectF3);
                }
                if (Ry(motionEvent, rectF2)) {
                    return ry;
                }
            }
        }
        return null;
    }

    private boolean Ry(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (x10 >= rectF.left && x10 <= rectF.right && y10 >= rectF.top && y10 <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void Ry(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float width2 = rectF2.width();
        float height2 = rectF2.height();
        if (width == 0.0f || height == 0.0f || width2 == 0.0f || height2 == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i10 = AnonymousClass5.Ry[getScaleType().ordinal()];
        if (i10 == 1) {
            Ry(matrix, width, height, width2, height2);
        } else if (i10 == 2) {
            tU(matrix, width, height, width2, height2);
        } else if (i10 == 3) {
            zJ(matrix, width, height, width2, height2);
        } else if (i10 == 4) {
            LbE(matrix, width, height, width2, height2);
        }
        matrix.mapRect(rectF);
    }

    private void Ry(Matrix matrix, float f10, float f11, float f12, float f13) {
        if (f12 / f13 >= f10 / f11) {
            float f14 = f11 / f13;
            matrix.preScale(f14, f14);
            matrix.postTranslate(-(((f12 * f14) - f10) / 2.0f), 0.0f);
            return;
        }
        float f15 = f10 / f12;
        matrix.preScale(f15, f15);
        matrix.postTranslate(0.0f, -(((f13 * f15) - f11) / 2.0f));
    }

    public void Ry(boolean z10, Context context) {
        this.ISU.Ry(z10, context);
    }

    private yN<ISU> Ry(@RawRes final int i10) {
        if (isInEditMode()) {
            return new yN<>(new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.KN.13
                @Override // java.util.concurrent.Callable
                /* renamed from: Ry */
                public AC<ISU> call() {
                    if (KN.this.yN) {
                        return jC.tU(KN.this.getContext(), i10);
                    }
                    return jC.tU(KN.this.getContext(), i10, (String) null);
                }
            }, true);
        }
        return this.yN ? jC.Ry(getContext(), i10) : jC.Ry(getContext(), i10, (String) null);
    }

    public void Ry(String str, String str2) {
        Ry(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void Ry(InputStream inputStream, String str) {
        setCompositionTask(jC.Ry(inputStream, str));
    }

    private com.bytedance.adsdk.tU.zJ.zJ.zJ Ry(com.bytedance.adsdk.tU.zJ.zJ.tU tUVar, String str) {
        for (com.bytedance.adsdk.tU.zJ.zJ.Ry ry : tUVar.AC()) {
            if (ry instanceof com.bytedance.adsdk.tU.zJ.zJ.tU) {
                com.bytedance.adsdk.tU.zJ.zJ.zJ Ry2 = Ry((com.bytedance.adsdk.tU.zJ.zJ.tU) ry, str);
                if (Ry2 != null) {
                    return Ry2;
                }
            } else if (TextUtils.equals(str, ry.QM()) && (ry instanceof com.bytedance.adsdk.tU.zJ.zJ.zJ)) {
                return (com.bytedance.adsdk.tU.zJ.zJ.zJ) ry;
            }
        }
        return null;
    }

    @MainThread
    public void Ry() {
        if (this.eJ == 0) {
            this.eJ = SystemClock.elapsedRealtime();
        }
        this.fzd.add(LbE.PLAY_OPTION);
        this.ISU.jOT();
    }

    public void Ry(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ISU.Ry(animatorUpdateListener);
    }

    public void Ry(Animator.AnimatorListener animatorListener) {
        this.ISU.Ry(animatorListener);
    }

    @Deprecated
    public void Ry(boolean z10) {
        this.ISU.QlQ(z10 ? -1 : 0);
    }

    public Bitmap Ry(String str, Bitmap bitmap) {
        return this.ISU.Ry(str, bitmap);
    }

    private void Ry(@FloatRange(from = 0.0d, to = 1.0d) float f10, boolean z10) {
        if (z10) {
            this.fzd.add(LbE.SET_PROGRESS);
        }
        this.ISU.LbE(f10);
    }
}
