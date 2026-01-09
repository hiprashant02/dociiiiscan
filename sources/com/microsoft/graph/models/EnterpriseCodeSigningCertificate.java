package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EnterpriseCodeSigningCertificate extends Entity {
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: d  reason: collision with root package name */
    public byte[] f33674d;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33675e;
    @a
    @c(alternate = {"Issuer"}, value = OpenIdProviderConfiguration.SerializedNames.ISSUER)

    /* renamed from: f  reason: collision with root package name */
    public String f33676f;
    @a
    @c(alternate = {"IssuerName"}, value = "issuerName")

    /* renamed from: g  reason: collision with root package name */
    public String f33677g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public CertificateStatus f33678h;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: i  reason: collision with root package name */
    public String f33679i;
    @a
    @c(alternate = {"SubjectName"}, value = "subjectName")

    /* renamed from: j  reason: collision with root package name */
    public String f33680j;
    @a
    @c(alternate = {"UploadDateTime"}, value = "uploadDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f33681k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
