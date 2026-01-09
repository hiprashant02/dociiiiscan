package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TemporaryAccessPassAuthenticationMethod extends AuthenticationMethod {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37719d;
    @a
    @c(alternate = {"IsUsable"}, value = "isUsable")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37720e;
    @a
    @c(alternate = {"IsUsableOnce"}, value = "isUsableOnce")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37721f;
    @a
    @c(alternate = {"LifetimeInMinutes"}, value = "lifetimeInMinutes")

    /* renamed from: g  reason: collision with root package name */
    public Integer f37722g;
    @a
    @c(alternate = {"MethodUsabilityReason"}, value = "methodUsabilityReason")

    /* renamed from: h  reason: collision with root package name */
    public String f37723h;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f37724i;
    @a
    @c(alternate = {"TemporaryAccessPass"}, value = "temporaryAccessPass")

    /* renamed from: j  reason: collision with root package name */
    public String f37725j;

    @Override // com.microsoft.graph.models.AuthenticationMethod, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
