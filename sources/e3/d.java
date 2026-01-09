package e3;

import e3.a;
import java.io.File;
/* compiled from: DiskLruCacheFactory.java */
/* loaded from: classes.dex */
public class d implements a.InterfaceC0513a {

    /* renamed from: a  reason: collision with root package name */
    private final long f41816a;

    /* renamed from: b  reason: collision with root package name */
    private final a f41817b;

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f41816a = j10;
        this.f41817b = aVar;
    }

    @Override // e3.a.InterfaceC0513a
    public e3.a build() {
        File a10 = this.f41817b.a();
        if (a10 == null) {
            return null;
        }
        if (!a10.isDirectory() && !a10.mkdirs()) {
            return null;
        }
        return e.c(a10, this.f41816a);
    }
}
