package h4;

import android.content.Context;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.tU;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.bytedance.sdk.component.tU.Ry.zJ;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import z3.a;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private Context f44156a;

    /* renamed from: b  reason: collision with root package name */
    private c4.c f44157b;

    /* renamed from: d  reason: collision with root package name */
    private File f44159d;

    /* renamed from: e  reason: collision with root package name */
    private File f44160e;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f44158c = false;

    /* renamed from: f  reason: collision with root package name */
    private final List<a.InterfaceC0763a> f44161f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f44162g = false;

    public b(Context context, c4.c cVar) {
        this.f44159d = null;
        this.f44160e = null;
        this.f44156a = context;
        this.f44157b = cVar;
        this.f44159d = e4.b.c(cVar.tU(), cVar.fzd());
        this.f44160e = e4.b.d(cVar.tU(), cVar.fzd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            this.f44160e.delete();
            this.f44159d.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            if (this.f44159d.renameTo(this.f44160e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f44159d + " to " + this.f44160e + " for completion!");
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(c4.c cVar, int i10) {
        synchronized (a.InterfaceC0763a.class) {
            for (a.InterfaceC0763a interfaceC0763a : this.f44161f) {
                if (interfaceC0763a != null) {
                    interfaceC0763a.Ry(cVar, i10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(c4.c cVar, int i10, String str) {
        synchronized (a.InterfaceC0763a.class) {
            for (a.InterfaceC0763a interfaceC0763a : this.f44161f) {
                if (interfaceC0763a != null) {
                    interfaceC0763a.Ry(cVar, i10, str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(c4.c cVar, int i10) {
        synchronized (a.InterfaceC0763a.class) {
            for (a.InterfaceC0763a interfaceC0763a : this.f44161f) {
                if (interfaceC0763a != null) {
                    interfaceC0763a.tU(cVar, i10);
                }
            }
        }
    }

    private boolean r() {
        if (this.f44160e.exists()) {
            return true;
        }
        if (!this.f44157b.BOt()) {
            if (this.f44159d.length() >= this.f44157b.zJ()) {
                return true;
            }
            if (this.f44157b.Ry() > 0 && this.f44159d.length() >= this.f44157b.Ry()) {
                return true;
            }
        }
        return false;
    }

    private void s() {
        jOT.Ry ry;
        if (v3.c.b() != null) {
            ry = v3.c.b().tU();
        } else {
            ry = new jOT.Ry("v_preload");
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ry.Ry(this.f44157b.pjf(), timeUnit).tU(this.f44157b.FtF(), timeUnit).zJ(this.f44157b.ACI(), timeUnit);
        jOT Ry = ry.Ry();
        yN.Ry ry2 = new yN.Ry();
        long length = this.f44159d.length();
        int zJ = this.f44157b.zJ();
        boolean BOt = this.f44157b.BOt();
        int Ry2 = this.f44157b.Ry();
        if (Ry2 > 0) {
            if (Ry2 >= this.f44157b.QM()) {
                BOt = true;
            } else {
                zJ = Ry2;
            }
        }
        ry2.Ry("videoPreload").Ry(6);
        if (BOt) {
            ry2.Ry("RANGE", "bytes=" + length + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR).tU(this.f44157b.yN()).Ry().tU();
        } else {
            ry2.Ry("RANGE", "bytes=" + length + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + zJ).tU(this.f44157b.yN()).Ry().tU();
        }
        Ry.Ry(ry2.tU()).Ry(new a(length));
    }

    public c4.c e() {
        return this.f44157b;
    }

    public void m(a.InterfaceC0763a interfaceC0763a) {
        if (this.f44162g) {
            synchronized (a.InterfaceC0763a.class) {
                this.f44161f.add(interfaceC0763a);
            }
            return;
        }
        this.f44161f.add(interfaceC0763a);
        if (r()) {
            this.f44157b.ISU(1);
            g(this.f44157b, 200);
            c.b(this.f44157b);
            return;
        }
        this.f44162g = true;
        this.f44157b.ISU(0);
        s();
    }

    public void n(boolean z10) {
        this.f44158c = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements zJ {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f44163a;

        a(long j10) {
            this.f44163a = j10;
        }

        @Override // com.bytedance.sdk.component.tU.Ry.zJ
        public void Ry(tU tUVar, IOException iOException) {
            b bVar = b.this;
            bVar.h(bVar.f44157b, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException.getMessage());
            c.b(b.this.f44157b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:70:0x015d A[Catch: all -> 0x0174, TryCatch #1 {all -> 0x0174, blocks: (B:68:0x0150, B:70:0x015d, B:71:0x0161), top: B:77:0x0150 }] */
        /* JADX WARN: Type inference failed for: r13v5 */
        @Override // com.bytedance.sdk.component.tU.Ry.zJ
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void Ry(com.bytedance.sdk.component.tU.Ry.tU r18, com.bytedance.sdk.component.tU.Ry.kj r19) {
            /*
                Method dump skipped, instructions count: 421
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: h4.b.a.Ry(com.bytedance.sdk.component.tU.Ry.tU, com.bytedance.sdk.component.tU.Ry.kj):void");
        }
    }
}
