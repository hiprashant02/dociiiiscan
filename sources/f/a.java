package f;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.r;
/* compiled from: ActivityResultContract.kt */
/* loaded from: classes.dex */
public abstract class a<I, O> {

    /* compiled from: ActivityResultContract.kt */
    /* renamed from: f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0525a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f42322a;

        public C0525a(T t10) {
            this.f42322a = t10;
        }

        public final T a() {
            return this.f42322a;
        }
    }

    public abstract Intent a(Context context, I i10);

    public C0525a<O> b(Context context, I i10) {
        r.g(context, "context");
        return null;
    }

    public abstract O c(int i10, Intent intent);
}
