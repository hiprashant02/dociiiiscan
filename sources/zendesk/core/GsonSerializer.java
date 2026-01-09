package zendesk.core;

import bj.g;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.i;
import com.zendesk.logger.Logger;
/* loaded from: classes5.dex */
class GsonSerializer implements Serializer {
    private static final String LOG_TAG = "GsonSerializer";
    private final Gson gson;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GsonSerializer(Gson gson) {
        this.gson = gson;
    }

    @Override // zendesk.core.Serializer
    public <E> E deserialize(Object obj, Class<E> cls) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (g.b(str)) {
                try {
                    return (E) this.gson.o(str, cls);
                } catch (JsonSyntaxException unused) {
                    Logger.b(LOG_TAG, "Unable to deserialize String into object of type %s", cls.getSimpleName());
                    return null;
                }
            }
            return null;
        } else if (obj instanceof i) {
            try {
                return (E) this.gson.h((i) obj, cls);
            } catch (JsonSyntaxException e10) {
                Logger.b(LOG_TAG, "Unable to deserialize JsonElement into object of type %s", cls.getSimpleName(), e10);
                return null;
            }
        } else {
            Logger.b(LOG_TAG, "Unable to deserialize the provided object into %s", cls.getSimpleName());
            return null;
        }
    }

    @Override // zendesk.core.Serializer
    public String serialize(Object obj) {
        return this.gson.x(obj);
    }
}
