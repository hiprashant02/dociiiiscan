package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SasTokenEvidence extends AlertEvidence {
    @a
    @c(alternate = {"AllowedIpAddresses"}, value = "allowedIpAddresses")

    /* renamed from: j  reason: collision with root package name */
    public String f39904j;
    @a
    @c(alternate = {"AllowedResourceTypes"}, value = "allowedResourceTypes")

    /* renamed from: k  reason: collision with root package name */
    public List<String> f39905k;
    @a
    @c(alternate = {"AllowedServices"}, value = "allowedServices")

    /* renamed from: l  reason: collision with root package name */
    public List<String> f39906l;
    @a
    @c(alternate = {"ExpiryDateTime"}, value = "expiryDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f39907m;
    @a
    @c(alternate = {"Permissions"}, value = "permissions")

    /* renamed from: n  reason: collision with root package name */
    public List<String> f39908n;
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: o  reason: collision with root package name */
    public String f39909o;
    @a
    @c(alternate = {"SignatureHash"}, value = "signatureHash")

    /* renamed from: p  reason: collision with root package name */
    public String f39910p;
    @a
    @c(alternate = {"SignedWith"}, value = "signedWith")

    /* renamed from: q  reason: collision with root package name */
    public String f39911q;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: r  reason: collision with root package name */
    public OffsetDateTime f39912r;
    @a
    @c(alternate = {"StorageResource"}, value = "storageResource")

    /* renamed from: s  reason: collision with root package name */
    public AzureResourceEvidence f39913s;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
