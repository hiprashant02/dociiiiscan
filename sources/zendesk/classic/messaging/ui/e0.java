package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.zendesk.logger.Logger;
import java.util.HashSet;
import java.util.Set;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$drawable;
import zendesk.classic.messaging.R$string;
import zendesk.classic.messaging.ui.MessagePopUpHelper;
import zendesk.commonui.UiUtils;
/* compiled from: UtilsEndUserCellView.java */
/* loaded from: classes5.dex */
class e0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f56461a = R$drawable.zui_background_cell_errored;

    /* renamed from: b  reason: collision with root package name */
    private static final int f56462b = R$drawable.zui_background_cell_file;

    /* renamed from: c  reason: collision with root package name */
    private static final int f56463c = R$drawable.zui_background_end_user_cell;

    /* renamed from: d  reason: collision with root package name */
    private static final int f56464d = R$string.zui_label_tap_retry;

    /* renamed from: e  reason: collision with root package name */
    private static final int f56465e = R$string.zui_message_log_message_file_exceeds_max_size;

    /* renamed from: f  reason: collision with root package name */
    private static final int f56466f = R$string.zui_message_log_message_attachments_not_supported;

    /* renamed from: g  reason: collision with root package name */
    private static final int f56467g = R$string.zui_message_log_message_attachment_type_not_supported;

    /* renamed from: h  reason: collision with root package name */
    private static final int f56468h = R$string.zui_message_log_attachment_sending_failed;

    /* renamed from: i  reason: collision with root package name */
    private static final int f56469i = R$color.zui_error_background_color;

    /* renamed from: j  reason: collision with root package name */
    private static final int f56470j = R$color.zui_color_white_60;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UtilsEndUserCellView.java */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f56471a;

        a(j jVar) {
            this.f56471a = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f56471a.b() != null) {
                this.f56471a.b().a(this.f56471a.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UtilsEndUserCellView.java */
    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f56472a;

        b(h hVar) {
            this.f56472a = hVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f56472a.b() != null) {
                this.f56472a.b().a(this.f56472a.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UtilsEndUserCellView.java */
    /* loaded from: classes5.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f56473a;

        c(h hVar) {
            this.f56473a = hVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56473a.e();
            throw null;
        }
    }

    /* compiled from: UtilsEndUserCellView.java */
    /* loaded from: classes5.dex */
    class d implements View.OnLongClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f56474a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f56475b;

        d(View view, g gVar) {
            this.f56474a = view;
            this.f56475b = gVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            MessagePopUpHelper.c(this.f56474a, e0.e(this.f56475b.d()), this.f56475b.b(), this.f56475b.a());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UtilsEndUserCellView.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f56476a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f56477b;

        static {
            int[] iArr = new int[MessagingItem.Query.Status.values().length];
            f56477b = iArr;
            try {
                iArr[MessagingItem.Query.Status.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56477b[MessagingItem.Query.Status.FAILED_NO_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56477b[MessagingItem.Query.Status.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56477b[MessagingItem.Query.Status.DELIVERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[MessagingItem.FileQuery.FailureReason.values().length];
            f56476a = iArr2;
            try {
                iArr2[MessagingItem.FileQuery.FailureReason.FILE_SIZE_TOO_LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56476a[MessagingItem.FileQuery.FailureReason.FILE_SENDING_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f56476a[MessagingItem.FileQuery.FailureReason.UNSUPPORTED_FILE_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static String b(h hVar, Context context) {
        if (hVar.d() == MessagingItem.Query.Status.FAILED) {
            return context.getString(f56464d);
        }
        return c(hVar, context);
    }

    private static String c(h hVar, Context context) {
        String string = context.getString(f56468h);
        if (hVar.g() == null) {
            return string;
        }
        int i10 = e.f56476a[hVar.g().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return string;
                }
                return context.getString(f56467g);
            }
            return context.getString(f56466f);
        } else if (hVar.f() != null) {
            return context.getString(f56465e, d0.a(context, hVar.f().a()));
        } else {
            return string;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable d(Context context) {
        int c10 = UiUtils.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        int c11 = UiUtils.c(R$attr.colorPrimaryDark, context, R$color.zui_color_primary_dark);
        float dimension = context.getResources().getDimension(R$dimen.zui_cell_bubble_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{c11, c10, c11});
        gradientDrawable.setCornerRadius(dimension);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<MessagePopUpHelper.Option> e(MessagingItem.Query.Status status) {
        HashSet hashSet = new HashSet(2);
        if (status == MessagingItem.Query.Status.FAILED) {
            hashSet.add(MessagePopUpHelper.Option.DELETE);
            hashSet.add(MessagePopUpHelper.Option.RETRY);
        } else if (status == MessagingItem.Query.Status.FAILED_NO_RETRY) {
            hashSet.add(MessagePopUpHelper.Option.DELETE);
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(g gVar) {
        MessagingItem.Query.Status d10 = gVar.d();
        if (d10 != MessagingItem.Query.Status.FAILED && d10 != MessagingItem.Query.Status.FAILED_NO_RETRY) {
            return false;
        }
        return true;
    }

    private static void g(h hVar, View view) {
        int i10 = e.f56477b[hVar.d().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    view.setOnClickListener(new c(hVar));
                    return;
                }
                return;
            }
            view.setOnClickListener(new b(hVar));
            return;
        }
        view.setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void h(g gVar, View view) {
        if (f(gVar)) {
            view.setBackgroundResource(f56461a);
        } else if (gVar instanceof h) {
            view.setBackgroundResource(f56462b);
        } else {
            Drawable drawable = androidx.core.content.b.getDrawable(view.getContext(), f56463c);
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(UiUtils.c(R$attr.colorPrimary, view.getContext(), R$color.zui_color_primary), PorterDuff.Mode.SRC_ATOP));
                view.setBackground(drawable);
                return;
            }
            Logger.k("UtilsEndUserCellView", "Failed to set background, resource R.drawable.zui_background_end_user_cell could not be found", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(g gVar, View view) {
        if (gVar instanceof j) {
            m((j) gVar, view);
        } else if (gVar instanceof h) {
            g((h) gVar, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void j(g gVar, ImageView imageView, Context context) {
        if (f(gVar)) {
            imageView.setColorFilter(UiUtils.a(f56469i, context), PorterDuff.Mode.MULTIPLY);
        } else if (gVar.d() == MessagingItem.Query.Status.PENDING) {
            imageView.setColorFilter(UiUtils.a(f56470j, context), PorterDuff.Mode.MULTIPLY);
        } else {
            imageView.clearColorFilter();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void k(g gVar, TextView textView, Context context) {
        if (!f(gVar)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (gVar instanceof h) {
            textView.setText(b((h) gVar, context));
        } else {
            textView.setText(context.getString(f56464d));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void l(g gVar, View view) {
        view.setOnLongClickListener(new d(view, gVar));
    }

    private static void m(j jVar, View view) {
        if (jVar.d() == MessagingItem.Query.Status.FAILED || jVar.d() == MessagingItem.Query.Status.FAILED_NO_RETRY) {
            view.setOnClickListener(new a(jVar));
        }
    }
}
