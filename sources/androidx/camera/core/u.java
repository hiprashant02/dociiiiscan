package androidx.camera.core;

import androidx.camera.core.impl.CameraInternal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
/* compiled from: CameraSelector.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: c  reason: collision with root package name */
    public static final u f3369c = new a().b(0).a();

    /* renamed from: d  reason: collision with root package name */
    public static final u f3370d = new a().b(1).a();

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashSet<r> f3371a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3372b;

    /* compiled from: CameraSelector.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final LinkedHashSet<r> f3373a = new LinkedHashSet<>();

        /* renamed from: b  reason: collision with root package name */
        private String f3374b;

        public u a() {
            return new u(this.f3373a, this.f3374b);
        }

        public a b(int i10) {
            boolean z10;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "The specified lens facing is invalid.");
            this.f3373a.add(new androidx.camera.core.impl.a1(i10));
            return this;
        }
    }

    u(LinkedHashSet<r> linkedHashSet, String str) {
        this.f3371a = linkedHashSet;
        this.f3372b = str;
    }

    public LinkedHashSet<CameraInternal> a(LinkedHashSet<CameraInternal> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<CameraInternal> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().c());
        }
        List<s> b10 = b(arrayList);
        LinkedHashSet<CameraInternal> linkedHashSet2 = new LinkedHashSet<>();
        Iterator<CameraInternal> it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            CameraInternal next = it3.next();
            if (b10.contains(next.c())) {
                linkedHashSet2.add(next);
            }
        }
        return linkedHashSet2;
    }

    public List<s> b(List<s> list) {
        List<s> arrayList = new ArrayList<>(list);
        Iterator<r> it2 = this.f3371a.iterator();
        while (it2.hasNext()) {
            arrayList = it2.next().filter(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<r> c() {
        return this.f3371a;
    }

    public Integer d() {
        Iterator<r> it2 = this.f3371a.iterator();
        Integer num = null;
        while (it2.hasNext()) {
            r next = it2.next();
            if (next instanceof androidx.camera.core.impl.a1) {
                Integer valueOf = Integer.valueOf(((androidx.camera.core.impl.a1) next).a());
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public CameraInternal e(LinkedHashSet<CameraInternal> linkedHashSet) {
        Iterator<CameraInternal> it2 = a(linkedHashSet).iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
