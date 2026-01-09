package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MeetingTimeSuggestionsResult implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34939a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34940b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EmptySuggestionsReason"}, value = "emptySuggestionsReason")

    /* renamed from: c  reason: collision with root package name */
    public String f34941c;
    @a
    @c(alternate = {"MeetingTimeSuggestions"}, value = "meetingTimeSuggestions")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<MeetingTimeSuggestion> f34942d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34940b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
