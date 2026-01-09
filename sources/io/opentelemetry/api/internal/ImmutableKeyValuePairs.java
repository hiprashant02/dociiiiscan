package io.opentelemetry.api.internal;

import com.ironsource.b9;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public abstract class ImmutableKeyValuePairs<K, V> {
    private final Object[] data;

    /* JADX INFO: Access modifiers changed from: protected */
    public ImmutableKeyValuePairs(Object[] objArr) {
        this.data = objArr;
    }

    private static <K> int compareToNullSafe(K k10, K k11, Comparator<K> comparator) {
        if (k10 == null) {
            if (k11 == null) {
                return 0;
            }
            return -1;
        } else if (k11 == null) {
            return 1;
        } else {
            return comparator.compare(k10, k11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <K> Object[] dedupe(Object[] objArr, Comparator<K> comparator) {
        Object obj = null;
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11 += 2) {
            Object obj2 = objArr[i11];
            Object obj3 = objArr[i11 + 1];
            if (obj2 != null) {
                if (obj != null && comparator.compare(obj2, obj) == 0) {
                    i10 -= 2;
                }
                if (obj3 == null) {
                    obj = null;
                } else {
                    int i12 = i10 + 1;
                    objArr[i10] = obj2;
                    i10 = i12 + 1;
                    objArr[i12] = obj3;
                    obj = obj2;
                }
            }
        }
        if (objArr.length != i10) {
            Object[] objArr2 = new Object[i10];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            return objArr2;
        }
        return objArr;
    }

    private static <K> void merge(Object[] objArr, int i10, int i11, int i12, Object[] objArr2, Comparator<K> comparator) {
        int i13 = i10;
        int i14 = i11;
        while (i10 < i12) {
            if (i13 < i11 - 1 && (i14 >= i12 - 1 || compareToNullSafe(objArr[i13], objArr[i14], comparator) <= 0)) {
                objArr2[i10] = objArr[i13];
                objArr2[i10 + 1] = objArr[i13 + 1];
                i13 += 2;
            } else {
                objArr2[i10] = objArr[i14];
                objArr2[i10 + 1] = objArr[i14 + 1];
                i14 += 2;
            }
            i10 += 2;
        }
    }

    private static void mergeSort(Object[] objArr, Comparator<?> comparator) {
        Object[] objArr2 = new Object[objArr.length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        splitAndMerge(objArr2, 0, objArr.length, objArr, comparator);
    }

    private static Object[] sortAndFilter(Object[] objArr, Comparator<?> comparator) {
        boolean z10;
        if (objArr.length % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Utils.checkArgument(z10, "You must provide an even number of key/value pair arguments.");
        if (objArr.length == 0) {
            return objArr;
        }
        mergeSort(objArr, comparator);
        return dedupe(objArr, comparator);
    }

    private static void splitAndMerge(Object[] objArr, int i10, int i11, Object[] objArr2, Comparator<?> comparator) {
        if (i11 - i10 <= 2) {
            return;
        }
        int i12 = ((i11 + i10) / 4) * 2;
        splitAndMerge(objArr2, i10, i12, objArr, comparator);
        splitAndMerge(objArr2, i12, i11, objArr, comparator);
        merge(objArr, i10, i12, i11, objArr2, comparator);
    }

    public final Map<K, V> asMap() {
        return ReadOnlyArrayMap.wrap(data());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final List<Object> data() {
        return Arrays.asList(this.data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImmutableKeyValuePairs)) {
            return false;
        }
        return Arrays.equals(this.data, ((ImmutableKeyValuePairs) obj).data);
    }

    public final void forEach(BiConsumer<? super K, ? super V> biConsumer) {
        if (biConsumer == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            Object[] objArr = this.data;
            if (i10 < objArr.length) {
                biConsumer.accept(objArr[i10], objArr[i10 + 1]);
                i10 += 2;
            } else {
                return;
            }
        }
    }

    public final V get(K k10) {
        if (k10 == null) {
            return null;
        }
        int i10 = 0;
        while (true) {
            Object[] objArr = this.data;
            if (i10 >= objArr.length) {
                return null;
            }
            if (k10.equals(objArr[i10])) {
                return (V) this.data[i10 + 1];
            }
            i10 += 2;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(this.data) ^ 1000003;
    }

    public final boolean isEmpty() {
        if (this.data.length == 0) {
            return true;
        }
        return false;
    }

    public final int size() {
        return this.data.length / 2;
    }

    public String toString() {
        String obj;
        StringBuilder sb2 = new StringBuilder("{");
        int i10 = 0;
        while (true) {
            Object[] objArr = this.data;
            if (i10 >= objArr.length) {
                break;
            }
            Object obj2 = objArr[i10 + 1];
            if (obj2 instanceof String) {
                obj = '\"' + ((String) obj2) + '\"';
            } else {
                obj = obj2.toString();
            }
            sb2.append(this.data[i10]);
            sb2.append(b9.i.f23662b);
            sb2.append(obj);
            sb2.append(", ");
            i10 += 2;
        }
        if (sb2.length() > 1) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ImmutableKeyValuePairs(Object[] objArr, Comparator<?> comparator) {
        this(sortAndFilter(objArr, comparator));
    }
}
