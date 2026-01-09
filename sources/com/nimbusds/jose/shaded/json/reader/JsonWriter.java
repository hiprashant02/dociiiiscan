package com.nimbusds.jose.shaded.json.reader;

import com.nimbusds.jose.shaded.json.JSONAware;
import com.nimbusds.jose.shaded.json.JSONAwareEx;
import com.nimbusds.jose.shaded.json.JSONStreamAware;
import com.nimbusds.jose.shaded.json.JSONStreamAwareEx;
import com.nimbusds.jose.shaded.json.JSONStyle;
import com.nimbusds.jose.shaded.json.JSONValue;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes2.dex */
public class JsonWriter {
    private ConcurrentHashMap<Class<?>, JsonWriterI<?>> data = new ConcurrentHashMap<>();
    private LinkedList<WriterByInterface> writerInterfaces = new LinkedList<>();
    public static final JsonWriterI<JSONStreamAwareEx> JSONStreamAwareWriter = new AnonymousClass1();
    public static final JsonWriterI<JSONStreamAwareEx> JSONStreamAwareExWriter = new AnonymousClass2();
    public static final JsonWriterI<JSONAwareEx> JSONJSONAwareExWriter = new AnonymousClass3();
    public static final JsonWriterI<JSONAware> JSONJSONAwareWriter = new AnonymousClass4();
    public static final JsonWriterI<Iterable<? extends Object>> JSONIterableWriter = new AnonymousClass5();
    public static final JsonWriterI<Enum<?>> EnumWriter = new AnonymousClass6();
    public static final JsonWriterI<Map<String, ? extends Object>> JSONMapWriter = new AnonymousClass7();
    public static final JsonWriterI<Object> beansWriter = new BeansWriter();
    public static final JsonWriterI<Object> arrayWriter = new ArrayWriter();
    public static final JsonWriterI<Object> toStringWriter = new AnonymousClass8();

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements JsonWriterI<JSONStreamAwareEx> {
        AnonymousClass1() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass1) ((JSONStreamAwareEx) obj), appendable, jSONStyle);
        }

        public <E extends JSONStreamAwareEx> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            e10.writeJSONString(appendable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$10  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass10 implements JsonWriterI<Double> {
        AnonymousClass10() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(Double d10, Appendable appendable, JSONStyle jSONStyle) {
            if (d10.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(d10.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$11  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass11 implements JsonWriterI<Date> {
        AnonymousClass11() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(Date date, Appendable appendable, JSONStyle jSONStyle) {
            appendable.append('\"');
            JSONValue.escape(date.toString(), appendable, jSONStyle);
            appendable.append('\"');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$12  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass12 implements JsonWriterI<Float> {
        AnonymousClass12() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(Float f10, Appendable appendable, JSONStyle jSONStyle) {
            if (f10.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(f10.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$13  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass13 implements JsonWriterI<int[]> {
        AnonymousClass13() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(int[] iArr, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = false;
            for (int i10 : iArr) {
                if (z10) {
                    jSONStyle.objectNext(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Integer.toString(i10));
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$14  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass14 implements JsonWriterI<short[]> {
        AnonymousClass14() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(short[] sArr, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = false;
            for (short s10 : sArr) {
                if (z10) {
                    jSONStyle.objectNext(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Short.toString(s10));
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$15  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass15 implements JsonWriterI<long[]> {
        AnonymousClass15() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(long[] jArr, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = false;
            for (long j10 : jArr) {
                if (z10) {
                    jSONStyle.objectNext(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Long.toString(j10));
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$16  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass16 implements JsonWriterI<float[]> {
        AnonymousClass16() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(float[] fArr, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = false;
            for (float f10 : fArr) {
                if (z10) {
                    jSONStyle.objectNext(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Float.toString(f10));
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$17  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass17 implements JsonWriterI<double[]> {
        AnonymousClass17() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(double[] dArr, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = false;
            for (double d10 : dArr) {
                if (z10) {
                    jSONStyle.objectNext(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Double.toString(d10));
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$18  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass18 implements JsonWriterI<boolean[]> {
        AnonymousClass18() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(boolean[] zArr, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = false;
            for (boolean z11 : zArr) {
                if (z10) {
                    jSONStyle.objectNext(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Boolean.toString(z11));
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass2 implements JsonWriterI<JSONStreamAwareEx> {
        AnonymousClass2() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass2) ((JSONStreamAwareEx) obj), appendable, jSONStyle);
        }

        public <E extends JSONStreamAwareEx> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            e10.writeJSONString(appendable, jSONStyle);
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass3 implements JsonWriterI<JSONAwareEx> {
        AnonymousClass3() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass3) ((JSONAwareEx) obj), appendable, jSONStyle);
        }

        public <E extends JSONAwareEx> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            appendable.append(e10.toJSONString(jSONStyle));
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass4 implements JsonWriterI<JSONAware> {
        AnonymousClass4() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass4) ((JSONAware) obj), appendable, jSONStyle);
        }

        public <E extends JSONAware> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            appendable.append(e10.toJSONString());
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass5 implements JsonWriterI<Iterable<? extends Object>> {
        AnonymousClass5() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass5) ((Iterable) obj), appendable, jSONStyle);
        }

        public <E extends Iterable<? extends Object>> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.arrayStart(appendable);
            boolean z10 = true;
            for (Object obj : e10) {
                if (z10) {
                    jSONStyle.arrayfirstObject(appendable);
                    z10 = false;
                } else {
                    jSONStyle.arrayNextElm(appendable);
                }
                if (obj == null) {
                    appendable.append("null");
                } else {
                    JSONValue.writeJSONString(obj, appendable, jSONStyle);
                }
                jSONStyle.arrayObjectEnd(appendable);
            }
            jSONStyle.arrayStop(appendable);
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$6  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass6 implements JsonWriterI<Enum<?>> {
        AnonymousClass6() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass6) ((Enum) obj), appendable, jSONStyle);
        }

        public <E extends Enum<?>> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.writeString(appendable, e10.name());
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass7 implements JsonWriterI<Map<String, ? extends Object>> {
        AnonymousClass7() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public /* bridge */ /* synthetic */ void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            writeJSONString((AnonymousClass7) ((Map) obj), appendable, jSONStyle);
        }

        public <E extends Map<String, ? extends Object>> void writeJSONString(E e10, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.objectStart(appendable);
            boolean z10 = true;
            for (Map.Entry entry : e10.entrySet()) {
                Object value = entry.getValue();
                if (value != null || !jSONStyle.ignoreNull()) {
                    if (z10) {
                        jSONStyle.objectFirstStart(appendable);
                        z10 = false;
                    } else {
                        jSONStyle.objectNext(appendable);
                    }
                    JsonWriter.writeJSONKV(entry.getKey().toString(), value, appendable, jSONStyle);
                }
            }
            jSONStyle.objectStop(appendable);
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$8  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass8 implements JsonWriterI<Object> {
        AnonymousClass8() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) {
            appendable.append(obj.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.nimbusds.jose.shaded.json.reader.JsonWriter$9  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass9 implements JsonWriterI<String> {
        AnonymousClass9() {
        }

        @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
        public void writeJSONString(String str, Appendable appendable, JSONStyle jSONStyle) {
            jSONStyle.writeString(appendable, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class WriterByInterface {
        public Class<?> _interface;
        public JsonWriterI<?> _writer;

        public WriterByInterface(Class<?> cls, JsonWriterI<?> jsonWriterI) {
            this._interface = cls;
            this._writer = jsonWriterI;
        }
    }

    public JsonWriter() {
        init();
    }

    public static void writeJSONKV(String str, Object obj, Appendable appendable, JSONStyle jSONStyle) {
        if (str == null) {
            appendable.append("null");
        } else if (!jSONStyle.mustProtectKey(str)) {
            appendable.append(str);
        } else {
            appendable.append('\"');
            JSONValue.escape(str, appendable, jSONStyle);
            appendable.append('\"');
        }
        jSONStyle.objectEndOfKey(appendable);
        if (obj instanceof String) {
            jSONStyle.writeString(appendable, (String) obj);
        } else {
            JSONValue.writeJSONString(obj, appendable, jSONStyle);
        }
        jSONStyle.objectElmStop(appendable);
    }

    public void addInterfaceWriterFirst(Class<?> cls, JsonWriterI<?> jsonWriterI) {
        registerWriterInterfaceFirst(cls, jsonWriterI);
    }

    public void addInterfaceWriterLast(Class<?> cls, JsonWriterI<?> jsonWriterI) {
        registerWriterInterfaceLast(cls, jsonWriterI);
    }

    public JsonWriterI getWrite(Class cls) {
        return this.data.get(cls);
    }

    public JsonWriterI getWriterByInterface(Class<?> cls) {
        Iterator<WriterByInterface> it2 = this.writerInterfaces.iterator();
        while (it2.hasNext()) {
            WriterByInterface next = it2.next();
            if (next._interface.isAssignableFrom(cls)) {
                return next._writer;
            }
        }
        return null;
    }

    public void init() {
        registerWriter(new AnonymousClass9(), String.class);
        registerWriter(new AnonymousClass10(), Double.class);
        registerWriter(new AnonymousClass11(), Date.class);
        registerWriter(new AnonymousClass12(), Float.class);
        JsonWriterI<?> jsonWriterI = toStringWriter;
        registerWriter(jsonWriterI, Integer.class, Long.class, Byte.class, Short.class, BigInteger.class, BigDecimal.class);
        registerWriter(jsonWriterI, Boolean.class);
        registerWriter(new AnonymousClass13(), int[].class);
        registerWriter(new AnonymousClass14(), short[].class);
        registerWriter(new AnonymousClass15(), long[].class);
        registerWriter(new AnonymousClass16(), float[].class);
        registerWriter(new AnonymousClass17(), double[].class);
        registerWriter(new AnonymousClass18(), boolean[].class);
        registerWriterInterface(JSONStreamAwareEx.class, JSONStreamAwareExWriter);
        registerWriterInterface(JSONStreamAware.class, JSONStreamAwareWriter);
        registerWriterInterface(JSONAwareEx.class, JSONJSONAwareExWriter);
        registerWriterInterface(JSONAware.class, JSONJSONAwareWriter);
        registerWriterInterface(Map.class, JSONMapWriter);
        registerWriterInterface(Iterable.class, JSONIterableWriter);
        registerWriterInterface(Enum.class, EnumWriter);
        registerWriterInterface(Number.class, jsonWriterI);
    }

    public <T> void registerWriter(JsonWriterI<T> jsonWriterI, Class<?>... clsArr) {
        for (Class<?> cls : clsArr) {
            this.data.put(cls, jsonWriterI);
        }
    }

    public void registerWriterInterface(Class<?> cls, JsonWriterI<?> jsonWriterI) {
        registerWriterInterfaceLast(cls, jsonWriterI);
    }

    public void registerWriterInterfaceFirst(Class<?> cls, JsonWriterI<?> jsonWriterI) {
        this.writerInterfaces.addFirst(new WriterByInterface(cls, jsonWriterI));
    }

    public void registerWriterInterfaceLast(Class<?> cls, JsonWriterI<?> jsonWriterI) {
        this.writerInterfaces.addLast(new WriterByInterface(cls, jsonWriterI));
    }
}
