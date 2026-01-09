package com.bytedance.sdk.openadsdk.tU;

import com.bytedance.sdk.component.utils.KN;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public abstract class Ry {
    protected boolean Ry = false;
    private final ExecutorService tU = Executors.newSingleThreadExecutor();

    /* renamed from: com.bytedance.sdk.openadsdk.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class CallableC0261Ry implements Callable<Void> {
        private final File tU;

        @Override // java.util.concurrent.Callable
        /* renamed from: Ry */
        public Void call() {
            Ry.this.tU(this.tU);
            return null;
        }

        private CallableC0261Ry(File file) {
            this.tU = file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(File file) {
        if (this.Ry) {
            List<File> Ry = KN.Ry(file);
            Ry.toString();
            Ry(Ry);
            return;
        }
        try {
            KN.tU(file);
        } catch (Throwable unused) {
        }
        Ry(KN.Ry(file.getParentFile()));
    }

    protected abstract void Ry(List<File> list);

    protected abstract boolean Ry(long j10, int i10);

    protected abstract boolean Ry(File file, long j10, int i10);

    public void Ry(File file) {
        this.tU.submit(new CallableC0261Ry(file));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long tU(List<File> list) {
        long j10 = 0;
        for (File file : list) {
            j10 += file.length();
        }
        return j10;
    }
}
