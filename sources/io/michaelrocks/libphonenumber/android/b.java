package io.michaelrocks.libphonenumber.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: AsYouTypeFormatter.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: w  reason: collision with root package name */
    private static final k f46659w = new k().F("NA");

    /* renamed from: x  reason: collision with root package name */
    private static final Pattern f46660x = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*(\\$\\d[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]*)+");

    /* renamed from: y  reason: collision with root package name */
    private static final Pattern f46661y = Pattern.compile("[- ]");

    /* renamed from: z  reason: collision with root package name */
    private static final Pattern f46662z = Pattern.compile("\u2008");

    /* renamed from: j  reason: collision with root package name */
    private final PhoneNumberUtil f46672j;

    /* renamed from: k  reason: collision with root package name */
    private String f46673k;

    /* renamed from: l  reason: collision with root package name */
    private k f46674l;

    /* renamed from: m  reason: collision with root package name */
    private k f46675m;

    /* renamed from: a  reason: collision with root package name */
    private String f46663a = "";

    /* renamed from: b  reason: collision with root package name */
    private StringBuilder f46664b = new StringBuilder();

    /* renamed from: c  reason: collision with root package name */
    private String f46665c = "";

    /* renamed from: d  reason: collision with root package name */
    private StringBuilder f46666d = new StringBuilder();

    /* renamed from: e  reason: collision with root package name */
    private StringBuilder f46667e = new StringBuilder();

    /* renamed from: f  reason: collision with root package name */
    private boolean f46668f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f46669g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f46670h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f46671i = false;

    /* renamed from: n  reason: collision with root package name */
    private int f46676n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f46677o = 0;

    /* renamed from: p  reason: collision with root package name */
    private int f46678p = 0;

    /* renamed from: q  reason: collision with root package name */
    private StringBuilder f46679q = new StringBuilder();

    /* renamed from: r  reason: collision with root package name */
    private boolean f46680r = false;

    /* renamed from: s  reason: collision with root package name */
    private String f46681s = "";

    /* renamed from: t  reason: collision with root package name */
    private StringBuilder f46682t = new StringBuilder();

    /* renamed from: u  reason: collision with root package name */
    private List<j> f46683u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    private qj.c f46684v = new qj.c(64);

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(PhoneNumberUtil phoneNumberUtil, String str) {
        this.f46672j = phoneNumberUtil;
        this.f46673k = str;
        k l10 = l(str);
        this.f46675m = l10;
        this.f46674l = l10;
    }

    private boolean a() {
        if (this.f46681s.length() > 0) {
            this.f46682t.insert(0, this.f46681s);
            this.f46679q.setLength(this.f46679q.lastIndexOf(this.f46681s));
        }
        return !this.f46681s.equals(v());
    }

    private String b(String str) {
        int length = this.f46679q.length();
        if (this.f46680r && length > 0 && this.f46679q.charAt(length - 1) != ' ') {
            return new String(this.f46679q) + ' ' + str;
        }
        return ((Object) this.f46679q) + str;
    }

    private String c() {
        if (this.f46682t.length() >= 3) {
            j(this.f46682t.toString());
            String g10 = g();
            if (g10.length() > 0) {
                return g10;
            }
            if (s()) {
                return m();
            }
            return this.f46666d.toString();
        }
        return b(this.f46682t.toString());
    }

    private String d() {
        this.f46668f = true;
        this.f46671i = false;
        this.f46683u.clear();
        this.f46676n = 0;
        this.f46664b.setLength(0);
        this.f46665c = "";
        return c();
    }

    private boolean e() {
        StringBuilder sb2;
        int j10;
        if (this.f46682t.length() == 0 || (j10 = this.f46672j.j(this.f46682t, (sb2 = new StringBuilder()))) == 0) {
            return false;
        }
        this.f46682t.setLength(0);
        this.f46682t.append((CharSequence) sb2);
        String B = this.f46672j.B(j10);
        if ("001".equals(B)) {
            this.f46675m = this.f46672j.v(j10);
        } else if (!B.equals(this.f46673k)) {
            this.f46675m = l(B);
        }
        String num = Integer.toString(j10);
        StringBuilder sb3 = this.f46679q;
        sb3.append(num);
        sb3.append(' ');
        this.f46681s = "";
        return true;
    }

    private boolean f() {
        qj.c cVar = this.f46684v;
        Matcher matcher = cVar.a("\\+|" + this.f46675m.d()).matcher(this.f46667e);
        if (!matcher.lookingAt()) {
            return false;
        }
        this.f46670h = true;
        int end = matcher.end();
        this.f46682t.setLength(0);
        this.f46682t.append(this.f46667e.substring(end));
        this.f46679q.setLength(0);
        this.f46679q.append(this.f46667e.substring(0, end));
        if (this.f46667e.charAt(0) != '+') {
            this.f46679q.append(' ');
        }
        return true;
    }

    private boolean i(j jVar) {
        String e10 = jVar.e();
        this.f46664b.setLength(0);
        String k10 = k(e10, jVar.getFormat());
        if (k10.length() <= 0) {
            return false;
        }
        this.f46664b.append(k10);
        return true;
    }

    private void j(String str) {
        boolean z10;
        List<j> y10;
        if (this.f46670h && this.f46681s.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && this.f46675m.v() > 0) {
            y10 = this.f46675m.w();
        } else {
            y10 = this.f46675m.y();
        }
        for (j jVar : y10) {
            if (this.f46681s.length() <= 0 || !PhoneNumberUtil.q(jVar.c()) || jVar.d() || jVar.f()) {
                if (this.f46681s.length() != 0 || this.f46670h || PhoneNumberUtil.q(jVar.c()) || jVar.d()) {
                    if (f46660x.matcher(jVar.getFormat()).matches()) {
                        this.f46683u.add(jVar);
                    }
                }
            }
        }
        t(str);
    }

    private String k(String str, String str2) {
        Matcher matcher = this.f46684v.a(str).matcher("999999999999999");
        matcher.find();
        String group = matcher.group();
        if (group.length() < this.f46682t.length()) {
            return "";
        }
        return group.replaceAll(str, str2).replaceAll("9", "\u2008");
    }

    private k l(String str) {
        k w10 = this.f46672j.w(this.f46672j.B(this.f46672j.s(str)));
        if (w10 != null) {
            return w10;
        }
        return f46659w;
    }

    private String m() {
        int length = this.f46682t.length();
        if (length > 0) {
            String str = "";
            for (int i10 = 0; i10 < length; i10++) {
                str = o(this.f46682t.charAt(i10));
            }
            if (this.f46668f) {
                return b(str);
            }
            return this.f46666d.toString();
        }
        return this.f46679q.toString();
    }

    private String o(char c10) {
        Matcher matcher = f46662z.matcher(this.f46664b);
        if (matcher.find(this.f46676n)) {
            String replaceFirst = matcher.replaceFirst(Character.toString(c10));
            this.f46664b.replace(0, replaceFirst.length(), replaceFirst);
            int start = matcher.start();
            this.f46676n = start;
            return this.f46664b.substring(0, start + 1);
        }
        if (this.f46683u.size() == 1) {
            this.f46668f = false;
        }
        this.f46665c = "";
        return this.f46666d.toString();
    }

    private String p(char c10, boolean z10) {
        this.f46666d.append(c10);
        if (z10) {
            this.f46677o = this.f46666d.length();
        }
        if (!q(c10)) {
            this.f46668f = false;
            this.f46669g = true;
        } else {
            c10 = u(c10, z10);
        }
        if (!this.f46668f) {
            if (this.f46669g) {
                return this.f46666d.toString();
            }
            if (f()) {
                if (e()) {
                    return d();
                }
            } else if (a()) {
                this.f46679q.append(' ');
                return d();
            }
            return this.f46666d.toString();
        }
        int length = this.f46667e.length();
        if (length != 0 && length != 1 && length != 2) {
            if (length == 3) {
                if (f()) {
                    this.f46671i = true;
                } else {
                    this.f46681s = v();
                    return c();
                }
            }
            if (this.f46671i) {
                if (e()) {
                    this.f46671i = false;
                }
                return ((Object) this.f46679q) + this.f46682t.toString();
            } else if (this.f46683u.size() > 0) {
                String o10 = o(c10);
                String g10 = g();
                if (g10.length() > 0) {
                    return g10;
                }
                t(this.f46682t.toString());
                if (s()) {
                    return m();
                }
                if (this.f46668f) {
                    return b(o10);
                }
                return this.f46666d.toString();
            } else {
                return c();
            }
        }
        return this.f46666d.toString();
    }

    private boolean q(char c10) {
        if (Character.isDigit(c10)) {
            return true;
        }
        if (this.f46666d.length() == 1 && PhoneNumberUtil.f46622r.matcher(Character.toString(c10)).matches()) {
            return true;
        }
        return false;
    }

    private boolean r() {
        if (this.f46675m.a() != 1 || this.f46682t.charAt(0) != '1' || this.f46682t.charAt(1) == '0' || this.f46682t.charAt(1) == '1') {
            return false;
        }
        return true;
    }

    private boolean s() {
        Iterator<j> it2 = this.f46683u.iterator();
        while (it2.hasNext()) {
            j next = it2.next();
            String e10 = next.e();
            if (this.f46665c.equals(e10)) {
                return false;
            }
            if (i(next)) {
                this.f46665c = e10;
                this.f46680r = f46661y.matcher(next.c()).find();
                this.f46676n = 0;
                return true;
            }
            it2.remove();
        }
        this.f46668f = false;
        return false;
    }

    private void t(String str) {
        int length = str.length() - 3;
        Iterator<j> it2 = this.f46683u.iterator();
        while (it2.hasNext()) {
            j next = it2.next();
            if (next.g() != 0) {
                if (!this.f46684v.a(next.b(Math.min(length, next.g() - 1))).matcher(str).lookingAt()) {
                    it2.remove();
                }
            }
        }
    }

    private char u(char c10, boolean z10) {
        if (c10 == '+') {
            this.f46667e.append(c10);
        } else {
            c10 = Character.forDigit(Character.digit(c10, 10), 10);
            this.f46667e.append(c10);
            this.f46682t.append(c10);
        }
        if (z10) {
            this.f46678p = this.f46667e.length();
        }
        return c10;
    }

    private String v() {
        int i10 = 1;
        if (r()) {
            StringBuilder sb2 = this.f46679q;
            sb2.append('1');
            sb2.append(' ');
            this.f46670h = true;
        } else {
            if (this.f46675m.t()) {
                Matcher matcher = this.f46684v.a(this.f46675m.g()).matcher(this.f46682t);
                if (matcher.lookingAt() && matcher.end() > 0) {
                    this.f46670h = true;
                    i10 = matcher.end();
                    this.f46679q.append(this.f46682t.substring(0, i10));
                }
            }
            i10 = 0;
        }
        String substring = this.f46682t.substring(0, i10);
        this.f46682t.delete(0, i10);
        return substring;
    }

    String g() {
        for (j jVar : this.f46683u) {
            Matcher matcher = this.f46684v.a(jVar.e()).matcher(this.f46682t);
            if (matcher.matches()) {
                this.f46680r = f46661y.matcher(jVar.c()).find();
                String b10 = b(matcher.replaceAll(jVar.getFormat()));
                if (PhoneNumberUtil.W(b10).contentEquals(this.f46667e)) {
                    return b10;
                }
            }
        }
        return "";
    }

    public void h() {
        this.f46663a = "";
        this.f46666d.setLength(0);
        this.f46667e.setLength(0);
        this.f46664b.setLength(0);
        this.f46676n = 0;
        this.f46665c = "";
        this.f46679q.setLength(0);
        this.f46681s = "";
        this.f46682t.setLength(0);
        this.f46668f = true;
        this.f46669g = false;
        this.f46678p = 0;
        this.f46677o = 0;
        this.f46670h = false;
        this.f46671i = false;
        this.f46683u.clear();
        this.f46680r = false;
        if (!this.f46675m.equals(this.f46674l)) {
            this.f46675m = l(this.f46673k);
        }
    }

    public String n(char c10) {
        String p10 = p(c10, false);
        this.f46663a = p10;
        return p10;
    }
}
