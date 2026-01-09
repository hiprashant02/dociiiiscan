package ai;

import com.ironsource.ge;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: IFramePlayerOptions.kt */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    public static final b f514b = new b(null);

    /* renamed from: c  reason: collision with root package name */
    private static final a f515c = new C0006a().d(1).c();

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f516a;

    /* compiled from: IFramePlayerOptions.kt */
    /* renamed from: ai.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0006a {

        /* renamed from: b  reason: collision with root package name */
        public static final C0007a f517b = new C0007a(null);

        /* renamed from: a  reason: collision with root package name */
        private final JSONObject f518a = new JSONObject();

        /* compiled from: IFramePlayerOptions.kt */
        /* renamed from: ai.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0007a {
            private C0007a() {
            }

            public /* synthetic */ C0007a(j jVar) {
                this();
            }
        }

        public C0006a() {
            a("autoplay", 0);
            a("mute", 0);
            a("controls", 0);
            a("enablejsapi", 1);
            a(ge.R0, 0);
            b("origin", "https://www.youtube.com");
            a("rel", 0);
            a("showinfo", 0);
            a("iv_load_policy", 3);
            a("modestbranding", 1);
            a("cc_load_policy", 0);
        }

        private final void a(String str, int i10) {
            try {
                this.f518a.put(str, i10);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + str + ": " + i10);
            }
        }

        private final void b(String str, String str2) {
            try {
                this.f518a.put(str, str2);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + str + ": " + str2);
            }
        }

        public final a c() {
            return new a(this.f518a, null);
        }

        public final C0006a d(int i10) {
            a("controls", i10);
            return this;
        }
    }

    /* compiled from: IFramePlayerOptions.kt */
    /* loaded from: classes3.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final a a() {
            return a.f515c;
        }
    }

    public /* synthetic */ a(JSONObject jSONObject, j jVar) {
        this(jSONObject);
    }

    public final String b() {
        String string = this.f516a.getString("origin");
        r.f(string, "playerOptions.getString(Builder.ORIGIN)");
        return string;
    }

    public String toString() {
        String jSONObject = this.f516a.toString();
        r.f(jSONObject, "playerOptions.toString()");
        return jSONObject;
    }

    private a(JSONObject jSONObject) {
        this.f516a = jSONObject;
    }
}
