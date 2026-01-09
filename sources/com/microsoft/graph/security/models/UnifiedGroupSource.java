package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.models.Group;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedGroupSource extends DataSource {
    @a
    @c(alternate = {"IncludedSources"}, value = "includedSources")

    /* renamed from: h  reason: collision with root package name */
    public EnumSet<SourceType> f39999h;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: i  reason: collision with root package name */
    public Group f40000i;

    @Override // com.microsoft.graph.security.models.DataSource, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
