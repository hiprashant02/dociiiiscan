package g3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import g3.o;
import java.io.InputStream;
import java.util.List;
/* compiled from: ResourceUriLoader.java */
/* loaded from: classes.dex */
public final class u<DataT> implements o<Uri, DataT> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42833a;

    /* renamed from: b  reason: collision with root package name */
    private final o<Integer, DataT> f42834b;

    u(Context context, o<Integer, DataT> oVar) {
        this.f42833a = context.getApplicationContext();
        this.f42834b = oVar;
    }

    public static p<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static p<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    private o.a<DataT> g(Uri uri, int i10, int i11, b3.d dVar) {
        try {
            int parseInt = Integer.parseInt(uri.getPathSegments().get(0));
            if (parseInt == 0) {
                if (Log.isLoggable("ResourceUriLoader", 5)) {
                    Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
                }
                return null;
            }
            return this.f42834b.a(Integer.valueOf(parseInt), i10, i11, dVar);
        } catch (NumberFormatException e10) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e10);
            }
            return null;
        }
    }

    private o.a<DataT> h(Uri uri, int i10, int i11, b3.d dVar) {
        List<String> pathSegments = uri.getPathSegments();
        String str = pathSegments.get(1);
        int identifier = this.f42833a.getResources().getIdentifier(str, pathSegments.get(0), this.f42833a.getPackageName());
        if (identifier == 0) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
                return null;
            }
            return null;
        }
        return this.f42834b.a(Integer.valueOf(identifier), i10, i11, dVar);
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<DataT> a(Uri uri, int i10, int i11, b3.d dVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i10, i11, dVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i10, i11, dVar);
        }
        if (Log.isLoggable("ResourceUriLoader", 5)) {
            Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
            return null;
        }
        return null;
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        if ("android.resource".equals(uri.getScheme()) && this.f42833a.getPackageName().equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }

    /* compiled from: ResourceUriLoader.java */
    /* loaded from: classes.dex */
    private static final class a implements p<Uri, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f42835a;

        a(Context context) {
            this.f42835a = context;
        }

        @Override // g3.p
        public o<Uri, AssetFileDescriptor> e(s sVar) {
            return new u(this.f42835a, sVar.d(Integer.class, AssetFileDescriptor.class));
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: ResourceUriLoader.java */
    /* loaded from: classes.dex */
    private static final class b implements p<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f42836a;

        b(Context context) {
            this.f42836a = context;
        }

        @Override // g3.p
        public o<Uri, InputStream> e(s sVar) {
            return new u(this.f42836a, sVar.d(Integer.class, InputStream.class));
        }

        @Override // g3.p
        public void d() {
        }
    }
}
