package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.Arrays;
import java.util.List;
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(hc.d dVar) {
        return new FirebaseMessaging((com.google.firebase.e) dVar.a(com.google.firebase.e.class), (zc.a) dVar.a(zc.a.class), dVar.f(id.i.class), dVar.f(HeartBeatInfo.class), (bd.e) dVar.a(bd.e.class), (ga.f) dVar.a(ga.f.class), (pc.d) dVar.a(pc.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<hc.c<?>> getComponents() {
        return Arrays.asList(hc.c.e(FirebaseMessaging.class).b(hc.q.k(com.google.firebase.e.class)).b(hc.q.h(zc.a.class)).b(hc.q.i(id.i.class)).b(hc.q.i(HeartBeatInfo.class)).b(hc.q.h(ga.f.class)).b(hc.q.k(bd.e.class)).b(hc.q.k(pc.d.class)).f(new z()).c().d(), id.h.b("fire-fcm", "23.0.8"));
    }
}
