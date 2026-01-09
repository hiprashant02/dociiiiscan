package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VppToken extends Entity {
    @a
    @c(alternate = {"AppleId"}, value = "appleId")

    /* renamed from: d  reason: collision with root package name */
    public String f38586d;
    @a
    @c(alternate = {"AutomaticallyUpdateApps"}, value = "automaticallyUpdateApps")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38587e;
    @a
    @c(alternate = {"CountryOrRegion"}, value = "countryOrRegion")

    /* renamed from: f  reason: collision with root package name */
    public String f38588f;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f38589g;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f38590h;
    @a
    @c(alternate = {"LastSyncDateTime"}, value = "lastSyncDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f38591i;
    @a
    @c(alternate = {"LastSyncStatus"}, value = "lastSyncStatus")

    /* renamed from: j  reason: collision with root package name */
    public VppTokenSyncStatus f38592j;
    @a
    @c(alternate = {"OrganizationName"}, value = "organizationName")

    /* renamed from: k  reason: collision with root package name */
    public String f38593k;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: l  reason: collision with root package name */
    public VppTokenState f38594l;
    @a
    @c(alternate = {"Token"}, value = "token")

    /* renamed from: m  reason: collision with root package name */
    public String f38595m;
    @a
    @c(alternate = {"VppTokenAccountType"}, value = "vppTokenAccountType")

    /* renamed from: n  reason: collision with root package name */
    public VppTokenAccountType f38596n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
