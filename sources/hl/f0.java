package hl;

import el.j;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonDecoder.kt */
/* loaded from: classes5.dex */
public class f0 extends c {

    /* renamed from: f  reason: collision with root package name */
    private final kotlinx.serialization.json.u f44573f;

    /* renamed from: g  reason: collision with root package name */
    private final String f44574g;

    /* renamed from: h  reason: collision with root package name */
    private final el.f f44575h;

    /* renamed from: i  reason: collision with root package name */
    private int f44576i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f44577j;

    /* compiled from: TreeJsonDecoder.kt */
    /* loaded from: classes5.dex */
    /* synthetic */ class a extends kotlin.jvm.internal.o implements jk.a<Map<String, ? extends Integer>> {
        a(Object obj) {
            super(0, obj, z.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @Override // jk.a
        /* renamed from: i */
        public final Map<String, Integer> invoke() {
            return z.a((el.f) this.receiver);
        }
    }

    public /* synthetic */ f0(kotlinx.serialization.json.a aVar, kotlinx.serialization.json.u uVar, String str, el.f fVar, int i10, kotlin.jvm.internal.j jVar) {
        this(aVar, uVar, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : fVar);
    }

    private final boolean u0(el.f fVar, int i10) {
        boolean z10;
        if (!d().e().f() && !fVar.j(i10) && fVar.h(i10).b()) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f44577j = z10;
        return z10;
    }

    private final boolean v0(el.f fVar, int i10, String str) {
        kotlinx.serialization.json.x xVar;
        kotlinx.serialization.json.a d10 = d();
        el.f h10 = fVar.h(i10);
        if (!h10.b() && (e0(str) instanceof kotlinx.serialization.json.s)) {
            return true;
        }
        if (kotlin.jvm.internal.r.b(h10.d(), j.b.f42177a)) {
            kotlinx.serialization.json.h e02 = e0(str);
            String str2 = null;
            if (e02 instanceof kotlinx.serialization.json.x) {
                xVar = (kotlinx.serialization.json.x) e02;
            } else {
                xVar = null;
            }
            if (xVar != null) {
                str2 = kotlinx.serialization.json.j.f(xVar);
            }
            if (str2 != null && z.d(h10, d10, str2) == -3) {
                return true;
            }
        }
        return false;
    }

    @Override // fl.c
    public int E(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        while (this.f44576i < descriptor.e()) {
            int i10 = this.f44576i;
            this.f44576i = i10 + 1;
            String V = V(descriptor, i10);
            int i11 = this.f44576i - 1;
            this.f44577j = false;
            if (s0().containsKey(V) || u0(descriptor, i11)) {
                if (!this.f44561e.d() || !v0(descriptor, i11, V)) {
                    return i11;
                }
            }
        }
        return -1;
    }

    @Override // gl.f1
    protected String a0(el.f desc, int i10) {
        Object obj;
        boolean z10;
        kotlin.jvm.internal.r.g(desc, "desc");
        String f10 = desc.f(i10);
        if (!this.f44561e.j()) {
            return f10;
        }
        if (s0().keySet().contains(f10)) {
            return f10;
        }
        Map map = (Map) kotlinx.serialization.json.z.a(d()).b(desc, z.c(), new a(desc));
        Iterator<T> it2 = s0().keySet().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                Integer num = (Integer) map.get((String) obj);
                if (num != null && num.intValue() == i10) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        String str = (String) obj;
        if (str != null) {
            return str;
        }
        return f10;
    }

    @Override // hl.c, fl.c
    public void b(el.f descriptor) {
        Set set;
        Set<String> h10;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (!this.f44561e.g() && !(descriptor.d() instanceof el.d)) {
            if (!this.f44561e.j()) {
                h10 = gl.s0.a(descriptor);
            } else {
                Set<String> a10 = gl.s0.a(descriptor);
                Map map = (Map) kotlinx.serialization.json.z.a(d()).a(descriptor, z.c());
                if (map != null) {
                    set = map.keySet();
                } else {
                    set = null;
                }
                if (set == null) {
                    set = yj.r0.d();
                }
                h10 = yj.s0.h(a10, set);
            }
            for (String str : s0().keySet()) {
                if (!h10.contains(str) && !kotlin.jvm.internal.r.b(str, this.f44574g)) {
                    throw y.g(str, s0().toString());
                }
            }
        }
    }

    @Override // hl.c, fl.e
    public fl.c c(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        if (descriptor == this.f44575h) {
            return this;
        }
        return super.c(descriptor);
    }

    @Override // hl.c
    protected kotlinx.serialization.json.h e0(String tag) {
        Object h10;
        kotlin.jvm.internal.r.g(tag, "tag");
        h10 = yj.m0.h(s0(), tag);
        return (kotlinx.serialization.json.h) h10;
    }

    @Override // hl.c
    /* renamed from: w0 */
    public kotlinx.serialization.json.u s0() {
        return this.f44573f;
    }

    @Override // hl.c, gl.g2, fl.e
    public boolean z() {
        if (!this.f44577j && super.z()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(kotlinx.serialization.json.a json, kotlinx.serialization.json.u value, String str, el.f fVar) {
        super(json, value, null);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(value, "value");
        this.f44573f = value;
        this.f44574g = str;
        this.f44575h = fVar;
    }
}
