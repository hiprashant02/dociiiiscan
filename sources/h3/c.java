package h3;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.l0;
import g3.o;
import g3.p;
import g3.s;
import java.io.InputStream;
/* compiled from: MediaStoreVideoThumbLoader.java */
/* loaded from: classes.dex */
public class c implements o<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f44136a;

    public c(Context context) {
        this.f44136a = context.getApplicationContext();
    }

    private boolean e(b3.d dVar) {
        Long l10 = (Long) dVar.c(l0.f9858d);
        if (l10 != null && l10.longValue() == -1) {
            return true;
        }
        return false;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<InputStream> a(Uri uri, int i10, int i11, b3.d dVar) {
        if (c3.b.e(i10, i11) && e(dVar)) {
            return new o.a<>(new s3.d(uri), c3.c.g(this.f44136a, uri));
        }
        return null;
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        return c3.b.d(uri);
    }

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f44137a;

        public a(Context context) {
            this.f44137a = context;
        }

        @Override // g3.p
        public o<Uri, InputStream> e(s sVar) {
            return new c(this.f44137a);
        }

        @Override // g3.p
        public void d() {
        }
    }
}
