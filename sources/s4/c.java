package s4;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.cv.docscanner.R;
import com.cv.docscanner.model.BannerModel;
import com.cv.docscanner.views.Help;
import com.cv.lufick.common.enums.OurAppEnum;
import com.cv.lufick.common.helper.w4;
/* compiled from: BannerPagerAdapter.java */
/* loaded from: classes.dex */
public class c extends androidx.viewpager.widget.a {

    /* renamed from: h */
    Activity f52211h;

    /* renamed from: i */
    OurAppEnum f52212i;

    /* renamed from: j */
    BannerModel f52213j = new BannerModel();

    /* compiled from: BannerPagerAdapter.java */
    /* loaded from: classes.dex */
    class a implements com.bumptech.glide.request.g<Drawable> {

        /* renamed from: a */
        final /* synthetic */ ProgressBar f52214a;

        a(ProgressBar progressBar) {
            c.this = r1;
            this.f52214a = progressBar;
        }

        @Override // com.bumptech.glide.request.g
        /* renamed from: a */
        public boolean b(Drawable drawable, Object obj, q3.h<Drawable> hVar, DataSource dataSource, boolean z10) {
            this.f52214a.setVisibility(8);
            return false;
        }

        @Override // com.bumptech.glide.request.g
        public boolean c(GlideException glideException, Object obj, q3.h<Drawable> hVar, boolean z10) {
            this.f52214a.setVisibility(8);
            return false;
        }
    }

    public c(Activity activity, OurAppEnum ourAppEnum) {
        this.f52211h = activity;
        this.f52212i = ourAppEnum;
    }

    public /* synthetic */ void b(View view) {
        if (this.f52212i == OurAppEnum.DOC_SCANNER_IOS) {
            Help.O(this.f52211h);
            return;
        }
        i5.c.f(view.getContext(), this.f52213j.getPackageName());
        w4.j1(this.f52213j.getPackageName() + " Install Now Clicked");
    }

    public void c(BannerModel bannerModel) {
        this.f52213j = bannerModel;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        ((ViewPager) viewGroup).removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f52213j.getImagePathList().size();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View inflate = this.f52211h.getLayoutInflater().inflate(R.layout.banner_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.banner_image);
        com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).u(this.f52213j.getImagePathList().get(i10)).K0(new a((ProgressBar) inflate.findViewById(R.id.banner_slide_progress))).I0(imageView);
        imageView.setOnClickListener(new b(this));
        ((ViewPager) viewGroup).addView(inflate, 0);
        return inflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
