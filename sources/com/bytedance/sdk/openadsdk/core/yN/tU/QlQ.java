package com.bytedance.sdk.openadsdk.core.yN.tU;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxItem;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.tU.Ry;
import com.bytedance.sdk.openadsdk.core.widget.ACI;
import com.bytedance.sdk.openadsdk.core.widget.vv;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import x3.d;
import x3.e;
import x3.f;
import y3.a;
import y3.b;
import y3.c;
/* loaded from: classes.dex */
public class QlQ implements d, b<vv>, qv.Ry, Ry.InterfaceC0248Ry, ACI.Ry, vv.tU {
    View AC;
    int ACI;
    View BOt;
    int FtF;
    com.bytedance.sdk.openadsdk.core.model.vv Gn;
    View ISU;
    View KN;
    e LbE;
    private final String MC;
    com.bytedance.sdk.openadsdk.core.tU.Ry MSB;
    private long NpP;
    View QM;
    ImageView QlQ;
    protected final int Ry;
    com.bytedance.sdk.openadsdk.core.widget.vv VgX;

    /* renamed from: bi  reason: collision with root package name */
    Ry f10956bi;
    boolean eJ;
    TextView fzd;
    com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN gM;
    boolean iy;
    ImageView jC;
    ImageView jOT;
    c kV;

    /* renamed from: kj  reason: collision with root package name */
    TextView f10957kj;

    /* renamed from: kp  reason: collision with root package name */
    boolean f10958kp;
    int pIU;
    TextView pjf;

    /* renamed from: qi  reason: collision with root package name */
    com.bytedance.sdk.openadsdk.core.tU.Ry f10959qi;
    int qv;

    /* renamed from: ri  reason: collision with root package name */
    int f10960ri;
    protected final int tU;
    private KN.Ry uV;
    Context utO;
    int vv;
    boolean xD;
    com.bytedance.sdk.openadsdk.core.widget.Ry yN;
    ViewGroup zJ;

    public QlQ(Context context, ViewGroup viewGroup, boolean z10, int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar, c cVar, boolean z11) {
        this.Ry = 228;
        this.tU = 160;
        this.eJ = true;
        this.iy = true;
        this.xD = true;
        this.MC = Build.MODEL;
        if (this instanceof LbE) {
            return;
        }
        this.utO = FtF.Ry().getApplicationContext();
        LbE(z11);
        this.zJ = viewGroup;
        this.eJ = z10;
        this.qv = i10;
        this.kV = cVar;
        this.Gn = vvVar;
        LbE(8);
        Ry(context, this.zJ);
        LbE();
        AC();
    }

    private boolean Gn() {
        boolean z10;
        if (!com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry(this.Gn.VgX()) ? this.Gn.cm() == null : this.Gn.cD() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.Gn) || !z10 || this.Gn.utO() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void AC() {
        /*
            r9 = this;
            boolean r0 = r9.iy
            if (r0 == 0) goto L7
            java.lang.String r0 = "embeded_ad"
            goto L9
        L7:
            java.lang.String r0 = "embeded_ad_landingpage"
        L9:
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r9.Gn
            boolean r1 = r1.LqB()
            r2 = 1
            if (r1 == 0) goto L18
            java.lang.String r0 = "rewarded_video"
            r1 = 7
        L15:
            r7 = r0
            r8 = r1
            goto L32
        L18:
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r9.Gn
            boolean r1 = r1.qOv()
            if (r1 == 0) goto L24
            java.lang.String r0 = "fullscreen_interstitial_ad"
            r1 = 5
            goto L15
        L24:
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r9.Gn
            boolean r1 = r1.sA()
            if (r1 == 0) goto L30
            java.lang.String r0 = "banner_ad"
            r1 = 2
            goto L15
        L30:
            r7 = r0
            r8 = r2
        L32:
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r9.Gn
            int r0 = r0.HVo()
            r1 = 4
            if (r0 != r1) goto L45
            android.content.Context r0 = r9.utO
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r9.Gn
            com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN r0 = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(r0, r1, r7)
            r9.gM = r0
        L45:
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = new com.bytedance.sdk.openadsdk.core.tU.Ry
            android.content.Context r1 = r9.utO
            com.bytedance.sdk.openadsdk.core.model.vv r3 = r9.Gn
            r0.<init>(r1, r3, r7, r8)
            r9.f10959qi = r0
            r0.Ry(r9)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            r0.tU(r2)
            boolean r0 = r9.iy
            if (r0 == 0) goto L62
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            r0.Ry(r2)
            goto L6d
        L62:
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            r1 = 0
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            r0.zJ(r2)
        L6d:
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            y3.c r1 = r9.kV
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            r0.QlQ(r2)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.f10959qi
            com.bytedance.sdk.openadsdk.core.yN.tU.QlQ$1 r1 = new com.bytedance.sdk.openadsdk.core.yN.tU.QlQ$1
            r1.<init>()
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN r0 = r9.gM
            if (r0 == 0) goto L8e
            com.bytedance.sdk.openadsdk.core.tU.Ry r1 = r9.f10959qi
            if (r1 == 0) goto L8e
            r1.Ry(r0)
        L8e:
            boolean r0 = r9.Gn()
            if (r0 == 0) goto Lcf
            com.bytedance.sdk.openadsdk.core.yN.tU.QlQ$2 r0 = new com.bytedance.sdk.openadsdk.core.yN.tU.QlQ$2
            android.content.Context r5 = r9.utO
            com.bytedance.sdk.openadsdk.core.model.vv r6 = r9.Gn
            r3 = r0
            r4 = r9
            r3.<init>(r5, r6, r7, r8)
            r9.MSB = r0
            com.bytedance.sdk.openadsdk.core.yN.tU.QlQ$3 r1 = new com.bytedance.sdk.openadsdk.core.yN.tU.QlQ$3
            r1.<init>()
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.MSB
            r0.tU(r2)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.MSB
            boolean r1 = r9.iy
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.MSB
            y3.c r1 = r9.kV
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.MSB
            r0.QlQ(r2)
            com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN r0 = r9.gM
            if (r0 == 0) goto Lca
            com.bytedance.sdk.openadsdk.core.tU.Ry r1 = r9.MSB
            r1.Ry(r0)
        Lca:
            com.bytedance.sdk.openadsdk.core.tU.Ry r0 = r9.MSB
            r0.Ry(r9)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.yN.tU.QlQ.AC():void");
    }

    public void ACI() {
        uV.Ry((View) this.zJ, 0);
        e eVar = this.LbE;
        if (eVar != null) {
            uV.Ry(eVar.getView(), 0);
        }
    }

    public boolean BOt() {
        return false;
    }

    public void FtF() {
        uV.KN(this.KN);
        uV.KN(this.ISU);
        if (this.QlQ.getVisibility() == 0) {
            uV.Ry((View) this.QlQ, 8);
        }
    }

    public void ISU() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        uV.KN(this.KN);
        uV.KN(this.ISU);
        if (this.jC != null && (vvVar = this.Gn) != null && vvVar.Jl() != null && this.Gn.Jl().c() != null) {
            uV.KN(this.jC);
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Gn.Jl().c(), this.Gn.Jl().L(), this.Gn.Jl().G(), this.jC, this.Gn);
        }
        if (this.QlQ.getVisibility() == 0) {
            uV.Ry((View) this.QlQ, 8);
        }
    }

    public void KN() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void LbE() {
        this.LbE.a(this);
        this.QlQ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.QlQ.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (QlQ.this.pjf()) {
                    TextView textView = QlQ.this.pjf;
                    if (textView != null && textView.getVisibility() == 0) {
                        return;
                    }
                    QlQ qlQ = QlQ.this;
                    qlQ.f10956bi.Ry(qlQ, view);
                }
            }
        });
    }

    public void QM() {
        LbE(8);
        if (qv()) {
            this.LbE.setVisibility(8);
        }
        ImageView imageView = this.jC;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        LbE(8);
        uV.Ry(this.BOt, 8);
        uV.Ry((View) this.jOT, 8);
        uV.Ry(this.AC, 8);
        uV.Ry((View) this.yN, 8);
        uV.Ry((View) this.fzd, 8);
        uV.Ry((View) this.f10957kj, 8);
        com.bytedance.sdk.openadsdk.core.widget.vv vvVar = this.VgX;
        if (vvVar != null) {
            vvVar.Ry(true);
        }
    }

    public void QlQ() {
    }

    public void Ry(int i10) {
    }

    public boolean eJ() {
        return this.eJ;
    }

    void fzd() {
        if (this.f10956bi != null && this.VgX == null) {
            System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.core.widget.vv vvVar = new com.bytedance.sdk.openadsdk.core.widget.vv();
            this.VgX = vvVar;
            vvVar.Ry(this.utO, this.zJ);
            this.VgX.Ry(this.f10956bi, this);
            System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.Ry.InterfaceC0248Ry
    public long getVideoProgress() {
        if (this.NpP <= 0) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Gn;
            if (vvVar != null && vvVar.Jl() != null) {
                this.NpP = (long) (this.Gn.Jl().h() * 1000.0d);
            }
            c cVar = this.kV;
            if (cVar != null) {
                this.NpP = cVar.jC();
            }
        }
        return this.NpP;
    }

    public void jC() {
        uV.QlQ(this.KN);
    }

    public void jOT() {
        Ry(true, false);
    }

    public void kj() {
        com.bytedance.sdk.openadsdk.core.widget.vv vvVar = this.VgX;
        if (vvVar != null) {
            vvVar.Ry(false);
        }
    }

    public boolean kp() {
        return this.f10958kp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ACI.Ry
    public boolean pIU() {
        com.bytedance.sdk.openadsdk.core.widget.vv vvVar = this.VgX;
        if (vvVar != null && vvVar.Ry()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean pjf() {
        if (this.f10956bi == null) {
            AC.Ry("NewLiveViewLayout", "callback is null");
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean qv() {
        if ((this.qv & 4) == 4 && !this.eJ) {
            return false;
        }
        return true;
    }

    public void ri() {
        ImageView imageView = this.jOT;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.Ry ry = this.yN;
        if (ry != null) {
            ry.setImageBitmap(null);
        }
    }

    public void tU(ViewGroup viewGroup) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void vv() {
        try {
            uV.Ry(this.BOt, 8);
            uV.Ry((View) this.jOT, 8);
            uV.Ry(this.AC, 8);
            uV.Ry((View) this.yN, 8);
            uV.Ry((View) this.fzd, 8);
            uV.Ry((View) this.f10957kj, 8);
            uV.Ry((View) this.pjf, 8);
        } catch (Exception unused) {
        }
    }

    public e yN() {
        return this.LbE;
    }

    public void zJ(boolean z10) {
    }

    private void KN(int i10) {
        uV.Ry(this.AC, i10);
    }

    private int QlQ(int i10) {
        if (this.vv <= 0 || this.f10960ri <= 0) {
            return 0;
        }
        int zJ = uV.zJ(this.utO, 228.0f);
        int zJ2 = uV.zJ(this.utO, 160.0f);
        int i11 = (int) (this.f10960ri * ((i10 * 1.0f) / this.vv));
        return i11 > zJ ? zJ : i11 < zJ2 ? zJ2 : i11;
    }

    public void Ry(long j10) {
    }

    public void tU(boolean z10) {
    }

    public void zJ(int i10) {
        uV.Ry((View) this.zJ, 0);
        e eVar = this.LbE;
        if (eVar != null) {
            eVar.setVisibility(i10);
        }
    }

    public void LbE(boolean z10) {
        this.iy = z10;
        if (z10) {
            com.bytedance.sdk.openadsdk.core.tU.Ry ry = this.f10959qi;
            if (ry != null) {
                ry.Ry(true);
            }
            com.bytedance.sdk.openadsdk.core.tU.Ry ry2 = this.MSB;
            if (ry2 != null) {
                ry2.Ry(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.tU.Ry ry3 = this.f10959qi;
        if (ry3 != null) {
            ry3.Ry(false);
        }
        com.bytedance.sdk.openadsdk.core.tU.Ry ry4 = this.MSB;
        if (ry4 != null) {
            ry4.Ry(false);
        }
    }

    public void Ry(long j10, long j11) {
    }

    public boolean tU(int i10) {
        return false;
    }

    public void Ry(Message message) {
    }

    public void tU(boolean z10, boolean z11) {
        ImageView imageView = this.QlQ;
        if (imageView != null) {
            if (z10) {
                imageView.setImageDrawable(QM.Ry(this.utO, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(QM.Ry(this.utO, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void Ry(View view, boolean z10) {
    }

    public void zJ(int i10, int i11) {
        this.vv = i10;
        this.f10960ri = i11;
    }

    public void Ry(ViewGroup viewGroup) {
    }

    public void Ry(String str) {
    }

    public void tU(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = this.zJ.getLayoutParams();
        if (i10 == -1 || i10 == -2 || i10 > 0) {
            layoutParams.width = i10;
        }
        if (i11 == -1 || i11 == -2 || i11 > 0) {
            layoutParams.height = i11;
        }
        this.zJ.setLayoutParams(layoutParams);
    }

    public void zJ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.zJ.getParent() == null) {
            viewGroup.addView(this.zJ);
        }
        LbE(0);
    }

    public /* bridge */ /* synthetic */ void Ry(Object obj, WeakReference weakReference, boolean z10) {
        Ry((com.bytedance.sdk.openadsdk.core.model.vv) obj, (WeakReference<Context>) weakReference, z10);
    }

    @Override // y3.b
    public View zJ() {
        return this.zJ;
    }

    public void Ry(KN.Ry ry) {
        this.uV = ry;
    }

    @Override // y3.b
    public void tU() {
        uV.QlQ(this.KN);
        uV.QlQ(this.ISU);
        ImageView imageView = this.jC;
        if (imageView != null) {
            uV.QlQ(imageView);
        }
    }

    public void LbE(int i10) {
        this.pIU = i10;
        uV.Ry((View) this.zJ, i10);
    }

    public void Ry(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = this.f10959qi;
        if (ry != null) {
            ry.Ry(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.tU.Ry ry2 = this.MSB;
        if (ry2 != null) {
            ry2.Ry(pAGNativeAd);
        }
    }

    @Override // x3.d
    public void tU(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.LbE.getHolder()) {
            return;
        }
        this.f10958kp = false;
        if (pjf()) {
            this.f10956bi.tU(this, surfaceHolder);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [x3.b] */
    public void Ry(Context context, View view) {
        f fVar;
        System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Gn;
        if ((vvVar == null || ((!vvVar.uW() && !this.Gn.sA()) || pjf.vIB().RBl())) && view != null) {
            view.setKeepScreenOn(true);
        }
        c cVar = this.kV;
        if (cVar != null && cVar.FtF()) {
            fVar = new x3.b(this.utO);
        } else {
            fVar = new f(this.utO);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(fVar, 0, layoutParams);
        }
        uV.Ry((View) fVar, 8);
        this.LbE = fVar;
        this.QlQ = (ImageView) view.findViewById(fzd.wz);
        this.KN = view.findViewById(fzd.AH);
        this.ISU = view.findViewById(fzd.XqX);
        this.jC = (ImageView) view.findViewById(fzd.TD);
        this.QM = view.findViewById(fzd.JjF);
        System.currentTimeMillis();
    }

    public QlQ(Context context, ViewGroup viewGroup, boolean z10, int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar, c cVar) {
        this(context, viewGroup, z10, i10, vvVar, cVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.QM) == null || view2.getParent() == null || this.BOt != null) {
            return;
        }
        this.BOt = this.QM;
        this.jOT = (ImageView) view.findViewById(fzd.xcC);
        this.AC = view.findViewById(fzd.vIB);
        this.yN = (com.bytedance.sdk.openadsdk.core.widget.Ry) view.findViewById(fzd.f10984wb);
        this.fzd = (TextView) view.findViewById(fzd.cD);
        this.f10957kj = (TextView) view.findViewById(fzd.YrO);
        this.pjf = (TextView) view.findViewById(fzd.Jl);
    }

    public boolean Ry(int i10, c4.b bVar, boolean z10) {
        com.bytedance.sdk.openadsdk.core.widget.vv vvVar = this.VgX;
        return vvVar == null || vvVar.Ry(i10, bVar, z10);
    }

    public void Ry(a aVar) {
        if (aVar instanceof Ry) {
            this.f10956bi = (Ry) aVar;
            fzd();
        }
    }

    public void Ry(int i10, int i11) {
        if (i10 == -1) {
            i10 = uV.zJ(this.utO);
        }
        if (i10 <= 0) {
            return;
        }
        this.FtF = i10;
        if (!eJ() && !BOt() && (this.qv & 8) != 8) {
            this.ACI = QlQ(i10);
        } else {
            this.ACI = i11;
        }
        tU(this.FtF, this.ACI);
    }

    public void Ry() {
        Ry(false, this.eJ);
        vv();
    }

    @Override // y3.b
    public void Ry(boolean z10) {
        this.xD = z10;
    }

    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, WeakReference<Context> weakReference, boolean z10) {
        String OgT;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar2;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar3;
        if (vvVar == null) {
            return;
        }
        Ry(false, this.eJ);
        Ry(this.zJ, FtF.Ry());
        View view = this.BOt;
        if (view != null) {
            uV.Ry(view, 0);
        }
        ImageView imageView = this.jOT;
        if (imageView != null) {
            uV.Ry((View) imageView, 0);
        }
        uV.Ry(this.AC, 0);
        if (this.jOT != null && (vvVar3 = this.Gn) != null && vvVar3.Jl() != null && this.Gn.Jl().c() != null) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Gn.Jl().c(), this.Gn.Jl().L(), this.Gn.Jl().G(), this.jOT, vvVar);
        }
        if (!TextUtils.isEmpty(vvVar.Fyd())) {
            OgT = vvVar.Fyd();
        } else if (!TextUtils.isEmpty(vvVar.ka())) {
            OgT = vvVar.ka();
        } else {
            OgT = !TextUtils.isEmpty(vvVar.OgT()) ? vvVar.OgT() : "";
        }
        if (this.yN != null && (vvVar2 = this.Gn) != null && vvVar2.FBi() != null && this.Gn.FBi().Ry() != null) {
            uV.Ry((View) this.yN, 0);
            uV.Ry((View) this.fzd, 4);
            com.bytedance.sdk.openadsdk.core.model.vv vvVar4 = this.Gn;
            if (vvVar4 != null && vvVar4.OT()) {
                com.bytedance.sdk.openadsdk.QM.LbE.Ry(this.Gn.FBi()).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, this.Gn.FBi().Ry(), new com.bytedance.sdk.component.QlQ.pjf<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.QlQ.5
                    @Override // com.bytedance.sdk.component.QlQ.pjf
                    public void Ry(jOT<Bitmap> jot) {
                        if (jot == null || jot.tU() == null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.widget.Ry ry = QlQ.this.yN;
                        if (ry != null) {
                            ry.setImageBitmap(jot.tU());
                        }
                        com.bytedance.sdk.openadsdk.LbE.zJ.tU(QlQ.this.Gn, QlQ.this.Gn != null ? xD.zJ(vvVar.mKs()) : null, "load_vast_icon_success", (JSONObject) null);
                    }

                    @Override // com.bytedance.sdk.component.QlQ.pjf
                    public void Ry(int i10, String str, Throwable th2) {
                        QlQ.this.Ry(i10, str, vvVar);
                    }
                }));
                if (this.Gn.Sp() != null && this.Gn.Sp().tU() != null) {
                    this.Gn.Sp().tU().tU(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Gn.FBi(), this.yN, vvVar);
            }
            com.bytedance.sdk.openadsdk.core.model.vv vvVar5 = this.Gn;
            if (vvVar5 != null && vvVar5.OT()) {
                try {
                    this.yN.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            com.bytedance.sdk.openadsdk.core.model.vv vvVar6 = this.Gn;
            if (vvVar6 != null && vvVar6.Sp() != null && this.Gn.Sp().tU() != null) {
                final com.bytedance.sdk.openadsdk.core.AC.tU tU = this.Gn.Sp().tU();
                com.bytedance.sdk.openadsdk.core.widget.Ry ry = this.yN;
                if (ry != null) {
                    ry.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.QlQ.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.core.AC.tU tUVar;
                            com.bytedance.sdk.openadsdk.core.widget.Ry ry2 = QlQ.this.yN;
                            if (ry2 != null && ry2.isShown() && (tUVar = tU) != null) {
                                tUVar.tU(QlQ.this.getVideoProgress());
                            }
                        }
                    });
                }
            }
            if (Gn()) {
                this.yN.setOnClickListener(this.MSB);
                this.yN.setOnTouchListener(this.MSB);
            } else {
                this.yN.setOnClickListener(this.f10959qi);
                this.yN.setOnTouchListener(this.f10959qi);
            }
        } else if (!TextUtils.isEmpty(OgT)) {
            uV.Ry((View) this.yN, 4);
            uV.Ry((View) this.fzd, 0);
            TextView textView = this.fzd;
            if (textView != null) {
                textView.setText(OgT.substring(0, 1));
                if (Gn()) {
                    this.fzd.setOnClickListener(this.MSB);
                    this.fzd.setOnTouchListener(this.MSB);
                } else {
                    this.fzd.setOnClickListener(this.f10959qi);
                    this.fzd.setOnTouchListener(this.f10959qi);
                }
            }
        }
        if (this.f10957kj != null && !TextUtils.isEmpty(OgT)) {
            this.f10957kj.setText(OgT);
            this.f10957kj.setTag(570425345, "VAST_TITLE");
        }
        uV.Ry((View) this.f10957kj, 0);
        uV.Ry((View) this.pjf, 0);
        String sI = vvVar.sI();
        if (TextUtils.isEmpty(sI)) {
            int HVo = vvVar.HVo();
            if (HVo != 2 && HVo != 3) {
                if (HVo == 4) {
                    sI = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_download_apk");
                } else if (HVo == 5) {
                    sI = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_dial_phone");
                } else if (HVo != 8) {
                    sI = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_mobile_go_detail");
                }
            }
            sI = com.bytedance.sdk.component.utils.vv.Ry(this.utO, "tt_video_mobile_go_detail");
        }
        TextView textView2 = this.pjf;
        if (textView2 != null) {
            textView2.setText(sI);
            this.pjf.setOnClickListener(this.f10959qi);
            this.pjf.setOnTouchListener(this.f10959qi);
        }
        if (this.xD) {
            return;
        }
        KN(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final int i10, final String str, final com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new jC("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.QlQ.7
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject.put(BoxItem.FIELD_DESCRIPTION, i10 + ":" + str);
                    jSONObject.put("url", QlQ.this.Gn.FBi().Ry());
                } catch (Throwable unused) {
                }
                if (QlQ.this.Gn != null) {
                    str2 = xD.zJ(vvVar.mKs());
                } else {
                    str2 = null;
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(QlQ.this.Gn, str2, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // x3.d
    public void Ry(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.LbE.getHolder()) {
            return;
        }
        this.f10958kp = true;
        if (pjf()) {
            this.f10956bi.Ry(this, surfaceHolder);
        }
    }

    @Override // x3.d
    public void Ry(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (surfaceHolder != this.LbE.getHolder()) {
            return;
        }
        pjf();
    }

    @Override // x3.d
    public void Ry(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f10958kp = true;
        if (pjf()) {
            this.f10956bi.Ry(this, surfaceTexture);
        }
    }

    @Override // x3.d
    public boolean Ry(SurfaceTexture surfaceTexture) {
        this.f10958kp = false;
        if (pjf()) {
            this.f10956bi.tU(this, surfaceTexture);
            return true;
        }
        return true;
    }

    public void Ry(boolean z10, boolean z11, boolean z12) {
        uV.Ry((View) this.QlQ, (!z10 || this.KN.getVisibility() == 0) ? 8 : 0);
    }

    public void Ry(boolean z10, boolean z11) {
        uV.Ry((View) this.QlQ, 8);
    }

    @Override // y3.b
    public void Ry(Drawable drawable) {
        ViewGroup viewGroup = this.zJ;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
