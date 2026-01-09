package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import hc.a0;
import hc.q;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
@Keep
/* loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ bd.e lambda$getComponents$0(hc.d dVar) {
        return new c((com.google.firebase.e) dVar.a(com.google.firebase.e.class), dVar.f(yc.h.class), (ExecutorService) dVar.h(a0.a(cc.a.class, ExecutorService.class)), FirebaseExecutors.b((Executor) dVar.h(a0.a(cc.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc.c<?>> getComponents() {
        return Arrays.asList(hc.c.e(bd.e.class).h(LIBRARY_NAME).b(q.k(com.google.firebase.e.class)).b(q.i(yc.h.class)).b(q.j(a0.a(cc.a.class, ExecutorService.class))).b(q.j(a0.a(cc.b.class, Executor.class))).f(new hc.g() { // from class: bd.f
            @Override // hc.g
            public final Object a(hc.d dVar) {
                e lambda$getComponents$0;
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(dVar);
                return lambda$getComponents$0;
            }
        }).d(), yc.g.a(), id.h.b(LIBRARY_NAME, "17.1.2"));
    }
}
