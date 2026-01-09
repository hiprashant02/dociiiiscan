package org.tensorflow;

import com.microsoft.identity.client.internal.MsalUtils;
import java.util.Arrays;
/* compiled from: Shape.java */
/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private long[] f49972a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(long[] jArr) {
        this.f49972a = jArr;
    }

    private boolean a() {
        long[] jArr = this.f49972a;
        if (jArr == null) {
            return true;
        }
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (jArr[i10] == -1) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && Arrays.equals(this.f49972a, ((c) obj).f49972a)) {
            return !a();
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f49972a);
    }

    public String toString() {
        long[] jArr = this.f49972a;
        if (jArr == null) {
            return "<unknown>";
        }
        return Arrays.toString(jArr).replace("-1", MsalUtils.QUERY_STRING_SYMBOL);
    }
}
