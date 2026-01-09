package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RecordingInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36302a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36303b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Initiator"}, value = "initiator")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f36304c;
    @a
    @c(alternate = {"RecordingStatus"}, value = "recordingStatus")

    /* renamed from: d  reason: collision with root package name */
    public RecordingStatus f36305d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36303b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
