package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessGuestsOrExternalUsers implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32411a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32412b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExternalTenants"}, value = "externalTenants")

    /* renamed from: c  reason: collision with root package name */
    public ConditionalAccessExternalTenants f32413c;
    @a
    @c(alternate = {"GuestOrExternalUserTypes"}, value = "guestOrExternalUserTypes")

    /* renamed from: d  reason: collision with root package name */
    public EnumSet<ConditionalAccessGuestOrExternalUserTypes> f32414d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32412b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
