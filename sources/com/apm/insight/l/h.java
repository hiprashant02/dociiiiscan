package com.apm.insight.l;

import com.ironsource.b9;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: JSONWriter.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private Writer f9098a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f9099b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: JSONWriter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f9100a = new a("EMPTY_ARRAY", 0);

        /* renamed from: b  reason: collision with root package name */
        public static final a f9101b = new a("NONEMPTY_ARRAY", 1);

        /* renamed from: c  reason: collision with root package name */
        public static final a f9102c = new a("EMPTY_OBJECT", 2);

        /* renamed from: d  reason: collision with root package name */
        public static final a f9103d = new a("DANGLING_KEY", 3);

        /* renamed from: e  reason: collision with root package name */
        public static final a f9104e = new a("NONEMPTY_OBJECT", 4);

        /* renamed from: f  reason: collision with root package name */
        public static final a f9105f = new a("NULL", 5);

        private a(String str, int i10) {
        }
    }

    private h(Writer writer) {
        this.f9098a = writer;
    }

    private h a() {
        return a(a.f9100a, b9.i.f23666d);
    }

    private h b() {
        a aVar = a.f9100a;
        return a(b9.i.f23668e);
    }

    private h c() {
        return a(a.f9102c, "{");
    }

    private h d() {
        a aVar = a.f9100a;
        return a("}");
    }

    private a e() {
        List<a> list = this.f9099b;
        return list.get(list.size() - 1);
    }

    private void f() {
        if (this.f9099b.isEmpty()) {
            return;
        }
        a e10 = e();
        if (e10 == a.f9100a) {
            a(a.f9101b);
        } else if (e10 == a.f9101b) {
            this.f9098a.write(44);
        } else if (e10 == a.f9103d) {
            this.f9098a.write(":");
            a(a.f9104e);
        } else if (e10 == a.f9105f) {
        } else {
            throw new JSONException("Nesting problem");
        }
    }

    public final String toString() {
        return "";
    }

    private h a(a aVar, String str) {
        f();
        this.f9099b.add(aVar);
        this.f9098a.write(str);
        return this;
    }

    private void b(String str) {
        this.f9098a.write("\"");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\f') {
                this.f9098a.write("\\f");
            } else if (charAt != '\r') {
                if (charAt != '\"' && charAt != '/' && charAt != '\\') {
                    switch (charAt) {
                        case '\b':
                            this.f9098a.write("\\b");
                            break;
                        case '\t':
                            this.f9098a.write("\\t");
                            break;
                        case '\n':
                            this.f9098a.write("\\n");
                            break;
                        default:
                            if (charAt <= 31) {
                                this.f9098a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                                break;
                            }
                            break;
                    }
                } else {
                    this.f9098a.write(92);
                }
                this.f9098a.write(charAt);
            } else {
                this.f9098a.write("\\r");
            }
        }
        this.f9098a.write("\"");
    }

    private h c(String str) {
        a e10 = e();
        if (e10 == a.f9104e) {
            this.f9098a.write(44);
        } else if (e10 != a.f9102c) {
            throw new JSONException("Nesting problem");
        }
        a(a.f9103d);
        b(str);
        return this;
    }

    private h a(String str) {
        e();
        List<a> list = this.f9099b;
        list.remove(list.size() - 1);
        this.f9098a.write(str);
        return this;
    }

    private void a(a aVar) {
        List<a> list = this.f9099b;
        list.set(list.size() - 1, aVar);
    }

    private h a(Object obj) {
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        } else if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        } else {
            f();
            if (obj != null && obj != JSONObject.NULL) {
                if (obj instanceof Boolean) {
                    this.f9098a.write(String.valueOf(obj));
                } else if (obj instanceof Number) {
                    this.f9098a.write(JSONObject.numberToString((Number) obj));
                } else {
                    b(obj.toString());
                }
            } else {
                this.f9098a.write("null");
            }
            return this;
        }
    }

    public static void a(JSONObject jSONObject, Writer writer) {
        new h(writer).a(jSONObject);
        writer.flush();
    }

    public static void a(JSONArray jSONArray, Writer writer) {
        new h(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) {
        c();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            c(next).a(jSONObject.get(next));
        }
        d();
    }

    private void a(JSONArray jSONArray) {
        a();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            a(jSONArray.get(i10));
        }
        b();
    }
}
