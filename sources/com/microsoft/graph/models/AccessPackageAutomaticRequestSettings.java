package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAutomaticRequestSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30839a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30840b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"GracePeriodBeforeAccessRemoval"}, value = "gracePeriodBeforeAccessRemoval")

    /* renamed from: c  reason: collision with root package name */
    public Duration f30841c;
    @a
    @c(alternate = {"RemoveAccessWhenTargetLeavesAllowedTargets"}, value = "removeAccessWhenTargetLeavesAllowedTargets")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f30842d;
    @a
    @c(alternate = {"RequestAccessForAllowedTargets"}, value = "requestAccessForAllowedTargets")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30843e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30840b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
