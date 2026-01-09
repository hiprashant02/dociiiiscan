package uc;

import java.util.HashSet;
import java.util.Set;
/* compiled from: FieldMask.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    public static d f53615b = a(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    private final Set<com.google.firebase.firestore.model.p> f53616a;

    private d(Set<com.google.firebase.firestore.model.p> set) {
        this.f53616a = set;
    }

    public static d a(Set<com.google.firebase.firestore.model.p> set) {
        return new d(set);
    }

    public Set<com.google.firebase.firestore.model.p> b() {
        return this.f53616a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            return this.f53616a.equals(((d) obj).f53616a);
        }
        return false;
    }

    public int hashCode() {
        return this.f53616a.hashCode();
    }

    public String toString() {
        return "FieldMask{mask=" + this.f53616a.toString() + "}";
    }
}
