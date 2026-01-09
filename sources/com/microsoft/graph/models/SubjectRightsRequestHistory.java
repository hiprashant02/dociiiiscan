package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SubjectRightsRequestHistory implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37340a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37341b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ChangedBy"}, value = "changedBy")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f37342c;
    @a
    @c(alternate = {"EventDateTime"}, value = "eventDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37343d;
    @a
    @c(alternate = {"Stage"}, value = b9.h.f23640q)

    /* renamed from: e  reason: collision with root package name */
    public SubjectRightsRequestStage f37344e;
    @a
    @c(alternate = {"StageStatus"}, value = "stageStatus")

    /* renamed from: f  reason: collision with root package name */
    public SubjectRightsRequestStageStatus f37345f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public String f37346g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37341b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
