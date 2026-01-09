package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationFlowsPolicy extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f31645d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31646e;
    @a
    @c(alternate = {"SelfServiceSignUp"}, value = "selfServiceSignUp")

    /* renamed from: f  reason: collision with root package name */
    public SelfServiceSignUpAuthenticationFlowConfiguration f31647f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
