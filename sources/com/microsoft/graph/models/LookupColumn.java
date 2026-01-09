package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LookupColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34563a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34564b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowMultipleValues"}, value = "allowMultipleValues")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34565c;
    @a
    @c(alternate = {"AllowUnlimitedLength"}, value = "allowUnlimitedLength")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34566d;
    @a
    @c(alternate = {"ColumnName"}, value = "columnName")

    /* renamed from: e  reason: collision with root package name */
    public String f34567e;
    @a
    @c(alternate = {"ListId"}, value = "listId")

    /* renamed from: f  reason: collision with root package name */
    public String f34568f;
    @a
    @c(alternate = {"PrimaryLookupColumnId"}, value = "primaryLookupColumnId")

    /* renamed from: g  reason: collision with root package name */
    public String f34569g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34564b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
