package it.sephiroth.android.library.xtooltip;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Tooltip.kt */
/* loaded from: classes5.dex */
public final class Tooltip$activateRunnable$1 implements Runnable {
    final /* synthetic */ Tooltip this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Tooltip$activateRunnable$1(Tooltip tooltip) {
        this.this$0 = tooltip;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.mActivated = true;
    }
}
