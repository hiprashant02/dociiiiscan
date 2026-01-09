package q4;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.n;
import com.cv.docscanner.R;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
/* compiled from: AboutPage.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f50917a;

    /* renamed from: b  reason: collision with root package name */
    private final LayoutInflater f50918b;

    /* renamed from: c  reason: collision with root package name */
    private final View f50919c;

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f50920d;

    /* renamed from: e  reason: collision with root package name */
    private int f50921e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50922f = false;

    /* renamed from: g  reason: collision with root package name */
    private Typeface f50923g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AboutPage.java */
    /* renamed from: q4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0676a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f50924a;

        View$OnClickListenerC0676a(c cVar) {
            this.f50924a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                a.this.f50917a.startActivity(this.f50924a.f());
            } catch (Exception unused) {
            }
        }
    }

    public a(Context context) {
        this.f50917a = context;
        LayoutInflater from = LayoutInflater.from(context);
        this.f50918b = from;
        this.f50919c = from.inflate(R.layout.about_page, (ViewGroup) null);
    }

    private View i(c cVar) {
        ImageView imageView;
        int i10;
        int i11;
        LinearLayout linearLayout = new LinearLayout(this.f50917a);
        linearLayout.setOrientation(0);
        linearLayout.setClickable(true);
        if (cVar.g() != null) {
            linearLayout.setOnClickListener(cVar.g());
        } else if (cVar.f() != null) {
            linearLayout.setOnClickListener(new View$OnClickListenerC0676a(cVar));
        }
        TypedValue typedValue = new TypedValue();
        this.f50917a.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        linearLayout.setBackgroundResource(typedValue.resourceId);
        int dimensionPixelSize = this.f50917a.getResources().getDimensionPixelSize(R.dimen.about_text_padding);
        linearLayout.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(this.f50917a);
        n.o(textView, R.style.about_elementTextAppearance);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        textView.setLayoutParams(layoutParams);
        Typeface typeface = this.f50923g;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        if (cVar.c() != null) {
            imageView = new ImageView(this.f50917a);
            int dimensionPixelSize2 = this.f50917a.getResources().getDimensionPixelSize(R.dimen.about_icon_size);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2));
            int dimensionPixelSize3 = this.f50917a.getResources().getDimensionPixelSize(R.dimen.about_icon_padding);
            imageView.setPadding(dimensionPixelSize3, 0, dimensionPixelSize3, 0);
            imageView.setImageResource(cVar.c().intValue());
            Drawable mutate = androidx.core.graphics.drawable.a.r(imageView.getDrawable()).mutate();
            if (cVar.a().booleanValue()) {
                if ((this.f50917a.getResources().getConfiguration().uiMode & 48) != 32) {
                    if (cVar.e() != null) {
                        androidx.core.graphics.drawable.a.n(mutate, androidx.core.content.b.getColor(this.f50917a, cVar.e().intValue()));
                    } else {
                        androidx.core.graphics.drawable.a.n(mutate, androidx.core.content.b.getColor(this.f50917a, R.color.about_item_icon_color));
                    }
                } else if (cVar.d() != null) {
                    androidx.core.graphics.drawable.a.n(mutate, androidx.core.content.b.getColor(this.f50917a, cVar.d().intValue()));
                } else {
                    androidx.core.graphics.drawable.a.n(mutate, b.a(this.f50917a));
                }
            }
        } else {
            int dimensionPixelSize4 = this.f50917a.getResources().getDimensionPixelSize(R.dimen.about_icon_padding);
            textView.setPadding(dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4);
            imageView = null;
        }
        textView.setText(cVar.h());
        if (this.f50922f) {
            if (cVar.b() != null) {
                i11 = cVar.b().intValue();
            } else {
                i11 = 8388613;
            }
            int i12 = i11 | 16;
            linearLayout.setGravity(i12);
            layoutParams.gravity = i12;
            linearLayout.addView(textView);
            if (cVar.c() != null) {
                linearLayout.addView(imageView);
            }
        } else {
            if (cVar.b() != null) {
                i10 = cVar.b().intValue();
            } else {
                i10 = 8388611;
            }
            int i13 = i10 | 16;
            linearLayout.setGravity(i13);
            layoutParams.gravity = i13;
            if (cVar.c() != null) {
                linearLayout.addView(imageView);
            }
            linearLayout.addView(textView);
        }
        return linearLayout;
    }

    private View j() {
        return this.f50918b.inflate(R.layout.about_page_separator, (ViewGroup) null);
    }

    public a b(String str) {
        return c(str, this.f50917a.getString(R.string.about_contact_us));
    }

    public a c(String str, String str2) {
        c cVar = new c();
        cVar.m(str2);
        cVar.i(Integer.valueOf((int) R.drawable.about_icon_email));
        cVar.j(Integer.valueOf((int) R.color.about_item_icon_color));
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        cVar.k(intent);
        e(cVar);
        return this;
    }

    public a d(String str) {
        TextView textView = new TextView(this.f50917a);
        textView.setText(str);
        n.o(textView, R.style.about_groupTextAppearance);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Typeface typeface = this.f50923g;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        int dimensionPixelSize = this.f50917a.getResources().getDimensionPixelSize(R.dimen.about_group_text_padding);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        if (this.f50922f) {
            textView.setGravity(8388629);
            layoutParams.gravity = 8388629;
        } else {
            textView.setGravity(8388627);
            layoutParams.gravity = 8388627;
        }
        textView.setLayoutParams(layoutParams);
        ((LinearLayout) this.f50919c.findViewById(R.id.about_providers)).addView(textView);
        return this;
    }

    public a e(c cVar) {
        LinearLayout linearLayout = (LinearLayout) this.f50919c.findViewById(R.id.about_providers);
        linearLayout.addView(i(cVar));
        linearLayout.addView(j(), new ViewGroup.LayoutParams(-1, this.f50917a.getResources().getDimensionPixelSize(R.dimen.about_separator_height)));
        return this;
    }

    public a f(String str) {
        return g(str, this.f50917a.getString(R.string.about_play_store));
    }

    public a g(String str, String str2) {
        c cVar = new c();
        cVar.m(str2);
        cVar.i(Integer.valueOf((int) R.drawable.about_icon_google_play));
        cVar.j(Integer.valueOf((int) R.color.about_play_store_color));
        cVar.n(str);
        cVar.k(new Intent("android.intent.action.VIEW", Uri.parse(AuthenticationConstants.Broker.PLAY_STORE_INSTALL_PREFIX + str)));
        e(cVar);
        return this;
    }

    public View h() {
        TextView textView = (TextView) this.f50919c.findViewById(R.id.description);
        ImageView imageView = (ImageView) this.f50919c.findViewById(R.id.image);
        int i10 = this.f50921e;
        if (i10 > 0) {
            imageView.setImageResource(i10);
        }
        if (!TextUtils.isEmpty(this.f50920d)) {
            textView.setText(this.f50920d);
        }
        textView.setGravity(17);
        Typeface typeface = this.f50923g;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        return this.f50919c;
    }

    public a k(boolean z10) {
        this.f50922f = z10;
        return this;
    }

    public a l(CharSequence charSequence) {
        this.f50920d = charSequence;
        return this;
    }

    public a m(int i10) {
        this.f50921e = i10;
        return this;
    }
}
