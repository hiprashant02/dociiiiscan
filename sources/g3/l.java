package g3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.o;
import java.io.File;
import java.io.FileNotFoundException;
/* compiled from: MediaStoreFileLoader.java */
/* loaded from: classes.dex */
public final class l implements o<Uri, File> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42792a;

    public l(Context context) {
        this.f42792a = context;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<File> a(Uri uri, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(uri), new b(this.f42792a, uri));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(Uri uri) {
        return c3.b.c(uri);
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Uri, File> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f42793a;

        public a(Context context) {
            this.f42793a = context;
        }

        @Override // g3.p
        public o<Uri, File> e(s sVar) {
            return new l(this.f42793a);
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static class b implements com.bumptech.glide.load.data.d<File> {

        /* renamed from: c  reason: collision with root package name */
        private static final String[] f42794c = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final Context f42795a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f42796b;

        b(Context context, Uri uri) {
            this.f42795a = context;
            this.f42796b = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super File> aVar) {
            Cursor query = this.f42795a.getContentResolver().query(this.f42796b, f42794c, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f42796b));
                return;
            }
            aVar.f(new File(str));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
