package c6;

import android.os.AsyncTask;
import com.dropbox.core.DbxException;
/* compiled from: GetCurrentAccountTask.java */
/* loaded from: classes2.dex */
class f extends AsyncTask<Void, Void, e9.c> {

    /* renamed from: a  reason: collision with root package name */
    private final s8.a f7938a;

    /* renamed from: b  reason: collision with root package name */
    private final a f7939b;

    /* renamed from: c  reason: collision with root package name */
    private Exception f7940c;

    /* compiled from: GetCurrentAccountTask.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(e9.c cVar);

        void onError(Exception exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(s8.a aVar, a aVar2) {
        this.f7938a = aVar;
        this.f7939b = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public e9.c doInBackground(Void... voidArr) {
        try {
            return this.f7938a.c().a();
        } catch (DbxException e10) {
            this.f7940c = e10;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public void onPostExecute(e9.c cVar) {
        super.onPostExecute(cVar);
        Exception exc = this.f7940c;
        if (exc != null) {
            this.f7939b.onError(exc);
        } else {
            this.f7939b.a(cVar);
        }
    }
}
