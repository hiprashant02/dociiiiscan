package com.bytedance.adsdk.tU.zJ;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class ISU<T> {
    T Ry;
    T tU;

    private static boolean tU(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void Ry(T t10, T t11) {
        this.Ry = t10;
        this.tU = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        if (!tU(pair.first, this.Ry) || !tU(pair.second, this.tU)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode;
        T t10 = this.Ry;
        int i10 = 0;
        if (t10 == null) {
            hashCode = 0;
        } else {
            hashCode = t10.hashCode();
        }
        T t11 = this.tU;
        if (t11 != null) {
            i10 = t11.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "Pair{" + this.Ry + TokenAuthenticationScheme.SCHEME_DELIMITER + this.tU + "}";
    }
}
