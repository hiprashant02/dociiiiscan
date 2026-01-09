package com.microsoft.identity.common.java.util;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.b;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class QueryParamsAdapter extends TypeAdapter<List<Map.Entry<String, String>>> {
    private static final String TAG = "QueryParamsAdapter";
    private static final Gson mGson;
    boolean mWriteProperFormat;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.util.QueryParamsAdapter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        d dVar = new d();
        dVar.e(getListType(), new QueryParamsAdapter(false));
        mGson = dVar.b();
    }

    public QueryParamsAdapter(boolean z10) {
        this.mWriteProperFormat = z10;
    }

    public static List<Map.Entry<String, String>> _fromJson(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return new ArrayList();
        }
        try {
            return (List) mGson.p(str, getListType());
        } catch (JsonSyntaxException e10) {
            String str2 = "malformed json string:" + str;
            Logger.error(TAG + ":_fromJson", str2, e10);
            throw new ClientException("json_parse_failure", str2, e10);
        }
    }

    public static String _toJson(List<Map.Entry<String, String>> list) {
        return mGson.y(list, getListType());
    }

    public static Type getListType() {
        return a.getParameterized(List.class, a.getParameterized(Map.Entry.class, String.class, String.class).getRawType()).getType();
    }

    private List<Map.Entry<String, String>> readListPairFormat(com.google.gson.stream.a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.beginArray();
        while (aVar.hasNext()) {
            aVar.beginObject();
            String str = "";
            String str2 = "";
            while (aVar.hasNext()) {
                String nextName = aVar.nextName();
                if (StringUtil.equalsIgnoreCase(nextName, "first")) {
                    str = aVar.nextString();
                } else if (StringUtil.equalsIgnoreCase(nextName, "second")) {
                    str2 = aVar.nextString();
                } else {
                    throw new JsonSyntaxException("Unexpected NAME field: " + nextName);
                }
            }
            arrayList.add(new AbstractMap.SimpleEntry(str, str2));
            aVar.endObject();
        }
        aVar.endArray();
        return arrayList;
    }

    private List<Map.Entry<String, String>> readProperFormat(com.google.gson.stream.a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.beginObject();
        while (aVar.hasNext()) {
            arrayList.add(new AbstractMap.SimpleEntry(aVar.nextName(), aVar.nextString()));
        }
        aVar.endObject();
        return arrayList;
    }

    private void writeListPairFormat(b bVar, List<Map.Entry<String, String>> list) {
        bVar.d();
        for (Map.Entry<String, String> entry : list) {
            bVar.f();
            bVar.v("first");
            bVar.I0(entry.getKey());
            bVar.v("second");
            bVar.I0(entry.getValue());
            bVar.q();
        }
        bVar.n();
    }

    private void writeProperFormat(b bVar, List<Map.Entry<String, String>> list) {
        bVar.f();
        for (Map.Entry<String, String> entry : list) {
            bVar.v(entry.getKey());
            bVar.I0(entry.getValue());
        }
        bVar.q();
    }

    @Override // com.google.gson.TypeAdapter
    public List<Map.Entry<String, String>> read(com.google.gson.stream.a aVar) {
        int i10 = AnonymousClass1.$SwitchMap$com$google$gson$stream$JsonToken[aVar.peek().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return new ArrayList();
            }
            return readProperFormat(aVar);
        }
        return readListPairFormat(aVar);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(b bVar, List<Map.Entry<String, String>> list) {
        if (this.mWriteProperFormat) {
            writeProperFormat(bVar, list);
        } else {
            writeListPairFormat(bVar, list);
        }
    }
}
