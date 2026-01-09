package com.box.androidsdk.content.models;

import com.eclipsesource.json.a;
import com.eclipsesource.json.d;
import com.eclipsesource.json.g;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.io.Writer;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import w2.b;
/* loaded from: classes.dex */
public abstract class BoxJsonObject extends BoxObject {
    private static final long serialVersionUID = 7174936367401884790L;
    private CacheMap mCacheMap;

    /* loaded from: classes.dex */
    public interface BoxJsonObjectCreator<E extends BoxJsonObject> {
        E createFromJsonObject(d dVar);
    }

    public BoxJsonObject() {
        createFromJson(new d());
    }

    public static <T extends BoxJsonObject> BoxJsonObjectCreator<T> getBoxJsonObjectCreator(final Class<T> cls) {
        return (BoxJsonObjectCreator<T>) new BoxJsonObjectCreator<T>() { // from class: com.box.androidsdk.content.models.BoxJsonObject.1
            /* JADX WARN: Incorrect return type in method signature: (Lcom/eclipsesource/json/d;)TT; */
            @Override // com.box.androidsdk.content.models.BoxJsonObject.BoxJsonObjectCreator
            public BoxJsonObject createFromJsonObject(d dVar) {
                try {
                    BoxJsonObject boxJsonObject = (BoxJsonObject) cls.newInstance();
                    boxJsonObject.createFromJson(dVar);
                    return boxJsonObject;
                } catch (IllegalAccessException e10) {
                    b.b("BoxJsonObject", "getBoxJsonObjectCreator " + cls, e10);
                    return null;
                } catch (InstantiationException e11) {
                    b.b("BoxJsonObject", "getBoxJsonObjectCreator " + cls, e11);
                    return null;
                }
            }
        };
    }

    private void readObject(ObjectInputStream objectInputStream) {
        createFromJson(d.C(new BufferedReader(new InputStreamReader(objectInputStream))));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(objectOutputStream));
        this.mCacheMap.writeTo(bufferedWriter);
        bufferedWriter.flush();
    }

    protected void addInJsonArray(String str, d dVar) {
        this.mCacheMap.addInJsonArray(str, dVar);
    }

    public void createFromJson(String str) {
        createFromJson(d.D(str));
    }

    public boolean equals(Object obj) {
        if (obj instanceof BoxJsonObject) {
            return this.mCacheMap.equals(((BoxJsonObject) obj).mCacheMap);
        }
        return false;
    }

    d getOriginalJsonObject() {
        return this.mCacheMap.getAsJsonObject();
    }

    public List<String> getPropertiesKeySet() {
        return this.mCacheMap.getPropertiesKeySet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Boolean getPropertyAsBoolean(String str) {
        return this.mCacheMap.getAsBoolean(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Date getPropertyAsDate(String str) {
        return this.mCacheMap.getAsDate(str);
    }

    protected Double getPropertyAsDouble(String str) {
        return this.mCacheMap.getAsDouble(str);
    }

    protected Float getPropertyAsFloat(String str) {
        return this.mCacheMap.getAsFloat(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Integer getPropertyAsInt(String str) {
        return this.mCacheMap.getAsInt(str);
    }

    protected a getPropertyAsJsonArray(String str) {
        return this.mCacheMap.getAsJsonArray(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends BoxJsonObject> T getPropertyAsJsonObject(BoxJsonObjectCreator<T> boxJsonObjectCreator, String str) {
        return (T) this.mCacheMap.getAsJsonObject(boxJsonObjectCreator, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends BoxJsonObject> ArrayList<T> getPropertyAsJsonObjectArray(BoxJsonObjectCreator<T> boxJsonObjectCreator, String str) {
        return this.mCacheMap.getAsJsonObjectArray(boxJsonObjectCreator, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Long getPropertyAsLong(String str) {
        if (this.mCacheMap.getAsDouble(str) == null) {
            return null;
        }
        return Long.valueOf(this.mCacheMap.getAsDouble(str).longValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getPropertyAsString(String str) {
        return this.mCacheMap.getAsString(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ArrayList<String> getPropertyAsStringArray(String str) {
        return this.mCacheMap.getAsStringArray(str);
    }

    protected HashSet<String> getPropertyAsStringHashSet(String str) {
        return this.mCacheMap.getPropertyAsStringHashSet(str);
    }

    public g getPropertyValue(String str) {
        g asJsonValue = this.mCacheMap.getAsJsonValue(str);
        if (asJsonValue == null) {
            return null;
        }
        return g.o(asJsonValue.toString());
    }

    public int hashCode() {
        return this.mCacheMap.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean remove(String str) {
        return this.mCacheMap.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void set(String str, String str2) {
        this.mCacheMap.set(str, str2);
    }

    public String toJson() {
        return this.mCacheMap.toJson();
    }

    public d toJsonObject() {
        return d.D(toJson());
    }

    protected void addInJsonArray(String str, BoxJsonObject boxJsonObject) {
        this.mCacheMap.addInJsonArray(str, boxJsonObject);
    }

    public void createFromJson(d dVar) {
        this.mCacheMap = new CacheMap(dVar);
    }

    protected void set(String str, Boolean bool) {
        this.mCacheMap.set(str, bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class CacheMap implements Serializable {
        private transient HashMap<String, Object> mInternalCache = new LinkedHashMap();
        private d mJsonObject;

        public CacheMap(d dVar) {
            this.mJsonObject = dVar;
        }

        public void addInJsonArray(String str, d dVar) {
            getAsJsonArray(str).x(dVar);
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public boolean equals(Object obj) {
            return this.mJsonObject.equals(((CacheMap) obj).mJsonObject);
        }

        public Boolean getAsBoolean(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue == null) {
                return null;
            }
            return Boolean.valueOf(asJsonValue.b());
        }

        public Date getAsDate(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                Date date = (Date) this.mInternalCache.get(str);
                if (date != null) {
                    return date;
                }
                try {
                    Date c10 = w2.a.c(asJsonValue.h());
                    this.mInternalCache.put(str, c10);
                    return c10;
                } catch (ParseException e10) {
                    b.b("BoxJsonObject", "getAsDate", e10);
                }
            }
            return null;
        }

        public Double getAsDouble(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                return Double.valueOf(asJsonValue.c());
            }
            return null;
        }

        public Float getAsFloat(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                return Float.valueOf(asJsonValue.d());
            }
            return null;
        }

        public Integer getAsInt(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                return Integer.valueOf(asJsonValue.e());
            }
            return null;
        }

        public a getAsJsonArray(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                return asJsonValue.a();
            }
            return null;
        }

        public <T extends BoxJsonObject> T getAsJsonObject(BoxJsonObjectCreator<T> boxJsonObjectCreator, String str) {
            if (this.mInternalCache.get(str) != null) {
                return (T) this.mInternalCache.get(str);
            }
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue == null || asJsonValue.k() || !asJsonValue.l()) {
                return null;
            }
            T createFromJsonObject = boxJsonObjectCreator.createFromJsonObject(asJsonValue.g());
            this.mInternalCache.put(str, createFromJsonObject);
            return createFromJsonObject;
        }

        public <T extends BoxJsonObject> ArrayList<T> getAsJsonObjectArray(BoxJsonObjectCreator<T> boxJsonObjectCreator, String str) {
            if (this.mInternalCache.get(str) != null) {
                return (ArrayList) this.mInternalCache.get(str);
            }
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.j() && asJsonValue.l()) {
                ArrayList<T> arrayList = new ArrayList<>(1);
                arrayList.add(boxJsonObjectCreator.createFromJsonObject(asJsonValue.g()));
                this.mInternalCache.put(str, arrayList);
                return arrayList;
            }
            a asJsonArray = getAsJsonArray(str);
            if (asJsonArray == null) {
                return null;
            }
            ArrayList<T> arrayList2 = new ArrayList<>(asJsonArray.size());
            Iterator<g> it2 = asJsonArray.iterator();
            while (it2.hasNext()) {
                arrayList2.add(boxJsonObjectCreator.createFromJsonObject(it2.next().g()));
            }
            this.mInternalCache.put(str, arrayList2);
            return arrayList2;
        }

        public g getAsJsonValue(String str) {
            return this.mJsonObject.z(str);
        }

        public Long getAsLong(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                return Long.valueOf(asJsonValue.f());
            }
            return null;
        }

        public String getAsString(String str) {
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                return asJsonValue.h();
            }
            return null;
        }

        public ArrayList<String> getAsStringArray(String str) {
            if (this.mInternalCache.get(str) != null) {
                return (ArrayList) this.mInternalCache.get(str);
            }
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                ArrayList<String> arrayList = new ArrayList<>(asJsonValue.a().size());
                Iterator<g> it2 = asJsonValue.a().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().h());
                }
                this.mInternalCache.put(str, arrayList);
                return arrayList;
            }
            return null;
        }

        public List<String> getPropertiesKeySet() {
            return this.mJsonObject.B();
        }

        public HashSet<String> getPropertyAsStringHashSet(String str) {
            if (this.mInternalCache.get(str) != null) {
                return (HashSet) this.mInternalCache.get(str);
            }
            g asJsonValue = getAsJsonValue(str);
            if (asJsonValue != null && !asJsonValue.k()) {
                HashSet<String> hashSet = new HashSet<>(asJsonValue.a().size());
                Iterator<g> it2 = asJsonValue.a().iterator();
                while (it2.hasNext()) {
                    hashSet.add(it2.next().h());
                }
                this.mInternalCache.put(str, hashSet);
                return hashSet;
            }
            return null;
        }

        public int hashCode() {
            return this.mJsonObject.hashCode();
        }

        public boolean remove(String str) {
            boolean z10;
            if (getAsJsonValue(str) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.mJsonObject.E(str);
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
            return z10;
        }

        public void set(String str, String str2) {
            this.mJsonObject.K(str, str2);
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public String toJson() {
            return this.mJsonObject.toString();
        }

        public void writeTo(Writer writer) {
            this.mJsonObject.w(writer);
        }

        public void set(String str, boolean z10) {
            this.mJsonObject.L(str, z10);
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void addInJsonArray(String str, BoxJsonObject boxJsonObject) {
            getAsJsonArray(str).x(boxJsonObject.toJsonObject());
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public d getAsJsonObject() {
            return this.mJsonObject;
        }

        public void set(String str, Double d10) {
            this.mJsonObject.F(str, d10.doubleValue());
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void set(String str, Float f10) {
            this.mJsonObject.G(str, f10.floatValue());
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void set(String str, Integer num) {
            this.mJsonObject.H(str, num.intValue());
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void set(String str, Long l10) {
            this.mJsonObject.I(str, l10.longValue());
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void set(String str, a aVar) {
            this.mJsonObject.J(str, aVar);
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void set(String str, d dVar) {
            this.mJsonObject.J(str, dVar);
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }

        public void set(String str, BoxJsonObject boxJsonObject) {
            this.mJsonObject.J(str, boxJsonObject.toJsonObject());
            if (this.mInternalCache.containsKey(str)) {
                this.mInternalCache.remove(str);
            }
        }
    }

    public BoxJsonObject(d dVar) {
        createFromJson(dVar);
    }

    protected void set(String str, Double d10) {
        this.mCacheMap.set(str, d10);
    }

    protected void set(String str, Float f10) {
        this.mCacheMap.set(str, f10);
    }

    protected void set(String str, Integer num) {
        this.mCacheMap.set(str, num);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void set(String str, Long l10) {
        this.mCacheMap.set(str, l10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void set(String str, a aVar) {
        this.mCacheMap.set(str, aVar);
    }

    protected void set(String str, d dVar) {
        this.mCacheMap.set(str, dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void set(String str, BoxJsonObject boxJsonObject) {
        this.mCacheMap.set(str, boxJsonObject);
    }

    @Deprecated
    protected void parseJSONMember(d.c cVar) {
    }
}
