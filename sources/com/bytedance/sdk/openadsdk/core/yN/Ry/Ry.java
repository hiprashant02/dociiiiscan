package com.bytedance.sdk.openadsdk.core.yN.Ry;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.LbE.Ry.LbE;
import com.bytedance.sdk.openadsdk.core.AC.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.vv;
import com.bytedance.sdk.openadsdk.core.yN.LbE.zJ;
import com.bytedance.sdk.openadsdk.core.yN.tU.QlQ;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import v3.a;
import x3.b;
import y3.c;
/* loaded from: classes.dex */
public abstract class Ry implements c, qv.Ry, com.bytedance.sdk.openadsdk.core.yN.tU.Ry {
    protected final ViewGroup Gn;
    protected QlQ ISU;
    protected zJ KN;
    protected SurfaceHolder LbE;
    protected SurfaceTexture QlQ;
    protected c.b VgX;

    /* renamed from: bi  reason: collision with root package name */
    protected KN f10939bi;
    protected boolean eJ;
    protected long iy;
    protected final vv jC;
    protected final Context jOT;
    private long kV;
    protected tU pIU;
    protected boolean pjf;
    protected boolean qv;
    protected WeakReference<c.InterfaceC0750c> utO;
    protected String Ry = "TTAD.VideoController";
    protected final int tU = 100;
    protected final qv zJ = new qv(Looper.getMainLooper(), this);
    protected long QM = 0;
    protected long BOt = 0;
    protected final List<Runnable> AC = new ArrayList();
    protected boolean yN = false;
    protected boolean fzd = false;

    /* renamed from: kj  reason: collision with root package name */
    protected boolean f10940kj = true;
    protected boolean FtF = false;
    protected boolean ACI = false;
    protected boolean vv = false;

    /* renamed from: ri  reason: collision with root package name */
    protected AtomicBoolean f10943ri = new AtomicBoolean(false);

    /* renamed from: kp  reason: collision with root package name */
    protected boolean f10941kp = true;
    protected Runnable gM = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.Ry.Ry.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z10 = Ry.this.yN;
            Ry.this.eJ();
        }
    };

    /* renamed from: qi  reason: collision with root package name */
    private long f10942qi = 0;
    private boolean MSB = true;
    private int xD = 1;
    private final AtomicBoolean uV = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.openadsdk.core.yN.Ry.Ry$4  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[vv.Ry.values().length];
            Ry = iArr;
            try {
                iArr[vv.Ry.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[vv.Ry.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[vv.Ry.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, ViewGroup viewGroup) {
        this.jC = vvVar;
        this.jOT = context;
        this.Gn = viewGroup;
        this.Ry += hashCode();
    }

    private boolean ACI() {
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            return qlQ.yN() instanceof b;
        }
        return false;
    }

    private void qi() {
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.LbE(0);
            this.ISU.Ry(false, false);
            this.ISU.zJ(false);
            this.ISU.QlQ();
            this.ISU.ISU();
        }
    }

    @Override // y3.c
    public a AC() {
        return this.KN;
    }

    @Override // y3.c
    public final int BOt() {
        return e4.a.a(this.BOt, this.iy);
    }

    @Override // y3.c
    public boolean FtF() {
        return true;
    }

    public final boolean Gn() {
        zJ zJVar = this.KN;
        if (zJVar != null && !zJVar.tU()) {
            return false;
        }
        return true;
    }

    @Override // y3.c
    public final int ISU() {
        zJ zJVar = this.KN;
        if (zJVar == null) {
            return 0;
        }
        return zJVar.kj();
    }

    @Override // y3.c
    public final long KN() {
        zJ zJVar = this.KN;
        if (zJVar == null) {
            return 0L;
        }
        return zJVar.fzd();
    }

    @Override // y3.c
    public abstract /* synthetic */ void LbE();

    @Override // y3.c
    public final void LbE(boolean z10) {
        this.MSB = z10;
    }

    @Override // y3.c
    public final long QM() {
        return QlQ() + KN();
    }

    @Override // y3.c
    public long QlQ() {
        return this.QM;
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
    }

    public abstract /* synthetic */ void Ry(y3.b bVar, View view);

    @Override // y3.c
    public abstract /* synthetic */ void Ry(boolean z10, int i10);

    @Override // y3.c
    public abstract /* synthetic */ boolean Ry(c4.c cVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void VgX() {
        kj.Ry ry = new kj.Ry();
        ry.Ry(QlQ());
        ry.zJ(jC() / gM());
        ry.tU(KN());
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.tU(yN(), ry);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void bi() {
        kj.Ry ry = new kj.Ry();
        ry.Ry(QlQ());
        ry.zJ(jC() / gM());
        ry.tU(KN());
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(this.ISU, ry);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void eJ() {
        this.zJ.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.Ry.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                Ry ry = Ry.this;
                if (ry.KN != null) {
                    boolean z10 = ry.yN;
                    Ry.this.KN.BOt();
                }
            }
        });
    }

    @Override // y3.c
    public boolean fzd() {
        return this.pjf;
    }

    public int gM() {
        return this.xD;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void iy() {
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(this.jC, this.ISU, this.pIU);
    }

    @Override // y3.c
    public final long jC() {
        zJ zJVar = this.KN;
        if (zJVar == null) {
            return 0L;
        }
        return zJVar.pjf();
    }

    @Override // y3.c
    public boolean jOT() {
        return this.FtF;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void kV() {
        LbE.Ry(com.bytedance.sdk.openadsdk.pIU.Ry.Ry(this.jC.ZRY(), true, this.jC), 5, this.jC.FKK());
    }

    @Override // y3.c
    public boolean kj() {
        return this.fzd;
    }

    @Override // y3.c
    /* renamed from: kp */
    public final QlQ yN() {
        return this.ISU;
    }

    public boolean pIU() {
        return this.f10940kj;
    }

    @Override // y3.c
    public final boolean pjf() {
        return this.qv;
    }

    public boolean qv() {
        return this.MSB;
    }

    protected void ri() {
        if (this.AC.isEmpty()) {
            return;
        }
        Iterator it2 = new ArrayList(this.AC).iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.AC.clear();
    }

    @Override // y3.c
    public abstract /* synthetic */ void tU();

    /* JADX INFO: Access modifiers changed from: protected */
    public void tU(Runnable runnable) {
        this.AC.add(runnable);
    }

    public final boolean utO() {
        zJ zJVar = this.KN;
        if (zJVar != null && zJVar.KN()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void vv() {
        if (this.KN == null) {
            return;
        }
        if (ACI()) {
            SurfaceTexture surfaceTexture = this.QlQ;
            if (surfaceTexture != null && surfaceTexture != this.KN.vv()) {
                this.KN.Ry(this.QlQ);
                return;
            }
            return;
        }
        SurfaceHolder surfaceHolder = this.LbE;
        if (surfaceHolder != null && surfaceHolder != this.KN.ACI()) {
            this.KN.Ry(this.LbE);
        }
    }

    @Override // y3.c
    public abstract /* synthetic */ void zJ();

    @Override // y3.c
    public void zJ(long j10) {
        this.iy = j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void KN(boolean z10) {
        this.vv = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void LbE(y3.b bVar, View view) {
        if (this.vv) {
            KN(false);
            QlQ qlQ = this.ISU;
            if (qlQ != null) {
                qlQ.tU(this.Gn);
            }
            Ry(1);
            return;
        }
        Ry(true, 3);
    }

    @Override // y3.c
    public void QlQ(boolean z10) {
        this.f10941kp = z10;
    }

    public void Ry(y3.b bVar, View view, boolean z10) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public void tU(y3.b bVar, SurfaceHolder surfaceHolder) {
        this.yN = false;
        this.LbE = null;
        zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.Ry(false);
        }
    }

    @Override // y3.c
    public final void zJ(boolean z10) {
        this.fzd = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry, y3.a
    public final void QlQ(y3.b bVar, View view) {
        Ry(bVar, view, false);
    }

    @Override // y3.c
    public void Ry(c.a aVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void zJ(y3.b bVar, View view) {
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.QM();
        }
        Ry(true, 3);
    }

    @Override // y3.c
    public void Ry(long j10) {
        this.QM = j10;
        this.BOt = Math.max(this.BOt, j10);
    }

    private boolean zJ(int i10) {
        return this.ISU.tU(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(Runnable runnable) {
        if (this.ISU.kp() && this.yN) {
            runnable.run();
        } else {
            tU(runnable);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public void tU(y3.b bVar, SurfaceTexture surfaceTexture) {
        this.yN = false;
        zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.Ry(false);
        }
        this.QlQ = null;
        ri();
    }

    public final void LbE(long j10) {
        this.QM = j10;
        this.BOt = Math.max(this.BOt, j10);
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.Ry();
        }
        zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.Ry(true, this.QM, this.pjf);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public void Ry(y3.b bVar, SurfaceHolder surfaceHolder) {
        this.yN = true;
        this.LbE = surfaceHolder;
        zJ zJVar = this.KN;
        if (zJVar == null) {
            return;
        }
        zJVar.Ry(surfaceHolder);
        ri();
    }

    @Override // y3.c
    public void tU(long j10) {
        this.f10942qi = j10;
    }

    @Override // y3.c
    public final void tU(final boolean z10) {
        this.pjf = z10;
        zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.tU(z10);
            com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(this.ISU, z10);
        }
        if (this.f10939bi != null) {
            if (i4.a.a()) {
                this.f10939bi.Ry(z10);
            } else {
                this.zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.Ry.Ry.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Ry.this.f10939bi.Ry(z10);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public void Ry(y3.b bVar, SurfaceTexture surfaceTexture) {
        this.yN = true;
        this.QlQ = surfaceTexture;
        zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.Ry(surfaceTexture);
            this.KN.Ry(this.yN);
        }
        ri();
    }

    @Override // y3.c
    public void Ry(boolean z10) {
        this.f10940kj = z10;
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.LbE(z10);
        }
    }

    @Override // y3.c
    public void tU(c4.c cVar) {
        tU tUVar = (tU) cVar;
        this.pIU = tUVar;
        this.pjf = tUVar.jC();
        cVar.LbE(String.valueOf(this.jC.UMT()));
    }

    @Override // y3.c
    public final void Ry(c.InterfaceC0750c interfaceC0750c) {
        this.utO = new WeakReference<>(interfaceC0750c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void tU(y3.b bVar, View view) {
        tU(bVar, view, false, false);
    }

    public final void Ry(int i10) {
        Context context = this.jOT;
        if (context == null) {
            return;
        }
        boolean z10 = i10 == 0 || i10 == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i10);
            } catch (Throwable unused) {
            }
            if (!z10) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    public final void tU(y3.b bVar, View view, boolean z10, boolean z11) {
        KN(!this.vv);
        Context context = this.jOT;
        if (context != null && (context instanceof Activity)) {
            if (this.vv) {
                Ry(z10 ? 8 : 0);
                QlQ qlQ = this.ISU;
                if (qlQ != null) {
                    qlQ.Ry(this.Gn);
                    this.ISU.zJ(false);
                }
            } else {
                Ry(1);
                QlQ qlQ2 = this.ISU;
                if (qlQ2 != null) {
                    qlQ2.tU(this.Gn);
                    this.ISU.zJ(false);
                }
            }
            WeakReference<c.InterfaceC0750c> weakReference = this.utO;
            c.InterfaceC0750c interfaceC0750c = weakReference != null ? weakReference.get() : null;
            if (interfaceC0750c != null) {
                interfaceC0750c.Ry(this.vv);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void Ry(y3.b bVar, View view, boolean z10, boolean z11) {
        if (this.f10940kj) {
            Ry();
        }
        if (z10 && !this.f10940kj && !Gn()) {
            this.ISU.tU(!utO(), false);
            this.ISU.Ry(z11, true, false);
        }
        zJ zJVar = this.KN;
        if (zJVar != null && zJVar.KN()) {
            this.ISU.KN();
            this.ISU.QlQ();
            return;
        }
        this.ISU.KN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void tU(y3.b bVar, int i10) {
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.KN();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void Ry(y3.b bVar, int i10, boolean z10) {
        if (this.jOT == null) {
            return;
        }
        long j10 = this.iy;
        long j11 = (((float) (i10 * j10)) * 1.0f) / 100.0f;
        if (j10 > 0) {
            this.kV = (int) j11;
        } else {
            this.kV = 0L;
        }
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.Ry(this.kV);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void tU(ISU isu) {
        kj.Ry ry = new kj.Ry();
        ry.Ry(QlQ());
        ry.zJ(jC() / gM());
        ry.tU(KN());
        ry.LbE(ISU());
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.tU(this.ISU, ry, isu);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void Ry(y3.b bVar, int i10) {
        if (this.KN == null) {
            return;
        }
        Ry(this.kV, zJ(i10));
    }

    public void tU(int i10) {
        this.xD = i10;
    }

    private void Ry(long j10, boolean z10) {
        if (this.KN == null) {
            return;
        }
        if (z10) {
            qi();
        }
        this.KN.Ry(j10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Ry(ISU isu) {
        if (this.f10943ri.compareAndSet(false, true)) {
            KN kn2 = this.f10939bi;
            if (kn2 != null) {
                kn2.Ry(jC(), fzd());
            }
            kj.Ry ry = new kj.Ry();
            ry.Ry(qv());
            ry.zJ(jC());
            com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(FtF.Ry(), this.ISU, ry, isu);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Ry(c4.a aVar) {
        kj.Ry ry = new kj.Ry();
        ry.tU(KN());
        ry.zJ(jC() / gM());
        ry.Ry(QlQ());
        ry.Ry(aVar);
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.zJ(yN(), ry);
    }

    @Override // y3.c
    public final void Ry(c.b bVar) {
        this.VgX = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public final void Ry(vv.Ry ry, String str) {
        int i10 = AnonymousClass4.Ry[ry.ordinal()];
        if (i10 == 1) {
            Ry();
        } else if (i10 == 2) {
            zJ();
        } else if (i10 != 3) {
        } else {
            tU();
            this.FtF = false;
            this.ACI = true;
        }
    }

    @Override // y3.c
    public final void Ry() {
        zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.jOT();
        }
        if (this.eJ || !this.f10943ri.get()) {
            return;
        }
        bi();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(long j10, long j11) {
        if (!this.uV.get() && com.bytedance.sdk.openadsdk.KN.Ry.Ry().zJ() && (j10 * 1.0d) / j11 > 0.3d) {
            this.uV.set(true);
            if (this.jC != null) {
                com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("videoPercent30", this.jC);
            }
        }
    }
}
