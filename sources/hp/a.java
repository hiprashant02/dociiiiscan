package hp;

import java.io.Serializable;
/* compiled from: AgentDetails.java */
/* loaded from: classes5.dex */
public class a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final String f44688a;

    /* renamed from: b  reason: collision with root package name */
    private final String f44689b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f44690c;

    /* renamed from: d  reason: collision with root package name */
    private final Integer f44691d;

    /* renamed from: e  reason: collision with root package name */
    private final String f44692e;

    public a(String str, String str2, boolean z10) {
        this(str, str2, z10, null, null);
    }

    public String a() {
        return this.f44689b;
    }

    public String b() {
        return this.f44688a;
    }

    public Integer c() {
        return this.f44691d;
    }

    public String d() {
        return this.f44692e;
    }

    public boolean e() {
        return this.f44690c;
    }

    public a(String str, String str2, boolean z10, Integer num) {
        this(str, str2, z10, num, null);
    }

    private a(String str, String str2, boolean z10, Integer num, String str3) {
        this.f44688a = str;
        this.f44689b = str2;
        this.f44690c = z10;
        this.f44691d = num;
        this.f44692e = str3;
    }
}
