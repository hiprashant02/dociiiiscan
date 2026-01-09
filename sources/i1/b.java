package i1;

import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import kotlin.jvm.internal.r;
/* compiled from: InitializerViewModelFactory.kt */
/* loaded from: classes.dex */
public final class b implements j0.b {

    /* renamed from: b  reason: collision with root package name */
    private final e<?>[] f44738b;

    public b(e<?>... initializers) {
        r.g(initializers, "initializers");
        this.f44738b = initializers;
    }

    @Override // androidx.lifecycle.j0.b
    public <T extends i0> T a(Class<T> modelClass, a extras) {
        e<?>[] eVarArr;
        r.g(modelClass, "modelClass");
        r.g(extras, "extras");
        T t10 = null;
        for (e<?> eVar : this.f44738b) {
            if (r.b(eVar.a(), modelClass)) {
                Object invoke = eVar.b().invoke(extras);
                if (invoke instanceof i0) {
                    t10 = (T) invoke;
                } else {
                    t10 = null;
                }
            }
        }
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
