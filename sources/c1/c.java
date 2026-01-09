package c1;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
/* compiled from: SingleDocumentFile.java */
/* loaded from: classes.dex */
class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private Context f7818b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f7819c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f7818b = context;
        this.f7819c = uri;
    }

    @Override // c1.a
    public a a(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // c1.a
    public boolean b() {
        try {
            return DocumentsContract.deleteDocument(this.f7818b.getContentResolver(), this.f7819c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // c1.a
    public boolean c() {
        return b.b(this.f7818b, this.f7819c);
    }

    @Override // c1.a
    public String g() {
        return b.c(this.f7818b, this.f7819c);
    }

    @Override // c1.a
    public Uri h() {
        return this.f7819c;
    }

    @Override // c1.a
    public boolean i() {
        return b.e(this.f7818b, this.f7819c);
    }

    @Override // c1.a
    public boolean j() {
        return b.f(this.f7818b, this.f7819c);
    }

    @Override // c1.a
    public long k() {
        return b.g(this.f7818b, this.f7819c);
    }

    @Override // c1.a
    public long l() {
        return b.h(this.f7818b, this.f7819c);
    }

    @Override // c1.a
    public a[] m() {
        throw new UnsupportedOperationException();
    }
}
