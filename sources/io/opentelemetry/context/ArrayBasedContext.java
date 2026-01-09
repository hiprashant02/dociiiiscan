package io.opentelemetry.context;

import com.ironsource.cc;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class ArrayBasedContext implements Context {
    private static final Context ROOT = new ArrayBasedContext(new Object[0]);
    private final Object[] entries;

    private ArrayBasedContext(Object[] objArr) {
        this.entries = objArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Context root() {
        return ROOT;
    }

    @Override // io.opentelemetry.context.Context
    public <V> V get(ContextKey<V> contextKey) {
        int i10 = 0;
        while (true) {
            Object[] objArr = this.entries;
            if (i10 < objArr.length) {
                if (objArr[i10] == contextKey) {
                    return (V) objArr[i10 + 1];
                }
                i10 += 2;
            } else {
                return null;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        int i10 = 0;
        while (true) {
            Object[] objArr = this.entries;
            if (i10 >= objArr.length) {
                break;
            }
            sb2.append(objArr[i10]);
            sb2.append(cc.T);
            sb2.append(this.entries[i10 + 1]);
            sb2.append(", ");
            i10 += 2;
        }
        if (sb2.length() > 1) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // io.opentelemetry.context.Context
    public <V> Context with(ContextKey<V> contextKey, V v10) {
        int i10 = 0;
        while (true) {
            Object[] objArr = this.entries;
            if (i10 < objArr.length) {
                if (objArr[i10] == contextKey) {
                    int i11 = i10 + 1;
                    if (objArr[i11] == v10) {
                        return this;
                    }
                    Object[] objArr2 = (Object[]) objArr.clone();
                    objArr2[i11] = v10;
                    return new ArrayBasedContext(objArr2);
                }
                i10 += 2;
            } else {
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 2);
                copyOf[copyOf.length - 2] = contextKey;
                copyOf[copyOf.length - 1] = v10;
                return new ArrayBasedContext(copyOf);
            }
        }
    }
}
