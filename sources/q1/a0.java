package q1;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import u1.j;
/* compiled from: SQLiteCopyOpenHelperFactory.kt */
/* loaded from: classes.dex */
public final class a0 implements j.c {

    /* renamed from: a  reason: collision with root package name */
    private final String f50718a;

    /* renamed from: b  reason: collision with root package name */
    private final File f50719b;

    /* renamed from: c  reason: collision with root package name */
    private final Callable<InputStream> f50720c;

    /* renamed from: d  reason: collision with root package name */
    private final j.c f50721d;

    public a0(String str, File file, Callable<InputStream> callable, j.c mDelegate) {
        kotlin.jvm.internal.r.g(mDelegate, "mDelegate");
        this.f50718a = str;
        this.f50719b = file;
        this.f50720c = callable;
        this.f50721d = mDelegate;
    }

    @Override // u1.j.c
    public u1.j a(j.b configuration) {
        kotlin.jvm.internal.r.g(configuration, "configuration");
        return new z(configuration.f53270a, this.f50718a, this.f50719b, this.f50720c, configuration.f53272c.f53268a, this.f50721d.a(configuration));
    }
}
