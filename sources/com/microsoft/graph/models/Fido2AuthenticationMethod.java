package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Fido2AuthenticationMethod extends AuthenticationMethod {
    @a
    @c(alternate = {"AaGuid"}, value = "aaGuid")

    /* renamed from: d  reason: collision with root package name */
    public String f33773d;
    @a
    @c(alternate = {"AttestationCertificates"}, value = "attestationCertificates")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f33774e;
    @a
    @c(alternate = {"AttestationLevel"}, value = "attestationLevel")

    /* renamed from: f  reason: collision with root package name */
    public AttestationLevel f33775f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f33776g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f33777h;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: i  reason: collision with root package name */
    public String f33778i;

    @Override // com.microsoft.graph.models.AuthenticationMethod, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
