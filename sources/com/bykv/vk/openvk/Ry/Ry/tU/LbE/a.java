package com.bykv.vk.openvk.Ry.Ry.tU.LbE;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.Ry.Ry.tU.LbE.e;
import com.bytedance.sdk.component.jC.QM;
import com.bytedance.sdk.component.jC.Ry.Ry;
import com.bytedance.sdk.component.utils.qv;
import com.google.logging.type.LogSeverity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import v3.a;
/* loaded from: classes.dex */
public class a implements v3.a, e.a, e.b, e.c, e.d, e.InterfaceC0165e, e.f, e.g, qv.Ry {
    private static final SparseIntArray qv = new SparseIntArray();

    /* renamed from: wb  reason: collision with root package name */
    private static boolean f10014wb = false;
    private boolean BOt;
    private boolean Gn;
    private int LbE;
    private boolean QM;
    private SurfaceTexture Ry;
    private ArrayList<Runnable> eJ;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10020ri;
    private SurfaceHolder tU;
    private volatile boolean uV;
    private qv yN;
    private int zJ = 0;
    private boolean QlQ = false;
    private volatile com.bykv.vk.openvk.Ry.Ry.tU.LbE.e KN = null;
    private final boolean ISU = false;
    private boolean jC = false;
    private volatile int jOT = 201;
    private long AC = -1;
    private boolean fzd = false;

    /* renamed from: kj  reason: collision with root package name */
    private long f10017kj = 0;
    private long pjf = Long.MIN_VALUE;
    private long FtF = 0;
    private long ACI = 0;
    private long vv = 0;

    /* renamed from: kp  reason: collision with root package name */
    private int f10018kp = 0;
    private String pIU = "0";
    private final List<WeakReference<a.InterfaceC0725a>> utO = new CopyOnWriteArrayList();
    private c4.c VgX = null;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10015bi = false;
    private CountDownLatch iy = new CountDownLatch(1);
    private volatile int gM = 200;
    private AtomicBoolean kV = new AtomicBoolean(false);

    /* renamed from: qi  reason: collision with root package name */
    private Surface f10019qi = null;
    private final Runnable MSB = new f();
    private final o xD = new o();
    private long NpP = 0;
    private long MC = 0;

    /* renamed from: cm  reason: collision with root package name */
    private boolean f10016cm = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bykv.vk.openvk.Ry.Ry.tU.LbE.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0164a implements Runnable {
        RunnableC0164a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.KN == null) {
                try {
                    a.this.KN = new com.bykv.vk.openvk.Ry.Ry.tU.LbE.d();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
                if (a.this.KN != null) {
                    com.bykv.vk.openvk.Ry.Ry.tU.LbE.e unused = a.this.KN;
                    a.this.pIU = "0";
                    a.this.KN.c(a.this);
                    a.this.KN.f(a.this);
                    a.this.KN.i(a.this);
                    a.this.KN.a(a.this);
                    a.this.KN.g(a.this);
                    a.this.KN.h(a.this);
                    a.this.KN.e(a.this);
                    try {
                        a.this.KN.zJ(false);
                    } catch (Throwable unused2) {
                    }
                    a.this.jC = false;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.ISU() && a.this.KN != null) {
                try {
                    a.this.KN.QlQ();
                    for (WeakReference weakReference : a.this.utO) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((a.InterfaceC0725a) weakReference.get()).QlQ(a.this);
                        }
                    }
                    a.this.jOT = 206;
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.yN != null) {
                a.this.yN.sendEmptyMessage(101);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.yN != null) {
                a.this.yN.sendEmptyMessage(101);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.yN != null) {
                a.this.yN.sendEmptyMessage(104);
            }
        }
    }

    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.KN == null) {
                return;
            }
            long FtF = a.this.FtF();
            if (FtF > 0 && a.this.KN() && a.this.pjf != Long.MIN_VALUE) {
                try {
                    if (a.this.pjf == FtF) {
                        if (!a.this.fzd && a.this.FtF >= 400) {
                            a.this.tU((int) IronSourceError.ERROR_NT_LOAD_AFTER_LONG_INITIATION, (int) LogSeverity.EMERGENCY_VALUE);
                            a.this.fzd = true;
                        }
                        a.this.FtF += a.this.gM;
                    } else {
                        if (a.this.fzd) {
                            a.this.f10017kj += a.this.FtF;
                            a.this.tU((int) IronSourceError.ERROR_NT_INIT_FAILED_AFTER_LOAD, (int) LogSeverity.EMERGENCY_VALUE);
                            long unused = a.this.f10017kj;
                            int unused2 = a.this.zJ;
                        }
                        a.this.FtF = 0L;
                        a.this.fzd = false;
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
            if (a.this.pjf() > 0) {
                if (a.this.pjf != FtF) {
                    if (v3.c.c()) {
                        long unused3 = a.this.pjf;
                    }
                    a aVar = a.this;
                    aVar.Ry(FtF, aVar.pjf());
                }
                a.this.pjf = FtF;
            }
            if (!a.this.tU()) {
                if (a.this.yN != null) {
                    a.this.yN.postDelayed(this, a.this.gM);
                    return;
                }
                return;
            }
            a aVar2 = a.this;
            aVar2.Ry(aVar2.pjf(), a.this.pjf());
        }
    }

    /* loaded from: classes.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f10027a;

        g(long j10) {
            this.f10027a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.yN != null) {
                a.this.yN.obtainMessage(106, Long.valueOf(this.f10027a)).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f10029a;

        h(SurfaceTexture surfaceTexture) {
            this.f10029a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.eJ();
            if (a.this.yN != null) {
                a.this.yN.obtainMessage(111, this.f10029a).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SurfaceHolder f10031a;

        i(SurfaceHolder surfaceHolder) {
            this.f10031a = surfaceHolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.eJ();
            if (a.this.yN != null) {
                a.this.yN.obtainMessage(110, this.f10031a).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c4.c f10033a;

        j(c4.c cVar) {
            this.f10033a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.eJ();
            if (a.this.yN != null) {
                a.this.yN.obtainMessage(107, this.f10033a).sendToTarget();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.yN != null && a.this.yN.getLooper() != null) {
                try {
                    Ry.Ry().Ry(a.this.yN);
                    a.this.yN = null;
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.KN.ISU();
                a.this.jOT = 207;
                a.this.uV = false;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class m implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f10037a;

        m(boolean z10) {
            this.f10037a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!a.this.jC() && a.this.KN != null) {
                try {
                    a.this.f10015bi = this.f10037a;
                    a.this.KN.LbE(this.f10037a);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class n implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f10039a;

        n(boolean z10) {
            this.f10039a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.KN != null) {
                a.this.KN.Ry(this.f10039a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class o implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private long f10041a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10042b;

        o() {
        }

        public void a(long j10) {
            this.f10041a = j10;
        }

        public void b(boolean z10) {
            this.f10042b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.KN != null) {
                try {
                    if (!this.f10042b) {
                        long QM = a.this.KN.QM();
                        a.this.AC = Math.max(this.f10041a, QM);
                    }
                    long unused = a.this.AC;
                } catch (Throwable th2) {
                    th2.toString();
                }
            }
            if (a.this.yN != null) {
                a.this.yN.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    public a() {
        Ry("SSMediaPlayerWrapper");
    }

    private void Gn() {
        SparseIntArray sparseIntArray = qv;
        Integer valueOf = Integer.valueOf(sparseIntArray.get(this.f10018kp));
        if (valueOf == null) {
            sparseIntArray.put(this.f10018kp, 1);
        } else {
            sparseIntArray.put(this.f10018kp, valueOf.intValue() + 1);
        }
    }

    private boolean Ry(int i10, int i11) {
        boolean z10 = i10 == -1010 || i10 == -1007 || i10 == -1004 || i10 == -110 || i10 == 100 || i10 == 200;
        if (i11 == 1 || i11 == 700 || i11 == 800) {
            return true;
        }
        return z10;
    }

    private void VgX() {
        qv qvVar = this.yN;
        if (qvVar != null) {
            qvVar.post(new l());
        }
    }

    private void bi() {
        if (this.QM) {
            return;
        }
        this.QM = true;
        Iterator it2 = new ArrayList(this.eJ).iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.eJ.clear();
        this.QM = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        qv qvVar = this.yN;
        if (qvVar != null) {
            qvVar.post(new RunnableC0164a());
        }
    }

    private void gM() {
        ArrayList<Runnable> arrayList = this.eJ;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.eJ.clear();
        }
    }

    private void iy() {
        boolean z10;
        ArrayList<Runnable> arrayList = this.eJ;
        if (arrayList != null && !arrayList.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        bi();
    }

    private void kp() {
        tU(new e());
    }

    private void pIU() {
        if (this.KN == null) {
            return;
        }
        try {
            this.KN.AC();
        } catch (Throwable unused) {
        }
        this.KN.f(null);
        this.KN.e(null);
        this.KN.a(null);
        this.KN.h(null);
        this.KN.i(null);
        this.KN.c(null);
        this.KN.g(null);
        try {
            this.KN.jOT();
        } catch (Throwable unused2) {
        }
    }

    private void qv() {
        qv qvVar = this.yN;
        if (qvVar != null && qvVar.getLooper() != null) {
            this.yN.post(new k());
        }
    }

    private void ri() {
        this.f10017kj = 0L;
        this.zJ = 0;
        this.FtF = 0L;
        this.fzd = false;
        this.pjf = Long.MIN_VALUE;
    }

    private void utO() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.vv;
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().Ry(this, elapsedRealtime);
            }
        }
        this.QlQ = true;
    }

    public void AC() {
        if (jC()) {
            return;
        }
        this.BOt = true;
        gM();
        qv qvVar = this.yN;
        if (qvVar != null) {
            try {
                qvVar.removeCallbacksAndMessages(null);
                if (this.KN != null) {
                    this.yN.sendEmptyMessage(103);
                }
                qv();
            } catch (Throwable unused) {
                qv();
            }
        }
    }

    public SurfaceHolder ACI() {
        return this.tU;
    }

    public long FtF() {
        if (jC()) {
            return 0L;
        }
        if (this.jOT == 206 || this.jOT == 207) {
            try {
                return this.KN.QM();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public long fzd() {
        if (this.fzd) {
            long j10 = this.FtF;
            if (j10 > 0) {
                return this.f10017kj + j10;
            }
        }
        return this.f10017kj;
    }

    public int kj() {
        return this.zJ;
    }

    public long pjf() {
        long j10 = this.ACI;
        if (j10 != 0) {
            return j10;
        }
        if (this.jOT == 206 || this.jOT == 207) {
            try {
                this.ACI = this.KN.BOt();
            } catch (Throwable unused) {
            }
        }
        return this.ACI;
    }

    public SurfaceTexture vv() {
        return this.Ry;
    }

    public boolean yN() {
        if (this.jOT == 205) {
            return true;
        }
        return false;
    }

    public void BOt() {
        if (jC() || this.yN == null) {
            return;
        }
        this.kV.set(true);
        this.yN.post(new b());
    }

    @Override // v3.a
    public boolean ISU() {
        qv qvVar;
        return ((this.jOT != 207 && !this.uV) || (qvVar = this.yN) == null || qvVar.hasMessages(100)) ? false : true;
    }

    @Override // v3.a
    public boolean KN() {
        qv qvVar;
        return (this.jOT == 206 || ((qvVar = this.yN) != null && qvVar.hasMessages(100))) && !this.uV;
    }

    public void QM() {
        if (jC() || this.KN == null) {
            return;
        }
        this.kV.set(true);
        if (this.jOT != 206) {
            ri();
            this.uV = false;
            this.xD.b(true);
            tU(0L);
            qv qvVar = this.yN;
            if (qvVar != null) {
                qvVar.removeCallbacks(this.MSB);
                this.yN.postDelayed(this.MSB, this.gM);
            }
        }
        this.iy.countDown();
    }

    @Override // v3.a
    public int QlQ() {
        if (this.KN == null || jC()) {
            return 0;
        }
        return this.KN.fzd();
    }

    @Override // v3.a
    public boolean jC() {
        return this.BOt;
    }

    public void jOT() {
        qv qvVar;
        if (jC() || (qvVar = this.yN) == null) {
            return;
        }
        qvVar.removeMessages(100);
        this.uV = true;
        if (!this.f10016cm) {
            if (!this.f10020ri && !tU(this.VgX)) {
                Ry(new c());
                return;
            }
            qv qvVar2 = this.yN;
            if (qvVar2 != null) {
                qvVar2.sendEmptyMessage(101);
            }
        } else if (!this.QlQ && !tU(this.VgX)) {
            Ry(new d());
        } else {
            qv qvVar3 = this.yN;
            if (qvVar3 != null) {
                qvVar3.sendEmptyMessage(101);
            }
        }
    }

    private void tU(long j10) {
        this.xD.a(j10);
        if (this.Gn) {
            tU(this.xD);
        } else if (tU(this.VgX)) {
            tU(this.xD);
        } else {
            Ry(this.xD);
        }
    }

    @Override // v3.a
    public int LbE() {
        if (this.KN == null || jC()) {
            return 0;
        }
        return this.KN.yN();
    }

    @Override // v3.a
    public boolean zJ() {
        return yN() || KN() || ISU();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.b
    public void zJ(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar) {
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().Ry((v3.a) this, true);
            }
        }
    }

    public static void zJ(boolean z10) {
        f10014wb = z10;
    }

    private boolean tU(c4.c cVar) {
        return cVar != null && cVar.LbE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(long j10, long j11) {
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().Ry(this, j10, j11);
            }
        }
    }

    @Override // v3.a
    public boolean tU() {
        return this.jOT == 209;
    }

    private void tU(String str) {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.KN.d(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void Ry(String str) {
        this.f10018kp = 0;
        this.yN = Ry.Ry().Ry(this, QM.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.f10016cm = true;
        eJ();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.c
    public boolean tU(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar, int i10, int i11) {
        if (this.KN != eVar) {
            return false;
        }
        if (i11 == -1004) {
            c4.a aVar = new c4.a(i10, i11);
            for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().Ry(this, aVar);
                }
            }
        }
        tU(i10, i11);
        return false;
    }

    public void Ry(boolean z10) {
        if (jC()) {
            return;
        }
        this.Gn = z10;
        if (this.KN != null) {
            this.KN.Ry(z10);
            return;
        }
        qv qvVar = this.yN;
        if (qvVar != null) {
            qvVar.post(new n(z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(int i10, int i11) {
        if (i10 == 701) {
            this.NpP = SystemClock.elapsedRealtime();
            this.zJ++;
            for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().Ry(this, Integer.MAX_VALUE, 0, 0);
                }
            }
        } else if (i10 == 702) {
            if (this.NpP > 0) {
                this.MC += SystemClock.elapsedRealtime() - this.NpP;
                this.NpP = 0L;
            }
            for (WeakReference<a.InterfaceC0725a> weakReference2 : this.utO) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().Ry((v3.a) this, Integer.MAX_VALUE);
                }
            }
        } else if (this.f10016cm && i10 == 3) {
            iy();
            utO();
            tU(this.f10015bi);
        }
    }

    public void Ry(boolean z10, long j10, boolean z11) {
        if (jC()) {
            return;
        }
        eJ();
        this.f10015bi = z11;
        this.kV.set(true);
        this.uV = false;
        tU(z11);
        if (z10) {
            this.AC = j10;
            kp();
        } else {
            tU(j10);
        }
        qv qvVar = this.yN;
        if (qvVar != null) {
            qvVar.removeCallbacks(this.MSB);
            this.yN.postDelayed(this.MSB, this.gM);
        }
        this.iy.countDown();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.d
    public void tU(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar) {
        if (jC()) {
            return;
        }
        this.jOT = 205;
        try {
            c4.c cVar = this.VgX;
            if (cVar != null) {
                float AC = cVar.AC();
                if (AC > 0.0f) {
                    v3.b bVar = new v3.b();
                    bVar.b(AC);
                    this.KN.b(bVar);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.yN != null) {
            if (this.uV) {
                VgX();
            } else {
                qv qvVar = this.yN;
                qvVar.sendMessage(qvVar.obtainMessage(100, -1, -1));
            }
        }
        qv.delete(this.f10018kp);
        boolean z10 = this.f10016cm;
        boolean z11 = this.f10020ri;
        if (!z10 && !z11) {
            utO();
            this.f10020ri = true;
        }
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().tU(this);
            }
        }
    }

    public void Ry(long j10) {
        if (jC()) {
            return;
        }
        if (this.jOT == 207 || this.jOT == 206 || this.jOT == 209) {
            tU(new g(j10));
        }
    }

    @Override // v3.a
    public boolean Ry() {
        return this.QlQ;
    }

    public void Ry(SurfaceTexture surfaceTexture) {
        if (jC()) {
            return;
        }
        this.Ry = surfaceTexture;
        Ry(true);
        tU(new h(surfaceTexture));
    }

    public void Ry(SurfaceHolder surfaceHolder) {
        if (jC()) {
            return;
        }
        this.tU = surfaceHolder;
        Ry(true);
        tU(new i(surfaceHolder));
    }

    public void Ry(c4.c cVar) {
        if (jC()) {
            return;
        }
        this.VgX = cVar;
        if (cVar != null) {
            this.f10016cm = this.f10016cm && !cVar.LbE();
        }
        tU(new j(cVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.component.utils.qv.Ry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(android.os.Message r17) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.Ry.Ry.tU.LbE.a.Ry(android.os.Message):void");
    }

    private void tU(Runnable runnable) {
        if (runnable == null || jC()) {
            return;
        }
        if (!this.BOt) {
            runnable.run();
        } else {
            Ry(runnable);
        }
    }

    public void tU(boolean z10) {
        qv qvVar;
        if (jC() || (qvVar = this.yN) == null) {
            return;
        }
        qvVar.post(new m(z10));
    }

    public void tU(int i10) {
        this.LbE = i10;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.InterfaceC0165e
    public void Ry(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar, int i10) {
        if (this.KN != eVar) {
            return;
        }
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().tU(this, i10);
            }
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.f
    public void Ry(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar) {
        this.jOT = Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE;
        qv.delete(this.f10018kp);
        qv qvVar = this.yN;
        if (qvVar != null) {
            qvVar.removeCallbacks(this.MSB);
        }
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().Ry(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.g
    public boolean Ry(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar, int i10, int i11) {
        Gn();
        this.jOT = 200;
        qv qvVar = this.yN;
        if (qvVar != null) {
            qvVar.removeCallbacks(this.MSB);
        }
        if (Ry(i10, i11)) {
            qv();
        }
        if (this.kV.get()) {
            this.kV.set(false);
            c4.a aVar = new c4.a(i10, i11);
            for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().Ry(this, aVar);
                }
            }
            return true;
        }
        return true;
    }

    private void Ry(Runnable runnable) {
        try {
            if (this.eJ == null) {
                this.eJ = new ArrayList<>();
            }
            this.eJ.add(runnable);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e.a
    public void Ry(com.bykv.vk.openvk.Ry.Ry.tU.LbE.e eVar, int i10, int i11, int i12, int i13) {
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().Ry((v3.a) this, i10, i11);
            }
        }
    }

    public void Ry(a.InterfaceC0725a interfaceC0725a) {
        if (interfaceC0725a == null) {
            return;
        }
        for (WeakReference<a.InterfaceC0725a> weakReference : this.utO) {
            if (weakReference != null && weakReference.get() == interfaceC0725a) {
                return;
            }
        }
        this.utO.add(new WeakReference<>(interfaceC0725a));
    }

    public void Ry(int i10) {
        if (jC()) {
            return;
        }
        this.gM = i10;
    }
}
