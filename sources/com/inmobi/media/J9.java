package com.inmobi.media;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public abstract class J9 {
    public static final I9 a(byte b10) {
        if (b10 == 1) {
            return I9.f21573a;
        }
        if (b10 == 2) {
            return I9.f21575c;
        }
        if (b10 == 3) {
            return I9.f21574b;
        }
        if (b10 == 4) {
            return I9.f21576d;
        }
        return I9.f21573a;
    }

    public static final boolean b(I9 i92) {
        kotlin.jvm.internal.r.g(i92, "<this>");
        if (i92 != I9.f21574b && i92 != I9.f21576d) {
            return false;
        }
        return true;
    }

    public static final int a(I9 i92) {
        kotlin.jvm.internal.r.g(i92, "<this>");
        int ordinal = i92.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        return SubsamplingScaleImageView.ORIENTATION_270;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return SubsamplingScaleImageView.ORIENTATION_180;
            }
            return 90;
        }
        return 0;
    }
}
