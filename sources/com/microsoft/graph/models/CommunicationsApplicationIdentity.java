package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CommunicationsApplicationIdentity extends Identity {
    @a
    @c(alternate = {"ApplicationType"}, value = "applicationType")

    /* renamed from: e  reason: collision with root package name */
    public String f32336e;
    @a
    @c(alternate = {"Hidden"}, value = "hidden")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32337f;

    @Override // com.microsoft.graph.models.Identity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
