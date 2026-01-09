package com.facebook.soloader;

import android.content.Context;
/* compiled from: SoLoaderDSONotFoundError.java */
/* loaded from: classes2.dex */
public class w extends x {
    public w(String str, String str2) {
        super(str, str2);
    }

    public static w b(String str, Context context, z[] zVarArr) {
        StringBuilder sb2 = new StringBuilder("couldn't find DSO to load: ");
        sb2.append(str);
        sb2.append("\n\texisting SO sources: ");
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            sb2.append("\n\t\tSoSource ");
            sb2.append(i10);
            sb2.append(": ");
            sb2.append(zVarArr[i10].toString());
        }
        if (context != null) {
            sb2.append("\n\tNative lib dir: ");
            sb2.append(context.getApplicationInfo().nativeLibraryDir);
            sb2.append("\n");
        }
        return new w(str, sb2.toString());
    }
}
