package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.BitlockerRecoveryKeyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Bitlocker extends Entity {
    @a
    @c(alternate = {"RecoveryKeys"}, value = "recoveryKeys")

    /* renamed from: d  reason: collision with root package name */
    public BitlockerRecoveryKeyCollectionPage f31764d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("recoveryKeys")) {
            this.f31764d = (BitlockerRecoveryKeyCollectionPage) g0Var.b(kVar.s("recoveryKeys"), BitlockerRecoveryKeyCollectionPage.class);
        }
    }
}
