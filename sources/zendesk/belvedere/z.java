package zendesk.belvedere;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Transformation;
import java.lang.ref.WeakReference;
import java.util.Locale;
/* compiled from: Utils.java */
/* loaded from: classes5.dex */
class z {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utils.java */
    /* loaded from: classes5.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.android.material.bottomsheet.a f56063a;

        a(com.google.android.material.bottomsheet.a aVar) {
            this.f56063a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f56063a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utils.java */
    /* loaded from: classes5.dex */
    public static class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f56064a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f56065b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.google.android.material.bottomsheet.a f56066c;

        b(View.OnClickListener onClickListener, View view, com.google.android.material.bottomsheet.a aVar) {
            this.f56064a = onClickListener;
            this.f56065b = view;
            this.f56066c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56064a.onClick(this.f56065b);
            this.f56066c.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utils.java */
    /* loaded from: classes5.dex */
    public static class c implements DialogInterface.OnCancelListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f56067a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f56068b;

        c(Handler handler, Runnable runnable) {
            this.f56067a = handler;
            this.f56068b = runnable;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f56067a.removeCallbacks(this.f56068b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utils.java */
    /* loaded from: classes5.dex */
    public static class d implements DialogInterface.OnDismissListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f56069a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f56070b;

        d(Handler handler, Runnable runnable) {
            this.f56069a = handler;
            this.f56070b = runnable;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            this.f56069a.removeCallbacks(this.f56070b);
        }
    }

    /* compiled from: Utils.java */
    /* loaded from: classes5.dex */
    private static class e implements Transformation {

        /* renamed from: a  reason: collision with root package name */
        private final int f56071a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56072b;

        e(int i10, int i11) {
            this.f56071a = i10;
            this.f56072b = i11;
        }

        @Override // com.squareup.picasso.Transformation
        public String key() {
            return String.format(Locale.US, "rounded-%s-%s", Integer.valueOf(this.f56071a), Integer.valueOf(this.f56072b));
        }

        @Override // com.squareup.picasso.Transformation
        public Bitmap transform(Bitmap bitmap) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i10 = this.f56072b;
            RectF rectF = new RectF(i10, i10, bitmap.getWidth() - this.f56072b, bitmap.getHeight() - this.f56072b);
            int i11 = this.f56071a;
            canvas.drawRoundRect(rectF, i11, i11, paint);
            if (bitmap != createBitmap) {
                bitmap.recycle();
            }
            return createBitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            int i11 = typedValue.resourceId;
            if (i11 == 0) {
                return typedValue.data;
            }
            return androidx.core.content.b.getColor(context, i11);
        }
        return -16777216;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(ImageView imageView, int i10) {
        if (imageView != null && imageView.getDrawable() != null) {
            androidx.core.graphics.drawable.a.n(androidx.core.graphics.drawable.a.r(imageView.getDrawable()).mutate(), i10);
            imageView.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(String str, Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 128).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(WeakReference<Activity> weakReference) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", weakReference.get().getPackageName(), null));
        weakReference.get().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Transformation e(Context context, int i10) {
        return new e(context.getResources().getDimensionPixelOffset(i10), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(View view, String str, long j10, CharSequence charSequence, View.OnClickListener onClickListener) {
        com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(view.getContext());
        Handler handler = new Handler();
        a aVar2 = new a(aVar);
        aVar.setContentView(zendesk.belvedere.ui.R$layout.belvedere_bottom_sheet);
        TextView textView = (TextView) aVar.findViewById(zendesk.belvedere.ui.R$id.belvedere_bottom_sheet_message_text);
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) aVar.findViewById(zendesk.belvedere.ui.R$id.belvedere_bottom_sheet_actions_text);
        if (textView2 != null) {
            textView2.setText(charSequence);
            textView2.setOnClickListener(new b(onClickListener, view, aVar));
        }
        aVar.setCancelable(true);
        aVar.setOnCancelListener(new c(handler, aVar2));
        aVar.setOnDismissListener(new d(handler, aVar2));
        aVar.show();
        handler.postDelayed(aVar2, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(View view, boolean z10) {
        int i10;
        View findViewById = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar);
        int i11 = 0;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        findViewById.setVisibility(i10);
        View findViewById2 = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar_container);
        if (findViewById2 != null) {
            if (!z10) {
                i11 = 8;
            }
            findViewById2.setVisibility(i11);
        }
    }
}
