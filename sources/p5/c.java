package p5;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.e;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* compiled from: MessageDialogFragment.java */
/* loaded from: classes2.dex */
public class c extends e {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageDialogFragment.java */
    /* loaded from: classes2.dex */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ String f50052a;

        /* renamed from: b */
        final /* synthetic */ Activity f50053b;

        a(String str, Activity activity) {
            this.f50052a = str;
            this.f50053b = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            try {
                if (!Patterns.WEB_URL.matcher(this.f50052a).matches()) {
                    Activity activity = this.f50053b;
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.co.in/search?ei=q3TpV9asdjaslkd&q=" + this.f50052a + "&gws_rd=cr")));
                } else {
                    this.f50053b.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f50052a)));
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void u(Activity activity, String str) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.qr_scanner_dialoge_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.qr_message);
        SpannableString spannableString = new SpannableString(str);
        Linkify.addLinks(spannableString, 1);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        new bb.b(activity, R.style.RoundShapeAppearance).t(R.string.scan_results).v(inflate).d(false).q(q3.e(R.string.f11025ok), new p5.a()).L(q3.e(R.string.close), new b()).l(q3.e(R.string.search), new a(str, activity)).w();
    }
}
