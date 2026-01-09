package org.bouncycastle.asn1;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
/* loaded from: classes5.dex */
public class i extends t {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49760b = new a(i.class, 24);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49761a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return i.u(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(byte[] bArr) {
        if (bArr.length >= 4) {
            this.f49761a = bArr;
            if (A(0) && A(1) && A(2) && A(3)) {
                return;
            }
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
        throw new IllegalArgumentException("GeneralizedTime string too short");
    }

    private boolean A(int i10) {
        byte b10;
        byte[] bArr = this.f49761a;
        if (bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57) {
            return true;
        }
        return false;
    }

    private String B(String str) {
        String str2;
        StringBuilder sb2;
        char charAt;
        String substring = str.substring(14);
        int i10 = 1;
        while (i10 < substring.length() && '0' <= (charAt = substring.charAt(i10)) && charAt <= '9') {
            i10++;
        }
        int i11 = i10 - 1;
        if (i11 > 3) {
            str2 = substring.substring(0, 4) + substring.substring(i10);
            sb2 = new StringBuilder();
        } else if (i11 == 1) {
            str2 = substring.substring(0, i10) + "00" + substring.substring(i10);
            sb2 = new StringBuilder();
        } else if (i11 == 2) {
            str2 = substring.substring(0, i10) + "0" + substring.substring(i10);
            sb2 = new StringBuilder();
        } else {
            return str;
        }
        sb2.append(str.substring(0, 14));
        sb2.append(str2);
        return sb2.toString();
    }

    private SimpleDateFormat r() {
        SimpleDateFormat simpleDateFormat;
        if (x()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSSz");
        } else if (z()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        } else if (y()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmz");
        } else {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHz");
        }
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    private String s(String str) {
        String str2;
        int i10;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset >= 0) {
            str2 = "+";
        } else {
            rawOffset = -rawOffset;
            str2 = CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR;
        }
        int i11 = rawOffset / 3600000;
        int i12 = (rawOffset - (((i11 * 60) * 60) * 1000)) / 60000;
        try {
            if (timeZone.useDaylightTime()) {
                if (x()) {
                    str = B(str);
                }
                SimpleDateFormat r10 = r();
                if (timeZone.inDaylightTime(r10.parse(str + "GMT" + str2 + t(i11) + ":" + t(i12)))) {
                    if (str2.equals("+")) {
                        i10 = 1;
                    } else {
                        i10 = -1;
                    }
                    i11 += i10;
                }
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str2 + t(i11) + ":" + t(i12);
    }

    private String t(int i10) {
        if (i10 < 10) {
            return "0" + i10;
        }
        return Integer.toString(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i u(byte[] bArr) {
        return new i(bArr);
    }

    public static i v(Object obj) {
        if (obj != null && !(obj instanceof i)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof i) {
                    return (i) d10;
                }
            }
            if (obj instanceof byte[]) {
                try {
                    return (i) f49760b.b((byte[]) obj);
                } catch (Exception e10) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (i) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof i)) {
            return false;
        }
        return oo.a.a(this.f49761a, ((i) tVar).f49761a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return oo.a.p(this.f49761a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 24, this.f49761a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49761a.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        return new f1(this.f49761a);
    }

    public String w() {
        int length;
        String b10 = oo.j.b(this.f49761a);
        if (b10.charAt(b10.length() - 1) == 'Z') {
            return b10.substring(0, b10.length() - 1) + "GMT+00:00";
        }
        int length2 = b10.length() - 6;
        char charAt = b10.charAt(length2);
        if ((charAt == '-' || charAt == '+') && b10.indexOf("GMT") == length2 - 3) {
            return b10;
        }
        int length3 = b10.length() - 5;
        char charAt2 = b10.charAt(length3);
        if (charAt2 != '-' && charAt2 != '+') {
            char charAt3 = b10.charAt(b10.length() - 3);
            if (charAt3 != '-' && charAt3 != '+') {
                return b10 + s(b10);
            }
            return b10.substring(0, length) + "GMT" + b10.substring(length) + ":00";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b10.substring(0, length3));
        sb2.append("GMT");
        int i10 = length3 + 3;
        sb2.append(b10.substring(length3, i10));
        sb2.append(":");
        sb2.append(b10.substring(i10));
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean x() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f49761a;
            if (i10 == bArr.length) {
                return false;
            }
            if (bArr[i10] == 46 && i10 == 14) {
                return true;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean y() {
        if (A(10) && A(11)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean z() {
        if (A(12) && A(13)) {
            return true;
        }
        return false;
    }
}
