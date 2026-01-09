package com.ironsource;

import com.ironsource.o2;
/* loaded from: classes4.dex */
public final class vq {
    /* JADX INFO: Access modifiers changed from: private */
    public static final o2 b(zq zqVar, boolean z10) {
        o2.a aVar;
        if (z10) {
            aVar = o2.a.MANUAL;
        } else if (zqVar.k().e()) {
            aVar = o2.a.AUTOMATIC_LOAD_WHILE_SHOW;
        } else {
            aVar = o2.a.AUTOMATIC_LOAD_AFTER_CLOSE;
        }
        return new o2(aVar, zqVar.k().j(), zqVar.k().b(), -1L);
    }
}
