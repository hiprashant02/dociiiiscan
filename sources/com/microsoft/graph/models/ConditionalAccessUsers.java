package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessUsers implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32456a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32457b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExcludeGroups"}, value = "excludeGroups")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f32458c;
    @a
    @c(alternate = {"ExcludeGuestsOrExternalUsers"}, value = "excludeGuestsOrExternalUsers")

    /* renamed from: d  reason: collision with root package name */
    public ConditionalAccessGuestsOrExternalUsers f32459d;
    @a
    @c(alternate = {"ExcludeRoles"}, value = "excludeRoles")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f32460e;
    @a
    @c(alternate = {"ExcludeUsers"}, value = "excludeUsers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f32461f;
    @a
    @c(alternate = {"IncludeGroups"}, value = "includeGroups")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f32462g;
    @a
    @c(alternate = {"IncludeGuestsOrExternalUsers"}, value = "includeGuestsOrExternalUsers")

    /* renamed from: h  reason: collision with root package name */
    public ConditionalAccessGuestsOrExternalUsers f32463h;
    @a
    @c(alternate = {"IncludeRoles"}, value = "includeRoles")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<String> f32464i;
    @a
    @c(alternate = {"IncludeUsers"}, value = "includeUsers")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<String> f32465j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32457b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
