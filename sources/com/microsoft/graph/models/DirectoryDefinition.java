package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DirectoryDefinition extends Entity {
    @a
    @c(alternate = {"Discoverabilities"}, value = "discoverabilities")

    /* renamed from: d  reason: collision with root package name */
    public EnumSet<DirectoryDefinitionDiscoverabilities> f33266d;
    @a
    @c(alternate = {"DiscoveryDateTime"}, value = "discoveryDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33267e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f33268f;
    @a
    @c(alternate = {"Objects"}, value = "objects")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<ObjectDefinition> f33269g;
    @a
    @c(alternate = {"ReadOnly"}, value = "readOnly")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f33270h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public String f33271i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
