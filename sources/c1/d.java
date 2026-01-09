package c1;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeDocumentFile.java */
/* loaded from: classes.dex */
public class d extends a {

    /* renamed from: b  reason: collision with root package name */
    private Context f7820b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f7821c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f7820b = context;
        this.f7821c = uri;
    }

    private static void n(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    private static Uri o(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // c1.a
    public a a(String str, String str2) {
        Uri o10 = o(this.f7820b, this.f7821c, str, str2);
        if (o10 != null) {
            return new d(this, this.f7820b, o10);
        }
        return null;
    }

    @Override // c1.a
    public boolean b() {
        try {
            return DocumentsContract.deleteDocument(this.f7820b.getContentResolver(), this.f7821c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // c1.a
    public boolean c() {
        return b.b(this.f7820b, this.f7821c);
    }

    @Override // c1.a
    public String g() {
        return b.c(this.f7820b, this.f7821c);
    }

    @Override // c1.a
    public Uri h() {
        return this.f7821c;
    }

    @Override // c1.a
    public boolean i() {
        return b.e(this.f7820b, this.f7821c);
    }

    @Override // c1.a
    public boolean j() {
        return b.f(this.f7820b, this.f7821c);
    }

    @Override // c1.a
    public long k() {
        return b.g(this.f7820b, this.f7821c);
    }

    @Override // c1.a
    public long l() {
        return b.h(this.f7820b, this.f7821c);
    }

    @Override // c1.a
    public a[] m() {
        ContentResolver contentResolver = this.f7820b.getContentResolver();
        Uri uri = this.f7821c;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f7821c, cursor.getString(0)));
                }
            } catch (Exception e10) {
                Log.w("DocumentFile", "Failed query: " + e10);
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            a[] aVarArr = new a[uriArr.length];
            for (int i10 = 0; i10 < uriArr.length; i10++) {
                aVarArr[i10] = new d(this, this.f7820b, uriArr[i10]);
            }
            return aVarArr;
        } finally {
            n(cursor);
        }
    }
}
