package h3;

import android.content.Context;
import android.net.Uri;
import g3.o;
import g3.p;
import g3.s;
import java.io.InputStream;
/* compiled from: MediaStoreImageThumbLoader.java */
/* loaded from: classes.dex */
public class b implements o<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f44134a;

    public b(Context context) {
        this.f44134a = context.getApplicationContext();
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<InputStream> a(Uri uri, int i10, int i11, b3.d dVar) {
        if (c3.b.e(i10, i11)) {
            return new o.a<>(new s3.d(uri), c3.c.f(this.f44134a, uri));
        }
        return null;
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        return c3.b.b(uri);
    }

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f44135a;

        public a(Context context) {
            this.f44135a = context;
        }

        @Override // g3.p
        public o<Uri, InputStream> e(s sVar) {
            return new b(this.f44135a);
        }

        @Override // g3.p
        public void d() {
        }
    }
}
