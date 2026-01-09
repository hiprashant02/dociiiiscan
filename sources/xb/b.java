package xb;

import android.content.Context;
import android.content.res.Resources;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f54697a;

    /* renamed from: b  reason: collision with root package name */
    public final String f54698b;

    /* renamed from: c  reason: collision with root package name */
    public final String f54699c;

    /* renamed from: d  reason: collision with root package name */
    public final String f54700d;

    /* renamed from: e  reason: collision with root package name */
    public final String f54701e;

    /* renamed from: f  reason: collision with root package name */
    public final String f54702f;

    /* renamed from: g  reason: collision with root package name */
    public final String f54703g;

    /* renamed from: h  reason: collision with root package name */
    public final String f54704h;

    /* renamed from: i  reason: collision with root package name */
    public final String f54705i;

    /* renamed from: j  reason: collision with root package name */
    public final String f54706j;

    public b(Context context) {
        Locale locale;
        Resources resources = context.getResources();
        if (resources != null && resources.getConfiguration() != null && resources.getConfiguration().locale != null) {
            locale = resources.getConfiguration().locale;
        } else {
            locale = Locale.getDefault();
        }
        Map<String, String> a10 = c.a(locale);
        this.f54697a = a10.get("error_initializing_player");
        this.f54698b = a10.get("get_youtube_app_title");
        this.f54699c = a10.get("get_youtube_app_text");
        this.f54700d = a10.get("get_youtube_app_action");
        this.f54701e = a10.get("enable_youtube_app_title");
        this.f54702f = a10.get("enable_youtube_app_text");
        this.f54703g = a10.get("enable_youtube_app_action");
        this.f54704h = a10.get("update_youtube_app_title");
        this.f54705i = a10.get("update_youtube_app_text");
        this.f54706j = a10.get("update_youtube_app_action");
    }
}
