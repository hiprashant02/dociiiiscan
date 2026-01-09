package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Certification implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32088a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32089b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CertificationDetailsUrl"}, value = "certificationDetailsUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f32090c;
    @a
    @c(alternate = {"CertificationExpirationDateTime"}, value = "certificationExpirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32091d;
    @a
    @c(alternate = {"IsCertifiedByMicrosoft"}, value = "isCertifiedByMicrosoft")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32092e;
    @a
    @c(alternate = {"IsPublisherAttested"}, value = "isPublisherAttested")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32093f;
    @a
    @c(alternate = {"LastCertificationDateTime"}, value = "lastCertificationDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32094g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32089b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
