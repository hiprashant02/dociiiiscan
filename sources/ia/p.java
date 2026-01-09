package ia;

import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransportFactoryImpl.java */
/* loaded from: classes2.dex */
public final class p implements ga.f {

    /* renamed from: a  reason: collision with root package name */
    private final Set<ga.b> f45122a;

    /* renamed from: b  reason: collision with root package name */
    private final o f45123b;

    /* renamed from: c  reason: collision with root package name */
    private final s f45124c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Set<ga.b> set, o oVar, s sVar) {
        this.f45122a = set;
        this.f45123b = oVar;
        this.f45124c = sVar;
    }

    @Override // ga.f
    public <T> ga.e<T> a(String str, Class<T> cls, ga.b bVar, ga.d<T, byte[]> dVar) {
        if (this.f45122a.contains(bVar)) {
            return new r(this.f45123b, str, bVar, dVar, this.f45124c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f45122a));
    }
}
