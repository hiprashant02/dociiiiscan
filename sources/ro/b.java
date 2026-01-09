package ro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
public class b {

    /* renamed from: d  reason: collision with root package name */
    private static final List f52133d = Collections.unmodifiableList(new ArrayList());

    /* renamed from: a  reason: collision with root package name */
    private String f52134a;

    /* renamed from: b  reason: collision with root package name */
    private List f52135b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f52136c;

    public b(String str, List list, byte[] bArr) {
        this.f52134a = str;
        this.f52135b = Collections.unmodifiableList(list);
        this.f52136c = bArr;
    }

    public byte[] a() {
        return this.f52136c;
    }

    public List b() {
        return this.f52135b;
    }

    public String c() {
        return this.f52134a;
    }
}
