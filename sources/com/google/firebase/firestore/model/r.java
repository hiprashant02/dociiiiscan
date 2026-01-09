package com.google.firebase.firestore.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: ResourcePath.java */
/* loaded from: classes2.dex */
public final class r extends e<r> {

    /* renamed from: b  reason: collision with root package name */
    public static final r f19125b = new r(Collections.emptyList());

    private r(List<String> list) {
        super(list);
    }

    public static r n(List<String> list) {
        if (list.isEmpty()) {
            return f19125b;
        }
        return new r(list);
    }

    public static r o(String str) {
        if (!str.contains("//")) {
            String[] split = str.split("/");
            ArrayList arrayList = new ArrayList(split.length);
            for (String str2 : split) {
                if (!str2.isEmpty()) {
                    arrayList.add(str2);
                }
            }
            return new r(arrayList);
        }
        throw new IllegalArgumentException("Invalid path (" + str + "). Paths must not contain // in them.");
    }

    @Override // com.google.firebase.firestore.model.e
    public String c() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f19109a.size(); i10++) {
            if (i10 > 0) {
                sb2.append("/");
            }
            sb2.append(this.f19109a.get(i10));
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.model.e
    /* renamed from: m */
    public r e(List<String> list) {
        return new r(list);
    }
}
