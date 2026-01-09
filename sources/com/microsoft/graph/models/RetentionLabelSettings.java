package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.security.models.BehaviorDuringRetentionPeriod;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RetentionLabelSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36493a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36494b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BehaviorDuringRetentionPeriod"}, value = "behaviorDuringRetentionPeriod")

    /* renamed from: c  reason: collision with root package name */
    public BehaviorDuringRetentionPeriod f36495c;
    @a
    @c(alternate = {"IsContentUpdateAllowed"}, value = "isContentUpdateAllowed")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36496d;
    @a
    @c(alternate = {"IsDeleteAllowed"}, value = "isDeleteAllowed")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36497e;
    @a
    @c(alternate = {"IsLabelUpdateAllowed"}, value = "isLabelUpdateAllowed")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f36498f;
    @a
    @c(alternate = {"IsMetadataUpdateAllowed"}, value = "isMetadataUpdateAllowed")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f36499g;
    @a
    @c(alternate = {"IsRecordLocked"}, value = "isRecordLocked")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f36500h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36494b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
