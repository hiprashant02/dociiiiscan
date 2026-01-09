package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingSchedulingPolicy implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31846a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31847b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowStaffSelection"}, value = "allowStaffSelection")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31848c;
    @a
    @c(alternate = {"MaximumAdvance"}, value = "maximumAdvance")

    /* renamed from: d  reason: collision with root package name */
    public Duration f31849d;
    @a
    @c(alternate = {"MinimumLeadTime"}, value = "minimumLeadTime")

    /* renamed from: e  reason: collision with root package name */
    public Duration f31850e;
    @a
    @c(alternate = {"SendConfirmationsToOwner"}, value = "sendConfirmationsToOwner")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31851f;
    @a
    @c(alternate = {"TimeSlotInterval"}, value = "timeSlotInterval")

    /* renamed from: g  reason: collision with root package name */
    public Duration f31852g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31847b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
