package com.inmobi.media;

import com.inmobi.media.Sc;
/* loaded from: classes4.dex */
public final class Sc implements InterfaceC0890g1 {
    public static final void b(boolean z10) {
        if (z10) {
            Tc.a(Tc.f21981a);
        } else {
            Tc.a();
        }
    }

    public final void a(final boolean z10) {
        Kb.a(z10);
        Kb.a(new Runnable() { // from class: af.h3
            @Override // java.lang.Runnable
            public final void run() {
                Sc.b(z10);
            }
        });
    }
}
