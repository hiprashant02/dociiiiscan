package com.ironsource;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class aa implements nf {

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23277a;

        static {
            int[] iArr = new int[w9.values().length];
            try {
                iArr[w9.IADS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w9.UADS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w9.SHARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w9.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f23277a = iArr;
        }
    }

    @Override // com.ironsource.nf
    public ca a(Context context, w9 source) {
        z9 z9Var;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(source, "source");
        int i10 = a.f23277a[source.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                z9Var = new z9(context, ba.f23707c);
            } else {
                z9Var = new z9(context, ba.f23705a);
            }
        } else {
            z9Var = new z9(context, ba.f23706b);
        }
        return z9Var;
    }
}
