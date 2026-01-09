package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.c0;
import com.google.protobuf.f0;
import com.google.protobuf.t0;
import com.google.protobuf.w.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FieldSet.java */
/* loaded from: classes2.dex */
public final class w<T extends c<T>> {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final w DEFAULT_INSTANCE = new w(true);
    private final o1<T, Object> fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FieldSet.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: FieldSet.java */
    /* loaded from: classes2.dex */
    static final class b<T extends c<T>> {
        private o1<T, Object> fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        /* synthetic */ b(a aVar) {
            this();
        }

        private w<T> buildImpl(boolean z10) {
            if (this.fields.isEmpty()) {
                return w.emptySet();
            }
            this.isMutable = false;
            o1<T, Object> o1Var = this.fields;
            if (this.hasNestedBuilders) {
                o1Var = w.cloneAllFieldsMap(o1Var, false);
                replaceBuilders(o1Var, z10);
            }
            w<T> wVar = new w<>(o1Var, null);
            ((w) wVar).hasLazyField = this.hasLazyField;
            return wVar;
        }

        private void ensureIsMutable() {
            if (!this.isMutable) {
                this.fields = w.cloneAllFieldsMap(this.fields, true);
                this.isMutable = true;
            }
        }

        public static <T extends c<T>> b<T> fromFieldSet(w<T> wVar) {
            b<T> bVar = new b<>(w.cloneAllFieldsMap(((w) wVar).fields, true));
            ((b) bVar).hasLazyField = ((w) wVar).hasLazyField;
            return bVar;
        }

        private void mergeFromField(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof f0) {
                value = ((f0) value).getValue();
            }
            if (key.isRepeated()) {
                List list = (List) getFieldAllowBuilders(key);
                if (list == null) {
                    list = new ArrayList();
                    this.fields.put((o1<T, Object>) key, (T) list);
                }
                for (Object obj : (List) value) {
                    list.add(w.cloneIfMutable(obj));
                }
            } else if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
                Object fieldAllowBuilders = getFieldAllowBuilders(key);
                if (fieldAllowBuilders == null) {
                    this.fields.put((o1<T, Object>) key, (T) w.cloneIfMutable(value));
                } else if (fieldAllowBuilders instanceof t0.a) {
                    key.internalMergeFrom((t0.a) fieldAllowBuilders, (t0) value);
                } else {
                    this.fields.put((o1<T, Object>) key, (T) key.internalMergeFrom(((t0) fieldAllowBuilders).toBuilder(), (t0) value).build());
                }
            } else {
                this.fields.put((o1<T, Object>) key, (T) w.cloneIfMutable(value));
            }
        }

        private static Object replaceBuilder(Object obj, boolean z10) {
            if (!(obj instanceof t0.a)) {
                return obj;
            }
            t0.a aVar = (t0.a) obj;
            if (z10) {
                return aVar.buildPartial();
            }
            return aVar.build();
        }

        private static <T extends c<T>> void replaceBuilders(o1<T, Object> o1Var, boolean z10) {
            for (int i10 = 0; i10 < o1Var.getNumArrayEntries(); i10++) {
                replaceBuilders(o1Var.getArrayEntryAt(i10), z10);
            }
            for (Map.Entry<T, Object> entry : o1Var.getOverflowEntries()) {
                replaceBuilders(entry, z10);
            }
        }

        private void verifyType(T t10, Object obj) {
            if (!w.isValidType(t10.getLiteType(), obj)) {
                if (t10.getLiteType().getJavaType() == WireFormat.JavaType.MESSAGE && (obj instanceof t0.a)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t10.getNumber()), t10.getLiteType().getJavaType(), obj.getClass().getName()));
            }
        }

        public void addRepeatedField(T t10, Object obj) {
            boolean z10;
            List list;
            ensureIsMutable();
            if (t10.isRepeated()) {
                if (!this.hasNestedBuilders && !(obj instanceof t0.a)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                this.hasNestedBuilders = z10;
                verifyType(t10, obj);
                Object fieldAllowBuilders = getFieldAllowBuilders(t10);
                if (fieldAllowBuilders == null) {
                    list = new ArrayList();
                    this.fields.put((o1<T, Object>) t10, (T) list);
                } else {
                    list = (List) fieldAllowBuilders;
                }
                list.add(obj);
                return;
            }
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }

        public w<T> build() {
            return buildImpl(false);
        }

        public w<T> buildPartial() {
            return buildImpl(true);
        }

        public void clearField(T t10) {
            ensureIsMutable();
            this.fields.remove(t10);
            if (this.fields.isEmpty()) {
                this.hasLazyField = false;
            }
        }

        public Map<T, Object> getAllFields() {
            if (this.hasLazyField) {
                o1 cloneAllFieldsMap = w.cloneAllFieldsMap(this.fields, false);
                if (this.fields.isImmutable()) {
                    cloneAllFieldsMap.makeImmutable();
                } else {
                    replaceBuilders(cloneAllFieldsMap, true);
                }
                return cloneAllFieldsMap;
            } else if (this.fields.isImmutable()) {
                return this.fields;
            } else {
                return Collections.unmodifiableMap(this.fields);
            }
        }

        public Object getField(T t10) {
            return replaceBuilders(t10, getFieldAllowBuilders(t10), true);
        }

        Object getFieldAllowBuilders(T t10) {
            Object obj = this.fields.get(t10);
            if (obj instanceof f0) {
                return ((f0) obj).getValue();
            }
            return obj;
        }

        public Object getRepeatedField(T t10, int i10) {
            if (this.hasNestedBuilders) {
                ensureIsMutable();
            }
            return replaceBuilder(getRepeatedFieldAllowBuilders(t10, i10), true);
        }

        Object getRepeatedFieldAllowBuilders(T t10, int i10) {
            if (t10.isRepeated()) {
                Object fieldAllowBuilders = getFieldAllowBuilders(t10);
                if (fieldAllowBuilders != null) {
                    return ((List) fieldAllowBuilders).get(i10);
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        public int getRepeatedFieldCount(T t10) {
            if (t10.isRepeated()) {
                Object fieldAllowBuilders = getFieldAllowBuilders(t10);
                if (fieldAllowBuilders == null) {
                    return 0;
                }
                return ((List) fieldAllowBuilders).size();
            }
            throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
        }

        public boolean hasField(T t10) {
            if (!t10.isRepeated()) {
                if (this.fields.get(t10) != null) {
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }

        public boolean isInitialized() {
            for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
                if (!w.isInitialized(this.fields.getArrayEntryAt(i10))) {
                    return false;
                }
            }
            for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
                if (!w.isInitialized(entry)) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(w<T> wVar) {
            ensureIsMutable();
            for (int i10 = 0; i10 < ((w) wVar).fields.getNumArrayEntries(); i10++) {
                mergeFromField(((w) wVar).fields.getArrayEntryAt(i10));
            }
            for (Map.Entry<T, Object> entry : ((w) wVar).fields.getOverflowEntries()) {
                mergeFromField(entry);
            }
        }

        public void setField(T t10, Object obj) {
            boolean z10;
            ensureIsMutable();
            boolean z11 = false;
            if (t10.isRepeated()) {
                if (obj instanceof List) {
                    ArrayList arrayList = new ArrayList((List) obj);
                    for (Object obj2 : arrayList) {
                        verifyType(t10, obj2);
                        if (!this.hasNestedBuilders && !(obj2 instanceof t0.a)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        this.hasNestedBuilders = z10;
                    }
                    obj = arrayList;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            } else {
                verifyType(t10, obj);
            }
            if (obj instanceof f0) {
                this.hasLazyField = true;
            }
            this.hasNestedBuilders = (this.hasNestedBuilders || (obj instanceof t0.a)) ? true : true;
            this.fields.put((o1<T, Object>) t10, (T) obj);
        }

        public void setRepeatedField(T t10, int i10, Object obj) {
            boolean z10;
            ensureIsMutable();
            if (t10.isRepeated()) {
                if (!this.hasNestedBuilders && !(obj instanceof t0.a)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                this.hasNestedBuilders = z10;
                Object fieldAllowBuilders = getFieldAllowBuilders(t10);
                if (fieldAllowBuilders != null) {
                    verifyType(t10, obj);
                    ((List) fieldAllowBuilders).set(i10, obj);
                    return;
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        private b() {
            this(o1.newFieldMap(16));
        }

        private b(o1<T, Object> o1Var) {
            this.fields = o1Var;
            this.isMutable = true;
        }

        private static <T extends c<T>> void replaceBuilders(Map.Entry<T, Object> entry, boolean z10) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue(), z10));
        }

        private static <T extends c<T>> Object replaceBuilders(T t10, Object obj, boolean z10) {
            if (obj != null && t10.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
                if (t10.isRepeated()) {
                    if (obj instanceof List) {
                        List list = (List) obj;
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            Object obj2 = list.get(i10);
                            Object replaceBuilder = replaceBuilder(obj2, z10);
                            if (replaceBuilder != obj2) {
                                if (list == obj) {
                                    list = new ArrayList(list);
                                }
                                list.set(i10, replaceBuilder);
                            }
                        }
                        return list;
                    }
                    throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
                }
                return replaceBuilder(obj, z10);
            }
            return obj;
        }
    }

    /* compiled from: FieldSet.java */
    /* loaded from: classes2.dex */
    public interface c<T extends c<T>> extends Comparable<T> {
        c0.d<?> getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        t0.a internalMergeFrom(t0.a aVar, t0 t0Var);

        boolean isPacked();

        boolean isRepeated();
    }

    /* synthetic */ w(o1 o1Var, a aVar) {
        this(o1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> o1<T, Object> cloneAllFieldsMap(o1<T, Object> o1Var, boolean z10) {
        o1<T, Object> newFieldMap = o1.newFieldMap(16);
        for (int i10 = 0; i10 < o1Var.getNumArrayEntries(); i10++) {
            cloneFieldEntry(newFieldMap, o1Var.getArrayEntryAt(i10), z10);
        }
        for (Map.Entry<T, Object> entry : o1Var.getOverflowEntries()) {
            cloneFieldEntry(newFieldMap, entry, z10);
        }
        return newFieldMap;
    }

    private static <T extends c<T>> void cloneFieldEntry(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z10) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof f0) {
            map.put(key, ((f0) value).getValue());
        } else if (z10 && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object cloneIfMutable(Object obj) {
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int computeElementSize(WireFormat.FieldType fieldType, int i10, Object obj) {
        int computeTagSize = CodedOutputStream.computeTagSize(i10);
        if (fieldType == WireFormat.FieldType.GROUP) {
            computeTagSize *= 2;
        }
        return computeTagSize + computeElementSizeNoTag(fieldType, obj);
    }

    static int computeElementSizeNoTag(WireFormat.FieldType fieldType, Object obj) {
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.computeGroupSizeNoTag((t0) obj);
            case 10:
                if (obj instanceof f0) {
                    return CodedOutputStream.computeLazyFieldSizeNoTag((f0) obj);
                }
                return CodedOutputStream.computeMessageSizeNoTag((t0) obj);
            case 11:
                if (obj instanceof k) {
                    return CodedOutputStream.computeBytesSizeNoTag((k) obj);
                }
                return CodedOutputStream.computeStringSizeNoTag((String) obj);
            case 12:
                if (obj instanceof k) {
                    return CodedOutputStream.computeBytesSizeNoTag((k) obj);
                }
                return CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return CodedOutputStream.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 18:
                if (obj instanceof c0.c) {
                    return CodedOutputStream.computeEnumSizeNoTag(((c0.c) obj).getNumber());
                }
                return CodedOutputStream.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int computeFieldSize(c<?> cVar, Object obj) {
        WireFormat.FieldType liteType = cVar.getLiteType();
        int number = cVar.getNumber();
        if (cVar.isRepeated()) {
            List<Object> list = (List) obj;
            int i10 = 0;
            if (cVar.isPacked()) {
                if (list.isEmpty()) {
                    return 0;
                }
                for (Object obj2 : list) {
                    i10 += computeElementSizeNoTag(liteType, obj2);
                }
                return CodedOutputStream.computeTagSize(number) + i10 + CodedOutputStream.computeUInt32SizeNoTag(i10);
            }
            for (Object obj3 : list) {
                i10 += computeElementSize(liteType, number, obj3);
            }
            return i10;
        }
        return computeElementSize(liteType, number, obj);
    }

    public static <T extends c<T>> w<T> emptySet() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getWireFormatForFieldType(WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return 2;
        }
        return fieldType.getWireType();
    }

    private static boolean isMessageFieldValueInitialized(Object obj) {
        if (obj instanceof u0) {
            return ((u0) obj).isInitialized();
        }
        if (obj instanceof f0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(WireFormat.FieldType fieldType, Object obj) {
        c0.checkNotNull(obj);
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$JavaType[fieldType.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                if ((obj instanceof k) || (obj instanceof byte[])) {
                    return true;
                }
                return false;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof c0.c)) {
                    return true;
                }
                return false;
            case 9:
                if ((obj instanceof t0) || (obj instanceof f0)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    private void mergeFromField(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof f0) {
            value = ((f0) value).getValue();
        }
        if (key.isRepeated()) {
            Object field = getField(key);
            if (field == null) {
                field = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) field).add(cloneIfMutable(obj));
            }
            this.fields.put((o1<T, Object>) key, (T) field);
        } else if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            Object field2 = getField(key);
            if (field2 == null) {
                this.fields.put((o1<T, Object>) key, (T) cloneIfMutable(value));
                return;
            }
            this.fields.put((o1<T, Object>) key, (T) key.internalMergeFrom(((t0) field2).toBuilder(), (t0) value).build());
        } else {
            this.fields.put((o1<T, Object>) key, (T) cloneIfMutable(value));
        }
    }

    public static <T extends c<T>> b<T> newBuilder() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> w<T> newFieldSet() {
        return new w<>();
    }

    public static Object readPrimitiveField(l lVar, WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return WireFormat.readPrimitiveField(lVar, fieldType, WireFormat.Utf8Validation.STRICT);
        }
        return WireFormat.readPrimitiveField(lVar, fieldType, WireFormat.Utf8Validation.LOOSE);
    }

    private void verifyType(T t10, Object obj) {
        if (isValidType(t10.getLiteType(), obj)) {
            return;
        }
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t10.getNumber()), t10.getLiteType().getJavaType(), obj.getClass().getName()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void writeElement(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i10, Object obj) {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.writeGroup(i10, (t0) obj);
            return;
        }
        codedOutputStream.writeTag(i10, getWireFormatForFieldType(fieldType, false));
        writeElementNoTag(codedOutputStream, fieldType, obj);
    }

    static void writeElementNoTag(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((Double) obj).doubleValue());
                return;
            case 2:
                codedOutputStream.writeFloatNoTag(((Float) obj).floatValue());
                return;
            case 3:
                codedOutputStream.writeInt64NoTag(((Long) obj).longValue());
                return;
            case 4:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                return;
            case 5:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                return;
            case 6:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                return;
            case 7:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                return;
            case 8:
                codedOutputStream.writeBoolNoTag(((Boolean) obj).booleanValue());
                return;
            case 9:
                codedOutputStream.writeGroupNoTag((t0) obj);
                return;
            case 10:
                codedOutputStream.writeMessageNoTag((t0) obj);
                return;
            case 11:
                if (obj instanceof k) {
                    codedOutputStream.writeBytesNoTag((k) obj);
                    return;
                } else {
                    codedOutputStream.writeStringNoTag((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof k) {
                    codedOutputStream.writeBytesNoTag((k) obj);
                    return;
                } else {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                    return;
                }
            case 13:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                return;
            case 14:
                codedOutputStream.writeSFixed32NoTag(((Integer) obj).intValue());
                return;
            case 15:
                codedOutputStream.writeSFixed64NoTag(((Long) obj).longValue());
                return;
            case 16:
                codedOutputStream.writeSInt32NoTag(((Integer) obj).intValue());
                return;
            case 17:
                codedOutputStream.writeSInt64NoTag(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof c0.c) {
                    codedOutputStream.writeEnumNoTag(((c0.c) obj).getNumber());
                    return;
                } else {
                    codedOutputStream.writeEnumNoTag(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    public static void writeField(c<?> cVar, Object obj, CodedOutputStream codedOutputStream) {
        WireFormat.FieldType liteType = cVar.getLiteType();
        int number = cVar.getNumber();
        if (cVar.isRepeated()) {
            List<Object> list = (List) obj;
            if (cVar.isPacked()) {
                if (list.isEmpty()) {
                    return;
                }
                codedOutputStream.writeTag(number, 2);
                int i10 = 0;
                for (Object obj2 : list) {
                    i10 += computeElementSizeNoTag(liteType, obj2);
                }
                codedOutputStream.writeUInt32NoTag(i10);
                for (Object obj3 : list) {
                    writeElementNoTag(codedOutputStream, liteType, obj3);
                }
                return;
            }
            for (Object obj4 : list) {
                writeElement(codedOutputStream, liteType, number, obj4);
            }
        } else if (obj instanceof f0) {
            writeElement(codedOutputStream, liteType, number, ((f0) obj).getValue());
        } else {
            writeElement(codedOutputStream, liteType, number, obj);
        }
    }

    public void addRepeatedField(T t10, Object obj) {
        List list;
        if (t10.isRepeated()) {
            verifyType(t10, obj);
            Object field = getField(t10);
            if (field == null) {
                list = new ArrayList();
                this.fields.put((o1<T, Object>) t10, (T) list);
            } else {
                list = (List) field;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public void clearField(T t10) {
        this.fields.remove(t10);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Iterator<Map.Entry<T, Object>> descendingIterator() {
        if (this.hasLazyField) {
            return new f0.c(this.fields.descendingEntrySet().iterator());
        }
        return this.fields.descendingEntrySet().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        return this.fields.equals(((w) obj).fields);
    }

    public Map<T, Object> getAllFields() {
        if (this.hasLazyField) {
            o1 cloneAllFieldsMap = cloneAllFieldsMap(this.fields, false);
            if (this.fields.isImmutable()) {
                cloneAllFieldsMap.makeImmutable();
            }
            return cloneAllFieldsMap;
        } else if (this.fields.isImmutable()) {
            return this.fields;
        } else {
            return Collections.unmodifiableMap(this.fields);
        }
    }

    public Object getField(T t10) {
        Object obj = this.fields.get(t10);
        if (obj instanceof f0) {
            return ((f0) obj).getValue();
        }
        return obj;
    }

    public int getMessageSetSerializedSize() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.fields.getNumArrayEntries(); i11++) {
            i10 += getMessageSetSerializedSize(this.fields.getArrayEntryAt(i11));
        }
        for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
            i10 += getMessageSetSerializedSize(entry);
        }
        return i10;
    }

    public Object getRepeatedField(T t10, int i10) {
        if (t10.isRepeated()) {
            Object field = getField(t10);
            if (field != null) {
                return ((List) field).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(T t10) {
        if (t10.isRepeated()) {
            Object field = getField(t10);
            if (field == null) {
                return 0;
            }
            return ((List) field).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getSerializedSize() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.fields.getNumArrayEntries(); i11++) {
            Map.Entry<T, Object> arrayEntryAt = this.fields.getArrayEntryAt(i11);
            i10 += computeFieldSize(arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
            i10 += computeFieldSize(entry.getKey(), entry.getValue());
        }
        return i10;
    }

    public boolean hasField(T t10) {
        if (!t10.isRepeated()) {
            if (this.fields.get(t10) != null) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public boolean isInitialized() {
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            if (!isInitialized(this.fields.getArrayEntryAt(i10))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
            if (!isInitialized(entry)) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> iterator() {
        if (this.hasLazyField) {
            return new f0.c(this.fields.entrySet().iterator());
        }
        return this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
        if (this.isImmutable) {
            return;
        }
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            Map.Entry<T, Object> arrayEntryAt = this.fields.getArrayEntryAt(i10);
            if (arrayEntryAt.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) arrayEntryAt.getValue()).makeImmutable();
            }
        }
        this.fields.makeImmutable();
        this.isImmutable = true;
    }

    public void mergeFrom(w<T> wVar) {
        for (int i10 = 0; i10 < wVar.fields.getNumArrayEntries(); i10++) {
            mergeFromField(wVar.fields.getArrayEntryAt(i10));
        }
        for (Map.Entry<T, Object> entry : wVar.fields.getOverflowEntries()) {
            mergeFromField(entry);
        }
    }

    public void setField(T t10, Object obj) {
        if (t10.isRepeated()) {
            if (obj instanceof List) {
                ArrayList<Object> arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                for (Object obj2 : arrayList) {
                    verifyType(t10, obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            verifyType(t10, obj);
        }
        if (obj instanceof f0) {
            this.hasLazyField = true;
        }
        this.fields.put((o1<T, Object>) t10, (T) obj);
    }

    public void setRepeatedField(T t10, int i10, Object obj) {
        if (t10.isRepeated()) {
            Object field = getField(t10);
            if (field != null) {
                verifyType(t10, obj);
                ((List) field).set(i10, obj);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void writeMessageSetTo(CodedOutputStream codedOutputStream) {
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            writeMessageSetTo(this.fields.getArrayEntryAt(i10), codedOutputStream);
        }
        for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
            writeMessageSetTo(entry, codedOutputStream);
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) {
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            Map.Entry<T, Object> arrayEntryAt = this.fields.getArrayEntryAt(i10);
            writeField(arrayEntryAt.getKey(), arrayEntryAt.getValue(), codedOutputStream);
        }
        for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
            writeField(entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    private w() {
        this.fields = o1.newFieldMap(16);
    }

    /* renamed from: clone */
    public w<T> m5clone() {
        w<T> newFieldSet = newFieldSet();
        for (int i10 = 0; i10 < this.fields.getNumArrayEntries(); i10++) {
            Map.Entry<T, Object> arrayEntryAt = this.fields.getArrayEntryAt(i10);
            newFieldSet.setField(arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<T, Object> entry : this.fields.getOverflowEntries()) {
            newFieldSet.setField(entry.getKey(), entry.getValue());
        }
        newFieldSet.hasLazyField = this.hasLazyField;
        return newFieldSet;
    }

    private w(boolean z10) {
        this(o1.newFieldMap(0));
        makeImmutable();
    }

    private int getMessageSetSerializedSize(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            if (value instanceof f0) {
                return CodedOutputStream.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (f0) value);
            }
            return CodedOutputStream.computeMessageSetExtensionSize(entry.getKey().getNumber(), (t0) value);
        }
        return computeFieldSize(key, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean isInitialized(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            if (key.isRepeated()) {
                for (Object obj : (List) entry.getValue()) {
                    if (!isMessageFieldValueInitialized(obj)) {
                        return false;
                    }
                }
                return true;
            }
            return isMessageFieldValueInitialized(entry.getValue());
        }
        return true;
    }

    private void writeMessageSetTo(Map.Entry<T, Object> entry, CodedOutputStream codedOutputStream) {
        T key = entry.getKey();
        if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            Object value = entry.getValue();
            if (value instanceof f0) {
                codedOutputStream.writeRawMessageSetExtension(entry.getKey().getNumber(), ((f0) value).toByteString());
                return;
            }
            codedOutputStream.writeMessageSetExtension(entry.getKey().getNumber(), (t0) value);
            return;
        }
        writeField(key, entry.getValue(), codedOutputStream);
    }

    private w(o1<T, Object> o1Var) {
        this.fields = o1Var;
        makeImmutable();
    }
}
