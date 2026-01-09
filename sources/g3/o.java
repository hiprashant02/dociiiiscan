package g3;

import java.util.Collections;
import java.util.List;
/* compiled from: ModelLoader.java */
/* loaded from: classes.dex */
public interface o<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final b3.b f42803a;

        /* renamed from: b  reason: collision with root package name */
        public final List<b3.b> f42804b;

        /* renamed from: c  reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f42805c;

        public a(b3.b bVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(bVar, Collections.emptyList(), dVar);
        }

        public a(b3.b bVar, List<b3.b> list, com.bumptech.glide.load.data.d<Data> dVar) {
            this.f42803a = (b3.b) t3.k.d(bVar);
            this.f42804b = (List) t3.k.d(list);
            this.f42805c = (com.bumptech.glide.load.data.d) t3.k.d(dVar);
        }
    }

    a<Data> a(Model model, int i10, int i11, b3.d dVar);

    boolean b(Model model);
}
