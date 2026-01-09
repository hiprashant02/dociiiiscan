package yc;

import java.util.List;
/* compiled from: AutoValue_HeartBeatResult.java */
/* loaded from: classes2.dex */
final class a extends o {

    /* renamed from: a  reason: collision with root package name */
    private final String f55185a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f55186b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, List<String> list) {
        if (str != null) {
            this.f55185a = str;
            if (list != null) {
                this.f55186b = list;
                return;
            }
            throw new NullPointerException("Null usedDates");
        }
        throw new NullPointerException("Null userAgent");
    }

    @Override // yc.o
    public List<String> b() {
        return this.f55186b;
    }

    @Override // yc.o
    public String c() {
        return this.f55185a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f55185a.equals(oVar.c()) && this.f55186b.equals(oVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f55185a.hashCode() ^ 1000003) * 1000003) ^ this.f55186b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f55185a + ", usedDates=" + this.f55186b + "}";
    }
}
