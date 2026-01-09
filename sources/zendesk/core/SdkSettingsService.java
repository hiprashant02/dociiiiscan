package zendesk.core;

import com.google.gson.i;
import dp.b;
import fp.f;
import fp.s;
import java.util.Map;
/* loaded from: classes5.dex */
interface SdkSettingsService {
    @f("/api/private/mobile_sdk/settings/{applicationId}.json")
    b<Map<String, i>> getSettings(@fp.i("Accept-Language") String str, @s("applicationId") String str2);
}
