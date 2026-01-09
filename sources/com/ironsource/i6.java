package com.ironsource;

import com.ironsource.o2;
/* loaded from: classes4.dex */
public final class i6 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final o2 b(u6 u6Var) {
        o2.a aVar;
        if (u6Var.d().e()) {
            aVar = o2.a.MANUAL_WITH_LOAD_ON_SHOW;
        } else {
            aVar = o2.a.MANUAL_WITH_AUTOMATIC_RELOAD;
        }
        return new o2(aVar, u6Var.d().j(), u6Var.d().b(), u6Var.h() * 1000);
    }
}
