package com.microsoft.services.msa;

import android.os.AsyncTask;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TokenRequestAsync.java */
/* loaded from: classes4.dex */
public class p extends AsyncTask<Void, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private final b f40236a;

    /* renamed from: b  reason: collision with root package name */
    private LiveAuthException f40237b;

    /* renamed from: c  reason: collision with root package name */
    private k f40238c;

    /* renamed from: d  reason: collision with root package name */
    private final o f40239d;

    public p(o oVar) {
        if (oVar != null) {
            this.f40236a = new b();
            this.f40239d = oVar;
            return;
        }
        throw new AssertionError();
    }

    public void a(j jVar) {
        this.f40236a.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public Void doInBackground(Void... voidArr) {
        try {
            this.f40238c = this.f40239d.b();
            return null;
        } catch (LiveAuthException e10) {
            this.f40237b = e10;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Void r22) {
        super.onPostExecute(r22);
        k kVar = this.f40238c;
        if (kVar != null) {
            this.f40236a.c(kVar);
            return;
        }
        LiveAuthException liveAuthException = this.f40237b;
        if (liveAuthException != null) {
            this.f40236a.b(liveAuthException);
            return;
        }
        this.f40236a.b(new LiveAuthException("An error occured on the client during the operation."));
    }
}
