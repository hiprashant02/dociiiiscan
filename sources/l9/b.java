package l9;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import java.util.HashSet;
/* compiled from: DupDetector.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f48414a;

    /* renamed from: b  reason: collision with root package name */
    protected String f48415b;

    /* renamed from: c  reason: collision with root package name */
    protected String f48416c;

    /* renamed from: d  reason: collision with root package name */
    protected HashSet<String> f48417d;

    private b(Object obj) {
        this.f48414a = obj;
    }

    public static b e(JsonGenerator jsonGenerator) {
        return new b(jsonGenerator);
    }

    public static b f(JsonParser jsonParser) {
        return new b(jsonParser);
    }

    public b a() {
        return new b(this.f48414a);
    }

    public Object b() {
        return this.f48414a;
    }

    public boolean c(String str) {
        String str2 = this.f48415b;
        if (str2 == null) {
            this.f48415b = str;
            return false;
        } else if (str.equals(str2)) {
            return true;
        } else {
            String str3 = this.f48416c;
            if (str3 == null) {
                this.f48416c = str;
                return false;
            } else if (str.equals(str3)) {
                return true;
            } else {
                if (this.f48417d == null) {
                    HashSet<String> hashSet = new HashSet<>(16);
                    this.f48417d = hashSet;
                    hashSet.add(this.f48415b);
                    this.f48417d.add(this.f48416c);
                }
                return !this.f48417d.add(str);
            }
        }
    }

    public void d() {
        this.f48415b = null;
        this.f48416c = null;
        this.f48417d = null;
    }
}
