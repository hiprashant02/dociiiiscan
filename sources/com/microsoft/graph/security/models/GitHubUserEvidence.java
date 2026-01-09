package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class GitHubUserEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: j  reason: collision with root package name */
    public String f39611j;
    @a
    @c(alternate = {"Login"}, value = "login")

    /* renamed from: k  reason: collision with root package name */
    public String f39612k;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: l  reason: collision with root package name */
    public String f39613l;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: m  reason: collision with root package name */
    public String f39614m;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: n  reason: collision with root package name */
    public String f39615n;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
