package c1;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
/* compiled from: DocumentFile.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final a f7817a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(a aVar) {
        this.f7817a = aVar;
    }

    public static a e(Context context, Uri uri) {
        return new c(null, context, uri);
    }

    public static a f(Context context, Uri uri) {
        return new d(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public abstract a a(String str, String str2);

    public abstract boolean b();

    public abstract boolean c();

    public a d(String str) {
        a[] m10;
        for (a aVar : m()) {
            if (str.equals(aVar.g())) {
                return aVar;
            }
        }
        return null;
    }

    public abstract String g();

    public abstract Uri h();

    public abstract boolean i();

    public abstract boolean j();

    public abstract long k();

    public abstract long l();

    public abstract a[] m();
}
