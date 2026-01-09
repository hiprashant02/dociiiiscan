package g3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.GlideException;
import g3.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: MultiModelLoader.java */
/* loaded from: classes.dex */
class r<Model, Data> implements o<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final List<o<Model, Data>> f42810a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.core.util.f<List<Throwable>> f42811b;

    /* compiled from: MultiModelLoader.java */
    /* loaded from: classes.dex */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, d.a<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f42812a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.util.f<List<Throwable>> f42813b;

        /* renamed from: c  reason: collision with root package name */
        private int f42814c;

        /* renamed from: d  reason: collision with root package name */
        private Priority f42815d;

        /* renamed from: e  reason: collision with root package name */
        private d.a<? super Data> f42816e;

        /* renamed from: f  reason: collision with root package name */
        private List<Throwable> f42817f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f42818g;

        a(List<com.bumptech.glide.load.data.d<Data>> list, androidx.core.util.f<List<Throwable>> fVar) {
            this.f42813b = fVar;
            t3.k.c(list);
            this.f42812a = list;
            this.f42814c = 0;
        }

        private void g() {
            if (this.f42818g) {
                return;
            }
            if (this.f42814c < this.f42812a.size() - 1) {
                this.f42814c++;
                e(this.f42815d, this.f42816e);
                return;
            }
            t3.k.d(this.f42817f);
            this.f42816e.c(new GlideException("Fetch failed", new ArrayList(this.f42817f)));
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f42812a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f42817f;
            if (list != null) {
                this.f42813b.a(list);
            }
            this.f42817f = null;
            for (com.bumptech.glide.load.data.d<Data> dVar : this.f42812a) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) t3.k.d(this.f42817f)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f42818g = true;
            for (com.bumptech.glide.load.data.d<Data> dVar : this.f42812a) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return this.f42812a.get(0).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super Data> aVar) {
            this.f42815d = priority;
            this.f42816e = aVar;
            this.f42817f = this.f42813b.b();
            this.f42812a.get(this.f42814c).e(priority, this);
            if (this.f42818g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Data data) {
            if (data != null) {
                this.f42816e.f(data);
            } else {
                g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(List<o<Model, Data>> list, androidx.core.util.f<List<Throwable>> fVar) {
        this.f42810a = list;
        this.f42811b = fVar;
    }

    @Override // g3.o
    public o.a<Data> a(Model model, int i10, int i11, b3.d dVar) {
        o.a<Data> a10;
        int size = this.f42810a.size();
        ArrayList arrayList = new ArrayList(size);
        b3.b bVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            o<Model, Data> oVar = this.f42810a.get(i12);
            if (oVar.b(model) && (a10 = oVar.a(model, i10, i11, dVar)) != null) {
                bVar = a10.f42803a;
                arrayList.add(a10.f42805c);
            }
        }
        if (arrayList.isEmpty() || bVar == null) {
            return null;
        }
        return new o.a<>(bVar, new a(arrayList, this.f42811b));
    }

    @Override // g3.o
    public boolean b(Model model) {
        for (o<Model, Data> oVar : this.f42810a) {
            if (oVar.b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f42810a.toArray()) + '}';
    }
}
