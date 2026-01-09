package com.ironsource;

import java.util.Date;
/* loaded from: classes4.dex */
public class ib {

    /* renamed from: a  reason: collision with root package name */
    private long f24790a = new Date().getTime();

    public static long a(ib ibVar) {
        if (ibVar == null) {
            return 0L;
        }
        return new Date().getTime() - ibVar.f24790a;
    }
}
