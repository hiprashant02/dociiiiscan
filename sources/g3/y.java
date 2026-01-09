package g3;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import g3.o;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: UriLoader.java */
/* loaded from: classes.dex */
public class y<Data> implements o<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f42842b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* renamed from: a  reason: collision with root package name */
    private final c<Data> f42843a;

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri uri);
    }

    public y(c<Data> cVar) {
        this.f42843a = cVar;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Data> a(Uri uri, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(uri), this.f42843a.a(uri));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        return f42842b.contains(uri.getScheme());
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f42844a;

        public a(ContentResolver contentResolver) {
            this.f42844a = contentResolver;
        }

        @Override // g3.y.c
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f42844a, uri);
        }

        @Override // g3.p
        public o<Uri, AssetFileDescriptor> e(s sVar) {
            return new y(this);
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f42845a;

        public b(ContentResolver contentResolver) {
            this.f42845a = contentResolver;
        }

        @Override // g3.y.c
        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f42845a, uri);
        }

        @Override // g3.p
        public o<Uri, ParcelFileDescriptor> e(s sVar) {
            return new y(this);
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class d implements p<Uri, InputStream>, c<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f42846a;

        public d(ContentResolver contentResolver) {
            this.f42846a = contentResolver;
        }

        @Override // g3.y.c
        public com.bumptech.glide.load.data.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f42846a, uri);
        }

        @Override // g3.p
        public o<Uri, InputStream> e(s sVar) {
            return new y(this);
        }

        @Override // g3.p
        public void d() {
        }
    }
}
