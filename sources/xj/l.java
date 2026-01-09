package xj;

import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LazyJVM.kt */
/* loaded from: classes5.dex */
public class l {

    /* compiled from: LazyJVM.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54853a;

        static {
            int[] iArr = new int[LazyThreadSafetyMode.values().length];
            try {
                iArr[LazyThreadSafetyMode.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LazyThreadSafetyMode.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LazyThreadSafetyMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f54853a = iArr;
        }
    }

    public static <T> j<T> a(jk.a<? extends T> initializer) {
        kotlin.jvm.internal.r.g(initializer, "initializer");
        return new s(initializer, null, 2, null);
    }

    public static <T> j<T> b(LazyThreadSafetyMode mode, jk.a<? extends T> initializer) {
        kotlin.jvm.internal.r.g(mode, "mode");
        kotlin.jvm.internal.r.g(initializer, "initializer");
        int i10 = a.f54853a[mode.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return new f0(initializer);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new r(initializer);
        }
        return new s(initializer, null, 2, null);
    }
}
