package e9;

import java.util.Arrays;
/* compiled from: Account.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f41928a;

    /* renamed from: b  reason: collision with root package name */
    protected final e f41929b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f41930c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f41931d;

    /* renamed from: e  reason: collision with root package name */
    protected final String f41932e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f41933f;

    public a(String str, e eVar, String str2, boolean z10, boolean z11, String str3) {
        if (str != null) {
            if (str.length() >= 40) {
                if (str.length() <= 40) {
                    this.f41928a = str;
                    if (eVar != null) {
                        this.f41929b = eVar;
                        if (str2 != null) {
                            this.f41930c = str2;
                            this.f41931d = z10;
                            this.f41932e = str3;
                            this.f41933f = z11;
                            return;
                        }
                        throw new IllegalArgumentException("Required value for 'email' is null");
                    }
                    throw new IllegalArgumentException("Required value for 'name' is null");
                }
                throw new IllegalArgumentException("String 'accountId' is longer than 40");
            }
            throw new IllegalArgumentException("String 'accountId' is shorter than 40");
        }
        throw new IllegalArgumentException("Required value for 'accountId' is null");
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f41928a, this.f41929b, this.f41930c, Boolean.valueOf(this.f41931d), this.f41932e, Boolean.valueOf(this.f41933f)});
    }
}
