package hp;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.Picasso;
/* compiled from: MessagingModule.java */
/* loaded from: classes5.dex */
abstract class l {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static zendesk.belvedere.a a(Context context) {
        return zendesk.belvedere.a.c(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Picasso b(Context context) {
        return new Picasso.Builder(context).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Resources c(Context context) {
        return context.getResources();
    }
}
