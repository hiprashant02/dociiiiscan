package com.google.firebase.firestore.model;

import com.google.firestore.v1.Value;
import com.google.firestore.v1.i;
import com.google.protobuf.r1;
/* compiled from: ServerTimestamps.java */
/* loaded from: classes2.dex */
public final class s {
    public static r1 a(Value value) {
        return value.u().h("__local_write_time__").x();
    }

    public static Value b(Value value) {
        Value g10 = value.u().g("__previous_value__", null);
        if (c(g10)) {
            return b(g10);
        }
        return g10;
    }

    public static boolean c(Value value) {
        Value value2 = null;
        if (value != null) {
            value2 = value.u().g("__type__", null);
        }
        if (value2 != null && "server_timestamp".equals(value2.w())) {
            return true;
        }
        return false;
    }

    public static Value d(com.google.firebase.m mVar, Value value) {
        i.b d10 = com.google.firestore.v1.i.l().d("__type__", Value.z().o("server_timestamp").build()).d("__local_write_time__", Value.z().p(r1.newBuilder().setSeconds(mVar.f()).setNanos(mVar.e())).build());
        if (value != null) {
            d10.d("__previous_value__", value);
        }
        return Value.z().j(d10).build();
    }
}
