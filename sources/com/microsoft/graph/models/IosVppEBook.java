package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosVppEBook extends ManagedEBook {
    @a
    @c(alternate = {"AppleId"}, value = "appleId")

    /* renamed from: q  reason: collision with root package name */
    public String f34310q;
    @a
    @c(alternate = {"Genres"}, value = "genres")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f34311r;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: s  reason: collision with root package name */
    public String f34312s;
    @a
    @c(alternate = {"Seller"}, value = "seller")

    /* renamed from: t  reason: collision with root package name */
    public String f34313t;
    @a
    @c(alternate = {"TotalLicenseCount"}, value = "totalLicenseCount")

    /* renamed from: u  reason: collision with root package name */
    public Integer f34314u;
    @a
    @c(alternate = {"UsedLicenseCount"}, value = "usedLicenseCount")

    /* renamed from: v  reason: collision with root package name */
    public Integer f34315v;
    @a
    @c(alternate = {"VppOrganizationName"}, value = "vppOrganizationName")

    /* renamed from: w  reason: collision with root package name */
    public String f34316w;
    @a
    @c(alternate = {"VppTokenId"}, value = "vppTokenId")

    /* renamed from: x  reason: collision with root package name */
    public UUID f34317x;

    @Override // com.microsoft.graph.models.ManagedEBook, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
