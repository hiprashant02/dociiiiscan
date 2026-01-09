package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.google.protobuf.c0;
import com.google.protobuf.g;
import com.google.protobuf.k;
import com.google.protobuf.m0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MessageSchema.java */
/* loaded from: classes2.dex */
public final class w0<T> implements l1<T> {
    private static final int CHECK_INITIALIZED_BIT = 1024;
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int HAS_HAS_BIT = 4096;
    private static final int INTS_PER_FIELD = 3;
    private static final int LEGACY_ENUM_IS_CLOSED_BIT = 2048;
    private static final int LEGACY_ENUM_IS_CLOSED_MASK = Integer.MIN_VALUE;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final t0 defaultInstance;
    private final s<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final j0 listFieldSchema;
    private final boolean lite;
    private final o0 mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final y0 newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final t1<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = x1.getUnsafe();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageSchema.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private w0(int[] iArr, Object[] objArr, int i10, int i11, t0 t0Var, ProtoSyntax protoSyntax, boolean z10, int[] iArr2, int i12, int i13, y0 y0Var, j0 j0Var, t1<?, ?> t1Var, s<?> sVar, o0 o0Var) {
        boolean z11;
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i10;
        this.maxFieldNumber = i11;
        this.lite = t0Var instanceof GeneratedMessageLite;
        this.syntax = protoSyntax;
        if (sVar != null && sVar.hasExtensions(t0Var)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.hasExtensions = z11;
        this.useCachedSizeField = z10;
        this.intArray = iArr2;
        this.checkInitializedCount = i12;
        this.repeatedFieldOffsetStart = i13;
        this.newInstanceSchema = y0Var;
        this.listFieldSchema = j0Var;
        this.unknownFieldSchema = t1Var;
        this.extensionSchema = sVar;
        this.defaultInstance = t0Var;
        this.mapFieldSchema = o0Var;
    }

    private boolean arePresentForEquals(T t10, T t11, int i10) {
        if (isFieldPresent(t10, i10) == isFieldPresent(t11, i10)) {
            return true;
        }
        return false;
    }

    private static <T> boolean booleanAt(T t10, long j10) {
        return x1.getBoolean(t10, j10);
    }

    private static void checkMutable(Object obj) {
        if (isMutable(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.util.Map, java.util.Map<K, V>] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    private <K, V> int decodeMapEntry(byte[] bArr, int i10, int i11, m0.b<K, V> bVar, Map<K, V> map, g.b bVar2) {
        int i12;
        int decodeVarint32 = g.decodeVarint32(bArr, i10, bVar2);
        int i13 = bVar2.int1;
        if (i13 >= 0 && i13 <= i11 - decodeVarint32) {
            int i14 = decodeVarint32 + i13;
            K k10 = bVar.defaultKey;
            V v10 = bVar.defaultValue;
            while (decodeVarint32 < i14) {
                int i15 = decodeVarint32 + 1;
                byte b10 = bArr[decodeVarint32];
                if (b10 < 0) {
                    i12 = g.decodeVarint32(b10, bArr, i15, bVar2);
                    b10 = bVar2.int1;
                } else {
                    i12 = i15;
                }
                int i16 = b10 >>> 3;
                int i17 = b10 & 7;
                if (i16 != 1) {
                    if (i16 == 2 && i17 == bVar.valueType.getWireType()) {
                        decodeVarint32 = decodeMapEntryValue(bArr, i12, i11, bVar.valueType, bVar.defaultValue.getClass(), bVar2);
                        v10 = bVar2.object1;
                    }
                    decodeVarint32 = g.skipField(b10, bArr, i12, i11, bVar2);
                } else if (i17 == bVar.keyType.getWireType()) {
                    decodeVarint32 = decodeMapEntryValue(bArr, i12, i11, bVar.keyType, null, bVar2);
                    k10 = bVar2.object1;
                } else {
                    decodeVarint32 = g.skipField(b10, bArr, i12, i11, bVar2);
                }
            }
            if (decodeVarint32 == i14) {
                map.put(k10, v10);
                return i14;
            }
            throw InvalidProtocolBufferException.parseFailure();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    private int decodeMapEntryValue(byte[] bArr, int i10, int i11, WireFormat.FieldType fieldType, Class<?> cls, g.b bVar) {
        boolean z10;
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int decodeVarint64 = g.decodeVarint64(bArr, i10, bVar);
                if (bVar.long1 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bVar.object1 = Boolean.valueOf(z10);
                return decodeVarint64;
            case 2:
                return g.decodeBytes(bArr, i10, bVar);
            case 3:
                bVar.object1 = Double.valueOf(g.decodeDouble(bArr, i10));
                return i10 + 8;
            case 4:
            case 5:
                bVar.object1 = Integer.valueOf(g.decodeFixed32(bArr, i10));
                return i10 + 4;
            case 6:
            case 7:
                bVar.object1 = Long.valueOf(g.decodeFixed64(bArr, i10));
                return i10 + 8;
            case 8:
                bVar.object1 = Float.valueOf(g.decodeFloat(bArr, i10));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int decodeVarint32 = g.decodeVarint32(bArr, i10, bVar);
                bVar.object1 = Integer.valueOf(bVar.int1);
                return decodeVarint32;
            case 12:
            case 13:
                int decodeVarint642 = g.decodeVarint64(bArr, i10, bVar);
                bVar.object1 = Long.valueOf(bVar.long1);
                return decodeVarint642;
            case 14:
                return g.decodeMessageField(f1.getInstance().schemaFor((Class) cls), bArr, i10, i11, bVar);
            case 15:
                int decodeVarint322 = g.decodeVarint32(bArr, i10, bVar);
                bVar.object1 = Integer.valueOf(l.decodeZigZag32(bVar.int1));
                return decodeVarint322;
            case 16:
                int decodeVarint643 = g.decodeVarint64(bArr, i10, bVar);
                bVar.object1 = Long.valueOf(l.decodeZigZag64(bVar.long1));
                return decodeVarint643;
            case 17:
                return g.decodeStringRequireUtf8(bArr, i10, bVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t10, long j10) {
        return x1.getDouble(t10, j10);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i10, UB ub2, t1<UT, UB> t1Var, Object obj2) {
        int numberAt = numberAt(i10);
        Object object = x1.getObject(obj, offset(typeAndOffsetAt(i10)));
        if (object == null) {
            return ub2;
        }
        c0.e enumFieldVerifier = getEnumFieldVerifier(i10);
        if (enumFieldVerifier == null) {
            return ub2;
        }
        return (UB) filterUnknownEnumMap(i10, numberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub2, t1Var, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i10, int i11, Map<K, V> map, c0.e eVar, UB ub2, t1<UT, UB> t1Var, Object obj) {
        m0.b<?, ?> forMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i10));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = t1Var.getBuilderFromMessage(obj);
                }
                k.h newCodedBuilder = k.newCodedBuilder(m0.computeSerializedSize(forMapMetadata, next.getKey(), next.getValue()));
                try {
                    m0.writeTo(newCodedBuilder.getCodedOutput(), forMapMetadata, next.getKey(), next.getValue());
                    t1Var.addLengthDelimited(ub2, i11, newCodedBuilder.build());
                    it2.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private static <T> float floatAt(T t10, long j10) {
        return x1.getFloat(t10, j10);
    }

    private c0.e getEnumFieldVerifier(int i10) {
        return (c0.e) this.objects[((i10 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i10) {
        return this.objects[(i10 / 3) * 2];
    }

    private l1 getMessageFieldSchema(int i10) {
        int i11 = (i10 / 3) * 2;
        l1 l1Var = (l1) this.objects[i11];
        if (l1Var != null) {
            return l1Var;
        }
        l1<T> schemaFor = f1.getInstance().schemaFor((Class) ((Class) this.objects[i11 + 1]));
        this.objects[i11] = schemaFor;
        return schemaFor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u1 getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        u1 u1Var = generatedMessageLite.unknownFields;
        if (u1Var == u1.getDefaultInstance()) {
            u1 newInstance = u1.newInstance();
            generatedMessageLite.unknownFields = newInstance;
            return newInstance;
        }
        return u1Var;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(t1<UT, UB> t1Var, T t10) {
        return t1Var.getSerializedSize(t1Var.getFromMessage(t10));
    }

    private static <T> int intAt(T t10, long j10) {
        return x1.getInt(t10, j10);
    }

    private static boolean isEnforceUtf8(int i10) {
        if ((i10 & ENFORCE_UTF8_MASK) != 0) {
            return true;
        }
        return false;
    }

    private boolean isFieldPresent(T t10, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return isFieldPresent(t10, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i10) {
        if ((i10 & LEGACY_ENUM_IS_CLOSED_MASK) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object obj, int i10, int i11) {
        List list = (List) x1.getObject(obj, offset(i10));
        if (list.isEmpty()) {
            return true;
        }
        l1 messageFieldSchema = getMessageFieldSchema(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!messageFieldSchema.isInitialized(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.l1] */
    private boolean isMapInitialized(T t10, int i10, int i11) {
        Map<?, ?> forMapData = this.mapFieldSchema.forMapData(x1.getObject(t10, offset(i10)));
        if (forMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i11)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        l1<T> l1Var = 0;
        for (Object obj : forMapData.values()) {
            if (l1Var == null) {
                l1Var = f1.getInstance().schemaFor((Class) obj.getClass());
            }
            boolean isInitialized = l1Var.isInitialized(obj);
            l1Var = l1Var;
            if (!isInitialized) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t10, T t11, int i10) {
        long presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i10) & 1048575;
        if (x1.getInt(t10, presenceMaskAndOffsetAt) == x1.getInt(t11, presenceMaskAndOffsetAt)) {
            return true;
        }
        return false;
    }

    private boolean isOneofPresent(T t10, int i10, int i11) {
        if (x1.getInt(t10, presenceMaskAndOffsetAt(i11) & 1048575) == i10) {
            return true;
        }
        return false;
    }

    private static boolean isRequired(int i10) {
        if ((i10 & REQUIRED_MASK) != 0) {
            return true;
        }
        return false;
    }

    private static <T> long longAt(T t10, long j10) {
        return x1.getLong(t10, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0646 A[Catch: all -> 0x069e, TRY_LEAVE, TryCatch #12 {all -> 0x069e, blocks: (B:156:0x0617, B:167:0x0640, B:169:0x0646, B:179:0x066e, B:180:0x0673), top: B:212:0x0617 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x06af A[LOOP:4: B:199:0x06ab->B:201:0x06af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x06c4  */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.google.protobuf.t1] */
    /* JADX WARN: Type inference failed for: r15v66 */
    /* JADX WARN: Type inference failed for: r1v139, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.google.protobuf.j1] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends com.google.protobuf.w.c<ET>> void mergeFromHelper(com.google.protobuf.t1<UT, UB> r19, com.google.protobuf.s<ET> r20, T r21, com.google.protobuf.j1 r22, com.google.protobuf.r r23) {
        /*
            Method dump skipped, instructions count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w0.mergeFromHelper(com.google.protobuf.t1, com.google.protobuf.s, java.lang.Object, com.google.protobuf.j1, com.google.protobuf.r):void");
    }

    private final <K, V> void mergeMap(Object obj, int i10, Object obj2, r rVar, j1 j1Var) {
        long offset = offset(typeAndOffsetAt(i10));
        Object object = x1.getObject(obj, offset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            x1.putObject(obj, offset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            x1.putObject(obj, offset, newMapField);
            object = newMapField;
        }
        j1Var.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), rVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeMessage(T t10, T t11, int i10) {
        if (!isFieldPresent(t11, i10)) {
            return;
        }
        long offset = offset(typeAndOffsetAt(i10));
        Unsafe unsafe = UNSAFE;
        Object object = unsafe.getObject(t11, offset);
        if (object != null) {
            l1 messageFieldSchema = getMessageFieldSchema(i10);
            if (!isFieldPresent(t10, i10)) {
                if (!isMutable(object)) {
                    unsafe.putObject(t10, offset, object);
                } else {
                    Object newInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance, object);
                    unsafe.putObject(t10, offset, newInstance);
                }
                setFieldPresent(t10, i10);
                return;
            }
            Object object2 = unsafe.getObject(t10, offset);
            if (!isMutable(object2)) {
                Object newInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(newInstance2, object2);
                unsafe.putObject(t10, offset, newInstance2);
                object2 = newInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + numberAt(i10) + " is present but null: " + t11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeOneofMessage(T t10, T t11, int i10) {
        int numberAt = numberAt(i10);
        if (!isOneofPresent(t11, numberAt, i10)) {
            return;
        }
        long offset = offset(typeAndOffsetAt(i10));
        Unsafe unsafe = UNSAFE;
        Object object = unsafe.getObject(t11, offset);
        if (object != null) {
            l1 messageFieldSchema = getMessageFieldSchema(i10);
            if (!isOneofPresent(t10, numberAt, i10)) {
                if (!isMutable(object)) {
                    unsafe.putObject(t10, offset, object);
                } else {
                    Object newInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance, object);
                    unsafe.putObject(t10, offset, newInstance);
                }
                setOneofPresent(t10, numberAt, i10);
                return;
            }
            Object object2 = unsafe.getObject(t10, offset);
            if (!isMutable(object2)) {
                Object newInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(newInstance2, object2);
                unsafe.putObject(t10, offset, newInstance2);
                object2 = newInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + numberAt(i10) + " is present but null: " + t11);
    }

    private void mergeSingleField(T t10, T t11, int i10) {
        int typeAndOffsetAt = typeAndOffsetAt(i10);
        long offset = offset(typeAndOffsetAt);
        int numberAt = numberAt(i10);
        switch (type(typeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t11, i10)) {
                    x1.putDouble(t10, offset, x1.getDouble(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 1:
                if (isFieldPresent(t11, i10)) {
                    x1.putFloat(t10, offset, x1.getFloat(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 2:
                if (isFieldPresent(t11, i10)) {
                    x1.putLong(t10, offset, x1.getLong(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 3:
                if (isFieldPresent(t11, i10)) {
                    x1.putLong(t10, offset, x1.getLong(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 4:
                if (isFieldPresent(t11, i10)) {
                    x1.putInt(t10, offset, x1.getInt(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 5:
                if (isFieldPresent(t11, i10)) {
                    x1.putLong(t10, offset, x1.getLong(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 6:
                if (isFieldPresent(t11, i10)) {
                    x1.putInt(t10, offset, x1.getInt(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 7:
                if (isFieldPresent(t11, i10)) {
                    x1.putBoolean(t10, offset, x1.getBoolean(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 8:
                if (isFieldPresent(t11, i10)) {
                    x1.putObject(t10, offset, x1.getObject(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 9:
                mergeMessage(t10, t11, i10);
                return;
            case 10:
                if (isFieldPresent(t11, i10)) {
                    x1.putObject(t10, offset, x1.getObject(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 11:
                if (isFieldPresent(t11, i10)) {
                    x1.putInt(t10, offset, x1.getInt(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 12:
                if (isFieldPresent(t11, i10)) {
                    x1.putInt(t10, offset, x1.getInt(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 13:
                if (isFieldPresent(t11, i10)) {
                    x1.putInt(t10, offset, x1.getInt(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 14:
                if (isFieldPresent(t11, i10)) {
                    x1.putLong(t10, offset, x1.getLong(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 15:
                if (isFieldPresent(t11, i10)) {
                    x1.putInt(t10, offset, x1.getInt(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 16:
                if (isFieldPresent(t11, i10)) {
                    x1.putLong(t10, offset, x1.getLong(t11, offset));
                    setFieldPresent(t10, i10);
                    return;
                }
                return;
            case 17:
                mergeMessage(t10, t11, i10);
                return;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(t10, t11, offset);
                return;
            case 50:
                n1.mergeMap(this.mapFieldSchema, t10, t11, offset);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(t11, numberAt, i10)) {
                    x1.putObject(t10, offset, x1.getObject(t11, offset));
                    setOneofPresent(t10, numberAt, i10);
                    return;
                }
                return;
            case 60:
                mergeOneofMessage(t10, t11, i10);
                return;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(t11, numberAt, i10)) {
                    x1.putObject(t10, offset, x1.getObject(t11, offset));
                    setOneofPresent(t10, numberAt, i10);
                    return;
                }
                return;
            case 68:
                mergeOneofMessage(t10, t11, i10);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableMessageFieldForMerge(T t10, int i10) {
        l1 messageFieldSchema = getMessageFieldSchema(i10);
        long offset = offset(typeAndOffsetAt(i10));
        if (!isFieldPresent(t10, i10)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(t10, offset);
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object mutableOneofMessageFieldForMerge(T t10, int i10, int i11) {
        l1 messageFieldSchema = getMessageFieldSchema(i11);
        if (!isOneofPresent(t10, i10, i11)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(t10, offset(typeAndOffsetAt(i11)));
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> w0<T> newSchema(Class<T> cls, r0 r0Var, y0 y0Var, j0 j0Var, t1<?, ?> t1Var, s<?> sVar, o0 o0Var) {
        if (r0Var instanceof i1) {
            return newSchemaForRawMessageInfo((i1) r0Var, y0Var, j0Var, t1Var, sVar, o0Var);
        }
        return newSchemaForMessageInfo((p1) r0Var, y0Var, j0Var, t1Var, sVar, o0Var);
    }

    static <T> w0<T> newSchemaForMessageInfo(p1 p1Var, y0 y0Var, j0 j0Var, t1<?, ?> t1Var, s<?> sVar, o0 o0Var) {
        int fieldNumber;
        int fieldNumber2;
        int[] iArr;
        int i10;
        v[] fields = p1Var.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr2 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i11 = 0;
        int i12 = 0;
        for (v vVar : fields) {
            if (vVar.getType() == FieldType.MAP) {
                i11++;
            } else if (vVar.getType().id() >= 18 && vVar.getType().id() <= 49) {
                i12++;
            }
        }
        int[] iArr3 = null;
        if (i11 > 0) {
            iArr = new int[i11];
        } else {
            iArr = null;
        }
        if (i12 > 0) {
            iArr3 = new int[i12];
        }
        int[] checkInitialized = p1Var.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i13 < fields.length) {
            v vVar2 = fields[i13];
            int fieldNumber3 = vVar2.getFieldNumber();
            storeFieldData(vVar2, iArr2, i14, objArr);
            if (i15 < checkInitialized.length && checkInitialized[i15] == fieldNumber3) {
                checkInitialized[i15] = i14;
                i15++;
            }
            if (vVar2.getType() == FieldType.MAP) {
                iArr[i16] = i14;
                i16++;
            } else if (vVar2.getType().id() >= 18 && vVar2.getType().id() <= 49) {
                i10 = i14;
                iArr3[i17] = (int) x1.objectFieldOffset(vVar2.getField());
                i17++;
                i13++;
                i14 = i10 + 3;
            }
            i10 = i14;
            i13++;
            i14 = i10 + 3;
        }
        if (iArr == null) {
            iArr = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr, 0, iArr4, checkInitialized.length, iArr.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr.length, iArr3.length);
        return new w0<>(iArr2, objArr, fieldNumber, fieldNumber2, p1Var.getDefaultInstance(), p1Var.getSyntax(), true, iArr4, checkInitialized.length, checkInitialized.length + iArr.length, y0Var, j0Var, t1Var, sVar, o0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.protobuf.w0<T> newSchemaForRawMessageInfo(com.google.protobuf.i1 r32, com.google.protobuf.y0 r33, com.google.protobuf.j0 r34, com.google.protobuf.t1<?, ?> r35, com.google.protobuf.s<?> r36, com.google.protobuf.o0 r37) {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w0.newSchemaForRawMessageInfo(com.google.protobuf.i1, com.google.protobuf.y0, com.google.protobuf.j0, com.google.protobuf.t1, com.google.protobuf.s, com.google.protobuf.o0):com.google.protobuf.w0");
    }

    private int numberAt(int i10) {
        return this.buffer[i10];
    }

    private static long offset(int i10) {
        return i10 & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T t10, long j10) {
        return ((Boolean) x1.getObject(t10, j10)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t10, long j10) {
        return ((Double) x1.getObject(t10, j10)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t10, long j10) {
        return ((Float) x1.getObject(t10, j10)).floatValue();
    }

    private static <T> int oneofIntAt(T t10, long j10) {
        return ((Integer) x1.getObject(t10, j10)).intValue();
    }

    private static <T> long oneofLongAt(T t10, long j10) {
        return ((Long) x1.getObject(t10, j10)).longValue();
    }

    private <K, V> int parseMapField(T t10, byte[] bArr, int i10, int i11, int i12, long j10, g.b bVar) {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i12);
        Object object = unsafe.getObject(t10, j10);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            unsafe.putObject(t10, j10, newMapField);
            object = newMapField;
        }
        return decodeMapEntry(bArr, i10, i11, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), bVar);
    }

    private int parseOneofField(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, g.b bVar) {
        Unsafe unsafe = UNSAFE;
        long j11 = this.buffer[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 == 1) {
                    unsafe.putObject(t10, j10, Double.valueOf(g.decodeDouble(bArr, i10)));
                    int i18 = i10 + 8;
                    unsafe.putInt(t10, j11, i13);
                    return i18;
                }
                break;
            case 52:
                if (i14 == 5) {
                    unsafe.putObject(t10, j10, Float.valueOf(g.decodeFloat(bArr, i10)));
                    int i19 = i10 + 4;
                    unsafe.putInt(t10, j11, i13);
                    return i19;
                }
                break;
            case 53:
            case 54:
                if (i14 == 0) {
                    int decodeVarint64 = g.decodeVarint64(bArr, i10, bVar);
                    unsafe.putObject(t10, j10, Long.valueOf(bVar.long1));
                    unsafe.putInt(t10, j11, i13);
                    return decodeVarint64;
                }
                break;
            case 55:
            case 62:
                if (i14 == 0) {
                    int decodeVarint32 = g.decodeVarint32(bArr, i10, bVar);
                    unsafe.putObject(t10, j10, Integer.valueOf(bVar.int1));
                    unsafe.putInt(t10, j11, i13);
                    return decodeVarint32;
                }
                break;
            case 56:
            case 65:
                if (i14 == 1) {
                    unsafe.putObject(t10, j10, Long.valueOf(g.decodeFixed64(bArr, i10)));
                    int i20 = i10 + 8;
                    unsafe.putInt(t10, j11, i13);
                    return i20;
                }
                break;
            case 57:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(t10, j10, Integer.valueOf(g.decodeFixed32(bArr, i10)));
                    int i21 = i10 + 4;
                    unsafe.putInt(t10, j11, i13);
                    return i21;
                }
                break;
            case 58:
                if (i14 == 0) {
                    int decodeVarint642 = g.decodeVarint64(bArr, i10, bVar);
                    unsafe.putObject(t10, j10, Boolean.valueOf(bVar.long1 != 0));
                    unsafe.putInt(t10, j11, i13);
                    return decodeVarint642;
                }
                break;
            case 59:
                if (i14 == 2) {
                    int decodeVarint322 = g.decodeVarint32(bArr, i10, bVar);
                    int i22 = bVar.int1;
                    if (i22 == 0) {
                        unsafe.putObject(t10, j10, "");
                    } else if ((i15 & ENFORCE_UTF8_MASK) != 0 && !y1.isValidUtf8(bArr, decodeVarint322, decodeVarint322 + i22)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    } else {
                        unsafe.putObject(t10, j10, new String(bArr, decodeVarint322, i22, c0.UTF_8));
                        decodeVarint322 += i22;
                    }
                    unsafe.putInt(t10, j11, i13);
                    return decodeVarint322;
                }
                break;
            case 60:
                if (i14 == 2) {
                    Object mutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(t10, i13, i17);
                    int mergeMessageField = g.mergeMessageField(mutableOneofMessageFieldForMerge, getMessageFieldSchema(i17), bArr, i10, i11, bVar);
                    storeOneofMessageField(t10, i13, i17, mutableOneofMessageFieldForMerge);
                    return mergeMessageField;
                }
                break;
            case 61:
                if (i14 == 2) {
                    int decodeBytes = g.decodeBytes(bArr, i10, bVar);
                    unsafe.putObject(t10, j10, bVar.object1);
                    unsafe.putInt(t10, j11, i13);
                    return decodeBytes;
                }
                break;
            case 63:
                if (i14 == 0) {
                    int decodeVarint323 = g.decodeVarint32(bArr, i10, bVar);
                    int i23 = bVar.int1;
                    c0.e enumFieldVerifier = getEnumFieldVerifier(i17);
                    if (enumFieldVerifier != null && !enumFieldVerifier.isInRange(i23)) {
                        getMutableUnknownFields(t10).storeField(i12, Long.valueOf(i23));
                    } else {
                        unsafe.putObject(t10, j10, Integer.valueOf(i23));
                        unsafe.putInt(t10, j11, i13);
                    }
                    return decodeVarint323;
                }
                break;
            case 66:
                if (i14 == 0) {
                    int decodeVarint324 = g.decodeVarint32(bArr, i10, bVar);
                    unsafe.putObject(t10, j10, Integer.valueOf(l.decodeZigZag32(bVar.int1)));
                    unsafe.putInt(t10, j11, i13);
                    return decodeVarint324;
                }
                break;
            case 67:
                if (i14 == 0) {
                    int decodeVarint643 = g.decodeVarint64(bArr, i10, bVar);
                    unsafe.putObject(t10, j10, Long.valueOf(l.decodeZigZag64(bVar.long1)));
                    unsafe.putInt(t10, j11, i13);
                    return decodeVarint643;
                }
                break;
            case 68:
                if (i14 == 3) {
                    Object mutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(t10, i13, i17);
                    int mergeGroupField = g.mergeGroupField(mutableOneofMessageFieldForMerge2, getMessageFieldSchema(i17), bArr, i10, i11, (i12 & (-8)) | 4, bVar);
                    storeOneofMessageField(t10, i13, i17, mutableOneofMessageFieldForMerge2);
                    return mergeGroupField;
                }
                break;
        }
        return i10;
    }

    private int parseRepeatedField(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, g.b bVar) {
        int decodeVarint32List;
        Unsafe unsafe = UNSAFE;
        c0.i iVar = (c0.i) unsafe.getObject(t10, j11);
        if (!iVar.isModifiable()) {
            int size = iVar.size();
            iVar = iVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            unsafe.putObject(t10, j11, iVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return g.decodePackedDoubleList(bArr, i10, iVar, bVar);
                }
                if (i14 == 1) {
                    return g.decodeDoubleList(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 19:
            case 36:
                if (i14 == 2) {
                    return g.decodePackedFloatList(bArr, i10, iVar, bVar);
                }
                if (i14 == 5) {
                    return g.decodeFloatList(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return g.decodePackedVarint64List(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return g.decodeVarint64List(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return g.decodePackedVarint32List(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return g.decodeVarint32List(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    return g.decodePackedFixed64List(bArr, i10, iVar, bVar);
                }
                if (i14 == 1) {
                    return g.decodeFixed64List(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    return g.decodePackedFixed32List(bArr, i10, iVar, bVar);
                }
                if (i14 == 5) {
                    return g.decodeFixed32List(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 25:
            case 42:
                if (i14 == 2) {
                    return g.decodePackedBoolList(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return g.decodeBoolList(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        return g.decodeStringList(i12, bArr, i10, i11, iVar, bVar);
                    }
                    return g.decodeStringListRequireUtf8(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 27:
                if (i14 == 2) {
                    return g.decodeMessageList(getMessageFieldSchema(i15), i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 28:
                if (i14 == 2) {
                    return g.decodeBytesList(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 30:
            case 44:
                if (i14 == 2) {
                    decodeVarint32List = g.decodePackedVarint32List(bArr, i10, iVar, bVar);
                } else if (i14 == 0) {
                    decodeVarint32List = g.decodeVarint32List(i12, bArr, i10, i11, iVar, bVar);
                }
                n1.filterUnknownEnumList((Object) t10, i13, (List<Integer>) iVar, getEnumFieldVerifier(i15), (Object) null, (t1<UT, Object>) this.unknownFieldSchema);
                return decodeVarint32List;
            case 33:
            case 47:
                if (i14 == 2) {
                    return g.decodePackedSInt32List(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return g.decodeSInt32List(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 34:
            case 48:
                if (i14 == 2) {
                    return g.decodePackedSInt64List(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return g.decodeSInt64List(i12, bArr, i10, i11, iVar, bVar);
                }
                break;
            case 49:
                if (i14 == 3) {
                    return g.decodeGroupList(getMessageFieldSchema(i15), i12, bArr, i10, i11, iVar, bVar);
                }
                break;
        }
        return i10;
    }

    private int positionForFieldNumber(int i10) {
        if (i10 < this.minFieldNumber || i10 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i10, 0);
    }

    private int presenceMaskAndOffsetAt(int i10) {
        return this.buffer[i10 + 2];
    }

    private <E> void readGroupList(Object obj, long j10, j1 j1Var, l1<E> l1Var, r rVar) {
        j1Var.readGroupList(this.listFieldSchema.mutableListAt(obj, j10), l1Var, rVar);
    }

    private <E> void readMessageList(Object obj, int i10, j1 j1Var, l1<E> l1Var, r rVar) {
        j1Var.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i10)), l1Var, rVar);
    }

    private void readString(Object obj, int i10, j1 j1Var) {
        if (isEnforceUtf8(i10)) {
            x1.putObject(obj, offset(i10), j1Var.readStringRequireUtf8());
        } else if (this.lite) {
            x1.putObject(obj, offset(i10), j1Var.readString());
        } else {
            x1.putObject(obj, offset(i10), j1Var.readBytes());
        }
    }

    private void readStringList(Object obj, int i10, j1 j1Var) {
        if (isEnforceUtf8(i10)) {
            j1Var.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i10)));
        } else {
            j1Var.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i10)));
        }
    }

    private static Field reflectField(Class<?> cls, String str) {
        Field[] declaredFields;
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(T t10, int i10) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i10);
        long j10 = 1048575 & presenceMaskAndOffsetAt;
        if (j10 == 1048575) {
            return;
        }
        x1.putInt(t10, j10, (1 << (presenceMaskAndOffsetAt >>> 20)) | x1.getInt(t10, j10));
    }

    private void setOneofPresent(T t10, int i10, int i11) {
        x1.putInt(t10, presenceMaskAndOffsetAt(i11) & 1048575, i10);
    }

    private int slowPositionForFieldNumber(int i10, int i11) {
        int length = (this.buffer.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int numberAt = numberAt(i13);
            if (i10 == numberAt) {
                return i13;
            }
            if (i10 < numberAt) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void storeFieldData(com.google.protobuf.v r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            com.google.protobuf.c1 r0 = r8.getOneof()
            r1 = 0
            if (r0 == 0) goto L25
            com.google.protobuf.FieldType r2 = r8.getType()
            int r2 = r2.id()
            int r2 = r2 + 51
            java.lang.reflect.Field r3 = r0.getValueField()
            long r3 = com.google.protobuf.x1.objectFieldOffset(r3)
            int r3 = (int) r3
            java.lang.reflect.Field r0 = r0.getCaseField()
            long r4 = com.google.protobuf.x1.objectFieldOffset(r0)
        L22:
            int r0 = (int) r4
            r4 = r1
            goto L6c
        L25:
            com.google.protobuf.FieldType r0 = r8.getType()
            java.lang.reflect.Field r2 = r8.getField()
            long r2 = com.google.protobuf.x1.objectFieldOffset(r2)
            int r3 = (int) r2
            int r2 = r0.id()
            boolean r4 = r0.isList()
            if (r4 != 0) goto L5a
            boolean r0 = r0.isMap()
            if (r0 != 0) goto L5a
            java.lang.reflect.Field r0 = r8.getPresenceField()
            if (r0 != 0) goto L4c
            r0 = 1048575(0xfffff, float:1.469367E-39)
            goto L51
        L4c:
            long r4 = com.google.protobuf.x1.objectFieldOffset(r0)
            int r0 = (int) r4
        L51:
            int r4 = r8.getPresenceMask()
            int r4 = java.lang.Integer.numberOfTrailingZeros(r4)
            goto L6c
        L5a:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            if (r0 != 0) goto L63
            r0 = r1
            r4 = r0
            goto L6c
        L63:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            long r4 = com.google.protobuf.x1.objectFieldOffset(r0)
            goto L22
        L6c:
            int r5 = r8.getFieldNumber()
            r9[r10] = r5
            int r5 = r10 + 1
            boolean r6 = r8.isEnforceUtf8()
            if (r6 == 0) goto L7d
            r6 = 536870912(0x20000000, float:1.0842022E-19)
            goto L7e
        L7d:
            r6 = r1
        L7e:
            boolean r7 = r8.isRequired()
            if (r7 == 0) goto L86
            r1 = 268435456(0x10000000, float:2.5243549E-29)
        L86:
            r1 = r1 | r6
            int r2 = r2 << 20
            r1 = r1 | r2
            r1 = r1 | r3
            r9[r5] = r1
            int r1 = r10 + 2
            int r2 = r4 << 20
            r0 = r0 | r2
            r9[r1] = r0
            java.lang.Class r9 = r8.getMessageFieldClass()
            java.lang.Object r0 = r8.getMapDefaultEntry()
            if (r0 == 0) goto Lbe
            int r10 = r10 / 3
            int r10 = r10 * 2
            java.lang.Object r0 = r8.getMapDefaultEntry()
            r11[r10] = r0
            if (r9 == 0) goto Laf
            int r10 = r10 + 1
            r11[r10] = r9
            goto Ldb
        Laf:
            com.google.protobuf.c0$e r9 = r8.getEnumVerifier()
            if (r9 == 0) goto Ldb
            int r10 = r10 + 1
            com.google.protobuf.c0$e r8 = r8.getEnumVerifier()
            r11[r10] = r8
            goto Ldb
        Lbe:
            if (r9 == 0) goto Lc9
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            r11[r10] = r9
            goto Ldb
        Lc9:
            com.google.protobuf.c0$e r9 = r8.getEnumVerifier()
            if (r9 == 0) goto Ldb
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            com.google.protobuf.c0$e r8 = r8.getEnumVerifier()
            r11[r10] = r8
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w0.storeFieldData(com.google.protobuf.v, int[], int, java.lang.Object[]):void");
    }

    private void storeMessageField(T t10, int i10, Object obj) {
        UNSAFE.putObject(t10, offset(typeAndOffsetAt(i10)), obj);
        setFieldPresent(t10, i10);
    }

    private void storeOneofMessageField(T t10, int i10, int i11, Object obj) {
        UNSAFE.putObject(t10, offset(typeAndOffsetAt(i11)), obj);
        setOneofPresent(t10, i10, i11);
    }

    private static int type(int i10) {
        return (i10 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i10) {
        return this.buffer[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0626  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeFieldsInAscendingOrder(T r22, com.google.protobuf.Writer r23) {
        /*
            Method dump skipped, instructions count: 1744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w0.writeFieldsInAscendingOrder(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x058e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeFieldsInDescendingOrder(T r11, com.google.protobuf.Writer r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w0.writeFieldsInDescendingOrder(java.lang.Object, com.google.protobuf.Writer):void");
    }

    private <K, V> void writeMapHelper(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            writer.writeMap(i10, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i11)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i10, (String) obj);
        } else {
            writer.writeBytes(i10, (k) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(t1<UT, UB> t1Var, T t10, Writer writer) {
        t1Var.writeTo(t1Var.getFromMessage(t10), writer);
    }

    @Override // com.google.protobuf.l1
    public boolean equals(T t10, T t11) {
        int length = this.buffer.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!equals(t10, t11, i10)) {
                return false;
            }
        }
        if (this.unknownFieldSchema.getFromMessage(t10).equals(this.unknownFieldSchema.getFromMessage(t11))) {
            if (this.hasExtensions) {
                return this.extensionSchema.getExtensions(t10).equals(this.extensionSchema.getExtensions(t11));
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v16 */
    @Override // com.google.protobuf.l1
    public int getSerializedSize(T t10) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        int computeDoubleSize;
        int computeBoolSize;
        int computeSizeFixed64List;
        int computeSizeFixed64ListNoTag;
        int computeTagSize;
        int computeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        ?? r92 = 0;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1048575;
        while (i15 < this.buffer.length) {
            int typeAndOffsetAt = typeAndOffsetAt(i15);
            int type = type(typeAndOffsetAt);
            int numberAt = numberAt(i15);
            int i18 = this.buffer[i15 + 2];
            int i19 = i18 & i13;
            if (type <= 17) {
                if (i19 != i17) {
                    i14 = i19 == i13 ? r92 : unsafe.getInt(t10, i19);
                    i17 = i19;
                }
                i10 = i17;
                i11 = i14;
                i12 = 1 << (i18 >>> 20);
            } else {
                i10 = i17;
                i11 = i14;
                i12 = r92;
            }
            long offset = offset(typeAndOffsetAt);
            if (type < FieldType.DOUBLE_LIST_PACKED.id() || type > FieldType.SINT64_LIST_PACKED.id()) {
                i19 = r92;
            }
            int i20 = i19;
            switch (type) {
                case 0:
                    z10 = r92;
                    if (!isFieldPresent(t10, i15, i10, i11, i12)) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        i16 += computeDoubleSize;
                        break;
                    }
                case 1:
                    z10 = r92;
                    if (!isFieldPresent(t10, i15, i10, i11, i12)) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        i16 += computeDoubleSize;
                        break;
                    }
                case 2:
                    z10 = r92;
                    if (!isFieldPresent(t10, i15, i10, i11, i12)) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeInt64Size(numberAt, unsafe.getLong(t10, offset));
                        i16 += computeDoubleSize;
                        break;
                    }
                case 3:
                    z10 = r92;
                    if (!isFieldPresent(t10, i15, i10, i11, i12)) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeUInt64Size(numberAt, unsafe.getLong(t10, offset));
                        i16 += computeDoubleSize;
                        break;
                    }
                case 4:
                    z10 = r92;
                    if (!isFieldPresent(t10, i15, i10, i11, i12)) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeInt32Size(numberAt, unsafe.getInt(t10, offset));
                        i16 += computeDoubleSize;
                        break;
                    }
                case 5:
                    z10 = r92;
                    if (!isFieldPresent(t10, i15, i10, i11, i12)) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        i16 += computeDoubleSize;
                        break;
                    }
                case 6:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        z10 = false;
                        computeDoubleSize = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        i16 += computeDoubleSize;
                        break;
                    }
                    z10 = false;
                    break;
                case 7:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 8:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        Object object = unsafe.getObject(t10, offset);
                        if (object instanceof k) {
                            computeBoolSize = CodedOutputStream.computeBytesSize(numberAt, (k) object);
                        } else {
                            computeBoolSize = CodedOutputStream.computeStringSize(numberAt, (String) object);
                        }
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 9:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = n1.computeSizeMessage(numberAt, unsafe.getObject(t10, offset), getMessageFieldSchema(i15));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 10:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeBytesSize(numberAt, (k) unsafe.getObject(t10, offset));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 11:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeUInt32Size(numberAt, unsafe.getInt(t10, offset));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 12:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeEnumSize(numberAt, unsafe.getInt(t10, offset));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 13:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        i16 += CodedOutputStream.computeSFixed32Size(numberAt, 0);
                    }
                    z10 = false;
                    break;
                case 14:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 15:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeSInt32Size(numberAt, unsafe.getInt(t10, offset));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 16:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeSInt64Size(numberAt, unsafe.getLong(t10, offset));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 17:
                    if (isFieldPresent(t10, i15, i10, i11, i12)) {
                        computeBoolSize = CodedOutputStream.computeGroupSize(numberAt, (t0) unsafe.getObject(t10, offset), getMessageFieldSchema(i15));
                        i16 += computeBoolSize;
                    }
                    z10 = false;
                    break;
                case 18:
                    computeSizeFixed64List = n1.computeSizeFixed64List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 19:
                    computeSizeFixed64List = n1.computeSizeFixed32List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 20:
                    computeSizeFixed64List = n1.computeSizeInt64List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 21:
                    computeSizeFixed64List = n1.computeSizeUInt64List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 22:
                    computeSizeFixed64List = n1.computeSizeInt32List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 23:
                    computeSizeFixed64List = n1.computeSizeFixed64List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 24:
                    computeSizeFixed64List = n1.computeSizeFixed32List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 25:
                    computeSizeFixed64List = n1.computeSizeBoolList(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 26:
                    computeSizeFixed64List = n1.computeSizeStringList(numberAt, (List) unsafe.getObject(t10, offset));
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 27:
                    computeSizeFixed64List = n1.computeSizeMessageList(numberAt, (List) unsafe.getObject(t10, offset), getMessageFieldSchema(i15));
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 28:
                    computeSizeFixed64List = n1.computeSizeByteStringList(numberAt, (List) unsafe.getObject(t10, offset));
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 29:
                    computeSizeFixed64List = n1.computeSizeUInt32List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 30:
                    computeSizeFixed64List = n1.computeSizeEnumList(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 31:
                    computeSizeFixed64List = n1.computeSizeFixed32List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 32:
                    computeSizeFixed64List = n1.computeSizeFixed64List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 33:
                    computeSizeFixed64List = n1.computeSizeSInt32List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 34:
                    computeSizeFixed64List = n1.computeSizeSInt64List(numberAt, (List) unsafe.getObject(t10, offset), r92);
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 35:
                    computeSizeFixed64ListNoTag = n1.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 36:
                    computeSizeFixed64ListNoTag = n1.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 37:
                    computeSizeFixed64ListNoTag = n1.computeSizeInt64ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 38:
                    computeSizeFixed64ListNoTag = n1.computeSizeUInt64ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 39:
                    computeSizeFixed64ListNoTag = n1.computeSizeInt32ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 40:
                    computeSizeFixed64ListNoTag = n1.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 41:
                    computeSizeFixed64ListNoTag = n1.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 42:
                    computeSizeFixed64ListNoTag = n1.computeSizeBoolListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 43:
                    computeSizeFixed64ListNoTag = n1.computeSizeUInt32ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 44:
                    computeSizeFixed64ListNoTag = n1.computeSizeEnumListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 45:
                    computeSizeFixed64ListNoTag = n1.computeSizeFixed32ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 46:
                    computeSizeFixed64ListNoTag = n1.computeSizeFixed64ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 47:
                    computeSizeFixed64ListNoTag = n1.computeSizeSInt32ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 48:
                    computeSizeFixed64ListNoTag = n1.computeSizeSInt64ListNoTag((List) unsafe.getObject(t10, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t10, i20, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSizeFixed64List = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 49:
                    computeSizeFixed64List = n1.computeSizeGroupList(numberAt, (List) unsafe.getObject(t10, offset), getMessageFieldSchema(i15));
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 50:
                    computeSizeFixed64List = this.mapFieldSchema.getSerializedSize(numberAt, unsafe.getObject(t10, offset), getMapFieldDefaultEntry(i15));
                    i16 += computeSizeFixed64List;
                    z10 = r92;
                    break;
                case 51:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 52:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 53:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeInt64Size(numberAt, oneofLongAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 54:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeUInt64Size(numberAt, oneofLongAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 55:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeInt32Size(numberAt, oneofIntAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 56:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 57:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeFixed32Size(numberAt, r92);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 58:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeBoolSize(numberAt, true);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 59:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        Object object2 = unsafe.getObject(t10, offset);
                        if (object2 instanceof k) {
                            computeSizeFixed64List = CodedOutputStream.computeBytesSize(numberAt, (k) object2);
                        } else {
                            computeSizeFixed64List = CodedOutputStream.computeStringSize(numberAt, (String) object2);
                        }
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 60:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = n1.computeSizeMessage(numberAt, unsafe.getObject(t10, offset), getMessageFieldSchema(i15));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 61:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeBytesSize(numberAt, (k) unsafe.getObject(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 62:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeUInt32Size(numberAt, oneofIntAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 63:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeEnumSize(numberAt, oneofIntAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 64:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeSFixed32Size(numberAt, r92);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 65:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 66:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeSInt32Size(numberAt, oneofIntAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 67:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeSInt64Size(numberAt, oneofLongAt(t10, offset));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                case 68:
                    if (isOneofPresent(t10, numberAt, i15)) {
                        computeSizeFixed64List = CodedOutputStream.computeGroupSize(numberAt, (t0) unsafe.getObject(t10, offset), getMessageFieldSchema(i15));
                        i16 += computeSizeFixed64List;
                    }
                    z10 = r92;
                    break;
                default:
                    z10 = r92;
                    break;
            }
            i15 += 3;
            i17 = i10;
            r92 = z10;
            i14 = i11;
            i13 = 1048575;
        }
        int unknownFieldsSerializedSize = i16 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t10);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t10).getSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.l1
    public int hashCode(T t10) {
        int i10;
        int hashLong;
        int length = this.buffer.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i12);
            int numberAt = numberAt(i12);
            long offset = offset(typeAndOffsetAt);
            int i13 = 37;
            switch (type(typeAndOffsetAt)) {
                case 0:
                    i10 = i11 * 53;
                    hashLong = c0.hashLong(Double.doubleToLongBits(x1.getDouble(t10, offset)));
                    i11 = i10 + hashLong;
                    break;
                case 1:
                    i10 = i11 * 53;
                    hashLong = Float.floatToIntBits(x1.getFloat(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 2:
                    i10 = i11 * 53;
                    hashLong = c0.hashLong(x1.getLong(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 3:
                    i10 = i11 * 53;
                    hashLong = c0.hashLong(x1.getLong(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 4:
                    i10 = i11 * 53;
                    hashLong = x1.getInt(t10, offset);
                    i11 = i10 + hashLong;
                    break;
                case 5:
                    i10 = i11 * 53;
                    hashLong = c0.hashLong(x1.getLong(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 6:
                    i10 = i11 * 53;
                    hashLong = x1.getInt(t10, offset);
                    i11 = i10 + hashLong;
                    break;
                case 7:
                    i10 = i11 * 53;
                    hashLong = c0.hashBoolean(x1.getBoolean(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 8:
                    i10 = i11 * 53;
                    hashLong = ((String) x1.getObject(t10, offset)).hashCode();
                    i11 = i10 + hashLong;
                    break;
                case 9:
                    Object object = x1.getObject(t10, offset);
                    if (object != null) {
                        i13 = object.hashCode();
                    }
                    i11 = (i11 * 53) + i13;
                    break;
                case 10:
                    i10 = i11 * 53;
                    hashLong = x1.getObject(t10, offset).hashCode();
                    i11 = i10 + hashLong;
                    break;
                case 11:
                    i10 = i11 * 53;
                    hashLong = x1.getInt(t10, offset);
                    i11 = i10 + hashLong;
                    break;
                case 12:
                    i10 = i11 * 53;
                    hashLong = x1.getInt(t10, offset);
                    i11 = i10 + hashLong;
                    break;
                case 13:
                    i10 = i11 * 53;
                    hashLong = x1.getInt(t10, offset);
                    i11 = i10 + hashLong;
                    break;
                case 14:
                    i10 = i11 * 53;
                    hashLong = c0.hashLong(x1.getLong(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 15:
                    i10 = i11 * 53;
                    hashLong = x1.getInt(t10, offset);
                    i11 = i10 + hashLong;
                    break;
                case 16:
                    i10 = i11 * 53;
                    hashLong = c0.hashLong(x1.getLong(t10, offset));
                    i11 = i10 + hashLong;
                    break;
                case 17:
                    Object object2 = x1.getObject(t10, offset);
                    if (object2 != null) {
                        i13 = object2.hashCode();
                    }
                    i11 = (i11 * 53) + i13;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    hashLong = x1.getObject(t10, offset).hashCode();
                    i11 = i10 + hashLong;
                    break;
                case 50:
                    i10 = i11 * 53;
                    hashLong = x1.getObject(t10, offset).hashCode();
                    i11 = i10 + hashLong;
                    break;
                case 51:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashLong(Double.doubleToLongBits(oneofDoubleAt(t10, offset)));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = Float.floatToIntBits(oneofFloatAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashLong(oneofLongAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashLong(oneofLongAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = oneofIntAt(t10, offset);
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashLong(oneofLongAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = oneofIntAt(t10, offset);
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashBoolean(oneofBooleanAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = ((String) x1.getObject(t10, offset)).hashCode();
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = x1.getObject(t10, offset).hashCode();
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = x1.getObject(t10, offset).hashCode();
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = oneofIntAt(t10, offset);
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = oneofIntAt(t10, offset);
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = oneofIntAt(t10, offset);
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashLong(oneofLongAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = oneofIntAt(t10, offset);
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = c0.hashLong(oneofLongAt(t10, offset));
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(t10, numberAt, i12)) {
                        i10 = i11 * 53;
                        hashLong = x1.getObject(t10, offset).hashCode();
                        i11 = i10 + hashLong;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i11 * 53) + this.unknownFieldSchema.getFromMessage(t10).hashCode();
        if (this.hasExtensions) {
            return (hashCode * 53) + this.extensionSchema.getExtensions(t10).hashCode();
        }
        return hashCode;
    }

    @Override // com.google.protobuf.l1
    public final boolean isInitialized(T t10) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.checkInitializedCount) {
            int i15 = this.intArray[i14];
            int numberAt = numberAt(i15);
            int typeAndOffsetAt = typeAndOffsetAt(i15);
            int i16 = this.buffer[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i13 = UNSAFE.getInt(t10, i17);
                }
                i11 = i13;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if (isRequired(typeAndOffsetAt) && !isFieldPresent(t10, i15, i10, i11, i18)) {
                return false;
            }
            int type = type(typeAndOffsetAt);
            if (type != 9 && type != 17) {
                if (type != 27) {
                    if (type == 60 || type == 68) {
                        if (isOneofPresent(t10, numberAt, i15) && !isInitialized(t10, typeAndOffsetAt, getMessageFieldSchema(i15))) {
                            return false;
                        }
                    } else if (type != 49) {
                        if (type == 50 && !isMapInitialized(t10, typeAndOffsetAt, i15)) {
                            return false;
                        }
                    }
                }
                if (!isListInitialized(t10, typeAndOffsetAt, i15)) {
                    return false;
                }
            } else if (isFieldPresent(t10, i15, i10, i11, i18) && !isInitialized(t10, typeAndOffsetAt, getMessageFieldSchema(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t10).isInitialized();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.l1
    public void makeImmutable(T t10) {
        if (!isMutable(t10)) {
            return;
        }
        if (t10 instanceof GeneratedMessageLite) {
            GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
            generatedMessageLite.clearMemoizedSerializedSize();
            generatedMessageLite.clearMemoizedHashCode();
            generatedMessageLite.markImmutable();
        }
        int length = this.buffer.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i10);
            long offset = offset(typeAndOffsetAt);
            int type = type(typeAndOffsetAt);
            if (type != 9) {
                if (type != 60 && type != 68) {
                    switch (type) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.listFieldSchema.makeImmutableListAt(t10, offset);
                            break;
                        case 50:
                            Unsafe unsafe = UNSAFE;
                            Object object = unsafe.getObject(t10, offset);
                            if (object != null) {
                                unsafe.putObject(t10, offset, this.mapFieldSchema.toImmutable(object));
                                break;
                            } else {
                                break;
                            }
                    }
                } else if (isOneofPresent(t10, numberAt(i10), i10)) {
                    getMessageFieldSchema(i10).makeImmutable(UNSAFE.getObject(t10, offset));
                }
            }
            if (isFieldPresent(t10, i10)) {
                getMessageFieldSchema(i10).makeImmutable(UNSAFE.getObject(t10, offset));
            }
        }
        this.unknownFieldSchema.makeImmutable(t10);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(t10);
        }
    }

    @Override // com.google.protobuf.l1
    public void mergeFrom(T t10, T t11) {
        checkMutable(t10);
        t11.getClass();
        for (int i10 = 0; i10 < this.buffer.length; i10 += 3) {
            mergeSingleField(t10, t11, i10);
        }
        n1.mergeUnknownFields(this.unknownFieldSchema, t10, t11);
        if (this.hasExtensions) {
            n1.mergeExtensions(this.extensionSchema, t10, t11);
        }
    }

    @Override // com.google.protobuf.l1
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int parseMessage(T t10, byte[] bArr, int i10, int i11, int i12, g.b bVar) {
        Unsafe unsafe;
        int i13;
        w0<T> w0Var;
        int i14;
        int i15;
        int i16;
        int i17;
        T t11;
        byte b10;
        int positionForFieldNumber;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        byte[] bArr2;
        int i24;
        int i25;
        char c10;
        byte[] bArr3;
        int decodeVarint64;
        int i26;
        int i27;
        w0<T> w0Var2 = this;
        T t12 = t10;
        byte[] bArr4 = bArr;
        int i28 = i11;
        int i29 = i12;
        g.b bVar2 = bVar;
        checkMutable(t10);
        Unsafe unsafe2 = UNSAFE;
        int i30 = i10;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = -1;
        int i35 = 1048575;
        while (true) {
            if (i30 < i28) {
                int i36 = i30 + 1;
                byte b11 = bArr4[i30];
                if (b11 < 0) {
                    int decodeVarint32 = g.decodeVarint32(b11, bArr4, i36, bVar2);
                    b10 = bVar2.int1;
                    i36 = decodeVarint32;
                } else {
                    b10 = b11;
                }
                int i37 = b10 >>> 3;
                int i38 = b10 & 7;
                if (i37 > i34) {
                    positionForFieldNumber = w0Var2.positionForFieldNumber(i37, i31 / 3);
                } else {
                    positionForFieldNumber = w0Var2.positionForFieldNumber(i37);
                }
                int i39 = positionForFieldNumber;
                if (i39 == -1) {
                    i18 = i37;
                    i19 = i36;
                    i15 = b10;
                    i20 = i33;
                    i21 = i35;
                    unsafe = unsafe2;
                    i13 = i29;
                    i22 = 0;
                } else {
                    int i40 = w0Var2.buffer[i39 + 1];
                    int type = type(i40);
                    long offset = offset(i40);
                    int i41 = b10;
                    if (type <= 17) {
                        int i42 = w0Var2.buffer[i39 + 2];
                        int i43 = 1 << (i42 >>> 20);
                        int i44 = 1048575;
                        int i45 = i42 & 1048575;
                        if (i45 != i35) {
                            if (i35 != 1048575) {
                                unsafe2.putInt(t12, i35, i33);
                                i44 = 1048575;
                            }
                            i21 = i45;
                            i23 = i45 == i44 ? 0 : unsafe2.getInt(t12, i45);
                        } else {
                            i23 = i33;
                            i21 = i35;
                        }
                        switch (type) {
                            case 0:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 1) {
                                    x1.putDouble(t12, offset, g.decodeDouble(bArr2, i36));
                                    i30 = i36 + 8;
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 5) {
                                    x1.putFloat(t12, offset, g.decodeFloat(bArr2, i36));
                                    i30 = i36 + 4;
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 0) {
                                    decodeVarint64 = g.decodeVarint64(bArr3, i36, bVar2);
                                    unsafe2.putLong(t10, offset, bVar2.long1);
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr3;
                                    i30 = decodeVarint64;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 0) {
                                    i30 = g.decodeVarint32(bArr2, i36, bVar2);
                                    unsafe2.putInt(t12, offset, bVar2.int1);
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 1) {
                                    unsafe2.putLong(t10, offset, g.decodeFixed64(bArr2, i36));
                                    i30 = i36 + 8;
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 5) {
                                    unsafe2.putInt(t12, offset, g.decodeFixed32(bArr2, i36));
                                    i30 = i36 + 4;
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 0) {
                                    i30 = g.decodeVarint64(bArr2, i36, bVar2);
                                    x1.putBoolean(t12, offset, bVar2.long1 != 0);
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 2) {
                                    if (isEnforceUtf8(i40)) {
                                        i30 = g.decodeStringRequireUtf8(bArr2, i36, bVar2);
                                    } else {
                                        i30 = g.decodeString(bArr2, i36, bVar2);
                                    }
                                    unsafe2.putObject(t12, offset, bVar2.object1);
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 9:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 2) {
                                    Object mutableMessageFieldForMerge = w0Var2.mutableMessageFieldForMerge(t12, i24);
                                    i30 = g.mergeMessageField(mutableMessageFieldForMerge, w0Var2.getMessageFieldSchema(i24), bArr, i36, i11, bVar);
                                    w0Var2.storeMessageField(t12, i24, mutableMessageFieldForMerge);
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 10:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 2) {
                                    i30 = g.decodeBytes(bArr2, i36, bVar2);
                                    unsafe2.putObject(t12, offset, bVar2.object1);
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 12:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 0) {
                                    i30 = g.decodeVarint32(bArr2, i36, bVar2);
                                    int i46 = bVar2.int1;
                                    c0.e enumFieldVerifier = w0Var2.getEnumFieldVerifier(i24);
                                    if (isLegacyEnumIsClosed(i40) && enumFieldVerifier != null && !enumFieldVerifier.isInRange(i46)) {
                                        getMutableUnknownFields(t10).storeField(i25, Long.valueOf(i46));
                                        i29 = i12;
                                        i31 = i24;
                                        i33 = i23;
                                        i32 = i25;
                                        i35 = i21;
                                        i34 = i18;
                                        i28 = i11;
                                        bArr4 = bArr2;
                                        break;
                                    } else {
                                        unsafe2.putInt(t12, offset, i46);
                                        i33 = i23 | i43;
                                        i29 = i12;
                                        i31 = i24;
                                        bArr4 = bArr2;
                                        i32 = i25;
                                        i35 = i21;
                                        i34 = i18;
                                        i28 = i11;
                                        break;
                                    }
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                if (i38 == 0) {
                                    i30 = g.decodeVarint32(bArr2, i36, bVar2);
                                    unsafe2.putInt(t12, offset, l.decodeZigZag32(bVar2.int1));
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr2;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 16:
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                bArr3 = bArr;
                                if (i38 == 0) {
                                    decodeVarint64 = g.decodeVarint64(bArr3, i36, bVar2);
                                    unsafe2.putLong(t10, offset, l.decodeZigZag64(bVar2.long1));
                                    i33 = i23 | i43;
                                    i29 = i12;
                                    i31 = i24;
                                    bArr4 = bArr3;
                                    i30 = decodeVarint64;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            case 17:
                                if (i38 == 3) {
                                    Object mutableMessageFieldForMerge2 = w0Var2.mutableMessageFieldForMerge(t12, i39);
                                    i18 = i37;
                                    i25 = i41;
                                    i30 = g.mergeGroupField(mutableMessageFieldForMerge2, w0Var2.getMessageFieldSchema(i39), bArr, i36, i11, (i37 << 3) | 4, bVar);
                                    w0Var2.storeMessageField(t12, i39, mutableMessageFieldForMerge2);
                                    i33 = i23 | i43;
                                    bArr4 = bArr;
                                    i29 = i12;
                                    i31 = i39;
                                    i32 = i25;
                                    i35 = i21;
                                    i34 = i18;
                                    i28 = i11;
                                    break;
                                } else {
                                    i18 = i37;
                                    i25 = i41;
                                    c10 = 65535;
                                    i24 = i39;
                                    i13 = i12;
                                    i19 = i36;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i15 = i25;
                                    break;
                                }
                            default:
                                i18 = i37;
                                i24 = i39;
                                i25 = i41;
                                c10 = 65535;
                                i13 = i12;
                                i19 = i36;
                                i22 = i24;
                                unsafe = unsafe2;
                                i20 = i23;
                                i15 = i25;
                                break;
                        }
                    } else {
                        i18 = i37;
                        int i47 = i35;
                        i20 = i33;
                        if (type != 27) {
                            i21 = i47;
                            if (type <= 49) {
                                int i48 = i36;
                                unsafe = unsafe2;
                                i22 = i39;
                                i27 = i41;
                                i30 = parseRepeatedField(t10, bArr, i36, i11, i41, i18, i38, i39, i40, type, offset, bVar);
                                if (i30 != i48) {
                                    w0Var2 = this;
                                    t12 = t10;
                                    bArr4 = bArr;
                                    i28 = i11;
                                    i29 = i12;
                                    bVar2 = bVar;
                                    i32 = i27;
                                    i33 = i20;
                                    i31 = i22;
                                    i35 = i21;
                                    i34 = i18;
                                    unsafe2 = unsafe;
                                } else {
                                    i13 = i12;
                                    i19 = i30;
                                    i15 = i27;
                                }
                            } else {
                                i26 = i36;
                                unsafe = unsafe2;
                                i22 = i39;
                                i27 = i41;
                                if (type != 50) {
                                    i30 = parseOneofField(t10, bArr, i26, i11, i27, i18, i38, i40, type, offset, i22, bVar);
                                    if (i30 != i26) {
                                        w0Var2 = this;
                                        t12 = t10;
                                        bArr4 = bArr;
                                        i28 = i11;
                                        i29 = i12;
                                        bVar2 = bVar;
                                        i32 = i27;
                                        i33 = i20;
                                        i31 = i22;
                                        i35 = i21;
                                        i34 = i18;
                                        unsafe2 = unsafe;
                                    } else {
                                        i13 = i12;
                                        i19 = i30;
                                        i15 = i27;
                                    }
                                } else if (i38 == 2) {
                                    i30 = parseMapField(t10, bArr, i26, i11, i22, offset, bVar);
                                    if (i30 != i26) {
                                        w0Var2 = this;
                                        t12 = t10;
                                        bArr4 = bArr;
                                        i28 = i11;
                                        i29 = i12;
                                        bVar2 = bVar;
                                        i32 = i27;
                                        i33 = i20;
                                        i31 = i22;
                                        i35 = i21;
                                        i34 = i18;
                                        unsafe2 = unsafe;
                                    } else {
                                        i13 = i12;
                                        i19 = i30;
                                        i15 = i27;
                                    }
                                }
                            }
                        } else if (i38 == 2) {
                            c0.i iVar = (c0.i) unsafe2.getObject(t12, offset);
                            if (!iVar.isModifiable()) {
                                int size = iVar.size();
                                iVar = iVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t12, offset, iVar);
                            }
                            i30 = g.decodeMessageList(w0Var2.getMessageFieldSchema(i39), i41, bArr, i36, i11, iVar, bVar);
                            i29 = i12;
                            i31 = i39;
                            i32 = i41;
                            i33 = i20;
                            i35 = i47;
                            i34 = i18;
                            bArr4 = bArr;
                            i28 = i11;
                        } else {
                            i21 = i47;
                            i26 = i36;
                            unsafe = unsafe2;
                            i22 = i39;
                            i27 = i41;
                        }
                        i13 = i12;
                        i19 = i26;
                        i15 = i27;
                    }
                }
                if (i15 != i13 || i13 == 0) {
                    if (this.hasExtensions && bVar.extensionRegistry != r.getEmptyRegistry()) {
                        i30 = g.decodeExtensionOrUnknownField(i15, bArr, i19, i11, t10, this.defaultInstance, this.unknownFieldSchema, bVar);
                    } else {
                        i30 = g.decodeUnknownField(i15, bArr, i19, i11, getMutableUnknownFields(t10), bVar);
                    }
                    t12 = t10;
                    bArr4 = bArr;
                    i28 = i11;
                    i32 = i15;
                    w0Var2 = this;
                    bVar2 = bVar;
                    i33 = i20;
                    i31 = i22;
                    i35 = i21;
                    i34 = i18;
                    unsafe2 = unsafe;
                    i29 = i13;
                } else {
                    i17 = 1048575;
                    w0Var = this;
                    i14 = i19;
                    i33 = i20;
                    i16 = i21;
                }
            } else {
                int i49 = i35;
                unsafe = unsafe2;
                i13 = i29;
                w0Var = w0Var2;
                i14 = i30;
                i15 = i32;
                i16 = i49;
                i17 = 1048575;
            }
        }
        if (i16 != i17) {
            t11 = t10;
            unsafe.putInt(t11, i16, i33);
        } else {
            t11 = t10;
        }
        u1 u1Var = null;
        for (int i50 = w0Var.checkInitializedCount; i50 < w0Var.repeatedFieldOffsetStart; i50++) {
            u1Var = (u1) filterMapUnknownEnumValues(t10, w0Var.intArray[i50], u1Var, w0Var.unknownFieldSchema, t10);
        }
        if (u1Var != null) {
            w0Var.unknownFieldSchema.setBuilderToMessage(t11, u1Var);
        }
        if (i13 == 0) {
            if (i14 != i11) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i14 > i11 || i15 != i13) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i14;
    }

    @Override // com.google.protobuf.l1
    public void writeTo(T t10, Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t10, writer);
        } else {
            writeFieldsInAscendingOrder(t10, writer);
        }
    }

    private boolean isFieldPresent(T t10, int i10) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i10);
        long j10 = 1048575 & presenceMaskAndOffsetAt;
        if (j10 != 1048575) {
            return (x1.getInt(t10, j10) & (1 << (presenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int typeAndOffsetAt = typeAndOffsetAt(i10);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(x1.getDouble(t10, offset)) != 0;
            case 1:
                return Float.floatToRawIntBits(x1.getFloat(t10, offset)) != 0;
            case 2:
                return x1.getLong(t10, offset) != 0;
            case 3:
                return x1.getLong(t10, offset) != 0;
            case 4:
                return x1.getInt(t10, offset) != 0;
            case 5:
                return x1.getLong(t10, offset) != 0;
            case 6:
                return x1.getInt(t10, offset) != 0;
            case 7:
                return x1.getBoolean(t10, offset);
            case 8:
                Object object = x1.getObject(t10, offset);
                if (object instanceof String) {
                    return !((String) object).isEmpty();
                }
                if (object instanceof k) {
                    return !k.EMPTY.equals(object);
                }
                throw new IllegalArgumentException();
            case 9:
                return x1.getObject(t10, offset) != null;
            case 10:
                return !k.EMPTY.equals(x1.getObject(t10, offset));
            case 11:
                return x1.getInt(t10, offset) != 0;
            case 12:
                return x1.getInt(t10, offset) != 0;
            case 13:
                return x1.getInt(t10, offset) != 0;
            case 14:
                return x1.getLong(t10, offset) != 0;
            case 15:
                return x1.getInt(t10, offset) != 0;
            case 16:
                return x1.getLong(t10, offset) != 0;
            case 17:
                return x1.getObject(t10, offset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private int positionForFieldNumber(int i10, int i11) {
        if (i10 < this.minFieldNumber || i10 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i10, i11);
    }

    @Override // com.google.protobuf.l1
    public void mergeFrom(T t10, j1 j1Var, r rVar) {
        rVar.getClass();
        checkMutable(t10);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t10, j1Var, rVar);
    }

    private boolean equals(T t10, T t11, int i10) {
        int typeAndOffsetAt = typeAndOffsetAt(i10);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(t10, t11, i10) && Double.doubleToLongBits(x1.getDouble(t10, offset)) == Double.doubleToLongBits(x1.getDouble(t11, offset));
            case 1:
                return arePresentForEquals(t10, t11, i10) && Float.floatToIntBits(x1.getFloat(t10, offset)) == Float.floatToIntBits(x1.getFloat(t11, offset));
            case 2:
                return arePresentForEquals(t10, t11, i10) && x1.getLong(t10, offset) == x1.getLong(t11, offset);
            case 3:
                return arePresentForEquals(t10, t11, i10) && x1.getLong(t10, offset) == x1.getLong(t11, offset);
            case 4:
                return arePresentForEquals(t10, t11, i10) && x1.getInt(t10, offset) == x1.getInt(t11, offset);
            case 5:
                return arePresentForEquals(t10, t11, i10) && x1.getLong(t10, offset) == x1.getLong(t11, offset);
            case 6:
                return arePresentForEquals(t10, t11, i10) && x1.getInt(t10, offset) == x1.getInt(t11, offset);
            case 7:
                return arePresentForEquals(t10, t11, i10) && x1.getBoolean(t10, offset) == x1.getBoolean(t11, offset);
            case 8:
                return arePresentForEquals(t10, t11, i10) && n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            case 9:
                return arePresentForEquals(t10, t11, i10) && n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            case 10:
                return arePresentForEquals(t10, t11, i10) && n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            case 11:
                return arePresentForEquals(t10, t11, i10) && x1.getInt(t10, offset) == x1.getInt(t11, offset);
            case 12:
                return arePresentForEquals(t10, t11, i10) && x1.getInt(t10, offset) == x1.getInt(t11, offset);
            case 13:
                return arePresentForEquals(t10, t11, i10) && x1.getInt(t10, offset) == x1.getInt(t11, offset);
            case 14:
                return arePresentForEquals(t10, t11, i10) && x1.getLong(t10, offset) == x1.getLong(t11, offset);
            case 15:
                return arePresentForEquals(t10, t11, i10) && x1.getInt(t10, offset) == x1.getInt(t11, offset);
            case 16:
                return arePresentForEquals(t10, t11, i10) && x1.getLong(t10, offset) == x1.getLong(t11, offset);
            case 17:
                return arePresentForEquals(t10, t11, i10) && n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            case 50:
                return n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(t10, t11, i10) && n1.safeEquals(x1.getObject(t10, offset), x1.getObject(t11, offset));
            default:
                return true;
        }
    }

    @Override // com.google.protobuf.l1
    public void mergeFrom(T t10, byte[] bArr, int i10, int i11, g.b bVar) {
        parseMessage(t10, bArr, i10, i11, 0, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object obj, int i10, l1 l1Var) {
        return l1Var.isInitialized(x1.getObject(obj, offset(i10)));
    }
}
