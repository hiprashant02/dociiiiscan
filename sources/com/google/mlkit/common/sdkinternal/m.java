package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.UUID;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class m {
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final hc.c<?> f20213b = hc.c.e(m.class).b(hc.q.k(i.class)).b(hc.q.k(Context.class)).f(d0.f20172a).d();

    /* renamed from: a  reason: collision with root package name */
    protected final Context f20214a;

    public m(Context context) {
        this.f20214a = context;
    }

    @KeepForSdk
    public synchronized String a() {
        String string = e().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        e().edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }

    @KeepForSdk
    public synchronized long b(rd.b bVar) {
        return e().getLong(String.format("downloading_begin_time_%s", bVar.d()), 0L);
    }

    @KeepForSdk
    public synchronized long c(rd.b bVar) {
        return e().getLong(String.format("model_first_use_time_%s", bVar.d()), 0L);
    }

    @KeepForSdk
    public synchronized void d(rd.b bVar, long j10) {
        e().edit().putLong(String.format("model_first_use_time_%s", bVar.d()), j10).apply();
    }

    protected final SharedPreferences e() {
        return this.f20214a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
