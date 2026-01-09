package com.ironsource;
/* loaded from: classes4.dex */
public class fh {

    /* loaded from: classes4.dex */
    public enum a {
        None,
        Device,
        Controller
    }

    /* loaded from: classes4.dex */
    public enum b {
        None,
        Loading,
        Loaded,
        Ready,
        Failed
    }

    /* loaded from: classes4.dex */
    public enum c {
        Web,
        Native,
        None
    }

    /* loaded from: classes4.dex */
    public enum d {
        MODE_0(0),
        MODE_1(1),
        MODE_2(2),
        MODE_3(3);
        

        /* renamed from: a  reason: collision with root package name */
        private int f24361a;

        d(int i10) {
            this.f24361a = i10;
        }

        public int a() {
            return this.f24361a;
        }
    }

    /* loaded from: classes4.dex */
    public enum e {
        Banner,
        Interstitial,
        RewardedVideo,
        NativeAd,
        None
    }
}
