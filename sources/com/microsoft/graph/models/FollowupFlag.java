package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FollowupFlag implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33852a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33853b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: c  reason: collision with root package name */
    public DateTimeTimeZone f33854c;
    @a
    @c(alternate = {"DueDateTime"}, value = "dueDateTime")

    /* renamed from: d  reason: collision with root package name */
    public DateTimeTimeZone f33855d;
    @a
    @c(alternate = {"FlagStatus"}, value = "flagStatus")

    /* renamed from: e  reason: collision with root package name */
    public FollowupFlagStatus f33856e;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: f  reason: collision with root package name */
    public DateTimeTimeZone f33857f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33853b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
