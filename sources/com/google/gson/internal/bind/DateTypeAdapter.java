package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.d;
import com.google.gson.internal.i;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
/* loaded from: classes2.dex */
public final class DateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final q f19949b = new AnonymousClass1();

    /* renamed from: a  reason: collision with root package name */
    private final List<DateFormat> f19950a;

    /* renamed from: com.google.gson.internal.bind.DateTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements q {
        AnonymousClass1() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    }

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f19950a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (d.d()) {
            arrayList.add(i.c(2, 2));
        }
    }

    private Date a(com.google.gson.stream.a aVar) {
        String nextString = aVar.nextString();
        synchronized (this.f19950a) {
            for (DateFormat dateFormat : this.f19950a) {
                try {
                    return dateFormat.parse(nextString);
                } catch (ParseException unused) {
                }
            }
            try {
                return nd.a.c(nextString, new ParsePosition(0));
            } catch (ParseException e10) {
                throw new JsonSyntaxException("Failed parsing '" + nextString + "' as Date; at path " + aVar.getPreviousPath(), e10);
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public Date read(com.google.gson.stream.a aVar) {
        if (aVar.peek() == JsonToken.NULL) {
            aVar.nextNull();
            return null;
        }
        return a(aVar);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public void write(com.google.gson.stream.b bVar, Date date) {
        String format;
        if (date == null) {
            bVar.x();
            return;
        }
        DateFormat dateFormat = this.f19950a.get(0);
        synchronized (this.f19950a) {
            format = dateFormat.format(date);
        }
        bVar.I0(format);
    }
}
