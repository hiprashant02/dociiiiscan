package io.michaelrocks.libphonenumber.android;

import java.io.Serializable;
/* loaded from: classes5.dex */
public class Phonenumber$PhoneNumber implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f46643a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f46645c;

    /* renamed from: e  reason: collision with root package name */
    private boolean f46647e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f46649g;

    /* renamed from: i  reason: collision with root package name */
    private boolean f46651i;

    /* renamed from: k  reason: collision with root package name */
    private boolean f46653k;

    /* renamed from: m  reason: collision with root package name */
    private boolean f46655m;

    /* renamed from: o  reason: collision with root package name */
    private boolean f46657o;

    /* renamed from: b  reason: collision with root package name */
    private int f46644b = 0;

    /* renamed from: d  reason: collision with root package name */
    private long f46646d = 0;

    /* renamed from: f  reason: collision with root package name */
    private String f46648f = "";

    /* renamed from: h  reason: collision with root package name */
    private boolean f46650h = false;

    /* renamed from: j  reason: collision with root package name */
    private int f46652j = 1;

    /* renamed from: l  reason: collision with root package name */
    private String f46654l = "";

    /* renamed from: p  reason: collision with root package name */
    private String f46658p = "";

    /* renamed from: n  reason: collision with root package name */
    private CountryCodeSource f46656n = CountryCodeSource.UNSPECIFIED;

    /* loaded from: classes5.dex */
    public enum CountryCodeSource {
        FROM_NUMBER_WITH_PLUS_SIGN,
        FROM_NUMBER_WITH_IDD,
        FROM_NUMBER_WITHOUT_PLUS_SIGN,
        FROM_DEFAULT_COUNTRY,
        UNSPECIFIED
    }

    public Phonenumber$PhoneNumber a() {
        this.f46655m = false;
        this.f46656n = CountryCodeSource.UNSPECIFIED;
        return this;
    }

    public boolean b(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        if (phonenumber$PhoneNumber == null) {
            return false;
        }
        if (this == phonenumber$PhoneNumber) {
            return true;
        }
        if (this.f46644b != phonenumber$PhoneNumber.f46644b || this.f46646d != phonenumber$PhoneNumber.f46646d || !this.f46648f.equals(phonenumber$PhoneNumber.f46648f) || this.f46650h != phonenumber$PhoneNumber.f46650h || this.f46652j != phonenumber$PhoneNumber.f46652j || !this.f46654l.equals(phonenumber$PhoneNumber.f46654l) || this.f46656n != phonenumber$PhoneNumber.f46656n || !this.f46658p.equals(phonenumber$PhoneNumber.f46658p) || n() != phonenumber$PhoneNumber.n()) {
            return false;
        }
        return true;
    }

    public int c() {
        return this.f46644b;
    }

    public CountryCodeSource d() {
        return this.f46656n;
    }

    public String e() {
        return this.f46648f;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof Phonenumber$PhoneNumber) && b((Phonenumber$PhoneNumber) obj)) {
            return true;
        }
        return false;
    }

    public long f() {
        return this.f46646d;
    }

    public int g() {
        return this.f46652j;
    }

    public String h() {
        return this.f46658p;
    }

    public int hashCode() {
        int i10;
        int c10 = (((((2173 + c()) * 53) + Long.valueOf(f()).hashCode()) * 53) + e().hashCode()) * 53;
        int i11 = 1231;
        if (p()) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int g10 = (((((((((c10 + i10) * 53) + g()) * 53) + i().hashCode()) * 53) + d().hashCode()) * 53) + h().hashCode()) * 53;
        if (!n()) {
            i11 = 1237;
        }
        return g10 + i11;
    }

    public String i() {
        return this.f46654l;
    }

    public boolean j() {
        return this.f46655m;
    }

    public boolean k() {
        return this.f46647e;
    }

    public boolean l() {
        return this.f46649g;
    }

    public boolean m() {
        return this.f46651i;
    }

    public boolean n() {
        return this.f46657o;
    }

    public boolean o() {
        return this.f46653k;
    }

    public boolean p() {
        return this.f46650h;
    }

    public Phonenumber$PhoneNumber q(int i10) {
        this.f46643a = true;
        this.f46644b = i10;
        return this;
    }

    public Phonenumber$PhoneNumber r(CountryCodeSource countryCodeSource) {
        countryCodeSource.getClass();
        this.f46655m = true;
        this.f46656n = countryCodeSource;
        return this;
    }

    public Phonenumber$PhoneNumber s(String str) {
        str.getClass();
        this.f46647e = true;
        this.f46648f = str;
        return this;
    }

    public Phonenumber$PhoneNumber t(boolean z10) {
        this.f46649g = true;
        this.f46650h = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Country Code: ");
        sb2.append(this.f46644b);
        sb2.append(" National Number: ");
        sb2.append(this.f46646d);
        if (l() && p()) {
            sb2.append(" Leading Zero(s): true");
        }
        if (m()) {
            sb2.append(" Number of leading zeros: ");
            sb2.append(this.f46652j);
        }
        if (k()) {
            sb2.append(" Extension: ");
            sb2.append(this.f46648f);
        }
        if (j()) {
            sb2.append(" Country Code Source: ");
            sb2.append(this.f46656n);
        }
        if (n()) {
            sb2.append(" Preferred Domestic Carrier Code: ");
            sb2.append(this.f46658p);
        }
        return sb2.toString();
    }

    public Phonenumber$PhoneNumber u(long j10) {
        this.f46645c = true;
        this.f46646d = j10;
        return this;
    }

    public Phonenumber$PhoneNumber v(int i10) {
        this.f46651i = true;
        this.f46652j = i10;
        return this;
    }

    public Phonenumber$PhoneNumber w(String str) {
        str.getClass();
        this.f46657o = true;
        this.f46658p = str;
        return this;
    }

    public Phonenumber$PhoneNumber x(String str) {
        str.getClass();
        this.f46653k = true;
        this.f46654l = str;
        return this;
    }
}
