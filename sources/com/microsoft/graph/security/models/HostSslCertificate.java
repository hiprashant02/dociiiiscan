package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostSslCertificate extends Artifact {
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39691d;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39692e;
    @a
    @c(alternate = {"Ports"}, value = "ports")

    /* renamed from: f  reason: collision with root package name */
    public List<HostSslCertificatePort> f39693f;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: g  reason: collision with root package name */
    public Host f39694g;
    @a
    @c(alternate = {"SslCertificate"}, value = "sslCertificate")

    /* renamed from: h  reason: collision with root package name */
    public SslCertificate f39695h;

    @Override // com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
