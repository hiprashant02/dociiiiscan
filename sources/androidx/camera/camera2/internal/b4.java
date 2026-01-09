package androidx.camera.camera2.internal;

import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;
/* compiled from: GuaranteedConfigurationsUtil.java */
/* loaded from: classes.dex */
public final class b4 {
    public static List<androidx.camera.core.impl.g2> a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(h());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(e());
        }
        if (z10) {
            arrayList.addAll(j());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(c());
        }
        if (i10 == 3) {
            arrayList.addAll(g());
        }
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> b() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        g2Var2.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var3.a(SurfaceConfig.a(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        g2Var3.a(SurfaceConfig.a(configType3, configSize));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.a(configType, configSize2));
        g2Var4.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        g2Var5.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType, configSize2));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
        g2Var6.a(SurfaceConfig.a(configType, configSize3));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        g2Var7.a(SurfaceConfig.a(configType, configSize2));
        g2Var7.a(SurfaceConfig.a(configType, configSize3));
        g2Var7.a(SurfaceConfig.a(configType2, configSize3));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.a(configType, configSize2));
        g2Var8.a(SurfaceConfig.a(configType, configSize3));
        g2Var8.a(SurfaceConfig.a(configType3, configSize3));
        arrayList.add(g2Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> c() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        g2Var2.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        g2Var2.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        g2Var3.a(SurfaceConfig.a(configType2, configSize));
        g2Var3.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var3);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> d() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.s1440p;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        g2Var2.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        g2Var3.a(SurfaceConfig.a(configType3, configSize));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.s720p;
        g2Var4.a(SurfaceConfig.a(configType, configSize2));
        g2Var4.a(SurfaceConfig.a(configType3, configSize));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        g2Var5.a(SurfaceConfig.a(configType3, configSize));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType, configSize2));
        g2Var6.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        g2Var7.a(SurfaceConfig.a(configType, configSize2));
        g2Var7.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.a(configType2, configSize2));
        g2Var8.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var8);
        androidx.camera.core.impl.g2 g2Var9 = new androidx.camera.core.impl.g2();
        g2Var9.a(SurfaceConfig.a(configType2, configSize2));
        g2Var9.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var9);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> e() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        g2Var2.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        g2Var2.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        g2Var3.a(SurfaceConfig.a(configType2, configSize));
        g2Var3.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.a(configType, configSize));
        g2Var4.a(SurfaceConfig.a(configType, configSize));
        g2Var4.a(SurfaceConfig.a(SurfaceConfig.ConfigType.JPEG, configSize2));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.VGA;
        g2Var5.a(SurfaceConfig.a(configType2, configSize3));
        g2Var5.a(SurfaceConfig.a(configType, configSize));
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType2, configSize3));
        g2Var6.a(SurfaceConfig.a(configType2, configSize));
        g2Var6.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var6);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> f() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.JPEG;
        g2Var2.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        g2Var3.a(SurfaceConfig.a(configType3, configSize));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var4.a(SurfaceConfig.a(configType, configSize2));
        g2Var4.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType3, configSize2));
        g2Var5.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType, configSize2));
        g2Var6.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        g2Var7.a(SurfaceConfig.a(configType, configSize2));
        g2Var7.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.a(configType, configSize2));
        g2Var8.a(SurfaceConfig.a(configType3, configSize2));
        g2Var8.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> g() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.VGA;
        g2Var.a(SurfaceConfig.a(configType, configSize2));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType2, configSize3));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.RAW;
        g2Var.a(SurfaceConfig.a(configType3, configSize3));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        g2Var2.a(SurfaceConfig.a(configType, configSize));
        g2Var2.a(SurfaceConfig.a(configType, configSize2));
        g2Var2.a(SurfaceConfig.a(SurfaceConfig.ConfigType.JPEG, configSize3));
        g2Var2.a(SurfaceConfig.a(configType3, configSize3));
        arrayList.add(g2Var2);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> h() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        g2Var.a(SurfaceConfig.a(configType, configSize2));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        g2Var2.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        g2Var2.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        g2Var3.a(SurfaceConfig.a(configType2, configSize));
        g2Var3.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.a(configType, configSize));
        g2Var4.a(SurfaceConfig.a(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        g2Var4.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType, configSize));
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        g2Var5.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType2, configSize));
        g2Var6.a(SurfaceConfig.a(configType2, configSize));
        g2Var6.a(SurfaceConfig.a(configType3, SurfaceConfig.ConfigSize.MAXIMUM));
        arrayList.add(g2Var6);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> i() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.s1440p;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        g2Var2.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        g2Var3.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var3.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.a(configType2, configSize));
        g2Var4.a(SurfaceConfig.a(configType3, configSize2));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType, configSize));
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType2, configSize));
        g2Var6.a(SurfaceConfig.a(configType2, configSize2));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var7.a(SurfaceConfig.a(configType, configSize3));
        g2Var7.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.a(configType2, configSize3));
        g2Var8.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var8);
        androidx.camera.core.impl.g2 g2Var9 = new androidx.camera.core.impl.g2();
        g2Var9.a(SurfaceConfig.a(configType, configSize3));
        g2Var9.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var9);
        androidx.camera.core.impl.g2 g2Var10 = new androidx.camera.core.impl.g2();
        g2Var10.a(SurfaceConfig.a(configType2, configSize3));
        g2Var10.a(SurfaceConfig.a(configType2, configSize));
        arrayList.add(g2Var10);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> j() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.RAW;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var2.a(SurfaceConfig.a(configType2, configSize2));
        g2Var2.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        g2Var3.a(SurfaceConfig.a(configType3, configSize2));
        g2Var3.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.a(configType2, configSize2));
        g2Var4.a(SurfaceConfig.a(configType2, configSize2));
        g2Var4.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        g2Var5.a(SurfaceConfig.a(configType3, configSize2));
        g2Var5.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType3, configSize2));
        g2Var6.a(SurfaceConfig.a(configType3, configSize2));
        g2Var6.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        g2Var7.a(SurfaceConfig.a(configType2, configSize2));
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.JPEG;
        g2Var7.a(SurfaceConfig.a(configType4, configSize));
        g2Var7.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.a(configType3, configSize2));
        g2Var8.a(SurfaceConfig.a(configType4, configSize));
        g2Var8.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> k() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.s1440p;
        g2Var.a(SurfaceConfig.b(configType, configSize, 4L));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        g2Var2.a(SurfaceConfig.b(configType2, configSize, 4L));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        g2Var3.a(SurfaceConfig.b(configType, configSize2, 3L));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.b(configType2, configSize2, 3L));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var5.a(SurfaceConfig.b(configType3, configSize3, 2L));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.b(configType2, configSize3, 2L));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var7.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var7.a(SurfaceConfig.b(configType3, configSize3, 2L));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var8.a(SurfaceConfig.b(configType2, configSize3, 2L));
        arrayList.add(g2Var8);
        androidx.camera.core.impl.g2 g2Var9 = new androidx.camera.core.impl.g2();
        g2Var9.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var9.a(SurfaceConfig.b(configType, configSize2, 3L));
        arrayList.add(g2Var9);
        androidx.camera.core.impl.g2 g2Var10 = new androidx.camera.core.impl.g2();
        g2Var10.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var10.a(SurfaceConfig.b(configType2, configSize2, 3L));
        arrayList.add(g2Var10);
        androidx.camera.core.impl.g2 g2Var11 = new androidx.camera.core.impl.g2();
        g2Var11.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var11.a(SurfaceConfig.b(configType2, configSize4, 1L));
        arrayList.add(g2Var11);
        androidx.camera.core.impl.g2 g2Var12 = new androidx.camera.core.impl.g2();
        g2Var12.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var12.a(SurfaceConfig.b(configType, configSize2, 3L));
        g2Var12.a(SurfaceConfig.b(configType3, configSize2, 2L));
        arrayList.add(g2Var12);
        androidx.camera.core.impl.g2 g2Var13 = new androidx.camera.core.impl.g2();
        g2Var13.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var13.a(SurfaceConfig.b(configType2, configSize2, 3L));
        g2Var13.a(SurfaceConfig.b(configType3, configSize2, 2L));
        arrayList.add(g2Var13);
        androidx.camera.core.impl.g2 g2Var14 = new androidx.camera.core.impl.g2();
        g2Var14.a(SurfaceConfig.b(configType, configSize4, 1L));
        g2Var14.a(SurfaceConfig.b(configType2, configSize4, 1L));
        g2Var14.a(SurfaceConfig.b(configType3, configSize3, 2L));
        arrayList.add(g2Var14);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> l() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.JPEG_R;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        g2Var2.a(SurfaceConfig.a(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
        g2Var2.a(SurfaceConfig.a(configType, configSize));
        arrayList.add(g2Var2);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.g2> m() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g2 g2Var = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.ULTRA_MAXIMUM;
        g2Var.a(SurfaceConfig.a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        g2Var.a(SurfaceConfig.a(configType2, configSize2));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
        g2Var.a(SurfaceConfig.a(configType2, configSize3));
        arrayList.add(g2Var);
        androidx.camera.core.impl.g2 g2Var2 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        g2Var2.a(SurfaceConfig.a(configType3, configSize));
        g2Var2.a(SurfaceConfig.a(configType2, configSize2));
        g2Var2.a(SurfaceConfig.a(configType2, configSize3));
        arrayList.add(g2Var2);
        androidx.camera.core.impl.g2 g2Var3 = new androidx.camera.core.impl.g2();
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.RAW;
        g2Var3.a(SurfaceConfig.a(configType4, configSize));
        g2Var3.a(SurfaceConfig.a(configType2, configSize2));
        g2Var3.a(SurfaceConfig.a(configType2, configSize3));
        arrayList.add(g2Var3);
        androidx.camera.core.impl.g2 g2Var4 = new androidx.camera.core.impl.g2();
        g2Var4.a(SurfaceConfig.a(configType, configSize));
        g2Var4.a(SurfaceConfig.a(configType2, configSize2));
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.MAXIMUM;
        g2Var4.a(SurfaceConfig.a(configType3, configSize4));
        arrayList.add(g2Var4);
        androidx.camera.core.impl.g2 g2Var5 = new androidx.camera.core.impl.g2();
        g2Var5.a(SurfaceConfig.a(configType3, configSize));
        g2Var5.a(SurfaceConfig.a(configType2, configSize2));
        g2Var5.a(SurfaceConfig.a(configType3, configSize4));
        arrayList.add(g2Var5);
        androidx.camera.core.impl.g2 g2Var6 = new androidx.camera.core.impl.g2();
        g2Var6.a(SurfaceConfig.a(configType4, configSize));
        g2Var6.a(SurfaceConfig.a(configType2, configSize2));
        g2Var6.a(SurfaceConfig.a(configType3, configSize4));
        arrayList.add(g2Var6);
        androidx.camera.core.impl.g2 g2Var7 = new androidx.camera.core.impl.g2();
        g2Var7.a(SurfaceConfig.a(configType, configSize));
        g2Var7.a(SurfaceConfig.a(configType2, configSize2));
        g2Var7.a(SurfaceConfig.a(configType, configSize4));
        arrayList.add(g2Var7);
        androidx.camera.core.impl.g2 g2Var8 = new androidx.camera.core.impl.g2();
        g2Var8.a(SurfaceConfig.a(configType3, configSize));
        g2Var8.a(SurfaceConfig.a(configType2, configSize2));
        g2Var8.a(SurfaceConfig.a(configType, configSize4));
        arrayList.add(g2Var8);
        androidx.camera.core.impl.g2 g2Var9 = new androidx.camera.core.impl.g2();
        g2Var9.a(SurfaceConfig.a(configType4, configSize));
        g2Var9.a(SurfaceConfig.a(configType2, configSize2));
        g2Var9.a(SurfaceConfig.a(configType, configSize4));
        arrayList.add(g2Var9);
        androidx.camera.core.impl.g2 g2Var10 = new androidx.camera.core.impl.g2();
        g2Var10.a(SurfaceConfig.a(configType, configSize));
        g2Var10.a(SurfaceConfig.a(configType2, configSize2));
        g2Var10.a(SurfaceConfig.a(configType4, configSize4));
        arrayList.add(g2Var10);
        androidx.camera.core.impl.g2 g2Var11 = new androidx.camera.core.impl.g2();
        g2Var11.a(SurfaceConfig.a(configType3, configSize));
        g2Var11.a(SurfaceConfig.a(configType2, configSize2));
        g2Var11.a(SurfaceConfig.a(configType4, configSize4));
        arrayList.add(g2Var11);
        androidx.camera.core.impl.g2 g2Var12 = new androidx.camera.core.impl.g2();
        g2Var12.a(SurfaceConfig.a(configType4, configSize));
        g2Var12.a(SurfaceConfig.a(configType2, configSize2));
        g2Var12.a(SurfaceConfig.a(configType4, configSize4));
        arrayList.add(g2Var12);
        return arrayList;
    }
}
