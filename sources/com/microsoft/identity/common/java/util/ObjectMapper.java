package com.microsoft.identity.common.java.util;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.q;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.b;
import com.ironsource.b9;
import com.ironsource.cc;
import com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters;
import com.microsoft.identity.common.java.logging.Logger;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;
import lombok.NonNull;
/* loaded from: classes4.dex */
public final class ObjectMapper {
    public static final String ENCODING_SCHEME = "UTF-8";
    public static final Gson GSON = new d().f(new UnknownParamTypeAdapterFactory()).b();
    public static final String TAG = "ObjectMapper";

    private ObjectMapper() {
    }

    public static Map<String, String> constructMapFromObject(Object obj) {
        Iterable<Map.Entry<String, String>> extraParameters;
        TreeMap treeMap = (TreeMap) new Gson().p(serializeObjectToJsonString(obj), a.getParameterized(TreeMap.class, String.class, String.class).getType());
        if ((obj instanceof IHasExtraParameters) && (extraParameters = ((IHasExtraParameters) obj).getExtraParameters()) != null) {
            for (Map.Entry<String, String> entry : extraParameters) {
                if (entry.getKey() != null) {
                    treeMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return treeMap;
    }

    public static <T> T deserializeJsonStringToObject(String str, Class<T> cls) {
        return (T) GSON.o(str, cls);
    }

    public static Map<String, String> deserializeQueryStringToMap(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (StringUtil.isNullOrEmpty(str)) {
            return linkedHashMap;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String[] split = stringTokenizer.nextToken().split(b9.i.f23662b);
            if (split.length == 2) {
                try {
                    String decode = URLDecoder.decode(split[0], "UTF-8");
                    String decode2 = URLDecoder.decode(split[1], "UTF-8");
                    if (!StringUtil.isNullOrEmpty(decode) && !StringUtil.isNullOrEmpty(decode2)) {
                        linkedHashMap.put(decode, decode2);
                    }
                } catch (UnsupportedEncodingException e10) {
                    Logger.error(TAG, null, "Decode failed.", e10);
                }
            }
        }
        return linkedHashMap;
    }

    public static String serializeExposedFieldsOfObjectToJsonString(Object obj) {
        d dVar = new d();
        dVar.d();
        return dVar.b().x(obj);
    }

    public static Map<String, Object> serializeObjectHashMap(Object obj) {
        return (Map) GSON.o(serializeObjectToJsonString(obj), Map.class);
    }

    public static String serializeObjectToFormUrlEncoded(Object obj) {
        Map<String, String> constructMapFromObject = constructMapFromObject(obj);
        StringBuilder sb2 = new StringBuilder();
        Iterator<Map.Entry<String, String>> it2 = constructMapFromObject.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, String> next = it2.next();
            sb2.append(URLEncoder.encode(next.getKey(), "UTF-8"));
            sb2.append(cc.T);
            sb2.append(URLEncoder.encode(next.getValue(), "UTF-8"));
            if (it2.hasNext()) {
                sb2.append('&');
            }
        }
        return sb2.toString();
    }

    public static String serializeObjectToJsonString(Object obj) {
        return GSON.x(obj);
    }

    /* loaded from: classes4.dex */
    public static class UnknownParamTypeAdapterFactory implements q {
        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, a<T> aVar) {
            TypeAdapter<T> s10 = gson.s(this, aVar);
            if (IHasExtraParameters.class.isAssignableFrom(aVar.getRawType())) {
                return new AnonymousClass1(s10);
            }
            return null;
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* renamed from: com.microsoft.identity.common.java.util.ObjectMapper$UnknownParamTypeAdapterFactory$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1<T> extends TypeAdapter<T> {
            final /* synthetic */ TypeAdapter val$adapter;

            /* renamed from: com.microsoft.identity.common.java.util.ObjectMapper$UnknownParamTypeAdapterFactory$1$2  reason: invalid class name */
            /* loaded from: classes4.dex */
            class AnonymousClass2 extends com.google.gson.stream.a {
                String lastName;
                final /* synthetic */ com.google.gson.stream.a val$in;
                final /* synthetic */ Map val$otherKeys;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(Reader reader, com.google.gson.stream.a aVar, Map map) {
                    super(reader);
                    this.val$in = aVar;
                    this.val$otherKeys = map;
                    this.lastName = null;
                }

                @Override // com.google.gson.stream.a
                public void beginArray() {
                    this.val$in.beginArray();
                }

                @Override // com.google.gson.stream.a
                public void beginObject() {
                    this.val$in.beginObject();
                }

                @Override // com.google.gson.stream.a, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    this.val$in.close();
                }

                @Override // com.google.gson.stream.a
                public void endArray() {
                    this.val$in.endArray();
                }

                @Override // com.google.gson.stream.a
                public void endObject() {
                    this.val$in.endObject();
                }

                @Override // com.google.gson.stream.a
                public String getPath() {
                    return this.val$in.getPath();
                }

                @Override // com.google.gson.stream.a
                public boolean hasNext() {
                    return this.val$in.hasNext();
                }

                @Override // com.google.gson.stream.a
                public boolean nextBoolean() {
                    return this.val$in.nextBoolean();
                }

                @Override // com.google.gson.stream.a
                public double nextDouble() {
                    return this.val$in.nextDouble();
                }

                @Override // com.google.gson.stream.a
                public int nextInt() {
                    return this.val$in.nextInt();
                }

                @Override // com.google.gson.stream.a
                public long nextLong() {
                    return this.val$in.nextLong();
                }

                @Override // com.google.gson.stream.a
                public String nextName() {
                    String nextName = this.val$in.nextName();
                    this.lastName = nextName;
                    return nextName;
                }

                @Override // com.google.gson.stream.a
                public void nextNull() {
                    this.val$in.nextNull();
                }

                @Override // com.google.gson.stream.a
                public String nextString() {
                    return this.val$in.nextString();
                }

                @Override // com.google.gson.stream.a
                public JsonToken peek() {
                    return this.val$in.peek();
                }

                @Override // com.google.gson.stream.a
                public void skipValue() {
                    if (this.val$in.peek() == JsonToken.STRING) {
                        this.val$otherKeys.put(this.lastName, this.val$in.nextString());
                    } else {
                        this.val$in.skipValue();
                    }
                }

                @Override // com.google.gson.stream.a
                @NonNull
                public String toString() {
                    return this.val$in.toString();
                }
            }

            AnonymousClass1(TypeAdapter typeAdapter) {
                this.val$adapter = typeAdapter;
            }

            @Override // com.google.gson.TypeAdapter
            public T read(com.google.gson.stream.a aVar) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                T t10 = (T) this.val$adapter.read(new AnonymousClass2(new C04481(), aVar, linkedHashMap));
                ((IHasExtraParameters) t10).setExtraParameters(Collections.unmodifiableMap(linkedHashMap).entrySet());
                return t10;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(b bVar, T t10) {
                this.val$adapter.write(bVar, t10);
            }

            /* renamed from: com.microsoft.identity.common.java.util.ObjectMapper$UnknownParamTypeAdapterFactory$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            class C04481 extends Reader {
                C04481() {
                }

                @Override // java.io.Reader
                public int read(char[] cArr, int i10, int i11) {
                    return 0;
                }

                @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }
            }
        }
    }
}
