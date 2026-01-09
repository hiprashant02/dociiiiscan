package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.c0;
import kotlin.jvm.internal.r;
/* compiled from: FullscreenAdInternal.kt */
/* loaded from: classes5.dex */
public abstract class f extends AdInternal {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context);
        r.g(context, "context");
    }

    @Override // com.vungle.ads.internal.AdInternal
    public c0 getAdSizeForAdRequest() {
        return null;
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdSize(c0 c0Var) {
        return true;
    }
}
