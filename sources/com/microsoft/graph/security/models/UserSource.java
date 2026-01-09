package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserSource extends DataSource {
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: h  reason: collision with root package name */
    public String f40011h;
    @a
    @c(alternate = {"IncludedSources"}, value = "includedSources")

    /* renamed from: i  reason: collision with root package name */
    public EnumSet<SourceType> f40012i;
    @a
    @c(alternate = {"SiteWebUrl"}, value = "siteWebUrl")

    /* renamed from: j  reason: collision with root package name */
    public String f40013j;

    @Override // com.microsoft.graph.security.models.DataSource, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
