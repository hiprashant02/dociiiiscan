package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PasswordCredentialConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35555a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35556b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"MaxLifetime"}, value = "maxLifetime")

    /* renamed from: c  reason: collision with root package name */
    public Duration f35557c;
    @a
    @c(alternate = {"RestrictForAppsCreatedAfterDateTime"}, value = "restrictForAppsCreatedAfterDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35558d;
    @a
    @c(alternate = {"RestrictionType"}, value = "restrictionType")

    /* renamed from: e  reason: collision with root package name */
    public AppCredentialRestrictionType f35559e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35556b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
