package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    static final PorterDuff.Mode f4636k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f4637a;

    /* renamed from: b  reason: collision with root package name */
    Object f4638b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f4639c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f4640d;

    /* renamed from: e  reason: collision with root package name */
    public int f4641e;

    /* renamed from: f  reason: collision with root package name */
    public int f4642f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f4643g;

    /* renamed from: h  reason: collision with root package name */
    PorterDuff.Mode f4644h;

    /* renamed from: i  reason: collision with root package name */
    public String f4645i;

    /* renamed from: j  reason: collision with root package name */
    public String f4646j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static IconCompat a(Object obj) {
            androidx.core.util.i.g(obj);
            int d10 = d(obj);
            if (d10 != 2) {
                if (d10 != 4) {
                    if (d10 != 6) {
                        IconCompat iconCompat = new IconCompat(-1);
                        iconCompat.f4638b = obj;
                        return iconCompat;
                    }
                    return IconCompat.e(e(obj));
                }
                return IconCompat.h(e(obj));
            }
            return IconCompat.j(null, c(obj), b(obj));
        }

        static int b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        static String c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        static int d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        static Uri e(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        static Drawable f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        static Icon g(IconCompat iconCompat, Context context) {
            Icon createWithBitmap;
            switch (iconCompat.f4637a) {
                case -1:
                    return (Icon) iconCompat.f4638b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f4638b);
                    break;
                case 2:
                    createWithBitmap = Icon.createWithResource(iconCompat.m(), iconCompat.f4641e);
                    break;
                case 3:
                    createWithBitmap = Icon.createWithData((byte[]) iconCompat.f4638b, iconCompat.f4641e, iconCompat.f4642f);
                    break;
                case 4:
                    createWithBitmap = Icon.createWithContentUri((String) iconCompat.f4638b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT >= 26) {
                        createWithBitmap = b.b((Bitmap) iconCompat.f4638b);
                        break;
                    } else {
                        createWithBitmap = Icon.createWithBitmap(IconCompat.d((Bitmap) iconCompat.f4638b, false));
                        break;
                    }
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        createWithBitmap = d.a(iconCompat.p());
                        break;
                    } else if (context != null) {
                        InputStream q10 = iconCompat.q(context);
                        if (q10 != null) {
                            if (i10 >= 26) {
                                createWithBitmap = b.b(BitmapFactory.decodeStream(q10));
                                break;
                            } else {
                                createWithBitmap = Icon.createWithBitmap(IconCompat.d(BitmapFactory.decodeStream(q10), false));
                                break;
                            }
                        } else {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.p());
                        }
                    } else {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.p());
                    }
            }
            ColorStateList colorStateList = iconCompat.f4643g;
            if (colorStateList != null) {
                createWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f4644h;
            if (mode != IconCompat.f4636k) {
                createWithBitmap.setTintMode(mode);
            }
            return createWithBitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static Drawable a(Drawable drawable, Drawable drawable2) {
            androidx.core.graphics.drawable.d.a();
            return androidx.core.graphics.drawable.c.a(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            Icon createWithAdaptiveBitmap;
            createWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap(bitmap);
            return createWithAdaptiveBitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static int a(Object obj) {
            int resId;
            resId = ((Icon) obj).getResId();
            return resId;
        }

        static String b(Object obj) {
            String resPackage;
            resPackage = ((Icon) obj).getResPackage();
            return resPackage;
        }

        static int c(Object obj) {
            int type;
            type = ((Icon) obj).getType();
            return type;
        }

        static Uri d(Object obj) {
            Uri uri;
            uri = ((Icon) obj).getUri();
            return uri;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {
        static Icon a(Uri uri) {
            Icon createWithAdaptiveBitmapContentUri;
            createWithAdaptiveBitmapContentUri = Icon.createWithAdaptiveBitmapContentUri(uri);
            return createWithAdaptiveBitmapContentUri;
        }
    }

    public IconCompat() {
        this.f4637a = -1;
        this.f4639c = null;
        this.f4640d = null;
        this.f4641e = 0;
        this.f4642f = 0;
        this.f4643g = null;
        this.f4644h = f4636k;
        this.f4645i = null;
    }

    public static IconCompat c(Icon icon) {
        return a.a(icon);
    }

    static Bitmap d(Bitmap bitmap, boolean z10) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f10 = min;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat e(Uri uri) {
        androidx.core.util.c.c(uri);
        return f(uri.toString());
    }

    public static IconCompat f(String str) {
        androidx.core.util.c.c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f4638b = str;
        return iconCompat;
    }

    public static IconCompat g(Bitmap bitmap) {
        androidx.core.util.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f4638b = bitmap;
        return iconCompat;
    }

    public static IconCompat h(Uri uri) {
        androidx.core.util.c.c(uri);
        return i(uri.toString());
    }

    public static IconCompat i(String str) {
        androidx.core.util.c.c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f4638b = str;
        return iconCompat;
    }

    public static IconCompat j(Resources resources, String str, int i10) {
        androidx.core.util.c.c(str);
        if (i10 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f4641e = i10;
            if (resources != null) {
                try {
                    iconCompat.f4638b = resources.getResourceName(i10);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f4638b = str;
            }
            iconCompat.f4646j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    static Resources n(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            if (applicationInfo == null) {
                return null;
            }
            return packageManager.getResourcesForApplication(applicationInfo);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", str), e10);
            return null;
        }
    }

    private static String v(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public void a(Intent intent, Drawable drawable, Context context) {
        Bitmap bitmap;
        b(context);
        int i10 = this.f4637a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 5) {
                    bitmap = d((Bitmap) this.f4638b, true);
                } else {
                    throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
                }
            } else {
                try {
                    Context createPackageContext = context.createPackageContext(m(), 0);
                    if (drawable == null) {
                        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(createPackageContext, this.f4641e));
                        return;
                    }
                    Drawable drawable2 = androidx.core.content.b.getDrawable(createPackageContext, this.f4641e);
                    if (drawable2.getIntrinsicWidth() > 0 && drawable2.getIntrinsicHeight() > 0) {
                        bitmap = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        drawable2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        drawable2.draw(new Canvas(bitmap));
                    }
                    int launcherLargeIconSize = ((ActivityManager) createPackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                    bitmap = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                    drawable2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    drawable2.draw(new Canvas(bitmap));
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException("Can't find package " + this.f4638b, e10);
                }
            }
        } else {
            bitmap = (Bitmap) this.f4638b;
            if (drawable != null) {
                bitmap = bitmap.copy(bitmap.getConfig(), true);
            }
        }
        if (drawable != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmap));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmap);
    }

    public void b(Context context) {
        Object obj;
        if (this.f4637a == 2 && (obj = this.f4638b) != null) {
            String str = (String) obj;
            if (!str.contains(":")) {
                return;
            }
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                return;
            }
            String m10 = m();
            int identifier = n(context, m10).getIdentifier(str4, str3, str5);
            if (this.f4641e != identifier) {
                Log.i("IconCompat", "Id has changed for " + m10 + TokenAuthenticationScheme.SCHEME_DELIMITER + str);
                this.f4641e = identifier;
            }
        }
    }

    public Bitmap k() {
        int i10 = this.f4637a;
        if (i10 == -1) {
            Object obj = this.f4638b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        } else if (i10 == 1) {
            return (Bitmap) this.f4638b;
        } else {
            if (i10 == 5) {
                return d((Bitmap) this.f4638b, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
    }

    public int l() {
        int i10 = this.f4637a;
        if (i10 == -1) {
            return a.b(this.f4638b);
        }
        if (i10 == 2) {
            return this.f4641e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String m() {
        int i10 = this.f4637a;
        if (i10 == -1) {
            return a.c(this.f4638b);
        }
        if (i10 == 2) {
            String str = this.f4646j;
            if (str != null && !TextUtils.isEmpty(str)) {
                return this.f4646j;
            }
            return ((String) this.f4638b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int o() {
        int i10 = this.f4637a;
        if (i10 == -1) {
            return a.d(this.f4638b);
        }
        return i10;
    }

    public Uri p() {
        int i10 = this.f4637a;
        if (i10 == -1) {
            return a.e(this.f4638b);
        }
        if (i10 != 4 && i10 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f4638b);
    }

    public InputStream q(Context context) {
        Uri p10 = p();
        String scheme = p10.getScheme();
        if (!"content".equals(scheme) && !"file".equals(scheme)) {
            try {
                return new FileInputStream(new File((String) this.f4638b));
            } catch (FileNotFoundException e10) {
                Log.w("IconCompat", "Unable to load image from path: " + p10, e10);
                return null;
            }
        }
        try {
            return context.getContentResolver().openInputStream(p10);
        } catch (Exception e11) {
            Log.w("IconCompat", "Unable to load image from URI: " + p10, e11);
            return null;
        }
    }

    public void r() {
        this.f4644h = PorterDuff.Mode.valueOf(this.f4645i);
        switch (this.f4637a) {
            case -1:
                Parcelable parcelable = this.f4640d;
                if (parcelable != null) {
                    this.f4638b = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f4640d;
                if (parcelable2 != null) {
                    this.f4638b = parcelable2;
                    return;
                }
                byte[] bArr = this.f4639c;
                this.f4638b = bArr;
                this.f4637a = 3;
                this.f4641e = 0;
                this.f4642f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f4639c, Charset.forName("UTF-16"));
                this.f4638b = str;
                if (this.f4637a == 2 && this.f4646j == null) {
                    this.f4646j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f4638b = this.f4639c;
                return;
        }
    }

    public void s(boolean z10) {
        this.f4645i = this.f4644h.name();
        switch (this.f4637a) {
            case -1:
                if (!z10) {
                    this.f4640d = (Parcelable) this.f4638b;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z10) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f4638b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f4639c = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.f4640d = (Parcelable) this.f4638b;
                return;
            case 2:
                this.f4639c = ((String) this.f4638b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f4639c = (byte[]) this.f4638b;
                return;
            case 4:
            case 6:
                this.f4639c = this.f4638b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    @Deprecated
    public Icon t() {
        return u(null);
    }

    public String toString() {
        if (this.f4637a == -1) {
            return String.valueOf(this.f4638b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(v(this.f4637a));
        switch (this.f4637a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f4638b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f4638b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f4646j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(l())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f4641e);
                if (this.f4642f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f4642f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f4638b);
                break;
        }
        if (this.f4643g != null) {
            sb2.append(" tint=");
            sb2.append(this.f4643g);
        }
        if (this.f4644h != f4636k) {
            sb2.append(" mode=");
            sb2.append(this.f4644h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public Icon u(Context context) {
        return a.g(this, context);
    }

    IconCompat(int i10) {
        this.f4639c = null;
        this.f4640d = null;
        this.f4641e = 0;
        this.f4642f = 0;
        this.f4643g = null;
        this.f4644h = f4636k;
        this.f4645i = null;
        this.f4637a = i10;
    }
}
