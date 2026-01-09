package com.inmobi.media;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
/* renamed from: com.inmobi.media.u3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1097u3 extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f23006a = 0;

    public C1097u3(Context context) {
        super(context, "com.im_10.8.3.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase db2) {
        kotlin.jvm.internal.r.g(db2, "db");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase db2, int i10, int i11) {
        kotlin.jvm.internal.r.g(db2, "db");
    }
}
