package g3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.o;
/* compiled from: UnitModelLoader.java */
/* loaded from: classes.dex */
public class x<Model> implements o<Model, Model> {

    /* renamed from: a  reason: collision with root package name */
    private static final x<?> f42839a = new x<>();

    public static <T> x<T> c() {
        return (x<T>) f42839a;
    }

    @Override // g3.o
    public o.a<Model> a(Model model, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(model), new b(model));
    }

    @Override // g3.o
    public boolean b(Model model) {
        return true;
    }

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Model> implements p<Model, Model> {

        /* renamed from: a  reason: collision with root package name */
        private static final a<?> f42840a = new a<>();

        public static <T> a<T> a() {
            return (a<T>) f42840a;
        }

        @Override // g3.p
        public o<Model, Model> e(s sVar) {
            return x.c();
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes.dex */
    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* renamed from: a  reason: collision with root package name */
        private final Model f42841a;

        b(Model model) {
            this.f42841a = model;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Model> a() {
            return (Class<Model>) this.f42841a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super Model> aVar) {
            aVar.f((Model) this.f42841a);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
