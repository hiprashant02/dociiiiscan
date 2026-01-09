package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailboxEvidence extends AlertEvidence {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: j  reason: collision with root package name */
    public String f39828j;
    @a
    @c(alternate = {"PrimaryAddress"}, value = "primaryAddress")

    /* renamed from: k  reason: collision with root package name */
    public String f39829k;
    @a
    @c(alternate = {"UserAccount"}, value = "userAccount")

    /* renamed from: l  reason: collision with root package name */
    public UserAccount f39830l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
