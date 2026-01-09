package com.zendesk.service;

import aj.a;
import bj.f;
/* loaded from: classes5.dex */
public class ZendeskException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final a f41246a;

    @Override // java.lang.Throwable
    public String toString() {
        String reason;
        a aVar = this.f41246a;
        if (aVar == null) {
            reason = "null";
        } else {
            reason = aVar.getReason();
        }
        return String.format("ZendeskException{details=%s,errorResponse=%s,cause=%s}", super.toString(), reason, f.a(getCause()));
    }
}
