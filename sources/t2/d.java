package t2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* compiled from: NetworkResponse.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f52793a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f52794b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f52795c;

    /* renamed from: d  reason: collision with root package name */
    public final List<b> f52796d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f52797e;

    /* renamed from: f  reason: collision with root package name */
    public final long f52798f;

    @Deprecated
    public d(int i10, byte[] bArr, Map<String, String> map, boolean z10, long j10) {
        this(i10, bArr, map, a(map), z10, j10);
    }

    private static List<b> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new b(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private static Map<String, String> b(List<b> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (b bVar : list) {
            treeMap.put(bVar.a(), bVar.b());
        }
        return treeMap;
    }

    public d(int i10, byte[] bArr, boolean z10, long j10, List<b> list) {
        this(i10, bArr, b(list), list, z10, j10);
    }

    @Deprecated
    public d(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    private d(int i10, byte[] bArr, Map<String, String> map, List<b> list, boolean z10, long j10) {
        this.f52793a = i10;
        this.f52794b = bArr;
        this.f52795c = map;
        if (list == null) {
            this.f52796d = null;
        } else {
            this.f52796d = Collections.unmodifiableList(list);
        }
        this.f52797e = z10;
        this.f52798f = j10;
    }
}
