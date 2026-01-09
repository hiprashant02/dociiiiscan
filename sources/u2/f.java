package u2;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
/* compiled from: HttpResponse.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final int f53302a;

    /* renamed from: b  reason: collision with root package name */
    private final List<t2.b> f53303b;

    /* renamed from: c  reason: collision with root package name */
    private final int f53304c;

    /* renamed from: d  reason: collision with root package name */
    private final InputStream f53305d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f53306e;

    public f(int i10, List<t2.b> list) {
        this(i10, list, -1, null);
    }

    public final InputStream a() {
        InputStream inputStream = this.f53305d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f53306e != null) {
            return new ByteArrayInputStream(this.f53306e);
        }
        return null;
    }

    public final int b() {
        return this.f53304c;
    }

    public final List<t2.b> c() {
        return Collections.unmodifiableList(this.f53303b);
    }

    public final int d() {
        return this.f53302a;
    }

    public f(int i10, List<t2.b> list, int i11, InputStream inputStream) {
        this.f53302a = i10;
        this.f53303b = list;
        this.f53304c = i11;
        this.f53305d = inputStream;
        this.f53306e = null;
    }
}
