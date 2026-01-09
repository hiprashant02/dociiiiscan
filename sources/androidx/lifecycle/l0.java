package androidx.lifecycle;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: ViewModelStore.kt */
/* loaded from: classes.dex */
public class l0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, i0> f5758a = new LinkedHashMap();

    public final void a() {
        for (i0 i0Var : this.f5758a.values()) {
            i0Var.b();
        }
        this.f5758a.clear();
    }

    public final i0 b(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        return this.f5758a.get(key);
    }

    public final Set<String> c() {
        return new HashSet(this.f5758a.keySet());
    }

    public final void d(String key, i0 viewModel) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(viewModel, "viewModel");
        i0 put = this.f5758a.put(key, viewModel);
        if (put != null) {
            put.e();
        }
    }
}
