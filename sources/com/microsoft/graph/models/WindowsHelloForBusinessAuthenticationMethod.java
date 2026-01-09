package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsHelloForBusinessAuthenticationMethod extends AuthenticationMethod {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38901d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f38902e;
    @a
    @c(alternate = {"KeyStrength"}, value = "keyStrength")

    /* renamed from: f  reason: collision with root package name */
    public AuthenticationMethodKeyStrength f38903f;
    @a
    @c(alternate = {"Device"}, value = b9.h.G)

    /* renamed from: g  reason: collision with root package name */
    public Device f38904g;

    @Override // com.microsoft.graph.models.AuthenticationMethod, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
