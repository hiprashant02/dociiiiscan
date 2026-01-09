package zendesk.belvedere;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes5.dex */
public class FixedWidthImageView extends AppCompatImageView implements Target {

    /* renamed from: a  reason: collision with root package name */
    private int f55869a;

    /* renamed from: b  reason: collision with root package name */
    private int f55870b;

    /* renamed from: c  reason: collision with root package name */
    private int f55871c;

    /* renamed from: d  reason: collision with root package name */
    private int f55872d;

    /* renamed from: e  reason: collision with root package name */
    private Uri f55873e;

    /* renamed from: f  reason: collision with root package name */
    private Picasso f55874f;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f55875g;

    /* renamed from: h  reason: collision with root package name */
    private c f55876h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FixedWidthImageView.this.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f55878a;

        /* renamed from: b  reason: collision with root package name */
        private final int f55879b;

        /* renamed from: c  reason: collision with root package name */
        private final int f55880c;

        /* renamed from: d  reason: collision with root package name */
        private final int f55881d;

        b(int i10, int i11, int i12, int i13) {
            this.f55878a = i10;
            this.f55879b = i11;
            this.f55880c = i12;
            this.f55881d = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface c {
        void a(b bVar);
    }

    public FixedWidthImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55869a = -1;
        this.f55870b = -1;
        this.f55873e = null;
        this.f55875g = new AtomicBoolean(false);
        c();
    }

    private void d(Picasso picasso, int i10, int i11, Uri uri) {
        this.f55870b = i11;
        post(new a());
        c cVar = this.f55876h;
        if (cVar != null) {
            cVar.a(new b(this.f55872d, this.f55871c, this.f55870b, this.f55869a));
            this.f55876h = null;
        }
        picasso.load(uri).resize(i10, i11).transform(z.e(getContext(), zendesk.belvedere.ui.R$dimen.belvedere_image_stream_item_radius)).into((ImageView) this);
    }

    private Pair<Integer, Integer> e(int i10, int i11, int i12) {
        return Pair.create(Integer.valueOf(i10), Integer.valueOf((int) (i12 * (i10 / i11))));
    }

    private void h(Picasso picasso, Uri uri, int i10, int i11, int i12) {
        r.a("FixedWidthImageView", "Start loading image: " + i10 + TokenAuthenticationScheme.SCHEME_DELIMITER + i11 + TokenAuthenticationScheme.SCHEME_DELIMITER + i12);
        if (i11 > 0 && i12 > 0) {
            Pair<Integer, Integer> e10 = e(i10, i11, i12);
            d(picasso, ((Integer) e10.first).intValue(), ((Integer) e10.second).intValue(), uri);
            return;
        }
        picasso.load(uri).into((Target) this);
    }

    void c() {
        this.f55870b = getResources().getDimensionPixelOffset(zendesk.belvedere.ui.R$dimen.belvedere_image_stream_image_height);
    }

    public void f(Picasso picasso, Uri uri, long j10, long j11, c cVar) {
        if (uri != null && !uri.equals(this.f55873e)) {
            Picasso picasso2 = this.f55874f;
            if (picasso2 != null) {
                picasso2.cancelRequest((Target) this);
                this.f55874f.cancelRequest((ImageView) this);
            }
            this.f55873e = uri;
            this.f55874f = picasso;
            int i10 = (int) j10;
            this.f55871c = i10;
            int i11 = (int) j11;
            this.f55872d = i11;
            this.f55876h = cVar;
            int i12 = this.f55869a;
            if (i12 > 0) {
                h(picasso, uri, i12, i10, i11);
                return;
            } else {
                this.f55875g.set(true);
                return;
            }
        }
        r.a("FixedWidthImageView", "Image already loaded. " + uri);
    }

    public void g(Picasso picasso, Uri uri, b bVar) {
        if (uri != null && !uri.equals(this.f55873e)) {
            Picasso picasso2 = this.f55874f;
            if (picasso2 != null) {
                picasso2.cancelRequest((Target) this);
                this.f55874f.cancelRequest((ImageView) this);
            }
            this.f55873e = uri;
            this.f55874f = picasso;
            this.f55871c = bVar.f55879b;
            this.f55872d = bVar.f55878a;
            this.f55870b = bVar.f55880c;
            int i10 = bVar.f55881d;
            this.f55869a = i10;
            h(picasso, uri, i10, this.f55871c, this.f55872d);
            return;
        }
        r.a("FixedWidthImageView", "Image already loaded. " + uri);
    }

    @Override // com.squareup.picasso.Target
    public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        this.f55872d = bitmap.getHeight();
        int width = bitmap.getWidth();
        this.f55871c = width;
        Pair<Integer, Integer> e10 = e(this.f55869a, width, this.f55872d);
        d(this.f55874f, ((Integer) e10.first).intValue(), ((Integer) e10.second).intValue(), this.f55873e);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f55870b, 1073741824);
        if (this.f55869a == -1) {
            this.f55869a = size;
        }
        int i12 = this.f55869a;
        if (i12 > 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            if (this.f55875g.compareAndSet(true, false)) {
                h(this.f55874f, this.f55873e, this.f55869a, this.f55871c, this.f55872d);
            }
        }
        super.onMeasure(i10, makeMeasureSpec);
    }

    @Override // com.squareup.picasso.Target
    public void onPrepareLoad(Drawable drawable) {
    }

    @Override // com.squareup.picasso.Target
    public void onBitmapFailed(Exception exc, Drawable drawable) {
    }
}
