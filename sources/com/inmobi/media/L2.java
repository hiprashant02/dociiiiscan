package com.inmobi.media;

import android.content.ContentValues;
/* loaded from: classes4.dex */
public final class L2 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public static final L2 f21640a = new L2();

    public L2() {
        super(1);
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        kotlin.jvm.internal.r.g(contentValues, "contentValues");
        if (contentValues.getAsString("config_value") != null) {
            return contentValues.getAsLong("update_ts");
        }
        return null;
    }
}
