package com.microsoft.graph.termstore.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LocalizedLabel implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f40116a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f40117b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f40118c;
    @a
    @c(alternate = {"LanguageTag"}, value = "languageTag")

    /* renamed from: d  reason: collision with root package name */
    public String f40119d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f40120e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f40117b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
