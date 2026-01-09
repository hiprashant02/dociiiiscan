package e3;

import android.util.Log;
import e3.a;
import java.io.File;
import java.io.IOException;
import y2.b;
/* compiled from: DiskLruCacheWrapper.java */
/* loaded from: classes.dex */
public class e implements a {

    /* renamed from: b  reason: collision with root package name */
    private final File f41819b;

    /* renamed from: c  reason: collision with root package name */
    private final long f41820c;

    /* renamed from: e  reason: collision with root package name */
    private y2.b f41822e;

    /* renamed from: d  reason: collision with root package name */
    private final c f41821d = new c();

    /* renamed from: a  reason: collision with root package name */
    private final j f41818a = new j();

    @Deprecated
    protected e(File file, long j10) {
        this.f41819b = file;
        this.f41820c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized y2.b d() {
        if (this.f41822e == null) {
            this.f41822e = y2.b.c0(this.f41819b, 1, 1, this.f41820c);
        }
        return this.f41822e;
    }

    @Override // e3.a
    public File a(b3.b bVar) {
        String b10 = this.f41818a.b(bVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + b10 + " for for Key: " + bVar);
        }
        try {
            b.e V = d().V(b10);
            if (V == null) {
                return null;
            }
            return V.a(0);
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // e3.a
    public void b(b3.b bVar, a.b bVar2) {
        y2.b d10;
        String b10 = this.f41818a.b(bVar);
        this.f41821d.a(b10);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + b10 + " for for Key: " + bVar);
            }
            try {
                d10 = d();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
            if (d10.V(b10) != null) {
                return;
            }
            b.c x10 = d10.x(b10);
            if (x10 != null) {
                try {
                    if (bVar2.a(x10.f(0))) {
                        x10.e();
                    }
                    x10.b();
                    return;
                } catch (Throwable th2) {
                    x10.b();
                    throw th2;
                }
            }
            throw new IllegalStateException("Had two simultaneous puts for: " + b10);
        } finally {
            this.f41821d.b(b10);
        }
    }
}
