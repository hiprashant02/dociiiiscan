package z0;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.v2;
import androidx.core.view.w2;
import androidx.customview.poolingcontainer.R$id;
import kotlin.jvm.internal.r;
/* compiled from: PoolingContainer.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f55492a = R$id.pooling_container_listener_holder_tag;

    /* renamed from: b  reason: collision with root package name */
    private static final int f55493b = R$id.is_pooling_container_tag;

    public static final void a(View view) {
        r.g(view, "<this>");
        for (View view2 : w2.a(view)) {
            c(view2).a();
        }
    }

    public static final void b(ViewGroup viewGroup) {
        r.g(viewGroup, "<this>");
        for (View view : v2.a(viewGroup)) {
            c(view).a();
        }
    }

    private static final c c(View view) {
        int i10 = f55492a;
        c cVar = (c) view.getTag(i10);
        if (cVar == null) {
            c cVar2 = new c();
            view.setTag(i10, cVar2);
            return cVar2;
        }
        return cVar;
    }

    public static final void d(View view, boolean z10) {
        r.g(view, "<this>");
        view.setTag(f55493b, Boolean.valueOf(z10));
    }
}
