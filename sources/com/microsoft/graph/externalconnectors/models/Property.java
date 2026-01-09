package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Property implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30522a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30523b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Aliases"}, value = "aliases")

    /* renamed from: c  reason: collision with root package name */
    public List<String> f30524c;
    @a
    @c(alternate = {"IsQueryable"}, value = "isQueryable")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f30525d;
    @a
    @c(alternate = {"IsRefinable"}, value = "isRefinable")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30526e;
    @a
    @c(alternate = {"IsRetrievable"}, value = "isRetrievable")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f30527f;
    @a
    @c(alternate = {"IsSearchable"}, value = "isSearchable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f30528g;
    @a
    @c(alternate = {"Labels"}, value = "labels")

    /* renamed from: h  reason: collision with root package name */
    public List<Label> f30529h;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: i  reason: collision with root package name */
    public String f30530i;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: j  reason: collision with root package name */
    public PropertyType f30531j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30523b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
