package i5;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.imagepicker.NewGalleryActivity;
/* compiled from: ProcessView.java */
/* loaded from: classes2.dex */
public class c {
    public static void a(Activity activity) {
        Intent intent;
        if (w4.d1()) {
            intent = new Intent();
            intent.setType("image/*");
            intent.setAction("android.intent.action.OPEN_DOCUMENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        } else {
            intent = new Intent(activity, NewGalleryActivity.class);
        }
        activity.startActivityForResult(intent, 1);
    }

    public static void b(Activity activity, int i10) {
        Intent intent;
        if (w4.d1()) {
            intent = new Intent();
            intent.setType("image/*");
            intent.setAction("android.intent.action.OPEN_DOCUMENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        } else {
            intent = new Intent(activity, NewGalleryActivity.class);
        }
        activity.startActivityForResult(intent, i10);
    }

    public static void c(Activity activity) {
        Intent intent;
        if (w4.d1()) {
            intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        } else {
            intent = new Intent(activity, NewGalleryActivity.class);
        }
        activity.startActivityForResult(intent, 12308);
    }

    public static void f(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + str));
            intent.setPackage("com.android.vending");
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, (int) R.string.unable_to_find_market_app, 1).show();
        } catch (Throwable th2) {
            Toast.makeText(context, (int) R.string.unable_to_find_market_app, 1).show();
            o6.a.h(th2);
        }
    }

    public static void g(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            if (str.contains("play.google.com/store/apps/details")) {
                intent.setPackage("com.android.vending");
            }
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, (int) R.string.unable_to_find_market_app, 1).show();
        } catch (Throwable th2) {
            Toast.makeText(context, (int) R.string.unable_to_find_market_app, 1).show();
            o6.a.h(th2);
        }
    }

    public void d(Context context) {
        try {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://plus.google.com/u/0/communities/106362071404039956900"));
                intent.setPackage("com.google.android.apps.plus");
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent);
                } else {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://plus.google.com/u/0/communities/106362071404039956900")));
                }
            } catch (Exception unused) {
            }
        } catch (ActivityNotFoundException unused2) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://plus.google.com/u/0/communities/106362071404039956900")));
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public void e(Context context) {
        f(context, com.cv.lufick.common.helper.c.d().getPackageName());
    }
}
