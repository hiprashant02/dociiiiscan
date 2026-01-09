package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnlineMeetingRestricted implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35392a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35393b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContentSharingDisabled"}, value = "contentSharingDisabled")

    /* renamed from: c  reason: collision with root package name */
    public EnumSet<OnlineMeetingContentSharingDisabledReason> f35394c;
    @a
    @c(alternate = {"VideoDisabled"}, value = "videoDisabled")

    /* renamed from: d  reason: collision with root package name */
    public EnumSet<OnlineMeetingVideoDisabledReason> f35395d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35393b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
