package androidx.databinding;

import android.view.View;
/* compiled from: DataBindingUtil.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static d f5098a = new DataBinderMapperImpl();

    /* renamed from: b  reason: collision with root package name */
    private static e f5099b = null;

    public static <T extends ViewDataBinding> T a(View view) {
        return (T) b(view, f5099b);
    }

    public static <T extends ViewDataBinding> T b(View view, e eVar) {
        T t10 = (T) c(view);
        if (t10 != null) {
            return t10;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            int c10 = f5098a.c((String) tag);
            if (c10 != 0) {
                return (T) f5098a.b(eVar, view, c10);
            }
            throw new IllegalArgumentException("View is not a binding layout. Tag: " + tag);
        }
        throw new IllegalArgumentException("View is not a binding layout");
    }

    public static <T extends ViewDataBinding> T c(View view) {
        return (T) ViewDataBinding.j(view);
    }
}
