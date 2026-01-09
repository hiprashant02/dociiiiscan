package com.bytedance.sdk.component.QlQ.zJ;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.QlQ.BOt;
import com.bytedance.sdk.component.QlQ.QM;
import com.bytedance.sdk.component.QlQ.fzd;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.component.QlQ.ri;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes.dex */
public class zJ implements QM {
    private WeakReference<ImageView> AC;
    private Queue<com.bytedance.sdk.component.QlQ.LbE.QM> ACI;
    private com.bytedance.sdk.component.QlQ.jC BOt;
    private int FtF;
    private com.bytedance.sdk.component.QlQ.tU Gn;
    private Bitmap.Config ISU;
    private ImageView.ScaleType KN;
    private String LbE;
    private int QM;
    private pjf QlQ;
    Future<?> Ry;
    private int VgX;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10683bi;
    private com.bytedance.sdk.component.QlQ.ISU eJ;
    private boolean fzd;
    private boolean gM;
    private ExecutorService iy;
    private int jC;
    private int jOT;
    private fzd kV;

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10684kj;

    /* renamed from: kp  reason: collision with root package name */
    private int f10685kp;
    private KN pIU;
    private ri pjf;
    private com.bytedance.sdk.component.QlQ.zJ.Ry qv;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10686ri;
    private String tU;
    private int utO;
    private final Handler vv;
    private volatile boolean yN;
    private String zJ;

    /* loaded from: classes.dex */
    private class Ry implements pjf {
        private pjf tU;

        public Ry(pjf pjfVar) {
            this.tU = pjfVar;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(final jOT jot) {
            Bitmap Ry;
            final ImageView imageView = (ImageView) zJ.this.AC.get();
            if (imageView != null && zJ.this.jOT != 3 && Ry(imageView) && (jot.tU() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) jot.tU();
                zJ.this.vv.post(new Runnable() { // from class: com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (zJ.this.BOt != null && (jot.tU() instanceof Bitmap) && (Ry = zJ.this.BOt.Ry((Bitmap) jot.tU())) != null) {
                    jot.Ry(Ry);
                }
            } catch (Throwable unused) {
            }
            if (zJ.this.FtF == 5) {
                zJ.this.vv.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Ry.this.tU != null) {
                            Ry.this.tU.Ry(jot);
                        }
                    }
                });
                return;
            }
            pjf pjfVar = this.tU;
            if (pjfVar != null) {
                pjfVar.Ry(jot);
            }
        }

        private boolean Ry(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(zJ.this.zJ)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(final int i10, final String str, final Throwable th2) {
            if (zJ.this.FtF == 5) {
                zJ.this.vv.post(new Runnable() { // from class: com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Ry.this.tU != null) {
                            Ry.this.tU.Ry(i10, str, th2);
                        }
                    }
                });
                return;
            }
            pjf pjfVar = this.tU;
            if (pjfVar != null) {
                pjfVar.Ry(i10, str, th2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class tU implements BOt {
        private boolean AC;
        private int ACI;
        private com.bytedance.sdk.component.QlQ.jC FtF;
        private int ISU;
        private Bitmap.Config KN;
        private String LbE;
        private ImageView.ScaleType QlQ;
        private pjf Ry;
        private ExecutorService eJ;
        private String fzd;
        private int jC;
        private ri jOT;

        /* renamed from: kj  reason: collision with root package name */
        private com.bytedance.sdk.component.QlQ.tU f10687kj;

        /* renamed from: kp  reason: collision with root package name */
        private boolean f10688kp;
        private fzd pIU;
        private KN pjf;

        /* renamed from: ri  reason: collision with root package name */
        private boolean f10689ri;
        private ImageView tU;
        private int vv;
        private boolean yN;
        private String zJ;
        private int QM = 1;
        private int BOt = 5;

        public tU(KN kn2) {
            this.pjf = kn2;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt LbE(int i10) {
            this.ACI = i10;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt QlQ(int i10) {
            this.vv = i10;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(String str) {
            this.zJ = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt tU(int i10) {
            this.jC = i10;
            return this;
        }

        public BOt zJ(String str) {
            this.LbE = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(ImageView.ScaleType scaleType) {
            this.QlQ = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt tU(String str) {
            this.fzd = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt zJ(int i10) {
            this.QM = i10;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(Bitmap.Config config) {
            this.KN = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(int i10) {
            this.ISU = i10;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(ri riVar) {
            this.jOT = riVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(boolean z10) {
            this.yN = z10;
            return this;
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public QM Ry(pjf pjfVar, int i10) {
            this.BOt = i10;
            return Ry(pjfVar);
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public QM Ry(pjf pjfVar) {
            this.Ry = pjfVar;
            return new zJ(this).qv();
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public QM Ry(ImageView imageView) {
            this.tU = imageView;
            return new zJ(this).qv();
        }

        @Override // com.bytedance.sdk.component.QlQ.BOt
        public BOt Ry(com.bytedance.sdk.component.QlQ.jC jCVar) {
            this.FtF = jCVar;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QM qv() {
        KN kn2;
        ExecutorService executorService;
        try {
            kn2 = this.pIU;
            executorService = null;
        } catch (Exception e10) {
            Log.e("ImageRequest", e10.getMessage());
        }
        if (kn2 == null) {
            pjf pjfVar = this.QlQ;
            if (pjfVar != null) {
                pjfVar.Ry(1005, "not init !", null);
            }
            return this;
        }
        if (this.iy == null) {
            executorService = kn2.KN();
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.QlQ.zJ.zJ.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.QlQ.LbE.QM qm2;
                while (!zJ.this.yN && (qm2 = (com.bytedance.sdk.component.QlQ.LbE.QM) zJ.this.ACI.poll()) != null) {
                    try {
                        if (zJ.this.pjf != null) {
                            zJ.this.pjf.Ry(qm2.Ry(), zJ.this);
                        }
                        qm2.Ry(zJ.this);
                        if (zJ.this.pjf != null) {
                            zJ.this.pjf.tU(qm2.Ry(), zJ.this);
                        }
                    } catch (Throwable th2) {
                        zJ.this.Ry(2000, th2.getMessage(), th2);
                        if (zJ.this.pjf != null) {
                            zJ.this.pjf.tU("exception", zJ.this);
                            return;
                        }
                        return;
                    }
                }
                if (zJ.this.yN) {
                    zJ.this.Ry(1003, "canceled", null);
                }
            }
        };
        if (this.gM) {
            runnable.run();
        } else {
            ExecutorService executorService2 = this.iy;
            if (executorService2 != null) {
                this.Ry = executorService2.submit(runnable);
            } else if (executorService != null) {
                this.Ry = executorService.submit(runnable);
            }
        }
        return this;
    }

    public int AC() {
        return this.jOT;
    }

    public com.bytedance.sdk.component.QlQ.zJ.Ry ACI() {
        return this.qv;
    }

    public int FtF() {
        return this.f10685kp;
    }

    public boolean eJ() {
        return this.f10683bi;
    }

    public boolean fzd() {
        return this.f10684kj;
    }

    public Bitmap.Config jOT() {
        return this.ISU;
    }

    public boolean kj() {
        return this.f10686ri;
    }

    public fzd kp() {
        return this.kV;
    }

    public String pIU() {
        return QlQ() + AC();
    }

    public com.bytedance.sdk.component.QlQ.ISU pjf() {
        return this.eJ;
    }

    public com.bytedance.sdk.component.QlQ.tU ri() {
        return this.Gn;
    }

    public KN vv() {
        return this.pIU;
    }

    public boolean yN() {
        return this.fzd;
    }

    private zJ(tU tUVar) {
        this.ACI = new LinkedBlockingQueue();
        this.vv = new Handler(Looper.getMainLooper());
        this.f10686ri = true;
        this.tU = tUVar.LbE;
        this.QlQ = new Ry(tUVar.Ry);
        this.AC = new WeakReference<>(tUVar.tU);
        this.KN = tUVar.QlQ;
        this.ISU = tUVar.KN;
        this.jC = tUVar.ISU;
        this.QM = tUVar.jC;
        this.jOT = tUVar.QM;
        this.FtF = tUVar.BOt;
        this.pjf = tUVar.jOT;
        this.Gn = Ry(tUVar);
        if (!TextUtils.isEmpty(tUVar.zJ)) {
            tU(tUVar.zJ);
            Ry(tUVar.zJ);
        }
        this.fzd = tUVar.AC;
        this.f10684kj = tUVar.yN;
        this.pIU = tUVar.pjf;
        this.BOt = tUVar.FtF;
        this.VgX = tUVar.vv;
        this.utO = tUVar.ACI;
        this.iy = tUVar.eJ;
        this.f10683bi = tUVar.f10689ri;
        this.gM = tUVar.f10688kp;
        this.kV = tUVar.pIU;
        this.ACI.add(new com.bytedance.sdk.component.QlQ.LbE.zJ());
    }

    public String BOt() {
        return this.LbE;
    }

    public int ISU() {
        return this.utO;
    }

    @Override // com.bytedance.sdk.component.QlQ.QM
    public Bitmap.Config KN() {
        return this.ISU;
    }

    @Override // com.bytedance.sdk.component.QlQ.QM
    public ImageView.ScaleType LbE() {
        return this.KN;
    }

    public pjf QM() {
        return this.QlQ;
    }

    @Override // com.bytedance.sdk.component.QlQ.QM
    public String QlQ() {
        return this.zJ;
    }

    public int jC() {
        return this.VgX;
    }

    public void tU(String str) {
        WeakReference<ImageView> weakReference = this.AC;
        if (weakReference != null && weakReference.get() != null) {
            this.AC.get().setTag(1094453505, str);
        }
        this.zJ = str;
    }

    @Override // com.bytedance.sdk.component.QlQ.QM
    public int zJ() {
        return this.QM;
    }

    private com.bytedance.sdk.component.QlQ.tU Ry(tU tUVar) {
        if (tUVar.f10687kj != null) {
            return tUVar.f10687kj;
        }
        if (!TextUtils.isEmpty(tUVar.fzd)) {
            return com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry(new File(tUVar.fzd));
        }
        return com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.ISU();
    }

    @Override // com.bytedance.sdk.component.QlQ.QM
    public int tU() {
        return this.jC;
    }

    @Override // com.bytedance.sdk.component.QlQ.QM
    public String Ry() {
        return this.tU;
    }

    public void Ry(String str) {
        this.LbE = str;
    }

    public void Ry(boolean z10) {
        this.f10686ri = z10;
    }

    public void Ry(com.bytedance.sdk.component.QlQ.ISU isu) {
        this.eJ = isu;
    }

    public void Ry(int i10) {
        this.f10685kp = i10;
    }

    public void Ry(com.bytedance.sdk.component.QlQ.zJ.Ry ry) {
        this.qv = ry;
    }

    public boolean Ry(com.bytedance.sdk.component.QlQ.LbE.QM qm2) {
        if (this.yN) {
            return false;
        }
        return this.ACI.add(qm2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(int i10, String str, Throwable th2) {
        new com.bytedance.sdk.component.QlQ.LbE.jC(i10, str, th2).Ry(this);
        this.ACI.clear();
    }
}
