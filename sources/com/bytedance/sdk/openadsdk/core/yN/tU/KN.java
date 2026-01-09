package com.bytedance.sdk.openadsdk.core.yN.tU;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.gM;
import com.bytedance.sdk.openadsdk.core.jC.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.yN.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import y3.b;
import y3.c;
/* loaded from: classes.dex */
public class KN extends com.bytedance.sdk.openadsdk.core.QlQ.zJ implements c.b, qv.Ry, zJ.Ry {
    private static final Integer eJ = 0;

    /* renamed from: kp  reason: collision with root package name */
    private static final Integer f10944kp = 1;
    protected String AC;
    private boolean ACI;
    protected ImageView BOt;
    private ViewGroup FtF;
    private boolean Gn;
    protected RelativeLayout ISU;
    private final ViewTreeObserver.OnScrollChangedListener Jl;
    public ISU KN;
    protected boolean LbE;
    private ViewTreeObserver.OnGlobalLayoutListener MC;
    private boolean MSB;
    private c.d NpP;
    protected ImageView QM;
    public boolean QlQ;
    protected final vv Ry;
    private boolean VgX;
    private final AtomicBoolean YrO;

    /* renamed from: bi  reason: collision with root package name */
    private long f10945bi;
    private boolean cD;

    /* renamed from: cm  reason: collision with root package name */
    private final AtomicBoolean f10946cm;
    boolean fzd;
    private final Handler gM;
    private final boolean iy;
    protected ImageView jC;
    protected boolean jOT;
    private boolean kV;

    /* renamed from: kj  reason: collision with root package name */
    public tU f10947kj;
    private String pIU;
    private final Context pjf;

    /* renamed from: qi  reason: collision with root package name */
    private long f10948qi;
    private boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private String f10949ri;
    protected c tU;
    private View uV;
    private boolean utO;
    private boolean vv;

    /* renamed from: wb  reason: collision with root package name */
    private final Runnable f10950wb;
    private final String xD;
    protected int yN;
    protected FrameLayout zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(View view, int i10);
    }

    /* loaded from: classes.dex */
    public interface tU {
        void Ry(boolean z10, long j10, long j11, long j12, boolean z11);
    }

    public KN(Context context, vv vvVar, boolean z10, ISU isu) {
        this(context, vvVar, z10, "embeded_ad", false, false, isu);
    }

    private void ACI() {
        this.tU = new zJ(this.pjf, this.zJ, this.Ry, this.AC, !kV(), this.Gn, this.utO, this.KN);
        vv();
        if (this.MC == null) {
            this.MC = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.KN.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    KN kn2;
                    c cVar;
                    if (KN.this.FtF != null && KN.this.FtF.getViewTreeObserver() != null && (cVar = (kn2 = KN.this).tU) != null) {
                        ((zJ) cVar).Ry(kn2.FtF.getWidth(), KN.this.FtF.getHeight());
                        KN.this.FtF.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        KN.this.MC = null;
                    }
                }
            };
            this.FtF.getViewTreeObserver().addOnGlobalLayoutListener(this.MC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FtF() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.gM;
        if (handler != null && elapsedRealtime - this.f10948qi > 500) {
            this.f10948qi = elapsedRealtime;
            handler.sendEmptyMessageDelayed(1, 500L);
        }
    }

    private boolean Gn() {
        if (kV() || !qv()) {
            return false;
        }
        boolean Ry2 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
        if (!com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_is_from_detail_page", false) && !Ry2) {
            return false;
        }
        return true;
    }

    private void LbE() {
        Ry(0L, 0);
        this.NpP = null;
    }

    private void QlQ() {
        addView(Ry(this.pjf));
        ACI();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.KN.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                KN.this.FtF();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                KN.this.FtF();
            }
        });
    }

    private void VgX() {
        this.gM.removeMessages(1);
        fzd.zJ().removeCallbacks(this.f10950wb);
    }

    private void bi() {
        boolean z10;
        if (this.tU != null && !kV() && (!qv() || com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_is_update_flag", false))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && qv()) {
            long jC = this.tU.jC();
            boolean Ry2 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_native_video_complete", false);
            long Ry3 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long Ry4 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_total_play_duration", this.tU.KN() + jC);
            long Ry5 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_duration", jC);
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.tU.zJ(Ry2);
            this.tU.Ry(Ry3);
            this.tU.tU(Ry4);
            this.tU.zJ(Ry5);
            AC.Ry("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + Ry2 + ",position=" + Ry3 + ",totalPlayDuration=" + Ry4 + ",duration=" + Ry5);
        }
    }

    private void eJ() {
        this.f10947kj = null;
        if ((this.tU instanceof zJ) && !kV()) {
            ((zJ) this.tU).qi();
        }
        BOt();
        Ry(false);
        kp();
    }

    private boolean gM() {
        if (5 == FtF.LbE().tU(this.Ry.UMT())) {
            return true;
        }
        return false;
    }

    private boolean iy() {
        if (2 == FtF.LbE().tU(this.Ry.UMT())) {
            return true;
        }
        return false;
    }

    private boolean kV() {
        return this.vv;
    }

    private void kp() {
        if (!this.f10946cm.get()) {
            this.f10946cm.set(true);
            c cVar = this.tU;
            if (cVar != null) {
                cVar.Ry(true, 3);
            }
        }
        this.YrO.set(false);
    }

    private void pIU() {
        this.kV = jOT();
        qi.Ry(this.f10950wb);
    }

    private void qi() {
        uV.QlQ(this.QM);
        uV.QlQ(this.ISU);
    }

    private boolean qv() {
        vv vvVar = this.Ry;
        if (vvVar == null) {
            return false;
        }
        return vvVar.hru();
    }

    private void ri() {
        c cVar = this.tU;
        if (cVar == null) {
            ACI();
        } else if ((cVar instanceof zJ) && !kV()) {
            ((zJ) this.tU).ACI();
        }
        if (this.tU != null && this.f10946cm.get()) {
            this.f10946cm.set(false);
            tU();
            if (jC()) {
                uV.Ry((View) this.ISU, 8);
                ImageView imageView = this.QM;
                if (imageView != null) {
                    uV.Ry((View) imageView, 8);
                }
                vv vvVar = this.Ry;
                if (vvVar != null && vvVar.Jl() != null) {
                    com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = vv.Ry(CacheDirFactory.getICacheDir(this.Ry.XJ()).zJ(), this.Ry);
                    Ry2.tU(this.Ry.FKK());
                    Ry2.Ry(this.FtF.getWidth());
                    Ry2.tU(this.FtF.getHeight());
                    Ry2.zJ(this.Ry.Cn());
                    Ry2.Ry(0L);
                    Ry2.Ry(QM());
                    Ry(Ry2);
                    this.tU.Ry(Ry2);
                    this.tU.zJ(false);
                    return;
                }
                AC.Ry("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            } else if (this.tU.kj()) {
                this.tU.kj();
                tU(true);
            } else {
                ISU();
                uV.Ry((View) this.ISU, 0);
            }
        }
    }

    private void utO() {
        if (!kV() && qv()) {
            Boolean bool = Boolean.FALSE;
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
        }
    }

    private void vv() {
        c cVar = this.tU;
        if (cVar == null) {
            return;
        }
        cVar.LbE(this.ACI);
        ((zJ) this.tU).Ry((zJ.Ry) this);
        this.tU.Ry(this);
    }

    public boolean AC() {
        boolean z10 = false;
        if (kj.zJ(FtF.Ry()) == 0) {
            return false;
        }
        if (this.tU.AC() != null && this.tU.AC().KN()) {
            Ry(false, eJ.intValue());
            Handler handler = this.gM;
            z10 = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z10;
    }

    public void BOt() {
        b yN;
        c cVar = this.tU;
        if (cVar != null && (yN = cVar.yN()) != null) {
            yN.Ry();
            View zJ = yN.zJ();
            if (zJ != null) {
                zJ.setVisibility(8);
                if (zJ.getParent() != null) {
                    ((ViewGroup) zJ.getParent()).removeView(zJ);
                }
            }
        }
    }

    public void ISU() {
        View view;
        if (this.pjf != null && (view = this.uV) != null && view.getParent() != null && this.Ry != null && this.ISU == null) {
            ViewParent parent = this.uV.getParent();
            RelativeLayout tU2 = tU(this.pjf);
            if (parent != null && (parent instanceof ViewGroup)) {
                Ry(tU2, (ViewGroup) parent, this.uV);
            }
            this.ISU = tU2;
            if (this.jOT) {
                uV.Ry((View) this.BOt, 0);
            }
            if (this.Ry.Jl() != null && this.Ry.Jl().c() != null) {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Ry.Jl().c(), this.Ry.Jl().L(), this.Ry.Jl().G(), this.jC, this.Ry);
            }
            ImageView imageView = this.BOt;
            if (imageView != null) {
                imageView.setClickable(true);
                this.BOt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.KN.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        KN.this.zJ();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.zJ.Ry
    public void KN() {
        c.d dVar = this.NpP;
        if (dVar != null) {
            dVar.d_();
        }
    }

    public boolean QM() {
        return this.LbE;
    }

    @Override // y3.c.b
    public void Ry() {
    }

    public void fzd() {
        if (kj.zJ(FtF.Ry()) == 0 || !jOT()) {
            return;
        }
        if (this.tU.AC() != null && this.tU.AC().ISU()) {
            Ry(true, f10944kp.intValue());
            tU();
            Handler handler = this.gM;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(1, 500L);
            }
        } else if (!jC() && !this.YrO.get()) {
            this.YrO.set(true);
            qi();
            vv vvVar = this.Ry;
            if (vvVar != null && vvVar.Jl() != null) {
                qi();
                this.Ry.Jl();
                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = vv.Ry(CacheDirFactory.getICacheDir(this.Ry.XJ()).zJ(), this.Ry);
                Ry2.tU(this.Ry.FKK());
                Ry2.Ry(this.FtF.getWidth());
                Ry2.tU(this.FtF.getHeight());
                Ry2.zJ(this.Ry.Cn());
                Ry2.Ry(this.f10945bi);
                Ry2.Ry(QM());
                Ry2.Ry(CacheDirFactory.getICacheDir(this.Ry.XJ()).zJ());
                Ry(Ry2);
                this.tU.Ry(Ry2);
            }
            Handler handler2 = this.gM;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            Ry(false);
        }
    }

    public double getCurrentPlayTime() {
        c cVar = this.tU;
        if (cVar != null) {
            return (cVar.QlQ() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public c getNativeVideoController() {
        return this.tU;
    }

    public boolean jC() {
        return this.ACI;
    }

    boolean jOT() {
        int i10;
        if (pIU.tU(this.AC)) {
            i10 = 1;
        } else {
            i10 = 5;
        }
        return gM.Ry(this, 50, i10);
    }

    public void kj() {
        vv vvVar = this.Ry;
        if (vvVar != null && vvVar.Sp() != null) {
            this.Ry.Sp().kj();
            this.Ry.Sp().Ry().QlQ(this.f10945bi);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ri();
        getViewTreeObserver().addOnScrollChangedListener(this.Jl);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        eJ();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.Jl);
        }
        ViewGroup viewGroup = this.FtF;
        if (viewGroup != null && this.MC != null) {
            ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.MC);
                this.MC = null;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        ri();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        tU tUVar;
        c cVar;
        if (!this.vv && (tUVar = this.f10947kj) != null && (cVar = this.tU) != null) {
            tUVar.Ry(cVar.kj(), this.tU.jC(), this.tU.QM(), this.tU.QlQ(), this.ACI);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        eJ();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        if (!"open_ad".equals(this.AC)) {
            this.qv = z10;
            super.onWindowFocusChanged(z10);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(this.Ry, z10);
            bi();
            if (Gn() && (cVar4 = this.tU) != null && cVar4.kj()) {
                utO();
                uV.Ry((View) this.ISU, 8);
                tU(true);
                LbE();
                return;
            }
            tU();
            if (!kV() && jC() && (cVar2 = this.tU) != null && !cVar2.jOT()) {
                if (this.gM != null) {
                    if (z10 && (cVar3 = this.tU) != null && !cVar3.kj()) {
                        this.gM.obtainMessage(1).sendToTarget();
                        return;
                    }
                    VgX();
                    Ry(false, eJ.intValue());
                    return;
                }
                return;
            } else if (!jC()) {
                if (!z10 && (cVar = this.tU) != null && cVar.AC() != null && this.tU.AC().KN()) {
                    VgX();
                    Ry(false, eJ.intValue());
                    return;
                } else if (z10) {
                    this.gM.obtainMessage(1).sendToTarget();
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        VgX();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        c cVar;
        vv vvVar;
        c cVar2;
        c cVar3;
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        bi();
        if (this.cD) {
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.cD = z10;
        }
        if (Gn() && (cVar3 = this.tU) != null && cVar3.kj()) {
            utO();
            uV.Ry((View) this.ISU, 8);
            tU(true);
            LbE();
            return;
        }
        tU();
        if (!kV() && jC() && (cVar = this.tU) != null && !cVar.jOT() && (vvVar = this.Ry) != null) {
            if (this.VgX && vvVar.Jl() != null) {
                this.Ry.Jl();
                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = vv.Ry(CacheDirFactory.getICacheDir(this.Ry.XJ()).zJ(), this.Ry);
                Ry2.tU(this.Ry.FKK());
                Ry2.Ry(this.FtF.getWidth());
                Ry2.tU(this.FtF.getHeight());
                Ry2.zJ(this.Ry.Cn());
                Ry2.Ry(this.f10945bi);
                Ry2.Ry(QM());
                Ry(Ry2);
                this.tU.Ry(Ry2);
                this.VgX = false;
                uV.Ry((View) this.ISU, 8);
            } else {
                AC.Ry("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            }
            if (i10 == 0 && this.gM != null && (cVar2 = this.tU) != null && !cVar2.kj()) {
                this.gM.obtainMessage(1).sendToTarget();
            }
        }
    }

    public void setAdCreativeClickListener(Ry ry) {
        c cVar = this.tU;
        if (cVar != null) {
            ((zJ) cVar).Ry(ry);
        }
    }

    public void setControllerStatusCallBack(tU tUVar) {
        this.f10947kj = tUVar;
    }

    public void setIsAutoPlay(boolean z10) {
        if (this.MSB) {
            return;
        }
        int tU2 = FtF.LbE().tU(this.Ry.UMT());
        if (z10 && tU2 != 4 && (!kj.QlQ(this.pjf) ? !(!kj.KN(this.pjf) ? kj.LbE(this.pjf) : iy() || gM()) : !iy())) {
            z10 = false;
        }
        this.ACI = z10;
        c cVar = this.tU;
        if (cVar != null) {
            cVar.LbE(z10);
        }
        if (!this.ACI) {
            ISU();
            RelativeLayout relativeLayout = this.ISU;
            if (relativeLayout != null) {
                uV.Ry((View) relativeLayout, 0);
                vv vvVar = this.Ry;
                if (vvVar != null && vvVar.Jl() != null) {
                    com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Ry.Jl().c(), this.Ry.Jl().L(), this.Ry.Jl().G(), this.jC, this.Ry);
                }
            }
        } else {
            uV.Ry((View) this.ISU, 8);
        }
        this.MSB = true;
    }

    public void setIsQuiet(boolean z10) {
        this.LbE = z10;
        c cVar = this.tU;
        if (cVar != null) {
            cVar.tU(z10);
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z10) {
        this.jOT = z10;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        c cVar = this.tU;
        if (cVar != null) {
            ((zJ) cVar).Ry(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(c.d dVar) {
        this.NpP = dVar;
    }

    public void setVideoAdLoadListener(c.a aVar) {
        c cVar = this.tU;
        if (cVar != null) {
            cVar.Ry(aVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.f10949ri = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.yN.tU.tU tUVar) {
        c cVar = this.tU;
        if (cVar != null) {
            ((zJ) cVar).Ry(tUVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 4 || i10 == 8) {
            kp();
        }
    }

    @Override // y3.c.b
    public void tU(long j10, int i10) {
    }

    public void yN() {
        if (getNativeVideoController() != null && (getNativeVideoController() instanceof zJ)) {
            zJ zJVar = (zJ) getNativeVideoController();
            zJVar.Ry(zJVar.yN(), this);
        }
    }

    public KN(Context context, vv vvVar, String str, boolean z10, boolean z11, ISU isu) {
        this(context, vvVar, false, str, z10, z11, isu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zJ() {
        if (AC()) {
            return;
        }
        fzd();
    }

    public KN(Context context, vv vvVar, ISU isu) {
        this(context, vvVar, false, isu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tU() {
        vv vvVar = this.Ry;
        if (vvVar == null) {
            return;
        }
        int UMT = vvVar.UMT();
        int tU2 = FtF.LbE().tU(UMT);
        int zJ = kj.zJ(FtF.Ry());
        if (tU2 == 1) {
            this.ACI = xD.LbE(zJ);
        } else if (tU2 == 2) {
            this.ACI = xD.QlQ(zJ) || xD.LbE(zJ) || xD.KN(zJ);
        } else if (tU2 == 3) {
            this.ACI = false;
        } else if (tU2 == 4) {
            this.fzd = true;
        } else if (tU2 == 5) {
            this.ACI = xD.LbE(zJ) || xD.KN(zJ);
        }
        if (!this.vv) {
            if (!this.QlQ || !pIU.tU(this.AC)) {
                this.LbE = FtF.LbE().zJ(String.valueOf(UMT));
            }
        } else {
            this.LbE = false;
        }
        if ("open_ad".equals(this.AC)) {
            this.ACI = true;
            this.LbE = true;
        }
        c cVar = this.tU;
        if (cVar != null) {
            cVar.LbE(this.ACI);
        }
        this.QlQ = true;
    }

    public KN(Context context, vv vvVar, boolean z10, String str, boolean z11, boolean z12, ISU isu) {
        super(context);
        this.ACI = true;
        this.LbE = true;
        this.vv = false;
        this.QlQ = false;
        this.qv = true;
        this.Gn = false;
        this.utO = true;
        this.jOT = true;
        this.AC = "embeded_ad";
        this.yN = 50;
        this.VgX = true;
        this.iy = false;
        this.gM = new qv(fzd.tU().getLooper(), this);
        this.MSB = false;
        this.xD = Build.MODEL;
        this.fzd = false;
        this.f10946cm = new AtomicBoolean(false);
        this.f10950wb = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.KN.4
            @Override // java.lang.Runnable
            public void run() {
                KN kn2 = KN.this;
                kn2.Ry(kn2.kV, KN.eJ.intValue());
            }
        };
        this.cD = true;
        this.YrO = new AtomicBoolean(false);
        this.Jl = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.KN.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                KN.this.FtF();
            }
        };
        try {
            if (vvVar.nDo()) {
                this.pIU = CacheDirFactory.getICacheDir(0).tU();
            }
        } catch (Throwable unused) {
        }
        if (isu != null) {
            this.KN = isu;
        }
        this.AC = str;
        this.pjf = context;
        this.Ry = vvVar;
        this.vv = z10;
        setContentDescription("NativeVideoTsView");
        this.Gn = z11;
        this.utO = z12;
        tU();
        QlQ();
    }

    @Override // y3.c.b
    public void Ry(long j10, int i10) {
        c.d dVar = this.NpP;
        if (dVar != null) {
            dVar.i_();
        }
    }

    @Override // y3.c.b
    public void Ry(long j10, long j11) {
        c.d dVar = this.NpP;
        if (dVar != null) {
            dVar.Ry(j10, j11);
        }
    }

    private View Ry(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.FtF = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.zJ = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.uV = view;
        return frameLayout;
    }

    private RelativeLayout tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(context);
        isu.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        isu.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        lbE.setLayoutParams(layoutParams);
        lbE.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.jC = lbE;
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        lbE2.setLayoutParams(layoutParams2);
        lbE2.setVisibility(8);
        lbE2.setBackground(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_new_play_video"));
        this.BOt = lbE2;
        isu.addView(lbE);
        isu.addView(lbE2);
        return isu;
    }

    private void Ry(View view, ViewGroup viewGroup, View view2) {
        int indexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    public boolean Ry(long j10, boolean z10, boolean z11) {
        boolean z12 = false;
        this.FtF.setVisibility(0);
        this.f10945bi = j10;
        if (kV()) {
            this.tU.Ry(false);
            vv vvVar = this.Ry;
            if (vvVar != null && vvVar.Jl() != null) {
                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = vv.Ry(CacheDirFactory.getICacheDir(this.Ry.XJ()).zJ(), this.Ry);
                Ry2.tU(this.Ry.FKK());
                Ry2.Ry(this.FtF.getWidth());
                Ry2.tU(this.FtF.getHeight());
                Ry2.zJ(this.Ry.Cn());
                Ry2.Ry(j10);
                Ry2.Ry(QM());
                Ry(Ry2);
                if (z11) {
                    this.tU.tU(Ry2);
                    return true;
                }
                z12 = this.tU.Ry(Ry2);
            }
            int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
            if (((i10 > 0 && !z10 && !z11) || (i10 > 0 && z10)) && this.tU != null) {
                kj.Ry ry = new kj.Ry();
                ry.Ry(this.tU.QlQ());
                ry.zJ(this.tU.jC());
                ry.tU(this.tU.KN());
                com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.tU(this.tU.yN(), ry);
            }
            return z12;
        }
        return true;
    }

    public void tU(boolean z10) {
        c cVar = this.tU;
        if (cVar != null) {
            cVar.zJ(z10);
            b yN = this.tU.yN();
            if (yN != null) {
                yN.tU();
                View zJ = yN.zJ();
                if (zJ != null) {
                    if (zJ.getParent() != null) {
                        ((ViewGroup) zJ.getParent()).removeView(zJ);
                    }
                    zJ.setVisibility(0);
                    addView(zJ);
                    yN.Ry(this.Ry, new WeakReference<>(this.pjf), false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        if (message.what == 1) {
            pIU();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(boolean z10, int i10) {
        if (this.Ry == null || this.tU == null) {
            return;
        }
        boolean Gn = Gn();
        utO();
        if (Gn && this.tU.kj()) {
            this.tU.kj();
            tU(true);
            LbE();
        } else if (z10 && this.qv && !this.tU.kj() && !this.tU.jOT()) {
            if (this.tU.AC() != null && this.tU.AC().ISU()) {
                if (this.ACI || i10 == 1) {
                    c cVar = this.tU;
                    if (cVar != null) {
                        setIsQuiet(cVar.fzd());
                    }
                    if ("ALP-AL00".equals(this.xD)) {
                        this.tU.tU();
                    } else {
                        if (!QM.tU().kj()) {
                            Gn = true;
                        }
                        ((zJ) this.tU).jC(Gn);
                    }
                    Ry(false);
                    c.d dVar = this.NpP;
                    if (dVar != null) {
                        dVar.h_();
                    }
                }
            } else if (this.ACI && this.tU.AC() == null) {
                if (!this.f10946cm.get()) {
                    this.f10946cm.set(true);
                }
                this.YrO.set(false);
                ri();
            }
        } else if (this.tU.AC() == null || !this.tU.AC().KN()) {
        } else {
            this.tU.Ry();
            Ry(true);
            c.d dVar2 = this.NpP;
            if (dVar2 != null) {
                dVar2.g_();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.zJ.Ry
    public void Ry(int i10) {
        tU();
    }

    protected void Ry(boolean z10) {
        if (this.QM == null) {
            this.QM = new ImageView(getContext());
            if (QM.tU().pjf() != null) {
                this.QM.setImageBitmap(QM.tU().pjf());
            } else {
                this.QM.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(FtF.Ry(), "tt_new_play_video"));
            }
            this.QM.setScaleType(ImageView.ScaleType.FIT_XY);
            int zJ = uV.zJ(getContext(), this.yN);
            int zJ2 = uV.zJ(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(zJ, zJ);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = zJ2;
            layoutParams.bottomMargin = zJ2;
            this.FtF.addView(this.QM, layoutParams);
            this.QM.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.KN.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    KN.this.fzd();
                }
            });
        }
        if (z10) {
            this.QM.setVisibility(0);
        } else {
            this.QM.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.AC.KN Ry(List<Pair<View, FriendlyObstructionPurpose>> list) {
        c cVar = this.tU;
        if (cVar instanceof zJ) {
            return ((zJ) cVar).Ry(this, list);
        }
        return null;
    }

    private void Ry(c4.c cVar) {
        try {
            if (this.Ry.nDo()) {
                cVar.Ry(this.pIU);
            }
        } catch (Throwable unused) {
        }
    }
}
