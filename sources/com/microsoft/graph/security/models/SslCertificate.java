package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.security.requests.HostCollectionPage;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SslCertificate extends Artifact {
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39934d;
    @a
    @c(alternate = {"Fingerprint"}, value = "fingerprint")

    /* renamed from: e  reason: collision with root package name */
    public String f39935e;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f39936f;
    @a
    @c(alternate = {"IssueDateTime"}, value = "issueDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39937g;
    @a
    @c(alternate = {"Issuer"}, value = OpenIdProviderConfiguration.SerializedNames.ISSUER)

    /* renamed from: h  reason: collision with root package name */
    public SslCertificateEntity f39938h;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f39939i;
    @a
    @c(alternate = {"SerialNumber"}, value = "serialNumber")

    /* renamed from: j  reason: collision with root package name */
    public String f39940j;
    @a
    @c(alternate = {"Sha1"}, value = "sha1")

    /* renamed from: k  reason: collision with root package name */
    public String f39941k;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: l  reason: collision with root package name */
    public SslCertificateEntity f39942l;

    /* renamed from: m  reason: collision with root package name */
    public HostCollectionPage f39943m;

    @Override // com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("relatedHosts")) {
            this.f39943m = (HostCollectionPage) g0Var.b(kVar.s("relatedHosts"), HostCollectionPage.class);
        }
    }
}
