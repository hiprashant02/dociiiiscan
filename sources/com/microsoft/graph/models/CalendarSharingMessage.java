package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CalendarSharingMessage extends Message {
    @a
    @c(alternate = {"CanAccept"}, value = "canAccept")
    public Boolean L;
    @a
    @c(alternate = {"SharingMessageAction"}, value = "sharingMessageAction")
    public CalendarSharingMessageAction M;
    @a
    @c(alternate = {"SharingMessageActions"}, value = "sharingMessageActions")
    public java.util.List<CalendarSharingMessageAction> N;
    @a
    @c(alternate = {"SuggestedCalendarName"}, value = "suggestedCalendarName")
    public String O;

    @Override // com.microsoft.graph.models.Message, com.microsoft.graph.models.OutlookItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
