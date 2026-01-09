package uc;

import com.google.firebase.firestore.model.MutableDocument;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* compiled from: MutationBatch.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final int f53622a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.m f53623b;

    /* renamed from: c  reason: collision with root package name */
    private final List<f> f53624c;

    /* renamed from: d  reason: collision with root package name */
    private final List<f> f53625d;

    public g(int i10, com.google.firebase.m mVar, List<f> list, List<f> list2) {
        xc.b.d(!list2.isEmpty(), "Cannot create an empty mutation batch", new Object[0]);
        this.f53622a = i10;
        this.f53623b = mVar;
        this.f53624c = list;
        this.f53625d = list2;
    }

    public d a(MutableDocument mutableDocument, d dVar) {
        for (int i10 = 0; i10 < this.f53624c.size(); i10++) {
            f fVar = this.f53624c.get(i10);
            if (fVar.f().equals(mutableDocument.getKey())) {
                dVar = fVar.a(mutableDocument, dVar, this.f53623b);
            }
        }
        for (int i11 = 0; i11 < this.f53625d.size(); i11++) {
            f fVar2 = this.f53625d.get(i11);
            if (fVar2.f().equals(mutableDocument.getKey())) {
                dVar = fVar2.a(mutableDocument, dVar, this.f53623b);
            }
        }
        return dVar;
    }

    public void b(MutableDocument mutableDocument, h hVar) {
        boolean z10;
        int size = this.f53625d.size();
        List<i> e10 = hVar.e();
        if (e10.size() == size) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Mismatch between mutations length (%d) and results length (%d)", Integer.valueOf(size), Integer.valueOf(e10.size()));
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = this.f53625d.get(i10);
            if (fVar.f().equals(mutableDocument.getKey())) {
                fVar.b(mutableDocument, e10.get(i10));
            }
        }
    }

    public int c() {
        return this.f53622a;
    }

    public Set<com.google.firebase.firestore.model.k> d() {
        HashSet hashSet = new HashSet();
        for (f fVar : this.f53625d) {
            hashSet.add(fVar.f());
        }
        return hashSet;
    }

    public List<f> e() {
        return this.f53625d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f53622a == gVar.f53622a && this.f53623b.equals(gVar.f53623b) && this.f53624c.equals(gVar.f53624c) && this.f53625d.equals(gVar.f53625d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f53622a * 31) + this.f53623b.hashCode()) * 31) + this.f53624c.hashCode()) * 31) + this.f53625d.hashCode();
    }

    public String toString() {
        return "MutationBatch(batchId=" + this.f53622a + ", localWriteTime=" + this.f53623b + ", baseMutations=" + this.f53624c + ", mutations=" + this.f53625d + ')';
    }
}
