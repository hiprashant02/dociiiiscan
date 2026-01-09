package s4;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SignatureEditImageModal;
import com.cv.docscanner.views.TouchImageView;
import com.cv.lufick.common.helper.x3;
import java.io.File;
import java.util.ArrayList;
/* compiled from: SignaturePagerAdapter.java */
/* loaded from: classes.dex */
public class q extends androidx.viewpager.widget.a {

    /* renamed from: h  reason: collision with root package name */
    ArrayList<SignatureEditImageModal> f52262h;

    /* renamed from: i  reason: collision with root package name */
    Activity f52263i;

    /* renamed from: j  reason: collision with root package name */
    File f52264j;

    /* renamed from: k  reason: collision with root package name */
    public TouchImageView f52265k;

    public q(Activity activity) {
        this.f52263i = activity;
    }

    private View b(String str) {
        View inflate = this.f52263i.getLayoutInflater().inflate(R.layout.layout_fullscreen_signature_image, (ViewGroup) null);
        if (inflate != null) {
            this.f52265k = (TouchImageView) inflate.findViewById(R.id.signature_fullscreen_image);
            this.f52265k.setImageBitmap(BitmapFactory.decodeFile(str, new BitmapFactory.Options()));
        }
        return inflate;
    }

    public void a(ArrayList<SignatureEditImageModal> arrayList) {
        this.f52262h = arrayList;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((RelativeLayout) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f52262h.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View b10;
        this.f52264j = x3.E(this.f52263i.getApplicationContext());
        String path = this.f52262h.get(i10).getPath();
        File file = new File(path);
        String path2 = new File(this.f52264j, file.getName()).getPath();
        if (new File(this.f52264j, file.getName()).exists()) {
            b10 = b(path2);
        } else {
            b10 = b(path);
        }
        ((ViewPager) viewGroup).addView(b10);
        return b10;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        if (view == ((RelativeLayout) obj)) {
            return true;
        }
        return false;
    }
}
