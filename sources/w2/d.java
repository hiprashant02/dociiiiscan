package w2;

import com.ironsource.b9;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
/* compiled from: FastDateFormat.java */
/* loaded from: classes.dex */
public class d extends Format {

    /* renamed from: h  reason: collision with root package name */
    private static final Map f54045h = new HashMap(7);

    /* renamed from: i  reason: collision with root package name */
    private static final Map f54046i = new HashMap(7);

    /* renamed from: j  reason: collision with root package name */
    private static final Map f54047j = new HashMap(7);

    /* renamed from: k  reason: collision with root package name */
    private static final Map f54048k = new HashMap(7);

    /* renamed from: l  reason: collision with root package name */
    private static final Map f54049l = new HashMap(7);

    /* renamed from: a  reason: collision with root package name */
    private final String f54050a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeZone f54051b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f54052c;

    /* renamed from: d  reason: collision with root package name */
    private final Locale f54053d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f54054e;

    /* renamed from: f  reason: collision with root package name */
    private transient InterfaceC0735d[] f54055f;

    /* renamed from: g  reason: collision with root package name */
    private transient int f54056g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class a implements InterfaceC0735d {

        /* renamed from: a  reason: collision with root package name */
        private final char f54057a;

        a(char c10) {
            this.f54057a = c10;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 1;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f54057a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public interface b extends InterfaceC0735d {
        void c(StringBuffer stringBuffer, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class c implements b {

        /* renamed from: a  reason: collision with root package name */
        private final int f54058a;

        /* renamed from: b  reason: collision with root package name */
        private final int f54059b;

        c(int i10, int i11) {
            if (i11 >= 3) {
                this.f54058a = i10;
                this.f54059b = i11;
                return;
            }
            throw new IllegalArgumentException();
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 4;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(this.f54058a));
        }

        @Override // w2.d.b
        public final void c(StringBuffer stringBuffer, int i10) {
            int length;
            if (i10 < 100) {
                int i11 = this.f54059b;
                while (true) {
                    i11--;
                    if (i11 >= 2) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append((char) ((i10 / 10) + 48));
                        stringBuffer.append((char) ((i10 % 10) + 48));
                        return;
                    }
                }
            } else {
                if (i10 < 1000) {
                    length = 3;
                } else if (i10 > -1) {
                    length = Integer.toString(i10).length();
                } else {
                    throw new IllegalArgumentException("Negative values should not be possible" + i10);
                }
                int i12 = this.f54059b;
                while (true) {
                    i12--;
                    if (i12 >= length) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append(Integer.toString(i10));
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* renamed from: w2.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0735d {
        int a();

        void b(StringBuffer stringBuffer, Calendar calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class e implements InterfaceC0735d {

        /* renamed from: a  reason: collision with root package name */
        private final String f54060a;

        e(String str) {
            this.f54060a = str;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return this.f54060a.length();
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f54060a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class f implements InterfaceC0735d {

        /* renamed from: a  reason: collision with root package name */
        private final int f54061a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f54062b;

        f(int i10, String[] strArr) {
            this.f54061a = i10;
            this.f54062b = strArr;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            int length = this.f54062b.length;
            int i10 = 0;
            while (true) {
                length--;
                if (length >= 0) {
                    int length2 = this.f54062b[length].length();
                    if (length2 > i10) {
                        i10 = length2;
                    }
                } else {
                    return i10;
                }
            }
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f54062b[calendar.get(this.f54061a)]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private final TimeZone f54063a;

        /* renamed from: b  reason: collision with root package name */
        private final int f54064b;

        /* renamed from: c  reason: collision with root package name */
        private final Locale f54065c;

        g(TimeZone timeZone, boolean z10, int i10, Locale locale) {
            this.f54063a = timeZone;
            this.f54064b = z10 ? i10 | Integer.MIN_VALUE : i10;
            this.f54065c = locale;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (this.f54063a.equals(gVar.f54063a) && this.f54064b == gVar.f54064b && this.f54065c.equals(gVar.f54065c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f54064b * 31) + this.f54065c.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class h implements InterfaceC0735d {

        /* renamed from: a  reason: collision with root package name */
        private final TimeZone f54066a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f54067b;

        /* renamed from: c  reason: collision with root package name */
        private final Locale f54068c;

        /* renamed from: d  reason: collision with root package name */
        private final int f54069d;

        /* renamed from: e  reason: collision with root package name */
        private final String f54070e;

        /* renamed from: f  reason: collision with root package name */
        private final String f54071f;

        h(TimeZone timeZone, boolean z10, Locale locale, int i10) {
            this.f54066a = timeZone;
            this.f54067b = z10;
            this.f54068c = locale;
            this.f54069d = i10;
            if (z10) {
                this.f54070e = d.i(timeZone, false, i10, locale);
                this.f54071f = d.i(timeZone, true, i10, locale);
                return;
            }
            this.f54070e = null;
            this.f54071f = null;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            if (this.f54067b) {
                return Math.max(this.f54070e.length(), this.f54071f.length());
            }
            if (this.f54069d == 0) {
                return 4;
            }
            return 40;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            if (this.f54067b) {
                if (this.f54066a.useDaylightTime() && calendar.get(16) != 0) {
                    stringBuffer.append(this.f54071f);
                    return;
                } else {
                    stringBuffer.append(this.f54070e);
                    return;
                }
            }
            TimeZone timeZone = calendar.getTimeZone();
            if (timeZone.useDaylightTime() && calendar.get(16) != 0) {
                stringBuffer.append(d.i(timeZone, true, this.f54069d, this.f54068c));
            } else {
                stringBuffer.append(d.i(timeZone, false, this.f54069d, this.f54068c));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class i implements InterfaceC0735d {

        /* renamed from: b  reason: collision with root package name */
        static final i f54072b = new i(true);

        /* renamed from: c  reason: collision with root package name */
        static final i f54073c = new i(false);

        /* renamed from: a  reason: collision with root package name */
        final boolean f54074a;

        i(boolean z10) {
            this.f54074a = z10;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 5;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            int i10 = calendar.get(15) + calendar.get(16);
            if (i10 < 0) {
                stringBuffer.append('-');
                i10 = -i10;
            } else {
                stringBuffer.append('+');
            }
            int i11 = i10 / 3600000;
            stringBuffer.append((char) ((i11 / 10) + 48));
            stringBuffer.append((char) ((i11 % 10) + 48));
            if (this.f54074a) {
                stringBuffer.append(':');
            }
            int i12 = (i10 / 60000) - (i11 * 60);
            stringBuffer.append((char) ((i12 / 10) + 48));
            stringBuffer.append((char) ((i12 % 10) + 48));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class j implements b {

        /* renamed from: a  reason: collision with root package name */
        private final b f54075a;

        j(b bVar) {
            this.f54075a = bVar;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return this.f54075a.a();
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            int i10 = calendar.get(10);
            if (i10 == 0) {
                i10 = calendar.getLeastMaximum(10) + 1;
            }
            this.f54075a.c(stringBuffer, i10);
        }

        @Override // w2.d.b
        public void c(StringBuffer stringBuffer, int i10) {
            this.f54075a.c(stringBuffer, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class k implements b {

        /* renamed from: a  reason: collision with root package name */
        private final b f54076a;

        k(b bVar) {
            this.f54076a = bVar;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return this.f54076a.a();
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            int i10 = calendar.get(11);
            if (i10 == 0) {
                i10 = calendar.getMaximum(11) + 1;
            }
            this.f54076a.c(stringBuffer, i10);
        }

        @Override // w2.d.b
        public void c(StringBuffer stringBuffer, int i10) {
            this.f54076a.c(stringBuffer, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class l implements b {

        /* renamed from: a  reason: collision with root package name */
        static final l f54077a = new l();

        l() {
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 2;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(2) + 1);
        }

        @Override // w2.d.b
        public final void c(StringBuffer stringBuffer, int i10) {
            stringBuffer.append((char) ((i10 / 10) + 48));
            stringBuffer.append((char) ((i10 % 10) + 48));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class m implements b {

        /* renamed from: a  reason: collision with root package name */
        private final int f54078a;

        m(int i10) {
            this.f54078a = i10;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 2;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(this.f54078a));
        }

        @Override // w2.d.b
        public final void c(StringBuffer stringBuffer, int i10) {
            if (i10 < 100) {
                stringBuffer.append((char) ((i10 / 10) + 48));
                stringBuffer.append((char) ((i10 % 10) + 48));
                return;
            }
            stringBuffer.append(Integer.toString(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class n implements b {

        /* renamed from: a  reason: collision with root package name */
        static final n f54079a = new n();

        n() {
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 2;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, Integer.valueOf(calendar.get(1)).intValue());
        }

        @Override // w2.d.b
        public final void c(StringBuffer stringBuffer, int i10) {
            stringBuffer.append((char) ((i10 / 10) + 48));
            stringBuffer.append((char) ((i10 % 10) + 48));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class o implements b {

        /* renamed from: a  reason: collision with root package name */
        static final o f54080a = new o();

        o() {
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 2;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(2) + 1);
        }

        @Override // w2.d.b
        public final void c(StringBuffer stringBuffer, int i10) {
            if (i10 < 10) {
                stringBuffer.append((char) (i10 + 48));
                return;
            }
            stringBuffer.append((char) ((i10 / 10) + 48));
            stringBuffer.append((char) ((i10 % 10) + 48));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FastDateFormat.java */
    /* loaded from: classes.dex */
    public static class p implements b {

        /* renamed from: a  reason: collision with root package name */
        private final int f54081a;

        p(int i10) {
            this.f54081a = i10;
        }

        @Override // w2.d.InterfaceC0735d
        public int a() {
            return 4;
        }

        @Override // w2.d.InterfaceC0735d
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(this.f54081a));
        }

        @Override // w2.d.b
        public final void c(StringBuffer stringBuffer, int i10) {
            if (i10 < 10) {
                stringBuffer.append((char) (i10 + 48));
            } else if (i10 < 100) {
                stringBuffer.append((char) ((i10 / 10) + 48));
                stringBuffer.append((char) ((i10 % 10) + 48));
            } else {
                stringBuffer.append(Integer.toString(i10));
            }
        }
    }

    protected d(String str, TimeZone timeZone, Locale locale) {
        boolean z10;
        if (str != null) {
            this.f54050a = str;
            if (timeZone != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f54052c = z10;
            this.f54051b = timeZone == null ? TimeZone.getDefault() : timeZone;
            this.f54054e = locale != null;
            this.f54053d = locale == null ? Locale.getDefault() : locale;
            return;
        }
        throw new IllegalArgumentException("The pattern must not be null");
    }

    public static d g(String str) {
        return h(str, null, null);
    }

    public static synchronized d h(String str, TimeZone timeZone, Locale locale) {
        d dVar;
        synchronized (d.class) {
            dVar = new d(str, timeZone, locale);
            Map map = f54045h;
            d dVar2 = (d) map.get(dVar);
            if (dVar2 == null) {
                dVar.j();
                map.put(dVar, dVar);
            } else {
                dVar = dVar2;
            }
        }
        return dVar;
    }

    static synchronized String i(TimeZone timeZone, boolean z10, int i10, Locale locale) {
        String str;
        synchronized (d.class) {
            g gVar = new g(timeZone, z10, i10, locale);
            Map map = f54049l;
            str = (String) map.get(gVar);
            if (str == null) {
                str = timeZone.getDisplayName(z10, i10, locale);
                map.put(gVar, str);
            }
        }
        return str;
    }

    protected StringBuffer a(Calendar calendar, StringBuffer stringBuffer) {
        for (InterfaceC0735d interfaceC0735d : this.f54055f) {
            interfaceC0735d.b(stringBuffer, calendar);
        }
        return stringBuffer;
    }

    public String b(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f54051b);
        gregorianCalendar.setTime(date);
        return a(gregorianCalendar, new StringBuffer(this.f54056g)).toString();
    }

    public StringBuffer c(long j10, StringBuffer stringBuffer) {
        return e(new Date(j10), stringBuffer);
    }

    public StringBuffer d(Calendar calendar, StringBuffer stringBuffer) {
        if (this.f54052c) {
            calendar.getTime();
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.f54051b);
        }
        return a(calendar, stringBuffer);
    }

    public StringBuffer e(Date date, StringBuffer stringBuffer) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f54051b);
        gregorianCalendar.setTime(date);
        return a(gregorianCalendar, stringBuffer);
    }

    public boolean equals(Object obj) {
        TimeZone timeZone;
        TimeZone timeZone2;
        Locale locale;
        Locale locale2;
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f54050a;
        String str2 = dVar.f54050a;
        if ((str != str2 && !str.equals(str2)) || (((timeZone = this.f54051b) != (timeZone2 = dVar.f54051b) && !timeZone.equals(timeZone2)) || (((locale = this.f54053d) != (locale2 = dVar.f54053d) && !locale.equals(locale2)) || this.f54052c != dVar.f54052c || this.f54054e != dVar.f54054e))) {
            return false;
        }
        return true;
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        String name;
        if (obj instanceof Date) {
            return e((Date) obj, stringBuffer);
        }
        if (obj instanceof Calendar) {
            return d((Calendar) obj, stringBuffer);
        }
        if (obj instanceof Long) {
            return c(((Long) obj).longValue(), stringBuffer);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unknown class: ");
        if (obj == null) {
            name = "<null>";
        } else {
            name = obj.getClass().getName();
        }
        sb2.append(name);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        return this.f54050a.hashCode() + 0 + this.f54051b.hashCode() + (this.f54052c ? 1 : 0) + this.f54053d.hashCode() + (this.f54054e ? 1 : 0);
    }

    protected void j() {
        List k10 = k();
        InterfaceC0735d[] interfaceC0735dArr = (InterfaceC0735d[]) k10.toArray(new InterfaceC0735d[k10.size()]);
        this.f54055f = interfaceC0735dArr;
        int length = interfaceC0735dArr.length;
        int i10 = 0;
        while (true) {
            length--;
            if (length >= 0) {
                i10 += this.f54055f[length].a();
            } else {
                this.f54056g = i10;
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [w2.d$f] */
    /* JADX WARN: Type inference failed for: r11v16, types: [w2.d$f] */
    /* JADX WARN: Type inference failed for: r9v12, types: [w2.d$e] */
    /* JADX WARN: Type inference failed for: r9v13, types: [w2.d$a] */
    /* JADX WARN: Type inference failed for: r9v15, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v17, types: [w2.d$o] */
    /* JADX WARN: Type inference failed for: r9v18, types: [w2.d$l] */
    /* JADX WARN: Type inference failed for: r9v20, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v21, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v23, types: [w2.d$i] */
    /* JADX WARN: Type inference failed for: r9v24, types: [w2.d$i] */
    /* JADX WARN: Type inference failed for: r9v25, types: [w2.d$f] */
    /* JADX WARN: Type inference failed for: r9v27, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v28, types: [w2.d$j] */
    /* JADX WARN: Type inference failed for: r9v31, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v33, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v35, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v39, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v40, types: [w2.d$f] */
    /* JADX WARN: Type inference failed for: r9v42, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v43, types: [w2.d$f] */
    /* JADX WARN: Type inference failed for: r9v44, types: [w2.d$b] */
    /* JADX WARN: Type inference failed for: r9v5, types: [w2.d$h] */
    /* JADX WARN: Type inference failed for: r9v6, types: [w2.d$h] */
    protected List k() {
        int i10;
        b bVar;
        b bVar2;
        ?? eVar;
        k kVar;
        String[] strArr;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.f54053d);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.f54050a.length();
        int[] iArr = new int[1];
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            iArr[i11] = i12;
            String l10 = l(this.f54050a, iArr);
            int i13 = iArr[i11];
            int length2 = l10.length();
            if (length2 != 0) {
                char charAt = l10.charAt(i11);
                if (charAt != 'y') {
                    if (charAt != 'z') {
                        switch (charAt) {
                            case '\'':
                                String substring = l10.substring(1);
                                if (substring.length() == 1) {
                                    eVar = new a(substring.charAt(0));
                                } else {
                                    eVar = new e(substring);
                                }
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'K':
                                eVar = m(10, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'M':
                                if (length2 >= 4) {
                                    kVar = new f(2, months);
                                } else if (length2 == 3) {
                                    kVar = new f(2, shortMonths);
                                } else {
                                    if (length2 == 2) {
                                        eVar = l.f54077a;
                                    } else {
                                        eVar = o.f54080a;
                                    }
                                    kVar = eVar;
                                }
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'S':
                                eVar = m(14, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'W':
                                eVar = m(4, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'Z':
                                if (length2 == 1) {
                                    eVar = i.f54073c;
                                } else {
                                    eVar = i.f54072b;
                                }
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'a':
                                eVar = new f(9, amPmStrings);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'd':
                                eVar = m(5, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'h':
                                eVar = new j(m(10, length2));
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'k':
                                kVar = new k(m(11, length2));
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'm':
                                eVar = m(12, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 's':
                                eVar = m(13, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            case 'w':
                                eVar = m(3, length2);
                                kVar = eVar;
                                bVar = kVar;
                                i10 = 0;
                                break;
                            default:
                                switch (charAt) {
                                    case 'D':
                                        eVar = m(6, length2);
                                        kVar = eVar;
                                        bVar = kVar;
                                        i10 = 0;
                                        break;
                                    case 'E':
                                        if (length2 < 4) {
                                            strArr = shortWeekdays;
                                        } else {
                                            strArr = weekdays;
                                        }
                                        eVar = new f(7, strArr);
                                        kVar = eVar;
                                        bVar = kVar;
                                        i10 = 0;
                                        break;
                                    case 'F':
                                        eVar = m(8, length2);
                                        kVar = eVar;
                                        bVar = kVar;
                                        i10 = 0;
                                        break;
                                    case 'G':
                                        i10 = 0;
                                        bVar2 = new f(0, eras);
                                        break;
                                    case 'H':
                                        eVar = m(11, length2);
                                        kVar = eVar;
                                        bVar = kVar;
                                        i10 = 0;
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Illegal pattern component: " + l10);
                                }
                                bVar = bVar2;
                                break;
                        }
                    } else if (length2 >= 4) {
                        bVar = new h(this.f54051b, this.f54052c, this.f54053d, 1);
                        i10 = 0;
                    } else {
                        i10 = 0;
                        bVar2 = new h(this.f54051b, this.f54052c, this.f54053d, 0);
                        bVar = bVar2;
                    }
                } else {
                    i10 = 0;
                    if (length2 >= 4) {
                        bVar = m(1, length2);
                    } else {
                        bVar = n.f54079a;
                    }
                }
                arrayList.add(bVar);
                i12 = i13 + 1;
                i11 = i10;
            } else {
                return arrayList;
            }
        }
        return arrayList;
    }

    protected String l(String str, int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = iArr[0];
        int length = str.length();
        char charAt = str.charAt(i10);
        if ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z')) {
            stringBuffer.append(charAt);
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= length || str.charAt(i11) != charAt) {
                    break;
                }
                stringBuffer.append(charAt);
                i10 = i11;
            }
        } else {
            stringBuffer.append('\'');
            boolean z10 = false;
            while (i10 < length) {
                char charAt2 = str.charAt(i10);
                if (charAt2 == '\'') {
                    int i12 = i10 + 1;
                    if (i12 < length && str.charAt(i12) == '\'') {
                        stringBuffer.append(charAt2);
                        i10 = i12;
                    } else {
                        z10 = !z10;
                    }
                } else if (!z10 && ((charAt2 >= 'A' && charAt2 <= 'Z') || (charAt2 >= 'a' && charAt2 <= 'z'))) {
                    i10--;
                    break;
                } else {
                    stringBuffer.append(charAt2);
                }
                i10++;
            }
        }
        iArr[0] = i10;
        return stringBuffer.toString();
    }

    protected b m(int i10, int i11) {
        if (i11 != 1) {
            if (i11 != 2) {
                return new c(i10, i11);
            }
            return new m(i10);
        }
        return new p(i10);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        parsePosition.setIndex(0);
        parsePosition.setErrorIndex(0);
        return null;
    }

    public String toString() {
        return "FastDateFormat[" + this.f54050a + b9.i.f23668e;
    }
}
