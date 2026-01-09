package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.e;
import hc.a0;
import hc.d;
import hc.q;
import id.h;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import jd.l;
@Keep
/* loaded from: classes2.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    public static /* synthetic */ c lambda$getComponents$0(a0 a0Var, d dVar) {
        return new c((Context) dVar.a(Context.class), (ScheduledExecutorService) dVar.h(a0Var), (e) dVar.a(e.class), (bd.e) dVar.a(bd.e.class), ((com.google.firebase.abt.component.a) dVar.a(com.google.firebase.abt.component.a.class)).b("frc"), dVar.f(bc.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc.c<?>> getComponents() {
        a0 a10 = a0.a(cc.b.class, ScheduledExecutorService.class);
        return Arrays.asList(hc.c.e(c.class).h(LIBRARY_NAME).b(q.k(Context.class)).b(q.j(a10)).b(q.k(e.class)).b(q.k(bd.e.class)).b(q.k(com.google.firebase.abt.component.a.class)).b(q.i(bc.a.class)).f(new l(a10)).e().d(), h.b(LIBRARY_NAME, "21.4.0"));
    }
}
