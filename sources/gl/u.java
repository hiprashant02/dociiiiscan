package gl;

import fl.c;
import java.util.Iterator;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public abstract class u<Element, Collection, Builder> extends a<Element, Collection, Builder> {

    /* renamed from: a  reason: collision with root package name */
    private final cl.c<Element> f43969a;

    public /* synthetic */ u(cl.c cVar, kotlin.jvm.internal.j jVar) {
        this(cVar);
    }

    @Override // gl.a
    protected final void g(fl.c decoder, Builder builder, int i10, int i11) {
        boolean z10;
        kotlin.jvm.internal.r.g(decoder, "decoder");
        if (i11 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            for (int i12 = 0; i12 < i11; i12++) {
                h(decoder, i10 + i12, builder, false);
            }
            return;
        }
        throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
    }

    @Override // cl.c, cl.i, cl.b
    public abstract el.f getDescriptor();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gl.a
    protected void h(fl.c decoder, int i10, Builder builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        n(builder, i10, c.a.c(decoder, getDescriptor(), i10, this.f43969a, null, 8, null));
    }

    protected abstract void n(Builder builder, int i10, Element element);

    @Override // cl.i
    public void serialize(fl.f encoder, Collection collection) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        int e10 = e(collection);
        el.f descriptor = getDescriptor();
        fl.d D = encoder.D(descriptor, e10);
        Iterator<Element> d10 = d(collection);
        for (int i10 = 0; i10 < e10; i10++) {
            D.z(getDescriptor(), i10, this.f43969a, d10.next());
        }
        D.b(descriptor);
    }

    private u(cl.c<Element> cVar) {
        super(null);
        this.f43969a = cVar;
    }
}
