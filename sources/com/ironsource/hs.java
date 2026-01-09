package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
/* loaded from: classes4.dex */
public final class hs implements zh {
    @Override // com.ironsource.zh
    public void a(Context context, String key, int i10) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(key, "key");
        IronSourceUtils.saveIntToSharedPrefs(context, key, i10);
    }

    @Override // com.ironsource.zh
    public int b(Context context, String key, int i10) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(key, "key");
        return IronSourceUtils.getIntFromSharedPrefs(context, key, i10);
    }

    @Override // com.ironsource.zh
    public void a(Context context, String key, long j10) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(key, "key");
        IronSourceUtils.saveLongToSharedPrefs(context, key, j10);
    }

    @Override // com.ironsource.zh
    public long b(Context context, String key, long j10) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(key, "key");
        return IronSourceUtils.getLongFromSharedPrefs(context, key, j10);
    }
}
