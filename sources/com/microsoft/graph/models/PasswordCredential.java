package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PasswordCredential implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35546a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35547b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CustomKeyIdentifier"}, value = "customKeyIdentifier")

    /* renamed from: c  reason: collision with root package name */
    public byte[] f35548c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f35549d;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f35550e;
    @a
    @c(alternate = {"Hint"}, value = "hint")

    /* renamed from: f  reason: collision with root package name */
    public String f35551f;
    @a
    @c(alternate = {"KeyId"}, value = "keyId")

    /* renamed from: g  reason: collision with root package name */
    public UUID f35552g;
    @a
    @c(alternate = {"SecretText"}, value = "secretText")

    /* renamed from: h  reason: collision with root package name */
    public String f35553h;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f35554i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35547b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
