package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.e;
import hc.q;
import id.h;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public FirebaseCrashlytics buildCrashlytics(hc.d dVar) {
        return FirebaseCrashlytics.init((e) dVar.a(e.class), (bd.e) dVar.a(bd.e.class), dVar.i(CrashlyticsNativeComponent.class), dVar.i(bc.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc.c<?>> getComponents() {
        return Arrays.asList(hc.c.e(FirebaseCrashlytics.class).b(q.k(e.class)).b(q.k(bd.e.class)).b(q.a(CrashlyticsNativeComponent.class)).b(q.a(bc.a.class)).f(new d(this)).e().d(), h.b("fire-cls", BuildConfig.VERSION_NAME));
    }
}
