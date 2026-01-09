package g3;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: DataUrlLoader.java */
/* loaded from: classes.dex */
public final class e<Model, Data> implements o<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Data> f42754a;

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public interface a<Data> {
        Class<Data> a();

        void b(Data data);

        Data c(String str);
    }

    public e(a<Data> aVar) {
        this.f42754a = aVar;
    }

    @Override // g3.o
    public o.a<Data> a(Model model, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(model), new b(model.toString(), this.f42754a));
    }

    @Override // g3.o
    public boolean b(Model model) {
        return model.toString().startsWith("data:image");
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final String f42755a;

        /* renamed from: b  reason: collision with root package name */
        private final a<Data> f42756b;

        /* renamed from: c  reason: collision with root package name */
        private Data f42757c;

        b(String str, a<Data> aVar) {
            this.f42755a = str;
            this.f42756b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f42756b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.f42756b.b(this.f42757c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, Data] */
        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super Data> aVar) {
            try {
                Data c10 = this.f42756b.c(this.f42755a);
                this.f42757c = c10;
                aVar.f(c10);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public static final class c<Model> implements p<Model, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final a<InputStream> f42758a = new a();

        /* compiled from: DataUrlLoader.java */
        /* loaded from: classes.dex */
        class a implements a<InputStream> {
            a() {
            }

            @Override // g3.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // g3.e.a
            /* renamed from: d */
            public void b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // g3.e.a
            /* renamed from: e */
            public InputStream c(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf != -1) {
                        if (str.substring(0, indexOf).endsWith(";base64")) {
                            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                        }
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                throw new IllegalArgumentException("Not a valid image data URL.");
            }
        }

        @Override // g3.p
        public o<Model, InputStream> e(s sVar) {
            return new e(this.f42758a);
        }

        @Override // g3.p
        public void d() {
        }
    }
}
