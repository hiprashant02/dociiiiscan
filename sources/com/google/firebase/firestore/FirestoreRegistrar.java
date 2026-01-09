package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import hc.q;
import java.util.Arrays;
import java.util.List;
@Keep
/* loaded from: classes2.dex */
public class FirestoreRegistrar implements ComponentRegistrar {
    public static /* synthetic */ i lambda$getComponents$0(hc.d dVar) {
        return new i((Context) dVar.a(Context.class), (com.google.firebase.e) dVar.a(com.google.firebase.e.class), dVar.i(gc.b.class), dVar.i(ec.b.class), new wc.b(dVar.f(id.i.class), dVar.f(HeartBeatInfo.class), (com.google.firebase.k) dVar.a(com.google.firebase.k.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<hc.c<?>> getComponents() {
        return Arrays.asList(hc.c.e(i.class).b(q.k(com.google.firebase.e.class)).b(q.k(Context.class)).b(q.i(HeartBeatInfo.class)).b(q.i(id.i.class)).b(q.a(gc.b.class)).b(q.a(ec.b.class)).b(q.h(com.google.firebase.k.class)).f(new j()).d(), id.h.b("fire-fst", "24.3.1"));
    }
}
