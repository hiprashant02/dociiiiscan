package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationJobSubject implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37403a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37404b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Links"}, value = "links")

    /* renamed from: c  reason: collision with root package name */
    public SynchronizationLinkedObjects f37405c;
    @a
    @c(alternate = {"ObjectId"}, value = IronSourceConstants.EVENTS_OBJECT_ID)

    /* renamed from: d  reason: collision with root package name */
    public String f37406d;
    @a
    @c(alternate = {"ObjectTypeName"}, value = "objectTypeName")

    /* renamed from: e  reason: collision with root package name */
    public String f37407e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37404b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
