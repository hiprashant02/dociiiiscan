package xk;

import kotlin.KotlinNothingValueException;
import sk.z1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MainDispatchers.kt */
/* loaded from: classes5.dex */
public final class x extends z1 implements sk.o0 {

    /* renamed from: c  reason: collision with root package name */
    private final Throwable f54949c;

    /* renamed from: d  reason: collision with root package name */
    private final String f54950d;

    public x(Throwable th2, String str) {
        this.f54949c = th2;
        this.f54950d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r1 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Void T0() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.f54949c
            if (r0 == 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.f54950d
            if (r1 == 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.f54949c
            r1.<init>(r0, r2)
            throw r1
        L36:
            xk.w.d()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xk.x.T0():java.lang.Void");
    }

    @Override // sk.d0
    public boolean B0(bk.i iVar) {
        T0();
        throw new KotlinNothingValueException();
    }

    @Override // sk.d0
    /* renamed from: R0 */
    public Void s0(bk.i iVar, Runnable runnable) {
        T0();
        throw new KotlinNothingValueException();
    }

    @Override // sk.o0
    /* renamed from: X0 */
    public Void q(long j10, sk.m<? super xj.e0> mVar) {
        T0();
        throw new KotlinNothingValueException();
    }

    @Override // sk.z1, sk.d0
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dispatchers.Main[missing");
        if (this.f54949c != null) {
            str = ", cause=" + this.f54949c;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // sk.z1
    public z1 G0() {
        return this;
    }
}
