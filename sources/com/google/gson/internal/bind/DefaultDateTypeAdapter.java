package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.d;
import com.google.gson.internal.i;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
/* loaded from: classes2.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter<T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f19951a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DateFormat> f19952b;

    private Date a(com.google.gson.stream.a aVar) {
        String nextString = aVar.nextString();
        synchronized (this.f19952b) {
            for (DateFormat dateFormat : this.f19952b) {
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
    public T read(com.google.gson.stream.a aVar) {
        if (aVar.peek() == JsonToken.NULL) {
            aVar.nextNull();
            return null;
        }
        return this.f19951a.d(a(aVar));
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public void write(com.google.gson.stream.b bVar, Date date) {
        String format;
        if (date == null) {
            bVar.x();
            return;
        }
        DateFormat dateFormat = this.f19952b.get(0);
        synchronized (this.f19952b) {
            format = dateFormat.format(date);
        }
        bVar.I0(format);
    }

    public String toString() {
        DateFormat dateFormat = this.f19952b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private DefaultDateTypeAdapter(b<T> bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f19952b = arrayList;
        Objects.requireNonNull(bVar);
        this.f19951a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private DefaultDateTypeAdapter(b<T> bVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f19952b = arrayList;
        Objects.requireNonNull(bVar);
        this.f19951a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (d.d()) {
            arrayList.add(i.c(i10, i11));
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class b<T extends Date> {

        /* renamed from: b  reason: collision with root package name */
        public static final b<Date> f19953b = new a(Date.class);

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f19954a;

        /* JADX INFO: Access modifiers changed from: protected */
        public b(Class<T> cls) {
            this.f19954a = cls;
        }

        private q c(DefaultDateTypeAdapter<T> defaultDateTypeAdapter) {
            return TypeAdapters.b(this.f19954a, defaultDateTypeAdapter);
        }

        public final q a(int i10, int i11) {
            return c(new DefaultDateTypeAdapter<>(this, i10, i11));
        }

        public final q b(String str) {
            return c(new DefaultDateTypeAdapter<>(this, str));
        }

        protected abstract T d(Date date);

        /* loaded from: classes2.dex */
        class a extends b<Date> {
            a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.b
            protected Date d(Date date) {
                return date;
            }
        }
    }
}
