package g3;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import g3.o;
import java.io.InputStream;
/* compiled from: AssetUriLoader.java */
/* loaded from: classes.dex */
public class a<Data> implements o<Uri, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final int f42743c = 22;

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f42744a;

    /* renamed from: b  reason: collision with root package name */
    private final InterfaceC0541a<Data> f42745b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: g3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0541a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    public a(AssetManager assetManager, InterfaceC0541a<Data> interfaceC0541a) {
        this.f42744a = assetManager;
        this.f42745b = interfaceC0541a;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Data> a(Uri uri, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(uri), this.f42745b.a(this.f42744a, uri.toString().substring(f42743c)));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<Uri, AssetFileDescriptor>, InterfaceC0541a<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f42746a;

        public b(AssetManager assetManager) {
            this.f42746a = assetManager;
        }

        @Override // g3.a.InterfaceC0541a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // g3.p
        public o<Uri, AssetFileDescriptor> e(s sVar) {
            return new a(this.f42746a, this);
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class c implements p<Uri, InputStream>, InterfaceC0541a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f42747a;

        public c(AssetManager assetManager) {
            this.f42747a = assetManager;
        }

        @Override // g3.a.InterfaceC0541a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // g3.p
        public o<Uri, InputStream> e(s sVar) {
            return new a(this.f42747a, this);
        }

        @Override // g3.p
        public void d() {
        }
    }
}
