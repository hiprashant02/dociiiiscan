package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AlertHistoryState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31159a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31160b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: c  reason: collision with root package name */
    public String f31161c;
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: d  reason: collision with root package name */
    public String f31162d;
    @a
    @c(alternate = {"Comments"}, value = "comments")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31163e;
    @a
    @c(alternate = {"Feedback"}, value = "feedback")

    /* renamed from: f  reason: collision with root package name */
    public AlertFeedback f31164f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public AlertStatus f31165g;
    @a
    @c(alternate = {"UpdatedDateTime"}, value = "updatedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31166h;
    @a
    @c(alternate = {"User"}, value = BoxUser.TYPE)

    /* renamed from: i  reason: collision with root package name */
    public String f31167i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31160b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
