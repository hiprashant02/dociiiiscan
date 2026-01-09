package g3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.o;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: DirectResourceLoader.java */
/* loaded from: classes.dex */
public final class f<DataT> implements o<Integer, DataT> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42760a;

    /* renamed from: b  reason: collision with root package name */
    private final e<DataT> f42761b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes.dex */
    public interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat);

        DataT c(Resources.Theme theme, Resources resources, int i10);
    }

    f(Context context, e<DataT> eVar) {
        this.f42760a = context.getApplicationContext();
        this.f42761b = eVar;
    }

    public static p<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static p<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static p<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    @Override // g3.o
    /* renamed from: d */
    public o.a<DataT> a(Integer num, int i10, int i11, b3.d dVar) {
        Resources resources;
        Resources.Theme theme = (Resources.Theme) dVar.c(k3.l.f47365b);
        if (theme != null) {
            resources = theme.getResources();
        } else {
            resources = this.f42760a.getResources();
        }
        return new o.a<>(new s3.d(num), new d(theme, resources, this.f42761b, num.intValue()));
    }

    @Override // g3.o
    /* renamed from: f */
    public boolean b(Integer num) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f42762a;

        a(Context context) {
            this.f42762a = context;
        }

        @Override // g3.f.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // g3.p
        public o<Integer, AssetFileDescriptor> e(s sVar) {
            return new f(this.f42762a, this);
        }

        @Override // g3.f.e
        /* renamed from: f */
        public void b(AssetFileDescriptor assetFileDescriptor) {
            assetFileDescriptor.close();
        }

        @Override // g3.f.e
        /* renamed from: g */
        public AssetFileDescriptor c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class b implements p<Integer, Drawable>, e<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f42763a;

        b(Context context) {
            this.f42763a = context;
        }

        @Override // g3.f.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // g3.p
        public o<Integer, Drawable> e(s sVar) {
            return new f(this.f42763a, this);
        }

        @Override // g3.f.e
        /* renamed from: g */
        public Drawable c(Resources.Theme theme, Resources resources, int i10) {
            return k3.i.a(this.f42763a, i10, theme);
        }

        @Override // g3.p
        public void d() {
        }

        @Override // g3.f.e
        /* renamed from: f */
        public void b(Drawable drawable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class c implements p<Integer, InputStream>, e<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f42764a;

        c(Context context) {
            this.f42764a = context;
        }

        @Override // g3.f.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // g3.p
        public o<Integer, InputStream> e(s sVar) {
            return new f(this.f42764a, this);
        }

        @Override // g3.f.e
        /* renamed from: f */
        public void b(InputStream inputStream) {
            inputStream.close();
        }

        @Override // g3.f.e
        /* renamed from: g */
        public InputStream c(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources.Theme f42765a;

        /* renamed from: b  reason: collision with root package name */
        private final Resources f42766b;

        /* renamed from: c  reason: collision with root package name */
        private final e<DataT> f42767c;

        /* renamed from: d  reason: collision with root package name */
        private final int f42768d;

        /* renamed from: e  reason: collision with root package name */
        private DataT f42769e;

        d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i10) {
            this.f42765a = theme;
            this.f42766b = resources;
            this.f42767c = eVar;
            this.f42768d = i10;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<DataT> a() {
            return this.f42767c.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            DataT datat = this.f42769e;
            if (datat != null) {
                try {
                    this.f42767c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super DataT> aVar) {
            try {
                DataT c10 = this.f42767c.c(this.f42765a, this.f42766b, this.f42768d);
                this.f42769e = c10;
                aVar.f(c10);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
