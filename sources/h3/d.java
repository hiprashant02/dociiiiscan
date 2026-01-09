package h3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.o;
import g3.p;
import g3.s;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
/* compiled from: QMediaStoreUriLoader.java */
/* loaded from: classes.dex */
public final class d<DataT> implements o<Uri, DataT> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f44138a;

    /* renamed from: b  reason: collision with root package name */
    private final o<File, DataT> f44139b;

    /* renamed from: c  reason: collision with root package name */
    private final o<Uri, DataT> f44140c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<DataT> f44141d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: h3.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0561d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* renamed from: k  reason: collision with root package name */
        private static final String[] f44144k = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final Context f44145a;

        /* renamed from: b  reason: collision with root package name */
        private final o<File, DataT> f44146b;

        /* renamed from: c  reason: collision with root package name */
        private final o<Uri, DataT> f44147c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f44148d;

        /* renamed from: e  reason: collision with root package name */
        private final int f44149e;

        /* renamed from: f  reason: collision with root package name */
        private final int f44150f;

        /* renamed from: g  reason: collision with root package name */
        private final b3.d f44151g;

        /* renamed from: h  reason: collision with root package name */
        private final Class<DataT> f44152h;

        /* renamed from: i  reason: collision with root package name */
        private volatile boolean f44153i;

        /* renamed from: j  reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d<DataT> f44154j;

        C0561d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Uri uri, int i10, int i11, b3.d dVar, Class<DataT> cls) {
            this.f44145a = context.getApplicationContext();
            this.f44146b = oVar;
            this.f44147c = oVar2;
            this.f44148d = uri;
            this.f44149e = i10;
            this.f44150f = i11;
            this.f44151g = dVar;
            this.f44152h = cls;
        }

        private o.a<DataT> c() {
            boolean isExternalStorageLegacy;
            Uri uri;
            isExternalStorageLegacy = Environment.isExternalStorageLegacy();
            if (isExternalStorageLegacy) {
                return this.f44146b.a(h(this.f44148d), this.f44149e, this.f44150f, this.f44151g);
            }
            if (c3.b.a(this.f44148d)) {
                return this.f44147c.a(this.f44148d, this.f44149e, this.f44150f, this.f44151g);
            }
            if (g()) {
                uri = MediaStore.setRequireOriginal(this.f44148d);
            } else {
                uri = this.f44148d;
            }
            return this.f44147c.a(uri, this.f44149e, this.f44150f, this.f44151g);
        }

        private com.bumptech.glide.load.data.d<DataT> f() {
            o.a<DataT> c10 = c();
            if (c10 != null) {
                return c10.f42805c;
            }
            return null;
        }

        private boolean g() {
            if (this.f44145a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                return true;
            }
            return false;
        }

        private File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.f44145a.getContentResolver().query(uri, f44144k, null, null, null);
                if (query != null && query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    if (!TextUtils.isEmpty(string)) {
                        File file = new File(string);
                        query.close();
                        return file;
                    }
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th2;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.f44152h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f44154j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f44153i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f44154j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> f10 = f();
                if (f10 == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f44148d));
                    return;
                }
                this.f44154j = f10;
                if (this.f44153i) {
                    cancel();
                } else {
                    f10.e(priority, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Class<DataT> cls) {
        this.f44138a = context.getApplicationContext();
        this.f44139b = oVar;
        this.f44140c = oVar2;
        this.f44141d = cls;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<DataT> a(Uri uri, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(uri), new C0561d(this.f44138a, this.f44139b, this.f44140c, uri, i10, i11, dVar, this.f44141d));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29 && c3.b.c(uri)) {
            return true;
        }
        return false;
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    private static abstract class a<DataT> implements p<Uri, DataT> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f44142a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<DataT> f44143b;

        a(Context context, Class<DataT> cls) {
            this.f44142a = context;
            this.f44143b = cls;
        }

        @Override // g3.p
        public final o<Uri, DataT> e(s sVar) {
            return new d(this.f44142a, sVar.d(File.class, this.f44143b), sVar.d(Uri.class, this.f44143b), this.f44143b);
        }

        @Override // g3.p
        public final void d() {
        }
    }
}
