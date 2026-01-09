package el;

import el.k;
import gl.x1;
import java.util.List;
import jk.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlin.text.x;
import xj.e0;
import yj.n;
/* compiled from: SerialDescriptors.kt */
/* loaded from: classes5.dex */
public final class i {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SerialDescriptors.kt */
    /* loaded from: classes5.dex */
    public static final class a extends s implements l<el.a, e0> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f42175e = new a();

        a() {
            super(1);
        }

        public final void a(el.a aVar) {
            r.g(aVar, "$this$null");
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(el.a aVar) {
            a(aVar);
            return e0.f54843a;
        }
    }

    public static final f a(String serialName, e kind) {
        boolean c02;
        r.g(serialName, "serialName");
        r.g(kind, "kind");
        c02 = x.c0(serialName);
        if (!c02) {
            return x1.a(serialName, kind);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final f b(String serialName, f[] typeParameters, l<? super el.a, e0> builderAction) {
        boolean c02;
        List L;
        r.g(serialName, "serialName");
        r.g(typeParameters, "typeParameters");
        r.g(builderAction, "builderAction");
        c02 = x.c0(serialName);
        if (!c02) {
            el.a aVar = new el.a(serialName);
            builderAction.invoke(aVar);
            k.a aVar2 = k.a.f42178a;
            int size = aVar.f().size();
            L = n.L(typeParameters);
            return new g(serialName, aVar2, size, L, aVar);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final f c(String serialName, j kind, f[] typeParameters, l<? super el.a, e0> builder) {
        boolean c02;
        List L;
        r.g(serialName, "serialName");
        r.g(kind, "kind");
        r.g(typeParameters, "typeParameters");
        r.g(builder, "builder");
        c02 = x.c0(serialName);
        if (!c02) {
            if (!r.b(kind, k.a.f42178a)) {
                el.a aVar = new el.a(serialName);
                builder.invoke(aVar);
                int size = aVar.f().size();
                L = n.L(typeParameters);
                return new g(serialName, kind, size, L, aVar);
            }
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static /* synthetic */ f d(String str, j jVar, f[] fVarArr, l lVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            lVar = a.f42175e;
        }
        return c(str, jVar, fVarArr, lVar);
    }
}
