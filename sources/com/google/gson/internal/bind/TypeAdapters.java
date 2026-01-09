package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.i;
import com.google.gson.internal.f;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import com.ironsource.b9;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import md.c;
/* loaded from: classes2.dex */
public final class TypeAdapters {
    public static final TypeAdapter<BigInteger> A;
    public static final TypeAdapter<f> B;
    public static final q C;
    public static final TypeAdapter<StringBuilder> D;
    public static final q E;
    public static final TypeAdapter<StringBuffer> F;
    public static final q G;
    public static final TypeAdapter<URL> H;
    public static final q I;
    public static final TypeAdapter<URI> J;
    public static final q K;
    public static final TypeAdapter<InetAddress> L;
    public static final q M;
    public static final TypeAdapter<UUID> N;
    public static final q O;
    public static final TypeAdapter<Currency> P;
    public static final q Q;
    public static final TypeAdapter<Calendar> R;
    public static final q S;
    public static final TypeAdapter<Locale> T;
    public static final q U;
    public static final TypeAdapter<i> V;
    public static final q W;
    public static final q X;

    /* renamed from: a  reason: collision with root package name */
    public static final TypeAdapter<Class> f20013a;

    /* renamed from: b  reason: collision with root package name */
    public static final q f20014b;

    /* renamed from: c  reason: collision with root package name */
    public static final TypeAdapter<BitSet> f20015c;

    /* renamed from: d  reason: collision with root package name */
    public static final q f20016d;

    /* renamed from: e  reason: collision with root package name */
    public static final TypeAdapter<Boolean> f20017e;

    /* renamed from: f  reason: collision with root package name */
    public static final TypeAdapter<Boolean> f20018f;

    /* renamed from: g  reason: collision with root package name */
    public static final q f20019g;

    /* renamed from: h  reason: collision with root package name */
    public static final TypeAdapter<Number> f20020h;

    /* renamed from: i  reason: collision with root package name */
    public static final q f20021i;

    /* renamed from: j  reason: collision with root package name */
    public static final TypeAdapter<Number> f20022j;

    /* renamed from: k  reason: collision with root package name */
    public static final q f20023k;

    /* renamed from: l  reason: collision with root package name */
    public static final TypeAdapter<Number> f20024l;

    /* renamed from: m  reason: collision with root package name */
    public static final q f20025m;

    /* renamed from: n  reason: collision with root package name */
    public static final TypeAdapter<AtomicInteger> f20026n;

    /* renamed from: o  reason: collision with root package name */
    public static final q f20027o;

    /* renamed from: p  reason: collision with root package name */
    public static final TypeAdapter<AtomicBoolean> f20028p;

    /* renamed from: q  reason: collision with root package name */
    public static final q f20029q;

    /* renamed from: r  reason: collision with root package name */
    public static final TypeAdapter<AtomicIntegerArray> f20030r;

    /* renamed from: s  reason: collision with root package name */
    public static final q f20031s;

    /* renamed from: t  reason: collision with root package name */
    public static final TypeAdapter<Number> f20032t;

    /* renamed from: u  reason: collision with root package name */
    public static final TypeAdapter<Number> f20033u;

    /* renamed from: v  reason: collision with root package name */
    public static final TypeAdapter<Number> f20034v;

    /* renamed from: w  reason: collision with root package name */
    public static final TypeAdapter<Character> f20035w;

    /* renamed from: x  reason: collision with root package name */
    public static final q f20036x;

    /* renamed from: y  reason: collision with root package name */
    public static final TypeAdapter<String> f20037y;

    /* renamed from: z  reason: collision with root package name */
    public static final TypeAdapter<BigDecimal> f20038z;

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 extends TypeAdapter<Class> {
        AnonymousClass1() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Class read(com.google.gson.stream.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$10  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass10 extends TypeAdapter<AtomicIntegerArray> {
        AnonymousClass10() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public AtomicIntegerArray read(com.google.gson.stream.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.beginArray();
            while (aVar.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.nextInt()));
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException(e10);
                }
            }
            aVar.endArray();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, AtomicIntegerArray atomicIntegerArray) {
            bVar.d();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.B0(atomicIntegerArray.get(i10));
            }
            bVar.n();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$11  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass11 extends TypeAdapter<Number> {
        AnonymousClass11() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return Long.valueOf(aVar.nextLong());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
            } else {
                bVar.B0(number.longValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$12  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass12 extends TypeAdapter<Number> {
        AnonymousClass12() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return Float.valueOf((float) aVar.nextDouble());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            bVar.G0(number);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$13  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass13 extends TypeAdapter<Number> {
        AnonymousClass13() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return Double.valueOf(aVar.nextDouble());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
            } else {
                bVar.u0(number.doubleValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$14  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass14 extends TypeAdapter<Character> {
        AnonymousClass14() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Character read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            if (nextString.length() == 1) {
                return Character.valueOf(nextString.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + nextString + "; at " + aVar.getPreviousPath());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Character ch2) {
            String valueOf;
            if (ch2 == null) {
                valueOf = null;
            } else {
                valueOf = String.valueOf(ch2);
            }
            bVar.I0(valueOf);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$15  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass15 extends TypeAdapter<String> {
        AnonymousClass15() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public String read(com.google.gson.stream.a aVar) {
            JsonToken peek = aVar.peek();
            if (peek == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            } else if (peek == JsonToken.BOOLEAN) {
                return Boolean.toString(aVar.nextBoolean());
            } else {
                return aVar.nextString();
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, String str) {
            bVar.I0(str);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$16  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass16 extends TypeAdapter<BigDecimal> {
        AnonymousClass16() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public BigDecimal read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            try {
                return new BigDecimal(nextString);
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException("Failed parsing '" + nextString + "' as BigDecimal; at path " + aVar.getPreviousPath(), e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, BigDecimal bigDecimal) {
            bVar.G0(bigDecimal);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$17  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass17 extends TypeAdapter<BigInteger> {
        AnonymousClass17() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public BigInteger read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            try {
                return new BigInteger(nextString);
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException("Failed parsing '" + nextString + "' as BigInteger; at path " + aVar.getPreviousPath(), e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, BigInteger bigInteger) {
            bVar.G0(bigInteger);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$18  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass18 extends TypeAdapter<f> {
        AnonymousClass18() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public f read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return new f(aVar.nextString());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, f fVar) {
            bVar.G0(fVar);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$19  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass19 extends TypeAdapter<StringBuilder> {
        AnonymousClass19() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public StringBuilder read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return new StringBuilder(aVar.nextString());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, StringBuilder sb2) {
            String sb3;
            if (sb2 == null) {
                sb3 = null;
            } else {
                sb3 = sb2.toString();
            }
            bVar.I0(sb3);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass2 extends TypeAdapter<BitSet> {
        AnonymousClass2() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public BitSet read(com.google.gson.stream.a aVar) {
            BitSet bitSet = new BitSet();
            aVar.beginArray();
            JsonToken peek = aVar.peek();
            int i10 = 0;
            while (peek != JsonToken.END_ARRAY) {
                int i11 = a.f20058a[peek.ordinal()];
                boolean z10 = true;
                if (i11 != 1 && i11 != 2) {
                    if (i11 == 3) {
                        z10 = aVar.nextBoolean();
                    } else {
                        throw new JsonSyntaxException("Invalid bitset value type: " + peek + "; at path " + aVar.getPath());
                    }
                } else {
                    int nextInt = aVar.nextInt();
                    if (nextInt == 0) {
                        z10 = false;
                    } else if (nextInt != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + nextInt + ", expected 0 or 1; at path " + aVar.getPreviousPath());
                    }
                }
                if (z10) {
                    bitSet.set(i10);
                }
                i10++;
                peek = aVar.peek();
            }
            aVar.endArray();
            return bitSet;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, BitSet bitSet) {
            bVar.d();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.B0(bitSet.get(i10) ? 1L : 0L);
            }
            bVar.n();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$20  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass20 extends TypeAdapter<StringBuffer> {
        AnonymousClass20() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public StringBuffer read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return new StringBuffer(aVar.nextString());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, StringBuffer stringBuffer) {
            String stringBuffer2;
            if (stringBuffer == null) {
                stringBuffer2 = null;
            } else {
                stringBuffer2 = stringBuffer.toString();
            }
            bVar.I0(stringBuffer2);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$21  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass21 extends TypeAdapter<URL> {
        AnonymousClass21() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public URL read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            if ("null".equals(nextString)) {
                return null;
            }
            return new URL(nextString);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, URL url) {
            String externalForm;
            if (url == null) {
                externalForm = null;
            } else {
                externalForm = url.toExternalForm();
            }
            bVar.I0(externalForm);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$22  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass22 extends TypeAdapter<URI> {
        AnonymousClass22() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public URI read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                String nextString = aVar.nextString();
                if ("null".equals(nextString)) {
                    return null;
                }
                return new URI(nextString);
            } catch (URISyntaxException e10) {
                throw new JsonIOException(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, URI uri) {
            String aSCIIString;
            if (uri == null) {
                aSCIIString = null;
            } else {
                aSCIIString = uri.toASCIIString();
            }
            bVar.I0(aSCIIString);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$23  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass23 extends TypeAdapter<InetAddress> {
        AnonymousClass23() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public InetAddress read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return InetAddress.getByName(aVar.nextString());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, InetAddress inetAddress) {
            String hostAddress;
            if (inetAddress == null) {
                hostAddress = null;
            } else {
                hostAddress = inetAddress.getHostAddress();
            }
            bVar.I0(hostAddress);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$24  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass24 extends TypeAdapter<UUID> {
        AnonymousClass24() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public UUID read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            try {
                return UUID.fromString(nextString);
            } catch (IllegalArgumentException e10) {
                throw new JsonSyntaxException("Failed parsing '" + nextString + "' as UUID; at path " + aVar.getPreviousPath(), e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, UUID uuid) {
            String uuid2;
            if (uuid == null) {
                uuid2 = null;
            } else {
                uuid2 = uuid.toString();
            }
            bVar.I0(uuid2);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$25  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass25 extends TypeAdapter<Currency> {
        AnonymousClass25() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Currency read(com.google.gson.stream.a aVar) {
            String nextString = aVar.nextString();
            try {
                return Currency.getInstance(nextString);
            } catch (IllegalArgumentException e10) {
                throw new JsonSyntaxException("Failed parsing '" + nextString + "' as Currency; at path " + aVar.getPreviousPath(), e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Currency currency) {
            bVar.I0(currency.getCurrencyCode());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$26  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass26 extends TypeAdapter<Calendar> {
        AnonymousClass26() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Calendar read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            aVar.beginObject();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (aVar.peek() != JsonToken.END_OBJECT) {
                String nextName = aVar.nextName();
                int nextInt = aVar.nextInt();
                if ("year".equals(nextName)) {
                    i10 = nextInt;
                } else if ("month".equals(nextName)) {
                    i11 = nextInt;
                } else if ("dayOfMonth".equals(nextName)) {
                    i12 = nextInt;
                } else if ("hourOfDay".equals(nextName)) {
                    i13 = nextInt;
                } else if ("minute".equals(nextName)) {
                    i14 = nextInt;
                } else if ("second".equals(nextName)) {
                    i15 = nextInt;
                }
            }
            aVar.endObject();
            return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Calendar calendar) {
            if (calendar == null) {
                bVar.x();
                return;
            }
            bVar.f();
            bVar.v("year");
            bVar.B0(calendar.get(1));
            bVar.v("month");
            bVar.B0(calendar.get(2));
            bVar.v("dayOfMonth");
            bVar.B0(calendar.get(5));
            bVar.v("hourOfDay");
            bVar.B0(calendar.get(11));
            bVar.v("minute");
            bVar.B0(calendar.get(12));
            bVar.v("second");
            bVar.B0(calendar.get(13));
            bVar.q();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$27  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass27 extends TypeAdapter<Locale> {
        AnonymousClass27() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Locale read(com.google.gson.stream.a aVar) {
            String str;
            String str2;
            String str3 = null;
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.nextString(), "_");
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            } else {
                str = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str2 = stringTokenizer.nextToken();
            } else {
                str2 = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str3 = stringTokenizer.nextToken();
            }
            if (str2 == null && str3 == null) {
                return new Locale(str);
            }
            if (str3 == null) {
                return new Locale(str, str2);
            }
            return new Locale(str, str2, str3);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Locale locale) {
            String locale2;
            if (locale == null) {
                locale2 = null;
            } else {
                locale2 = locale.toString();
            }
            bVar.I0(locale2);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$28  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass28 extends TypeAdapter<i> {
        AnonymousClass28() {
        }

        private i b(com.google.gson.stream.a aVar, JsonToken jsonToken) {
            int i10 = a.f20058a[jsonToken.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 6) {
                            aVar.nextNull();
                            return j.f20146a;
                        }
                        throw new IllegalStateException("Unexpected token: " + jsonToken);
                    }
                    return new m(Boolean.valueOf(aVar.nextBoolean()));
                }
                return new m(aVar.nextString());
            }
            return new m(new f(aVar.nextString()));
        }

        private i c(com.google.gson.stream.a aVar, JsonToken jsonToken) {
            int i10 = a.f20058a[jsonToken.ordinal()];
            if (i10 != 4) {
                if (i10 != 5) {
                    return null;
                }
                aVar.beginObject();
                return new k();
            }
            aVar.beginArray();
            return new com.google.gson.f();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public i read(com.google.gson.stream.a aVar) {
            String str;
            boolean z10;
            if (aVar instanceof com.google.gson.internal.bind.a) {
                return ((com.google.gson.internal.bind.a) aVar).c();
            }
            JsonToken peek = aVar.peek();
            i c10 = c(aVar, peek);
            if (c10 == null) {
                return b(aVar, peek);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.hasNext()) {
                    if (c10 instanceof k) {
                        str = aVar.nextName();
                    } else {
                        str = null;
                    }
                    JsonToken peek2 = aVar.peek();
                    i c11 = c(aVar, peek2);
                    if (c11 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c11 == null) {
                        c11 = b(aVar, peek2);
                    }
                    if (c10 instanceof com.google.gson.f) {
                        ((com.google.gson.f) c10).o(c11);
                    } else {
                        ((k) c10).o(str, c11);
                    }
                    if (z10) {
                        arrayDeque.addLast(c10);
                        c10 = c11;
                    }
                } else {
                    if (c10 instanceof com.google.gson.f) {
                        aVar.endArray();
                    } else {
                        aVar.endObject();
                    }
                    if (arrayDeque.isEmpty()) {
                        return c10;
                    }
                    c10 = (i) arrayDeque.removeLast();
                }
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: d */
        public void write(com.google.gson.stream.b bVar, i iVar) {
            if (iVar != null && !iVar.l()) {
                if (iVar.n()) {
                    m h10 = iVar.h();
                    if (h10.s()) {
                        bVar.G0(h10.p());
                        return;
                    } else if (h10.q()) {
                        bVar.R0(h10.b());
                        return;
                    } else {
                        bVar.I0(h10.j());
                        return;
                    }
                } else if (iVar.k()) {
                    bVar.d();
                    Iterator<i> it2 = iVar.f().iterator();
                    while (it2.hasNext()) {
                        write(bVar, it2.next());
                    }
                    bVar.n();
                    return;
                } else if (iVar.m()) {
                    bVar.f();
                    for (Map.Entry<String, i> entry : iVar.g().r()) {
                        bVar.v(entry.getKey());
                        write(bVar, entry.getValue());
                    }
                    bVar.q();
                    return;
                } else {
                    throw new IllegalArgumentException("Couldn't write " + iVar.getClass());
                }
            }
            bVar.x();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$29  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass29 implements q {
        AnonymousClass29() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            Class rawType = aVar.getRawType();
            if (Enum.class.isAssignableFrom(rawType) && rawType != Enum.class) {
                if (!rawType.isEnum()) {
                    rawType = (Class<? super Object>) rawType.getSuperclass();
                }
                return new EnumTypeAdapter(rawType);
            }
            return null;
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass3 extends TypeAdapter<Boolean> {
        AnonymousClass3() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Boolean read(com.google.gson.stream.a aVar) {
            JsonToken peek = aVar.peek();
            if (peek == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            } else if (peek == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.nextString()));
            } else {
                return Boolean.valueOf(aVar.nextBoolean());
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Boolean bool) {
            bVar.C0(bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$30  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass30 implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f20039a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f20040b;

        AnonymousClass30(com.google.gson.reflect.a aVar, TypeAdapter typeAdapter) {
            this.f20039a = aVar;
            this.f20040b = typeAdapter;
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.equals(this.f20039a)) {
                return this.f20040b;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$31  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass31 implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f20041a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f20042b;

        AnonymousClass31(Class cls, TypeAdapter typeAdapter) {
            this.f20041a = cls;
            this.f20042b = typeAdapter;
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == this.f20041a) {
                return this.f20042b;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f20041a.getName() + ",adapter=" + this.f20042b + b9.i.f23668e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$32  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass32 implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f20043a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f20044b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f20045c;

        AnonymousClass32(Class cls, Class cls2, TypeAdapter typeAdapter) {
            this.f20043a = cls;
            this.f20044b = cls2;
            this.f20045c = typeAdapter;
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType != this.f20043a && rawType != this.f20044b) {
                return null;
            }
            return this.f20045c;
        }

        public String toString() {
            return "Factory[type=" + this.f20044b.getName() + "+" + this.f20043a.getName() + ",adapter=" + this.f20045c + b9.i.f23668e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$33  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass33 implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f20046a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f20047b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f20048c;

        AnonymousClass33(Class cls, Class cls2, TypeAdapter typeAdapter) {
            this.f20046a = cls;
            this.f20047b = cls2;
            this.f20048c = typeAdapter;
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (rawType != this.f20046a && rawType != this.f20047b) {
                return null;
            }
            return this.f20048c;
        }

        public String toString() {
            return "Factory[type=" + this.f20046a.getName() + "+" + this.f20047b.getName() + ",adapter=" + this.f20048c + b9.i.f23668e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$34  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass34 implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f20049a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f20050b;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* renamed from: com.google.gson.internal.bind.TypeAdapters$34$1  reason: invalid class name */
        /* loaded from: classes2.dex */
        class AnonymousClass1<T1> extends TypeAdapter<T1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f20051a;

            AnonymousClass1(Class cls) {
                this.f20051a = cls;
            }

            @Override // com.google.gson.TypeAdapter
            public T1 read(com.google.gson.stream.a aVar) {
                T1 t12 = (T1) AnonymousClass34.this.f20050b.read(aVar);
                if (t12 != null && !this.f20051a.isInstance(t12)) {
                    throw new JsonSyntaxException("Expected a " + this.f20051a.getName() + " but was " + t12.getClass().getName() + "; at path " + aVar.getPreviousPath());
                }
                return t12;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.b bVar, T1 t12) {
                AnonymousClass34.this.f20050b.write(bVar, t12);
            }
        }

        AnonymousClass34(Class cls, TypeAdapter typeAdapter) {
            this.f20049a = cls;
            this.f20050b = typeAdapter;
        }

        @Override // com.google.gson.q
        public <T2> TypeAdapter<T2> create(Gson gson, com.google.gson.reflect.a<T2> aVar) {
            Class<? super T2> rawType = aVar.getRawType();
            if (!this.f20049a.isAssignableFrom(rawType)) {
                return null;
            }
            return new AnonymousClass1(rawType);
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f20049a.getName() + ",adapter=" + this.f20050b + b9.i.f23668e;
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass4 extends TypeAdapter<Boolean> {
        AnonymousClass4() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Boolean read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return Boolean.valueOf(aVar.nextString());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Boolean bool) {
            String bool2;
            if (bool == null) {
                bool2 = "null";
            } else {
                bool2 = bool.toString();
            }
            bVar.I0(bool2);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass5 extends TypeAdapter<Number> {
        AnonymousClass5() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                int nextInt = aVar.nextInt();
                if (nextInt <= 255 && nextInt >= -128) {
                    return Byte.valueOf((byte) nextInt);
                }
                throw new JsonSyntaxException("Lossy conversion from " + nextInt + " to byte; at path " + aVar.getPreviousPath());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
            } else {
                bVar.B0(number.byteValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$6  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass6 extends TypeAdapter<Number> {
        AnonymousClass6() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                int nextInt = aVar.nextInt();
                if (nextInt <= 65535 && nextInt >= -32768) {
                    return Short.valueOf((short) nextInt);
                }
                throw new JsonSyntaxException("Lossy conversion from " + nextInt + " to short; at path " + aVar.getPreviousPath());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
            } else {
                bVar.B0(number.shortValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass7 extends TypeAdapter<Number> {
        AnonymousClass7() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(aVar.nextInt());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, Number number) {
            if (number == null) {
                bVar.x();
            } else {
                bVar.B0(number.intValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$8  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass8 extends TypeAdapter<AtomicInteger> {
        AnonymousClass8() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public AtomicInteger read(com.google.gson.stream.a aVar) {
            try {
                return new AtomicInteger(aVar.nextInt());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, AtomicInteger atomicInteger) {
            bVar.B0(atomicInteger.get());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$9  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass9 extends TypeAdapter<AtomicBoolean> {
        AnonymousClass9() {
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public AtomicBoolean read(com.google.gson.stream.a aVar) {
            return new AtomicBoolean(aVar.nextBoolean());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, AtomicBoolean atomicBoolean) {
            bVar.R0(atomicBoolean.get());
        }
    }

    /* loaded from: classes2.dex */
    private static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f20053a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, T> f20054b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private final Map<T, String> f20055c = new HashMap();

        /* loaded from: classes2.dex */
        class a implements PrivilegedAction<Field[]> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f20056a;

            a(Class cls) {
                this.f20056a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a */
            public Field[] run() {
                Field[] declaredFields = this.f20056a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public EnumTypeAdapter(Class<T> cls) {
            Field[] fieldArr;
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String name = r42.name();
                    String str = r42.toString();
                    c cVar = (c) field.getAnnotation(c.class);
                    if (cVar != null) {
                        name = cVar.value();
                        for (String str2 : cVar.alternate()) {
                            this.f20053a.put(str2, r42);
                        }
                    }
                    this.f20053a.put(name, r42);
                    this.f20054b.put(str, r42);
                    this.f20055c.put(r42, name);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public T read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            String nextString = aVar.nextString();
            T t10 = this.f20053a.get(nextString);
            if (t10 == null) {
                return this.f20054b.get(nextString);
            }
            return t10;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public void write(com.google.gson.stream.b bVar, T t10) {
            String str;
            if (t10 == null) {
                str = null;
            } else {
                str = this.f20055c.get(t10);
            }
            bVar.I0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20058a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f20058a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20058a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20058a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20058a[JsonToken.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20058a[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20058a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        TypeAdapter<Class> nullSafe = new AnonymousClass1().nullSafe();
        f20013a = nullSafe;
        f20014b = b(Class.class, nullSafe);
        TypeAdapter<BitSet> nullSafe2 = new AnonymousClass2().nullSafe();
        f20015c = nullSafe2;
        f20016d = b(BitSet.class, nullSafe2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        f20017e = anonymousClass3;
        f20018f = new AnonymousClass4();
        f20019g = c(Boolean.TYPE, Boolean.class, anonymousClass3);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        f20020h = anonymousClass5;
        f20021i = c(Byte.TYPE, Byte.class, anonymousClass5);
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        f20022j = anonymousClass6;
        f20023k = c(Short.TYPE, Short.class, anonymousClass6);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        f20024l = anonymousClass7;
        f20025m = c(Integer.TYPE, Integer.class, anonymousClass7);
        TypeAdapter<AtomicInteger> nullSafe3 = new AnonymousClass8().nullSafe();
        f20026n = nullSafe3;
        f20027o = b(AtomicInteger.class, nullSafe3);
        TypeAdapter<AtomicBoolean> nullSafe4 = new AnonymousClass9().nullSafe();
        f20028p = nullSafe4;
        f20029q = b(AtomicBoolean.class, nullSafe4);
        TypeAdapter<AtomicIntegerArray> nullSafe5 = new AnonymousClass10().nullSafe();
        f20030r = nullSafe5;
        f20031s = b(AtomicIntegerArray.class, nullSafe5);
        f20032t = new AnonymousClass11();
        f20033u = new AnonymousClass12();
        f20034v = new AnonymousClass13();
        AnonymousClass14 anonymousClass14 = new AnonymousClass14();
        f20035w = anonymousClass14;
        f20036x = c(Character.TYPE, Character.class, anonymousClass14);
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        f20037y = anonymousClass15;
        f20038z = new AnonymousClass16();
        A = new AnonymousClass17();
        B = new AnonymousClass18();
        C = b(String.class, anonymousClass15);
        AnonymousClass19 anonymousClass19 = new AnonymousClass19();
        D = anonymousClass19;
        E = b(StringBuilder.class, anonymousClass19);
        AnonymousClass20 anonymousClass20 = new AnonymousClass20();
        F = anonymousClass20;
        G = b(StringBuffer.class, anonymousClass20);
        AnonymousClass21 anonymousClass21 = new AnonymousClass21();
        H = anonymousClass21;
        I = b(URL.class, anonymousClass21);
        AnonymousClass22 anonymousClass22 = new AnonymousClass22();
        J = anonymousClass22;
        K = b(URI.class, anonymousClass22);
        AnonymousClass23 anonymousClass23 = new AnonymousClass23();
        L = anonymousClass23;
        M = e(InetAddress.class, anonymousClass23);
        AnonymousClass24 anonymousClass24 = new AnonymousClass24();
        N = anonymousClass24;
        O = b(UUID.class, anonymousClass24);
        TypeAdapter<Currency> nullSafe6 = new AnonymousClass25().nullSafe();
        P = nullSafe6;
        Q = b(Currency.class, nullSafe6);
        AnonymousClass26 anonymousClass26 = new AnonymousClass26();
        R = anonymousClass26;
        S = d(Calendar.class, GregorianCalendar.class, anonymousClass26);
        AnonymousClass27 anonymousClass27 = new AnonymousClass27();
        T = anonymousClass27;
        U = b(Locale.class, anonymousClass27);
        AnonymousClass28 anonymousClass28 = new AnonymousClass28();
        V = anonymousClass28;
        W = e(i.class, anonymousClass28);
        X = new AnonymousClass29();
    }

    public static <TT> q a(com.google.gson.reflect.a<TT> aVar, TypeAdapter<TT> typeAdapter) {
        return new AnonymousClass30(aVar, typeAdapter);
    }

    public static <TT> q b(Class<TT> cls, TypeAdapter<TT> typeAdapter) {
        return new AnonymousClass31(cls, typeAdapter);
    }

    public static <TT> q c(Class<TT> cls, Class<TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new AnonymousClass32(cls, cls2, typeAdapter);
    }

    public static <TT> q d(Class<TT> cls, Class<? extends TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new AnonymousClass33(cls, cls2, typeAdapter);
    }

    public static <T1> q e(Class<T1> cls, TypeAdapter<T1> typeAdapter) {
        return new AnonymousClass34(cls, typeAdapter);
    }
}
