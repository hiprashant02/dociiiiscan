package wc;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.t;
import java.util.Map;
import java.util.Set;
/* compiled from: RemoteEvent.java */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private final t f54215a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, p> f54216b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<Integer> f54217c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<com.google.firebase.firestore.model.k, MutableDocument> f54218d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<com.google.firebase.firestore.model.k> f54219e;

    public l(t tVar, Map<Integer, p> map, Set<Integer> set, Map<com.google.firebase.firestore.model.k, MutableDocument> map2, Set<com.google.firebase.firestore.model.k> set2) {
        this.f54215a = tVar;
        this.f54216b = map;
        this.f54217c = set;
        this.f54218d = map2;
        this.f54219e = set2;
    }

    public Map<com.google.firebase.firestore.model.k, MutableDocument> a() {
        return this.f54218d;
    }

    public Set<com.google.firebase.firestore.model.k> b() {
        return this.f54219e;
    }

    public t c() {
        return this.f54215a;
    }

    public Map<Integer, p> d() {
        return this.f54216b;
    }

    public Set<Integer> e() {
        return this.f54217c;
    }

    public String toString() {
        return "RemoteEvent{snapshotVersion=" + this.f54215a + ", targetChanges=" + this.f54216b + ", targetMismatches=" + this.f54217c + ", documentUpdates=" + this.f54218d + ", resolvedLimboDocuments=" + this.f54219e + '}';
    }
}
