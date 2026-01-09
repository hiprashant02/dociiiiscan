package qe;

import java.util.ArrayList;
import java.util.List;
/* compiled from: ExpandedRow.java */
/* loaded from: classes2.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f51075a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51076b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f51077c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(List<b> list, int i10, boolean z10) {
        this.f51075a = new ArrayList(list);
        this.f51076b = i10;
        this.f51077c = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<b> a() {
        return this.f51075a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f51076b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(List<b> list) {
        return this.f51075a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f51075a.equals(cVar.a()) || this.f51077c != cVar.f51077c) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f51075a.hashCode() ^ Boolean.valueOf(this.f51077c).hashCode();
    }

    public String toString() {
        return "{ " + this.f51075a + " }";
    }
}
