package uc;

import com.google.firebase.firestore.model.t;
import com.google.firestore.v1.Value;
import java.util.List;
/* compiled from: MutationResult.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final t f53631a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Value> f53632b;

    public i(t tVar, List<Value> list) {
        this.f53631a = (t) xc.n.b(tVar);
        this.f53632b = list;
    }

    public List<Value> a() {
        return this.f53632b;
    }

    public t b() {
        return this.f53631a;
    }
}
