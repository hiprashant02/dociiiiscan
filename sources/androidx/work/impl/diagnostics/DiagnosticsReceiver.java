package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.WorkManager;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.n;
import androidx.work.p;
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7129a = n.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        n.e().a(f7129a, "Requesting diagnostics");
        try {
            WorkManager.h(context).c(p.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            n.e().d(f7129a, "WorkManager is not initialized", e10);
        }
    }
}
