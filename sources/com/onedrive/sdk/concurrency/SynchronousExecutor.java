package com.onedrive.sdk.concurrency;

import android.os.AsyncTask;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes3.dex */
public class SynchronousExecutor implements Executor {
    private AtomicInteger mActiveCount = new AtomicInteger(0);

    /* renamed from: com.onedrive.sdk.concurrency.SynchronousExecutor$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ Runnable val$runnable;

        AnonymousClass1(Runnable runnable) {
            this.val$runnable = runnable;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void r12) {
            SynchronousExecutor.this.mActiveCount.incrementAndGet();
            this.val$runnable.run();
            SynchronousExecutor.this.mActiveCount.decrementAndGet();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        new AnonymousClass1(runnable).execute(new Void[0]);
    }

    public int getActiveCount() {
        return this.mActiveCount.get();
    }
}
