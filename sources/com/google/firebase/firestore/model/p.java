package com.google.firebase.firestore.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: FieldPath.java */
/* loaded from: classes2.dex */
public final class p extends e<p> {

    /* renamed from: b  reason: collision with root package name */
    public static final p f19121b = o("__name__");

    /* renamed from: c  reason: collision with root package name */
    public static final p f19122c = new p(Collections.emptyList());

    private p(List<String> list) {
        super(list);
    }

    public static p n(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        boolean z10 = false;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt == '\\') {
                i10++;
                if (i10 != str.length()) {
                    sb2.append(str.charAt(i10));
                } else {
                    throw new IllegalArgumentException("Trailing escape character is not allowed");
                }
            } else if (charAt == '.') {
                if (!z10) {
                    String sb3 = sb2.toString();
                    if (!sb3.isEmpty()) {
                        StringBuilder sb4 = new StringBuilder();
                        arrayList.add(sb3);
                        sb2 = sb4;
                    } else {
                        throw new IllegalArgumentException("Invalid field path (" + str + "). Paths must not be empty, begin with '.', end with '.', or contain '..'");
                    }
                } else {
                    sb2.append(charAt);
                }
            } else if (charAt == '`') {
                z10 = !z10;
            } else {
                sb2.append(charAt);
            }
            i10++;
        }
        String sb5 = sb2.toString();
        if (!sb5.isEmpty()) {
            arrayList.add(sb5);
            return new p(arrayList);
        }
        throw new IllegalArgumentException("Invalid field path (" + str + "). Paths must not be empty, begin with '.', end with '.', or contain '..'");
    }

    public static p o(String str) {
        return new p(Collections.singletonList(str));
    }

    private static boolean q(String str) {
        if (str.isEmpty()) {
            return false;
        }
        char charAt = str.charAt(0);
        if (charAt != '_' && ((charAt < 'a' || charAt > 'z') && (charAt < 'A' || charAt > 'Z'))) {
            return false;
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            char charAt2 = str.charAt(i10);
            if (charAt2 != '_' && ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && (charAt2 < '0' || charAt2 > '9')))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.firebase.firestore.model.e
    public String c() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f19109a.size(); i10++) {
            if (i10 > 0) {
                sb2.append(".");
            }
            String replace = this.f19109a.get(i10).replace("\\", "\\\\").replace("`", "\\`");
            if (!q(replace)) {
                replace = '`' + replace + '`';
            }
            sb2.append(replace);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.model.e
    /* renamed from: m */
    public p e(List<String> list) {
        return new p(list);
    }

    public boolean p() {
        return equals(f19121b);
    }
}
