package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class i8 {

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24784a;

        static {
            int[] iArr = new int[n8.values().length];
            try {
                iArr[n8.Pacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n8.ShowCount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n8.Delivery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24784a = iArr;
        }
    }

    public final int a(n8 cappingType) {
        kotlin.jvm.internal.r.g(cappingType, "cappingType");
        int i10 = a.f24784a[cappingType.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                return 3001;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 3000;
    }
}
