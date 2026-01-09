package com.google.api.client.json;

import com.google.api.client.json.JsonPolymorphicTypeMap;
import com.google.api.client.util.Beta;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import com.google.api.client.util.Types;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes3.dex */
public abstract class JsonParser {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields = new WeakHashMap<>();
    private static final Lock lock = new ReentrantLock();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.api.client.json.JsonParser$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$json$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$api$client$json$JsonToken = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private static Field getCachedTypemapFieldFor(Class<?> cls) {
        boolean z10;
        boolean z11;
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock2 = lock;
        lock2.lock();
        try {
            if (cachedTypemapFields.containsKey(cls)) {
                Field field2 = cachedTypemapFields.get(cls);
                lock2.unlock();
                return field2;
            }
            for (FieldInfo fieldInfo : ClassInfo.of(cls).getFieldInfos()) {
                Field field3 = fieldInfo.getField();
                JsonPolymorphicTypeMap jsonPolymorphicTypeMap = (JsonPolymorphicTypeMap) field3.getAnnotation(JsonPolymorphicTypeMap.class);
                if (jsonPolymorphicTypeMap != null) {
                    if (field == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Preconditions.checkArgument(z10, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    Preconditions.checkArgument(Data.isPrimitive(field3.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field3.getType());
                    JsonPolymorphicTypeMap.TypeDef[] typeDefinitions = jsonPolymorphicTypeMap.typeDefinitions();
                    HashSet newHashSet = Sets.newHashSet();
                    if (typeDefinitions.length > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    Preconditions.checkArgument(z11, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (JsonPolymorphicTypeMap.TypeDef typeDef : typeDefinitions) {
                        Preconditions.checkArgument(newHashSet.add(typeDef.key()), "Class contains two @TypeDef annotations with identical key: %s", typeDef.key());
                    }
                    field = field3;
                }
            }
            cachedTypemapFields.put(cls, field);
            return field;
        } finally {
            lock.unlock();
        }
    }

    private void parseMap(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(map, text)) {
                return;
            }
            map.put(text, parseValue(field, type, arrayList, map, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01b3 A[Catch: IllegalArgumentException -> 0x0328, TryCatch #1 {IllegalArgumentException -> 0x0328, blocks: (B:14:0x002f, B:21:0x0052, B:24:0x0059, B:26:0x0060, B:28:0x0068, B:30:0x006e, B:32:0x007b, B:34:0x0081, B:36:0x008e, B:38:0x0097, B:41:0x00ab, B:51:0x00cb, B:54:0x00d5, B:57:0x00dc, B:58:0x00e1, B:44:0x00b1, B:46:0x00b9, B:48:0x00c1, B:61:0x00ec, B:64:0x00f3, B:66:0x00fa, B:71:0x0108, B:74:0x010f, B:79:0x0119, B:83:0x0120, B:88:0x0129, B:93:0x0132, B:98:0x013b, B:101:0x0140, B:102:0x0156, B:103:0x0157, B:105:0x0160, B:107:0x0169, B:109:0x0172, B:111:0x017b, B:113:0x0184, B:115:0x018d, B:118:0x0194, B:121:0x019a, B:126:0x01a6, B:128:0x01b3, B:129:0x01b6, B:131:0x01b9, B:135:0x01c3, B:140:0x01cd, B:143:0x01da, B:146:0x01e2, B:149:0x01e9, B:154:0x01fc, B:156:0x020f, B:151:0x01f0, B:153:0x01f8, B:159:0x0219, B:163:0x0222, B:165:0x022d, B:169:0x0237, B:172:0x023f, B:177:0x024a, B:184:0x0260, B:186:0x0267, B:188:0x026c, B:190:0x0274, B:192:0x027a, B:195:0x0283, B:182:0x0257, B:183:0x025c), top: B:234:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b6 A[Catch: IllegalArgumentException -> 0x0328, TryCatch #1 {IllegalArgumentException -> 0x0328, blocks: (B:14:0x002f, B:21:0x0052, B:24:0x0059, B:26:0x0060, B:28:0x0068, B:30:0x006e, B:32:0x007b, B:34:0x0081, B:36:0x008e, B:38:0x0097, B:41:0x00ab, B:51:0x00cb, B:54:0x00d5, B:57:0x00dc, B:58:0x00e1, B:44:0x00b1, B:46:0x00b9, B:48:0x00c1, B:61:0x00ec, B:64:0x00f3, B:66:0x00fa, B:71:0x0108, B:74:0x010f, B:79:0x0119, B:83:0x0120, B:88:0x0129, B:93:0x0132, B:98:0x013b, B:101:0x0140, B:102:0x0156, B:103:0x0157, B:105:0x0160, B:107:0x0169, B:109:0x0172, B:111:0x017b, B:113:0x0184, B:115:0x018d, B:118:0x0194, B:121:0x019a, B:126:0x01a6, B:128:0x01b3, B:129:0x01b6, B:131:0x01b9, B:135:0x01c3, B:140:0x01cd, B:143:0x01da, B:146:0x01e2, B:149:0x01e9, B:154:0x01fc, B:156:0x020f, B:151:0x01f0, B:153:0x01f8, B:159:0x0219, B:163:0x0222, B:165:0x022d, B:169:0x0237, B:172:0x023f, B:177:0x024a, B:184:0x0260, B:186:0x0267, B:188:0x026c, B:190:0x0274, B:192:0x027a, B:195:0x0283, B:182:0x0257, B:183:0x025c), top: B:234:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e2 A[Catch: IllegalArgumentException -> 0x0328, TryCatch #1 {IllegalArgumentException -> 0x0328, blocks: (B:14:0x002f, B:21:0x0052, B:24:0x0059, B:26:0x0060, B:28:0x0068, B:30:0x006e, B:32:0x007b, B:34:0x0081, B:36:0x008e, B:38:0x0097, B:41:0x00ab, B:51:0x00cb, B:54:0x00d5, B:57:0x00dc, B:58:0x00e1, B:44:0x00b1, B:46:0x00b9, B:48:0x00c1, B:61:0x00ec, B:64:0x00f3, B:66:0x00fa, B:71:0x0108, B:74:0x010f, B:79:0x0119, B:83:0x0120, B:88:0x0129, B:93:0x0132, B:98:0x013b, B:101:0x0140, B:102:0x0156, B:103:0x0157, B:105:0x0160, B:107:0x0169, B:109:0x0172, B:111:0x017b, B:113:0x0184, B:115:0x018d, B:118:0x0194, B:121:0x019a, B:126:0x01a6, B:128:0x01b3, B:129:0x01b6, B:131:0x01b9, B:135:0x01c3, B:140:0x01cd, B:143:0x01da, B:146:0x01e2, B:149:0x01e9, B:154:0x01fc, B:156:0x020f, B:151:0x01f0, B:153:0x01f8, B:159:0x0219, B:163:0x0222, B:165:0x022d, B:169:0x0237, B:172:0x023f, B:177:0x024a, B:184:0x0260, B:186:0x0267, B:188:0x026c, B:190:0x0274, B:192:0x027a, B:195:0x0283, B:182:0x0257, B:183:0x025c), top: B:234:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e9 A[Catch: IllegalArgumentException -> 0x0328, TryCatch #1 {IllegalArgumentException -> 0x0328, blocks: (B:14:0x002f, B:21:0x0052, B:24:0x0059, B:26:0x0060, B:28:0x0068, B:30:0x006e, B:32:0x007b, B:34:0x0081, B:36:0x008e, B:38:0x0097, B:41:0x00ab, B:51:0x00cb, B:54:0x00d5, B:57:0x00dc, B:58:0x00e1, B:44:0x00b1, B:46:0x00b9, B:48:0x00c1, B:61:0x00ec, B:64:0x00f3, B:66:0x00fa, B:71:0x0108, B:74:0x010f, B:79:0x0119, B:83:0x0120, B:88:0x0129, B:93:0x0132, B:98:0x013b, B:101:0x0140, B:102:0x0156, B:103:0x0157, B:105:0x0160, B:107:0x0169, B:109:0x0172, B:111:0x017b, B:113:0x0184, B:115:0x018d, B:118:0x0194, B:121:0x019a, B:126:0x01a6, B:128:0x01b3, B:129:0x01b6, B:131:0x01b9, B:135:0x01c3, B:140:0x01cd, B:143:0x01da, B:146:0x01e2, B:149:0x01e9, B:154:0x01fc, B:156:0x020f, B:151:0x01f0, B:153:0x01f8, B:159:0x0219, B:163:0x0222, B:165:0x022d, B:169:0x0237, B:172:0x023f, B:177:0x024a, B:184:0x0260, B:186:0x0267, B:188:0x026c, B:190:0x0274, B:192:0x027a, B:195:0x0283, B:182:0x0257, B:183:0x025c), top: B:234:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020f A[Catch: IllegalArgumentException -> 0x0328, TryCatch #1 {IllegalArgumentException -> 0x0328, blocks: (B:14:0x002f, B:21:0x0052, B:24:0x0059, B:26:0x0060, B:28:0x0068, B:30:0x006e, B:32:0x007b, B:34:0x0081, B:36:0x008e, B:38:0x0097, B:41:0x00ab, B:51:0x00cb, B:54:0x00d5, B:57:0x00dc, B:58:0x00e1, B:44:0x00b1, B:46:0x00b9, B:48:0x00c1, B:61:0x00ec, B:64:0x00f3, B:66:0x00fa, B:71:0x0108, B:74:0x010f, B:79:0x0119, B:83:0x0120, B:88:0x0129, B:93:0x0132, B:98:0x013b, B:101:0x0140, B:102:0x0156, B:103:0x0157, B:105:0x0160, B:107:0x0169, B:109:0x0172, B:111:0x017b, B:113:0x0184, B:115:0x018d, B:118:0x0194, B:121:0x019a, B:126:0x01a6, B:128:0x01b3, B:129:0x01b6, B:131:0x01b9, B:135:0x01c3, B:140:0x01cd, B:143:0x01da, B:146:0x01e2, B:149:0x01e9, B:154:0x01fc, B:156:0x020f, B:151:0x01f0, B:153:0x01f8, B:159:0x0219, B:163:0x0222, B:165:0x022d, B:169:0x0237, B:172:0x023f, B:177:0x024a, B:184:0x0260, B:186:0x0267, B:188:0x026c, B:190:0x0274, B:192:0x027a, B:195:0x0283, B:182:0x0257, B:183:0x025c), top: B:234:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0218 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object parseValue(java.lang.reflect.Field r17, java.lang.reflect.Type r18, java.util.ArrayList<java.lang.reflect.Type> r19, java.lang.Object r20, com.google.api.client.json.CustomizeJsonParser r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.json.JsonParser.parseValue(java.lang.reflect.Field, java.lang.reflect.Type, java.util.ArrayList, java.lang.Object, com.google.api.client.json.CustomizeJsonParser, boolean):java.lang.Object");
    }

    private JsonToken startParsing() {
        boolean z10;
        JsonToken currentToken = getCurrentToken();
        if (currentToken == null) {
            currentToken = nextToken();
        }
        if (currentToken != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "no JSON input found");
        return currentToken;
    }

    private JsonToken startParsingObjectOrArray() {
        JsonToken startParsing = startParsing();
        int i10 = AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[startParsing.ordinal()];
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                return nextToken();
            }
            return startParsing;
        }
        JsonToken nextToken = nextToken();
        if (nextToken != JsonToken.FIELD_NAME && nextToken != JsonToken.END_OBJECT) {
            z10 = false;
        }
        Preconditions.checkArgument(z10, nextToken);
        return nextToken;
    }

    public abstract void close();

    public abstract BigInteger getBigIntegerValue();

    public abstract byte getByteValue();

    public abstract String getCurrentName();

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue();

    public abstract double getDoubleValue();

    public abstract JsonFactory getFactory();

    public abstract float getFloatValue();

    public abstract int getIntValue();

    public abstract long getLongValue();

    public abstract short getShortValue();

    public abstract String getText();

    public abstract JsonToken nextToken();

    public final <T> T parse(Class<T> cls) {
        return (T) parse((Class<Object>) cls, (CustomizeJsonParser) null);
    }

    public final <T> T parseAndClose(Class<T> cls) {
        return (T) parseAndClose((Class<Object>) cls, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2) {
        return parseArray(cls, cls2, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2) {
        return parseArrayAndClose(cls, cls2, (CustomizeJsonParser) null);
    }

    public abstract JsonParser skipChildren();

    public final void skipToKey(String str) {
        skipToKey(Collections.singleton(str));
    }

    @Beta
    public final <T> T parse(Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        return (T) parse((Type) cls, false, customizeJsonParser);
    }

    @Beta
    public final <T> T parseAndClose(Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        try {
            return (T) parse((Class<Object>) cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    @Beta
    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) {
        Collection<T> collection = (Collection<T>) Data.newCollectionInstance(cls);
        parseArray(collection, cls2, customizeJsonParser);
        return collection;
    }

    @Beta
    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) {
        try {
            return parseArray(cls, cls2, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final String skipToKey(Set<String> set) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (set.contains(text)) {
                return text;
            }
            skipChildren();
            startParsingObjectOrArray = nextToken();
        }
        return null;
    }

    public Object parse(Type type, boolean z10) {
        return parse(type, z10, (CustomizeJsonParser) null);
    }

    @Beta
    public Object parse(Type type, boolean z10, CustomizeJsonParser customizeJsonParser) {
        try {
            if (!Void.class.equals(type)) {
                startParsing();
            }
            return parseValue(null, type, new ArrayList<>(), null, customizeJsonParser, true);
        } finally {
            if (z10) {
                close();
            }
        }
    }

    public final void parseAndClose(Object obj) {
        parseAndClose(obj, (CustomizeJsonParser) null);
    }

    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls) {
        parseArray(collection, cls, (CustomizeJsonParser) null);
    }

    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls) {
        parseArrayAndClose(collection, cls, (CustomizeJsonParser) null);
    }

    @Beta
    public final void parseAndClose(Object obj, CustomizeJsonParser customizeJsonParser) {
        try {
            parse(obj, customizeJsonParser);
        } finally {
            close();
        }
    }

    @Beta
    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        parseArray(null, collection, cls, new ArrayList<>(), customizeJsonParser);
    }

    @Beta
    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) {
        try {
            parseArray(collection, cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void parseArray(Field field, Collection<T> collection, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray != JsonToken.END_ARRAY) {
            collection.add(parseValue(field, type, arrayList, collection, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    public final void parse(Object obj) {
        parse(obj, (CustomizeJsonParser) null);
    }

    @Beta
    public final void parse(Object obj, CustomizeJsonParser customizeJsonParser) {
        ArrayList<Type> arrayList = new ArrayList<>();
        arrayList.add(obj.getClass());
        parse(arrayList, obj, customizeJsonParser);
    }

    private void parse(ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser) {
        if (obj instanceof GenericJson) {
            ((GenericJson) obj).setFactory(getFactory());
        }
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        Class<?> cls = obj.getClass();
        ClassInfo of2 = ClassInfo.of(cls);
        boolean isAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (!isAssignableFrom && Map.class.isAssignableFrom(cls)) {
            parseMap(null, (Map) obj, Types.getMapValueParameter(cls), arrayList, customizeJsonParser);
            return;
        }
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(obj, text)) {
                return;
            }
            FieldInfo fieldInfo = of2.getFieldInfo(text);
            if (fieldInfo != null) {
                if (fieldInfo.isFinal() && !fieldInfo.isPrimitive()) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                Field field = fieldInfo.getField();
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object parseValue = parseValue(field, fieldInfo.getGenericType(), arrayList, obj, customizeJsonParser, true);
                arrayList.remove(size);
                fieldInfo.setValue(obj, parseValue);
            } else if (isAssignableFrom) {
                ((GenericData) obj).set(text, parseValue(null, null, arrayList, obj, customizeJsonParser, true));
            } else {
                if (customizeJsonParser != null) {
                    customizeJsonParser.handleUnrecognizedKey(obj, text);
                }
                skipChildren();
            }
            startParsingObjectOrArray = nextToken();
        }
    }
}
