package zendesk.belvedere;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import java.lang.ref.WeakReference;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResolveUriTask.java */
/* loaded from: classes5.dex */
public class x extends AsyncTask<Uri, Void, List<t>> {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<d<List<t>>> f56059a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f56060b;

    /* renamed from: c  reason: collision with root package name */
    private final y f56061c;

    /* renamed from: d  reason: collision with root package name */
    private final String f56062d;

    private x(Context context, y yVar, d<List<t>> dVar, String str) {
        this.f56060b = context;
        this.f56061c = yVar;
        this.f56062d = str;
        this.f56059a = new WeakReference<>(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Context context, y yVar, d<List<t>> dVar, List<Uri> list) {
        d(context, yVar, dVar, list, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(Context context, y yVar, d<List<t>> dVar, List<Uri> list, String str) {
        new x(context, yVar, dVar, str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Uri[]) list.toArray(new Uri[list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0152 A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<zendesk.belvedere.t> doInBackground(android.net.Uri... r27) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zendesk.belvedere.x.doInBackground(android.net.Uri[]):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public void onPostExecute(List<t> list) {
        super.onPostExecute(list);
        d<List<t>> dVar = this.f56059a.get();
        if (dVar != null) {
            dVar.internalSuccess(list);
        } else {
            r.e("Belvedere", "Callback null");
        }
    }
}
