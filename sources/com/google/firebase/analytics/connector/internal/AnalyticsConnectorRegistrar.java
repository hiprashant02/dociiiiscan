package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import hc.q;
import id.h;
import java.util.Arrays;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-api@@21.1.1 */
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @KeepForSdk
    public List<hc.c<?>> getComponents() {
        return Arrays.asList(hc.c.e(bc.a.class).b(q.k(com.google.firebase.e.class)).b(q.k(Context.class)).b(q.k(pc.d.class)).f(a.f18450a).e().d(), h.b("fire-analytics", "21.1.1"));
    }
}
