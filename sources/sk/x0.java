package sk;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JobSupport.kt */
/* loaded from: classes5.dex */
public final class x0 implements j1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52605a;

    public x0(boolean z10) {
        this.f52605a = z10;
    }

    @Override // sk.j1
    public boolean d() {
        return this.f52605a;
    }

    @Override // sk.j1
    public a2 e() {
        return null;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        if (d()) {
            str = "Active";
        } else {
            str = "New";
        }
        sb2.append(str);
        sb2.append('}');
        return sb2.toString();
    }
}
