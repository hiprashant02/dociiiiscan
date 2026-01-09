package g3;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import g3.o;
import java.io.File;
import java.io.InputStream;
/* compiled from: StringLoader.java */
/* loaded from: classes.dex */
public class w<Data> implements o<String, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final o<Uri, Data> f42838a;

    public w(o<Uri, Data> oVar) {
        this.f42838a = oVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri parse = Uri.parse(str);
        if (parse.getScheme() == null) {
            return f(str);
        }
        return parse;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Data> a(String str, int i10, int i11, b3.d dVar) {
        Uri e10 = e(str);
        if (e10 != null && this.f42838a.b(e10)) {
            return this.f42838a.a(e10, i10, i11, dVar);
        }
        return null;
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(String str) {
        return true;
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<String, AssetFileDescriptor> {
        @Override // g3.p
        public o<String, AssetFileDescriptor> e(s sVar) {
            return new w(sVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<String, ParcelFileDescriptor> {
        @Override // g3.p
        public o<String, ParcelFileDescriptor> e(s sVar) {
            return new w(sVar.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static class c implements p<String, InputStream> {
        @Override // g3.p
        public o<String, InputStream> e(s sVar) {
            return new w(sVar.d(Uri.class, InputStream.class));
        }

        @Override // g3.p
        public void d() {
        }
    }
}
