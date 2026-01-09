package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DocumentSet implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33288a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33289b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowedContentTypes"}, value = "allowedContentTypes")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<ContentTypeInfo> f33290c;
    @a
    @c(alternate = {"DefaultContents"}, value = "defaultContents")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<DocumentSetContent> f33291d;
    @a
    @c(alternate = {"PropagateWelcomePageChanges"}, value = "propagateWelcomePageChanges")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33292e;
    @a
    @c(alternate = {"ShouldPrefixNameToFile"}, value = "shouldPrefixNameToFile")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33293f;
    @a
    @c(alternate = {"WelcomePageUrl"}, value = "welcomePageUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f33294g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33289b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
