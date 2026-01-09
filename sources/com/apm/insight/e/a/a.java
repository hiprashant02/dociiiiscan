package com.apm.insight.e.a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.c;
import com.apm.insight.runtime.k;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.HashMap;
/* compiled from: AbsDAO.java */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final String f8905a;

    /* renamed from: b  reason: collision with root package name */
    private String f8906b = QRContract.Columns._ID;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(String str) {
        this.f8905a = str;
    }

    protected abstract ContentValues a(T t10);

    protected abstract HashMap<String, String> a();

    public final void a(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CREATE TABLE ");
            sb2.append(this.f8905a);
            sb2.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> a10 = a();
            for (String str : a10.keySet()) {
                sb2.append(str);
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                sb2.append(a10.get(str));
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
            sb2.delete(sb2.length() - 1, sb2.length());
            sb2.append(")");
            sQLiteDatabase.execSQL(sb2.toString());
        } catch (Throwable th2) {
            c.a();
            k.a(th2, "NPTH_CATCH");
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, T t10) {
        if (sQLiteDatabase == null || t10 == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.f8905a, null, a((a<T>) t10));
        } catch (Throwable th2) {
            com.apm.insight.a.b(th2);
        }
    }
}
