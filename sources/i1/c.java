package i1;

import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jk.l;
import kotlin.jvm.internal.r;
/* compiled from: InitializerViewModelFactory.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<e<?>> f44739a = new ArrayList();

    public final <T extends i0> void a(pk.c<T> clazz, l<? super a, ? extends T> initializer) {
        r.g(clazz, "clazz");
        r.g(initializer, "initializer");
        this.f44739a.add(new e<>(ik.a.a(clazz), initializer));
    }

    public final j0.b b() {
        e[] eVarArr = (e[]) this.f44739a.toArray(new e[0]);
        return new b((e[]) Arrays.copyOf(eVarArr, eVarArr.length));
    }
}
