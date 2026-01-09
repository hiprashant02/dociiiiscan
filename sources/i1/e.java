package i1;

import androidx.lifecycle.i0;
import jk.l;
import kotlin.jvm.internal.r;
/* compiled from: InitializerViewModelFactory.kt */
/* loaded from: classes.dex */
public final class e<T extends i0> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f44740a;

    /* renamed from: b  reason: collision with root package name */
    private final l<a, T> f44741b;

    /* JADX WARN: Multi-variable type inference failed */
    public e(Class<T> clazz, l<? super a, ? extends T> initializer) {
        r.g(clazz, "clazz");
        r.g(initializer, "initializer");
        this.f44740a = clazz;
        this.f44741b = initializer;
    }

    public final Class<T> a() {
        return this.f44740a;
    }

    public final l<a, T> b() {
        return this.f44741b;
    }
}
