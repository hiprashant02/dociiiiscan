package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DriveRecipient implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33380a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33381b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Alias"}, value = "alias")

    /* renamed from: c  reason: collision with root package name */
    public String f33382c;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: d  reason: collision with root package name */
    public String f33383d;
    @a
    @c(alternate = {"ObjectId"}, value = IronSourceConstants.EVENTS_OBJECT_ID)

    /* renamed from: e  reason: collision with root package name */
    public String f33384e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33381b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
