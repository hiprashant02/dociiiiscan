package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InvitedUserMessageInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34136a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34137b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CcRecipients"}, value = "ccRecipients")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<Recipient> f34138c;
    @a
    @c(alternate = {"CustomizedMessageBody"}, value = "customizedMessageBody")

    /* renamed from: d  reason: collision with root package name */
    public String f34139d;
    @a
    @c(alternate = {"MessageLanguage"}, value = "messageLanguage")

    /* renamed from: e  reason: collision with root package name */
    public String f34140e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34137b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
