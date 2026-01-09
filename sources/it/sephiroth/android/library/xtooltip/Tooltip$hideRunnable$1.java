package it.sephiroth.android.library.xtooltip;
/* compiled from: Tooltip.kt */
/* loaded from: classes5.dex */
final class Tooltip$hideRunnable$1 implements Runnable {
    final /* synthetic */ Tooltip this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Tooltip$hideRunnable$1(Tooltip tooltip) {
        this.this$0 = tooltip;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.hide();
    }
}
