package com.microsoft.services.msa;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.beans.PropertyChangeSupport;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
/* compiled from: LiveConnectSession.java */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private String f40199a;

    /* renamed from: b  reason: collision with root package name */
    private String f40200b;

    /* renamed from: c  reason: collision with root package name */
    private final PropertyChangeSupport f40201c;

    /* renamed from: d  reason: collision with root package name */
    private final c f40202d;

    /* renamed from: e  reason: collision with root package name */
    private Date f40203e;

    /* renamed from: f  reason: collision with root package name */
    private String f40204f;

    /* renamed from: g  reason: collision with root package name */
    private Set<String> f40205g;

    /* renamed from: h  reason: collision with root package name */
    private String f40206h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(c cVar) {
        if (cVar != null) {
            this.f40202d = cVar;
            this.f40201c = new PropertyChangeSupport(this);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(Iterable<String> iterable) {
        if (iterable == null) {
            return true;
        }
        if (this.f40205g == null) {
            return false;
        }
        for (String str : iterable) {
            if (!this.f40205g.contains(str)) {
                return false;
            }
        }
        return true;
    }

    public String b() {
        return this.f40199a;
    }

    public String c() {
        return this.f40204f;
    }

    public boolean d() {
        if (this.f40203e == null) {
            return true;
        }
        return new Date().after(this.f40203e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(m mVar) {
        this.f40199a = mVar.d();
        this.f40206h = mVar.i().toString().toLowerCase();
        if (mVar.j()) {
            this.f40200b = mVar.e();
        }
        if (mVar.k()) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, mVar.f());
            h(calendar.getTime());
        }
        if (mVar.l()) {
            this.f40204f = mVar.g();
        }
        if (mVar.m()) {
            j(Arrays.asList(mVar.h().split(TokenAuthenticationScheme.SCHEME_DELIMITER)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(String str) {
        String str2 = this.f40199a;
        this.f40199a = str;
        this.f40201c.firePropertyChange("accessToken", str2, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(String str) {
        String str2 = this.f40200b;
        this.f40200b = str;
        this.f40201c.firePropertyChange("authenticationToken", str2, str);
    }

    void h(Date date) {
        Date date2 = this.f40203e;
        Date date3 = new Date(date.getTime());
        this.f40203e = date3;
        this.f40201c.firePropertyChange("expiresIn", date2, date3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(String str) {
        String str2 = this.f40204f;
        this.f40204f = str;
        this.f40201c.firePropertyChange("refreshToken", str2, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Iterable<String> iterable) {
        Set<String> set = this.f40205g;
        this.f40205g = new HashSet();
        if (iterable != null) {
            for (String str : iterable) {
                this.f40205g.add(str);
            }
        }
        Set<String> unmodifiableSet = Collections.unmodifiableSet(this.f40205g);
        this.f40205g = unmodifiableSet;
        this.f40201c.firePropertyChange("scopes", set, unmodifiableSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(String str) {
        String str2 = this.f40206h;
        this.f40206h = str;
        this.f40201c.firePropertyChange("tokenType", str2, str);
    }

    public String toString() {
        return String.format("LiveConnectSession [accessToken=%s, authenticationToken=%s, expiresIn=%s, refreshToken=%s, scopes=%s, tokenType=%s]", this.f40199a, this.f40200b, this.f40203e, this.f40204f, this.f40205g, this.f40206h);
    }
}
