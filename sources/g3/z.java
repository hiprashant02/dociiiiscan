package g3;

import android.net.Uri;
import com.microsoft.identity.common.java.AuthenticationConstants;
import g3.o;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: UrlUriLoader.java */
/* loaded from: classes.dex */
public class z<Data> implements o<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f42847b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", AuthenticationConstants.HTTPS_PROTOCOL_STRING)));

    /* renamed from: a  reason: collision with root package name */
    private final o<h, Data> f42848a;

    public z(o<h, Data> oVar) {
        this.f42848a = oVar;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Data> a(Uri uri, int i10, int i11, b3.d dVar) {
        return this.f42848a.a(new h(uri.toString()), i10, i11, dVar);
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        return f42847b.contains(uri.getScheme());
    }

    /* compiled from: UrlUriLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<Uri, InputStream> {
        @Override // g3.p
        public o<Uri, InputStream> e(s sVar) {
            return new z(sVar.d(h.class, InputStream.class));
        }

        @Override // g3.p
        public void d() {
        }
    }
}
