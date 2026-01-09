package gl;

import fl.c;
import java.util.Iterator;
import java.util.Map;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public abstract class e1<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* renamed from: a  reason: collision with root package name */
    private final cl.c<Key> f43860a;

    /* renamed from: b  reason: collision with root package name */
    private final cl.c<Value> f43861b;

    public /* synthetic */ e1(cl.c cVar, cl.c cVar2, kotlin.jvm.internal.j jVar) {
        this(cVar, cVar2);
    }

    @Override // cl.c, cl.i, cl.b
    public abstract el.f getDescriptor();

    public final cl.c<Key> m() {
        return this.f43860a;
    }

    public final cl.c<Value> n() {
        return this.f43861b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: o */
    public final void g(fl.c decoder, Builder builder, int i10, int i11) {
        boolean z10;
        ok.d l10;
        ok.b j10;
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        if (i11 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            l10 = ok.g.l(0, i11 * 2);
            j10 = ok.g.j(l10, 2);
            int b10 = j10.b();
            int c10 = j10.c();
            int d10 = j10.d();
            if ((d10 <= 0 || b10 > c10) && (d10 >= 0 || c10 > b10)) {
                return;
            }
            while (true) {
                h(decoder, i10 + b10, builder, false);
                if (b10 != c10) {
                    b10 += d10;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: p */
    public final void h(fl.c decoder, int i10, Builder builder, boolean z10) {
        int i11;
        Object c10;
        Object h10;
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        Object c11 = c.a.c(decoder, getDescriptor(), i10, this.f43860a, null, 8, null);
        boolean z11 = true;
        if (z10) {
            i11 = decoder.E(getDescriptor());
            if (i11 != i10 + 1) {
                z11 = false;
            }
            if (!z11) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + i11).toString());
            }
        } else {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (builder.containsKey(c11) && !(this.f43861b.getDescriptor().d() instanceof el.e)) {
            el.f descriptor = getDescriptor();
            cl.c<Value> cVar = this.f43861b;
            h10 = yj.m0.h(builder, c11);
            c10 = decoder.G(descriptor, i12, cVar, h10);
        } else {
            c10 = c.a.c(decoder, getDescriptor(), i12, this.f43861b, null, 8, null);
        }
        builder.put(c11, c10);
    }

    @Override // cl.i
    public void serialize(fl.f encoder, Collection collection) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        int e10 = e(collection);
        el.f descriptor = getDescriptor();
        fl.d D = encoder.D(descriptor, e10);
        Iterator<Map.Entry<? extends Key, ? extends Value>> d10 = d(collection);
        int i10 = 0;
        while (d10.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = d10.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i11 = i10 + 1;
            D.z(getDescriptor(), i10, m(), key);
            D.z(getDescriptor(), i11, n(), value);
            i10 = i11 + 1;
        }
        D.b(descriptor);
    }

    private e1(cl.c<Key> cVar, cl.c<Value> cVar2) {
        super(null);
        this.f43860a = cVar;
        this.f43861b = cVar2;
    }
}
