package com.google.mlkit.common.sdkinternal;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f20173a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f20174b;

    public /* synthetic */ e0(n nVar, Runnable runnable) {
        this.f20173a = nVar;
        this.f20174b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f20173a;
        Runnable runnable = this.f20174b;
        i0 i0Var = new i0(nVar, null);
        try {
            runnable.run();
            i0Var.close();
        } catch (Throwable th2) {
            try {
                i0Var.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }
}
