package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SecureScoreControlStateUpdate implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36794a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36795b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: c  reason: collision with root package name */
    public String f36796c;
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: d  reason: collision with root package name */
    public String f36797d;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: e  reason: collision with root package name */
    public String f36798e;
    @a
    @c(alternate = {"UpdatedBy"}, value = "updatedBy")

    /* renamed from: f  reason: collision with root package name */
    public String f36799f;
    @a
    @c(alternate = {"UpdatedDateTime"}, value = "updatedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f36800g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36795b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
