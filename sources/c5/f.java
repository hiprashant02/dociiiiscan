package c5;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.cv.docscanner.R;
/* compiled from: NotificationHelper.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    Activity f7925a;

    /* renamed from: b  reason: collision with root package name */
    Intent f7926b;

    public f(Activity activity, Intent intent) {
        this.f7925a = activity;
        this.f7926b = intent;
    }

    public void c() {
        try {
            Intent intent = this.f7926b;
            if (intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("NOTIFICATION_TITLE_INTENT_KEY");
            String stringExtra2 = this.f7926b.getStringExtra("NOTIFICATION_MESSAGE_INTENT_KEY");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                View inflate = this.f7925a.getLayoutInflater().inflate(R.layout.inflate_notification_information_layout, (ViewGroup) null);
                ((TextView) inflate.findViewById(R.id.title_txt)).setText(stringExtra);
                ((TextView) inflate.findViewById(R.id.message_txt)).setText(stringExtra2);
                new bb.b(this.f7925a).v(inflate).d(false).p(R.string.f11025ok, new DialogInterface.OnClickListener() { // from class: c5.e
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        dialogInterface.dismiss();
                    }
                }).w();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
