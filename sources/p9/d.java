package p9;

import android.os.Build;
import p9.b;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SystemLibraryLoader.java */
/* loaded from: classes2.dex */
public final class d implements b.InterfaceC0663b {
    @Override // p9.b.InterfaceC0663b
    public void a(String str) {
        System.loadLibrary(str);
    }

    @Override // p9.b.InterfaceC0663b
    public String b(String str) {
        if (str.startsWith("lib") && str.endsWith(".so")) {
            return str;
        }
        return System.mapLibraryName(str);
    }

    @Override // p9.b.InterfaceC0663b
    public String c(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // p9.b.InterfaceC0663b
    public String[] d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !e.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // p9.b.InterfaceC0663b
    public void e(String str) {
        System.load(str);
    }
}
