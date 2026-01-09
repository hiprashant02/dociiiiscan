package g4;

import android.content.Context;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.tU;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.bytedance.sdk.component.tU.Ry.zJ;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: c  reason: collision with root package name */
    private File f42860c;

    /* renamed from: d  reason: collision with root package name */
    private File f42861d;

    /* renamed from: e  reason: collision with root package name */
    private long f42862e;

    /* renamed from: i  reason: collision with root package name */
    private RandomAccessFile f42866i;

    /* renamed from: j  reason: collision with root package name */
    private final c4.c f42867j;

    /* renamed from: a  reason: collision with root package name */
    private volatile long f42858a = -2147483648L;

    /* renamed from: b  reason: collision with root package name */
    private final Object f42859b = new Object();

    /* renamed from: f  reason: collision with root package name */
    private volatile long f42863f = -1;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f42864g = false;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f42865h = false;

    public b(Context context, c4.c cVar) {
        this.f42862e = 0L;
        this.f42866i = null;
        this.f42867j = cVar;
        try {
            this.f42860c = e4.b.c(cVar.tU(), cVar.fzd());
            this.f42861d = e4.b.d(cVar.tU(), cVar.fzd());
            if (f()) {
                this.f42866i = new RandomAccessFile(this.f42861d, "r");
            } else {
                this.f42866i = new RandomAccessFile(this.f42860c, "rw");
            }
            if (!f()) {
                this.f42862e = this.f42860c.length();
                k();
            }
        } catch (Throwable unused) {
            cVar.yN();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        synchronized (this.f42859b) {
            if (f()) {
                this.f42867j.yN();
                this.f42867j.fzd();
            } else if (this.f42860c.renameTo(this.f42861d)) {
                RandomAccessFile randomAccessFile = this.f42866i;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f42866i = new RandomAccessFile(this.f42861d, "rw");
                this.f42867j.fzd();
                this.f42867j.yN();
            } else {
                throw new IOException("Error renaming file " + this.f42860c + " to " + this.f42861d + " for completion!");
            }
        }
    }

    private boolean f() {
        return this.f42861d.exists();
    }

    private long h() {
        if (f()) {
            return this.f42861d.length();
        }
        return this.f42860c.length();
    }

    @Override // g4.c
    public int a(long j10, byte[] bArr, int i10, int i11) {
        try {
            if (j10 == this.f42858a) {
                return -1;
            }
            int i12 = 0;
            int i13 = 0;
            while (!this.f42864g) {
                synchronized (this.f42859b) {
                    if (j10 < h()) {
                        this.f42866i.seek(j10);
                        i13 = this.f42866i.read(bArr, i10, i11);
                    } else {
                        i12 += 33;
                        this.f42859b.wait(33L);
                    }
                }
                if (i13 > 0) {
                    return i13;
                }
                if (i12 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th2) {
            if (th2 instanceof IOException) {
                throw th2;
            }
            throw new IOException();
        }
    }

    public void k() {
        jOT.Ry ry;
        if (v3.c.b() != null) {
            ry = v3.c.b().tU();
        } else {
            ry = new jOT.Ry("v_cache");
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ry.Ry(this.f42867j.pjf(), timeUnit).tU(this.f42867j.FtF(), timeUnit).zJ(this.f42867j.ACI(), timeUnit);
        jOT Ry = ry.Ry();
        this.f42867j.fzd();
        yN.Ry ry2 = new yN.Ry();
        Ry.Ry(ry2.Ry("RANGE", "bytes=" + this.f42862e + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR).tU(this.f42867j.yN()).Ry().Ry("videoLoadWhenPlaying").Ry(9).tU()).Ry(new a());
    }

    @Override // g4.c
    public void tU() {
        try {
            if (!this.f42864g) {
                this.f42866i.close();
            }
            File file = this.f42860c;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f42861d;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.f42864g = true;
    }

    @Override // g4.c
    public long zJ() {
        if (f()) {
            this.f42858a = this.f42861d.length();
        } else {
            synchronized (this.f42859b) {
                int i10 = 0;
                do {
                    if (this.f42858a == -2147483648L) {
                        i10 += 15;
                        try {
                            this.f42859b.wait(5L);
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    }
                } while (i10 <= 20000);
                return -1L;
            }
        }
        return this.f42858a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements zJ {
        a() {
        }

        @Override // com.bytedance.sdk.component.tU.Ry.zJ
        public void Ry(tU tUVar, IOException iOException) {
            b.this.f42865h = false;
            b.this.f42858a = -1L;
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x00c0 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0079 A[SYNTHETIC] */
        @Override // com.bytedance.sdk.component.tU.Ry.zJ
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void Ry(com.bytedance.sdk.component.tU.Ry.tU r17, com.bytedance.sdk.component.tU.Ry.kj r18) {
            /*
                Method dump skipped, instructions count: 460
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: g4.b.a.Ry(com.bytedance.sdk.component.tU.Ry.tU, com.bytedance.sdk.component.tU.Ry.kj):void");
        }
    }
}
