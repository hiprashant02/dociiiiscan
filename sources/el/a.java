package el;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.r;
/* compiled from: SerialDescriptors.kt */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f42134a;

    /* renamed from: b  reason: collision with root package name */
    private List<? extends Annotation> f42135b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f42136c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<String> f42137d;

    /* renamed from: e  reason: collision with root package name */
    private final List<f> f42138e;

    /* renamed from: f  reason: collision with root package name */
    private final List<List<Annotation>> f42139f;

    /* renamed from: g  reason: collision with root package name */
    private final List<Boolean> f42140g;

    public a(String serialName) {
        List<? extends Annotation> j10;
        r.g(serialName, "serialName");
        this.f42134a = serialName;
        j10 = yj.r.j();
        this.f42135b = j10;
        this.f42136c = new ArrayList();
        this.f42137d = new HashSet();
        this.f42138e = new ArrayList();
        this.f42139f = new ArrayList();
        this.f42140g = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(a aVar, String str, f fVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = yj.r.j();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.a(str, fVar, list, z10);
    }

    public final void a(String elementName, f descriptor, List<? extends Annotation> annotations, boolean z10) {
        r.g(elementName, "elementName");
        r.g(descriptor, "descriptor");
        r.g(annotations, "annotations");
        if (this.f42137d.add(elementName)) {
            this.f42136c.add(elementName);
            this.f42138e.add(descriptor);
            this.f42139f.add(annotations);
            this.f42140g.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered").toString());
    }

    public final List<Annotation> c() {
        return this.f42135b;
    }

    public final List<List<Annotation>> d() {
        return this.f42139f;
    }

    public final List<f> e() {
        return this.f42138e;
    }

    public final List<String> f() {
        return this.f42136c;
    }

    public final List<Boolean> g() {
        return this.f42140g;
    }

    public final void h(List<? extends Annotation> list) {
        r.g(list, "<set-?>");
        this.f42135b = list;
    }
}
