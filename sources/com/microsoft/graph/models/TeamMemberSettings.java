package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamMemberSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37565a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37566b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowAddRemoveApps"}, value = "allowAddRemoveApps")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f37567c;
    @a
    @c(alternate = {"AllowCreatePrivateChannels"}, value = "allowCreatePrivateChannels")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37568d;
    @a
    @c(alternate = {"AllowCreateUpdateChannels"}, value = "allowCreateUpdateChannels")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37569e;
    @a
    @c(alternate = {"AllowCreateUpdateRemoveConnectors"}, value = "allowCreateUpdateRemoveConnectors")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37570f;
    @a
    @c(alternate = {"AllowCreateUpdateRemoveTabs"}, value = "allowCreateUpdateRemoveTabs")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37571g;
    @a
    @c(alternate = {"AllowDeleteChannels"}, value = "allowDeleteChannels")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f37572h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37566b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
