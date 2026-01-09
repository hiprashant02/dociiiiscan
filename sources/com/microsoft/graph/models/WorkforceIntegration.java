package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkforceIntegration extends ChangeTrackedEntity {
    @a
    @c(alternate = {"ApiVersion"}, value = b9.f23493r)

    /* renamed from: g  reason: collision with root package name */
    public Integer f39327g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f39328h;
    @a
    @c(alternate = {"Encryption"}, value = "encryption")

    /* renamed from: i  reason: collision with root package name */
    public WorkforceIntegrationEncryption f39329i;
    @a
    @c(alternate = {"IsActive"}, value = "isActive")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f39330j;
    @a
    @c(alternate = {"SupportedEntities"}, value = "supportedEntities")

    /* renamed from: k  reason: collision with root package name */
    public EnumSet<WorkforceIntegrationSupportedEntities> f39331k;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: l  reason: collision with root package name */
    public String f39332l;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
