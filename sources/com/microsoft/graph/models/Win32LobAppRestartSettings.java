package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Win32LobAppRestartSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38664a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38665b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CountdownDisplayBeforeRestartInMinutes"}, value = "countdownDisplayBeforeRestartInMinutes")

    /* renamed from: c  reason: collision with root package name */
    public Integer f38666c;
    @a
    @c(alternate = {"GracePeriodInMinutes"}, value = "gracePeriodInMinutes")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38667d;
    @a
    @c(alternate = {"RestartNotificationSnoozeDurationInMinutes"}, value = "restartNotificationSnoozeDurationInMinutes")

    /* renamed from: e  reason: collision with root package name */
    public Integer f38668e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38665b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
