package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import ga.f;
import hc.c;
import hc.d;
import hc.q;
import ia.t;
import id.h;
import java.util.Arrays;
import java.util.List;
@Keep
/* loaded from: classes2.dex */
public class TransportRegistrar implements ComponentRegistrar {
    public static /* synthetic */ f lambda$getComponents$0(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.f16461h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(f.class).b(q.k(Context.class)).f(new jc.a()).d(), h.b("fire-transport", "18.1.6"));
    }
}
