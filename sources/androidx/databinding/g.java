package androidx.databinding;

import java.lang.ref.WeakReference;
/* compiled from: WeakListener.java */
/* loaded from: classes.dex */
class g<T> extends WeakReference<ViewDataBinding> {

    /* renamed from: a  reason: collision with root package name */
    private T f5100a;

    public boolean a() {
        if (this.f5100a == null) {
            this.f5100a = null;
            return false;
        }
        throw null;
    }
}
