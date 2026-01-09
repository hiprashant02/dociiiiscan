package com.google.protobuf;

import com.google.protobuf.c0;
import java.lang.reflect.Field;
/* compiled from: FieldInfo.java */
/* loaded from: classes2.dex */
final class v implements Comparable<v> {
    private final Field cachedSizeField;
    private final boolean enforceUtf8;
    private final c0.e enumVerifier;
    private final Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class<?> messageClass;
    private final c1 oneof;
    private final Class<?> oneofStoredType;
    private final Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    /* compiled from: FieldInfo.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType;

        static {
            int[] iArr = new int[FieldType.values().length];
            $SwitchMap$com$google$protobuf$FieldType = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: FieldInfo.java */
    /* loaded from: classes2.dex */
    public static final class b {
        private Field cachedSizeField;
        private boolean enforceUtf8;
        private c0.e enumVerifier;
        private Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private c1 oneof;
        private Class<?> oneofStoredType;
        private Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public v build() {
            c1 c1Var = this.oneof;
            if (c1Var != null) {
                return v.forOneofMemberField(this.fieldNumber, this.type, c1Var, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
            }
            Object obj = this.mapDefaultEntry;
            if (obj != null) {
                return v.forMapField(this.field, this.fieldNumber, obj, this.enumVerifier);
            }
            Field field = this.presenceField;
            if (field != null) {
                if (this.required) {
                    return v.forLegacyRequiredField(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier);
                }
                return v.forExplicitPresenceField(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier);
            }
            c0.e eVar = this.enumVerifier;
            if (eVar != null) {
                Field field2 = this.cachedSizeField;
                if (field2 == null) {
                    return v.forFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, eVar);
                }
                return v.forPackedFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, eVar, field2);
            }
            Field field3 = this.cachedSizeField;
            if (field3 == null) {
                return v.forField(this.field, this.fieldNumber, this.type, this.enforceUtf8);
            }
            return v.forPackedField(this.field, this.fieldNumber, this.type, field3);
        }

        public b withCachedSizeField(Field field) {
            this.cachedSizeField = field;
            return this;
        }

        public b withEnforceUtf8(boolean z10) {
            this.enforceUtf8 = z10;
            return this;
        }

        public b withEnumVerifier(c0.e eVar) {
            this.enumVerifier = eVar;
            return this;
        }

        public b withField(Field field) {
            if (this.oneof == null) {
                this.field = field;
                return this;
            }
            throw new IllegalStateException("Cannot set field when building a oneof.");
        }

        public b withFieldNumber(int i10) {
            this.fieldNumber = i10;
            return this;
        }

        public b withMapDefaultEntry(Object obj) {
            this.mapDefaultEntry = obj;
            return this;
        }

        public b withOneof(c1 c1Var, Class<?> cls) {
            if (this.field == null && this.presenceField == null) {
                this.oneof = c1Var;
                this.oneofStoredType = cls;
                return this;
            }
            throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
        }

        public b withPresence(Field field, int i10) {
            this.presenceField = (Field) c0.checkNotNull(field, "presenceField");
            this.presenceMask = i10;
            return this;
        }

        public b withRequired(boolean z10) {
            this.required = z10;
            return this;
        }

        public b withType(FieldType fieldType) {
            this.type = fieldType;
            return this;
        }
    }

    private v(Field field, int i10, FieldType fieldType, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, c1 c1Var, Class<?> cls2, Object obj, c0.e eVar, Field field3) {
        this.field = field;
        this.type = fieldType;
        this.messageClass = cls;
        this.fieldNumber = i10;
        this.presenceField = field2;
        this.presenceMask = i11;
        this.required = z10;
        this.enforceUtf8 = z11;
        this.oneof = c1Var;
        this.oneofStoredType = cls2;
        this.mapDefaultEntry = obj;
        this.enumVerifier = eVar;
        this.cachedSizeField = field3;
    }

    private static void checkFieldNumber(int i10) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i10);
    }

    public static v forExplicitPresenceField(Field field, int i10, FieldType fieldType, Field field2, int i11, boolean z10, c0.e eVar) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        c0.checkNotNull(fieldType, "fieldType");
        c0.checkNotNull(field2, "presenceField");
        if (field2 != null && !isExactlyOneBitSet(i11)) {
            throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
        }
        return new v(field, i10, fieldType, null, field2, i11, false, z10, null, null, null, eVar, null);
    }

    public static v forField(Field field, int i10, FieldType fieldType, boolean z10) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        c0.checkNotNull(fieldType, "fieldType");
        if (fieldType != FieldType.MESSAGE_LIST && fieldType != FieldType.GROUP_LIST) {
            return new v(field, i10, fieldType, null, null, 0, false, z10, null, null, null, null, null);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static v forFieldWithEnumVerifier(Field field, int i10, FieldType fieldType, c0.e eVar) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        return new v(field, i10, fieldType, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static v forLegacyRequiredField(Field field, int i10, FieldType fieldType, Field field2, int i11, boolean z10, c0.e eVar) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        c0.checkNotNull(fieldType, "fieldType");
        c0.checkNotNull(field2, "presenceField");
        if (field2 != null && !isExactlyOneBitSet(i11)) {
            throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
        }
        return new v(field, i10, fieldType, null, field2, i11, true, z10, null, null, null, eVar, null);
    }

    public static v forMapField(Field field, int i10, Object obj, c0.e eVar) {
        c0.checkNotNull(obj, "mapDefaultEntry");
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        return new v(field, i10, FieldType.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static v forOneofMemberField(int i10, FieldType fieldType, c1 c1Var, Class<?> cls, boolean z10, c0.e eVar) {
        checkFieldNumber(i10);
        c0.checkNotNull(fieldType, "fieldType");
        c0.checkNotNull(c1Var, "oneof");
        c0.checkNotNull(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new v(null, i10, fieldType, null, null, 0, false, z10, c1Var, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i10 + " is of type " + fieldType);
    }

    public static v forPackedField(Field field, int i10, FieldType fieldType, Field field2) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        c0.checkNotNull(fieldType, "fieldType");
        if (fieldType != FieldType.MESSAGE_LIST && fieldType != FieldType.GROUP_LIST) {
            return new v(field, i10, fieldType, null, null, 0, false, false, null, null, null, null, field2);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static v forPackedFieldWithEnumVerifier(Field field, int i10, FieldType fieldType, c0.e eVar, Field field2) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        return new v(field, i10, fieldType, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static v forRepeatedMessageField(Field field, int i10, FieldType fieldType, Class<?> cls) {
        checkFieldNumber(i10);
        c0.checkNotNull(field, "field");
        c0.checkNotNull(fieldType, "fieldType");
        c0.checkNotNull(cls, "messageClass");
        return new v(field, i10, fieldType, cls, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean isExactlyOneBitSet(int i10) {
        if (i10 != 0 && (i10 & (i10 - 1)) == 0) {
            return true;
        }
        return false;
    }

    public static b newBuilder() {
        return new b(null);
    }

    public Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public c0.e getEnumVerifier() {
        return this.enumVerifier;
    }

    public Field getField() {
        return this.field;
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class<?> getListElementType() {
        return this.messageClass;
    }

    public Object getMapDefaultEntry() {
        return this.mapDefaultEntry;
    }

    public Class<?> getMessageFieldClass() {
        int i10 = a.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                return null;
            }
            return this.messageClass;
        }
        Field field = this.field;
        if (field != null) {
            return field.getType();
        }
        return this.oneofStoredType;
    }

    public c1 getOneof() {
        return this.oneof;
    }

    public Class<?> getOneofStoredType() {
        return this.oneofStoredType;
    }

    public Field getPresenceField() {
        return this.presenceField;
    }

    public int getPresenceMask() {
        return this.presenceMask;
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
        return this.enforceUtf8;
    }

    public boolean isRequired() {
        return this.required;
    }

    @Override // java.lang.Comparable
    public int compareTo(v vVar) {
        return this.fieldNumber - vVar.fieldNumber;
    }
}
