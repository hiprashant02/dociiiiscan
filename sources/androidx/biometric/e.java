package androidx.biometric;

import java.util.Arrays;
/* compiled from: BiometricErrorData.java */
/* loaded from: classes.dex */
class e {

    /* renamed from: a  reason: collision with root package name */
    private final int f1876a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f1877b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i10, CharSequence charSequence) {
        this.f1876a = i10;
        this.f1877b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String a10 = a(this.f1877b);
        String a11 = a(charSequence);
        if ((a10 == null && a11 == null) || (a10 != null && a10.equals(a11))) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f1876a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence c() {
        return this.f1877b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f1876a != eVar.f1876a || !d(eVar.f1877b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1876a), a(this.f1877b)});
    }
}
