package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* compiled from: MultiValueSet.java */
/* loaded from: classes.dex */
public abstract class f1<C> {

    /* renamed from: a  reason: collision with root package name */
    private Set<C> f2930a = new HashSet();

    public void a(List<C> list) {
        this.f2930a.addAll(list);
    }

    /* renamed from: b */
    public abstract f1<C> clone();

    public List<C> c() {
        return Collections.unmodifiableList(new ArrayList(this.f2930a));
    }
}
