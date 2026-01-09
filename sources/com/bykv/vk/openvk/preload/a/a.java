package com.bykv.vk.openvk.preload.a;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
/* compiled from: DefaultDateTypeAdapter.java */
/* loaded from: classes.dex */
final class a extends q<Date> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<? extends Date> f10059a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DateFormat> f10060b;

    public a(Class<? extends Date> cls, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f10060b = arrayList;
        if (cls != Date.class && cls != java.sql.Date.class && cls != Timestamp.class) {
            throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
        }
        this.f10059a = cls;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (com.bykv.vk.openvk.preload.a.b.d.b()) {
            arrayList.add(com.bykv.vk.openvk.preload.falconx.a.a.a(i10, i11));
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Date date) {
        Date date2 = date;
        if (date2 == null) {
            cVar.h();
            return;
        }
        synchronized (this.f10060b) {
            cVar.b(this.f10060b.get(0).format(date2));
        }
    }

    public final String toString() {
        DateFormat dateFormat = this.f10060b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private Date a(String str) {
        synchronized (this.f10060b) {
            for (DateFormat dateFormat : this.f10060b) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return com.bykv.vk.openvk.preload.a.b.a.a.a.a(str, new ParsePosition(0));
            } catch (ParseException e10) {
                throw new o(str, e10);
            }
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final /* synthetic */ Date a(com.bykv.vk.openvk.preload.a.d.a aVar) {
        if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
            aVar.j();
            return null;
        }
        Date a10 = a(aVar.h());
        Class<? extends Date> cls = this.f10059a;
        if (cls == Date.class) {
            return a10;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(a10.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(a10.getTime());
        }
        throw new AssertionError();
    }
}
