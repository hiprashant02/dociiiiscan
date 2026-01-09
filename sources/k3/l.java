package k3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.t;
import java.util.List;
/* compiled from: ResourceDrawableDecoder.java */
/* loaded from: classes.dex */
public class l implements b3.e<Uri, Drawable> {

    /* renamed from: b  reason: collision with root package name */
    public static final b3.c<Resources.Theme> f47365b = b3.c.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: a  reason: collision with root package name */
    private final Context f47366a;

    public l(Context context) {
        this.f47366a = context.getApplicationContext();
    }

    private Context d(Uri uri, String str) {
        if (str.equals(this.f47366a.getPackageName())) {
            return this.f47366a;
        }
        try {
            return this.f47366a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f47366a.getPackageName())) {
                return this.f47366a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e10);
        }
    }

    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
        }
    }

    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // b3.e
    /* renamed from: c */
    public t<Drawable> b(Uri uri, int i10, int i11, b3.d dVar) {
        Resources.Theme theme;
        Drawable a10;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context d10 = d(uri, authority);
            int g10 = g(d10, uri);
            if (((String) t3.k.d(authority)).equals(this.f47366a.getPackageName())) {
                theme = (Resources.Theme) dVar.c(f47365b);
            } else {
                theme = null;
            }
            if (theme == null) {
                a10 = i.b(this.f47366a, d10, g10);
            } else {
                a10 = i.a(this.f47366a, g10, theme);
            }
            return k.d(a10);
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @Override // b3.e
    /* renamed from: h */
    public boolean a(Uri uri, b3.d dVar) {
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals("android.resource")) {
            return true;
        }
        return false;
    }
}
