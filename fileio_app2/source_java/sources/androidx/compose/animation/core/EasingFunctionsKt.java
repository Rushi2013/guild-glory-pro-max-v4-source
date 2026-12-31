package androidx.compose.animation.core;
/* compiled from: EasingFunctions.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\bE\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0011\u0010\b\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u0011\u0010\n\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0003\"\u0011\u0010\f\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0003\"\u0011\u0010\u000e\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0003\"\u0011\u0010\u0010\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0003\"\u0011\u0010\u0012\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0003\"\u0011\u0010\u0014\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0003\"\u0011\u0010\u0016\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0003\"\u0011\u0010\u0018\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0003\"\u0011\u0010\u001a\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0003\"\u0011\u0010\u001c\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0003\"\u0011\u0010\u001e\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0003\"\u0011\u0010 \u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0003\"\u0011\u0010\"\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0003\"\u0011\u0010$\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0003\"\u0011\u0010&\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0003\"\u0011\u0010(\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0003\"\u0011\u0010*\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0003\"\u0011\u0010,\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0003\"\u0011\u0010.\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0003\"\u0011\u00100\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0003\"\u0011\u00102\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0003\"\u0011\u00104\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0003\"\u0011\u00106\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0003\"\u0011\u00108\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0003\"\u0011\u0010:\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0003\"\u0011\u0010<\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0003\"\u0011\u0010>\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0003\"\u0011\u0010@\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0003\"\u0011\u0010B\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0003\"\u0011\u0010D\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0003¨\u0006F"}, d2 = {"Ease", "Landroidx/compose/animation/core/Easing;", "getEase", "()Landroidx/compose/animation/core/Easing;", "EaseIn", "getEaseIn", "EaseInBack", "getEaseInBack", "EaseInBounce", "getEaseInBounce", "EaseInCirc", "getEaseInCirc", "EaseInCubic", "getEaseInCubic", "EaseInElastic", "getEaseInElastic", "EaseInExpo", "getEaseInExpo", "EaseInOut", "getEaseInOut", "EaseInOutBack", "getEaseInOutBack", "EaseInOutBounce", "getEaseInOutBounce", "EaseInOutCirc", "getEaseInOutCirc", "EaseInOutCubic", "getEaseInOutCubic", "EaseInOutElastic", "getEaseInOutElastic", "EaseInOutExpo", "getEaseInOutExpo", "EaseInOutQuad", "getEaseInOutQuad", "EaseInOutQuart", "getEaseInOutQuart", "EaseInOutQuint", "getEaseInOutQuint", "EaseInOutSine", "getEaseInOutSine", "EaseInQuad", "getEaseInQuad", "EaseInQuart", "getEaseInQuart", "EaseInQuint", "getEaseInQuint", "EaseInSine", "getEaseInSine", "EaseOut", "getEaseOut", "EaseOutBack", "getEaseOutBack", "EaseOutBounce", "getEaseOutBounce", "EaseOutCirc", "getEaseOutCirc", "EaseOutCubic", "getEaseOutCubic", "EaseOutElastic", "getEaseOutElastic", "EaseOutExpo", "getEaseOutExpo", "EaseOutQuad", "getEaseOutQuad", "EaseOutQuart", "getEaseOutQuart", "EaseOutQuint", "getEaseOutQuint", "EaseOutSine", "getEaseOutSine", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EasingFunctionsKt {
    private static final androidx.compose.animation.core.Easing Ease = null;
    private static final androidx.compose.animation.core.Easing EaseIn = null;
    private static final androidx.compose.animation.core.Easing EaseInBack = null;
    private static final androidx.compose.animation.core.Easing EaseInBounce = null;
    private static final androidx.compose.animation.core.Easing EaseInCirc = null;
    private static final androidx.compose.animation.core.Easing EaseInCubic = null;
    private static final androidx.compose.animation.core.Easing EaseInElastic = null;
    private static final androidx.compose.animation.core.Easing EaseInExpo = null;
    private static final androidx.compose.animation.core.Easing EaseInOut = null;
    private static final androidx.compose.animation.core.Easing EaseInOutBack = null;
    private static final androidx.compose.animation.core.Easing EaseInOutBounce = null;
    private static final androidx.compose.animation.core.Easing EaseInOutCirc = null;
    private static final androidx.compose.animation.core.Easing EaseInOutCubic = null;
    private static final androidx.compose.animation.core.Easing EaseInOutElastic = null;
    private static final androidx.compose.animation.core.Easing EaseInOutExpo = null;
    private static final androidx.compose.animation.core.Easing EaseInOutQuad = null;
    private static final androidx.compose.animation.core.Easing EaseInOutQuart = null;
    private static final androidx.compose.animation.core.Easing EaseInOutQuint = null;
    private static final androidx.compose.animation.core.Easing EaseInOutSine = null;
    private static final androidx.compose.animation.core.Easing EaseInQuad = null;
    private static final androidx.compose.animation.core.Easing EaseInQuart = null;
    private static final androidx.compose.animation.core.Easing EaseInQuint = null;
    private static final androidx.compose.animation.core.Easing EaseInSine = null;
    private static final androidx.compose.animation.core.Easing EaseOut = null;
    private static final androidx.compose.animation.core.Easing EaseOutBack = null;
    private static final androidx.compose.animation.core.Easing EaseOutBounce = null;
    private static final androidx.compose.animation.core.Easing EaseOutCirc = null;
    private static final androidx.compose.animation.core.Easing EaseOutCubic = null;
    private static final androidx.compose.animation.core.Easing EaseOutElastic = null;
    private static final androidx.compose.animation.core.Easing EaseOutExpo = null;
    private static final androidx.compose.animation.core.Easing EaseOutQuad = null;
    private static final androidx.compose.animation.core.Easing EaseOutQuart = null;
    private static final androidx.compose.animation.core.Easing EaseOutQuint = null;
    private static final androidx.compose.animation.core.Easing EaseOutSine = null;

    public static /* synthetic */ float $r8$lambda$0mT70ha04S60Nb7kj5GmrRTBujI(float r0) {
            float r0 = EaseInElastic$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ float $r8$lambda$IM0lvmKM4abXPeEETz8MZPm1uPA(float r0) {
            float r0 = EaseOutBounce$lambda$3(r0)
            return r0
    }

    /* renamed from: $r8$lambda$Rw_gAMuJSae-_PfDuqUI-Jv2CnE  reason: not valid java name */
    public static /* synthetic */ float m153$r8$lambda$Rw_gAMuJSae_PfDuqUIJv2CnE(float r0) {
            float r0 = EaseInOutElastic$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ float $r8$lambda$Th_2_OW0nSNGWQlUpYyXgUsD8Kg(float r0) {
            float r0 = EaseOutElastic$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ float $r8$lambda$haH0mB4KwVWLBMbjhosFFDIQ4bk(float r0) {
            float r0 = EaseInOutBounce$lambda$5(r0)
            return r0
    }

    public static /* synthetic */ float $r8$lambda$lrLe4bTzQ5p7bBLUaZZav2gblT4(float r0) {
            float r0 = EaseInBounce$lambda$4(r0)
            return r0
    }

    static {
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1048576000(0x3e800000, float:0.25)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r2, r1, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.Ease = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r2 = 0
            r4 = 1058306785(0x3f147ae1, float:0.58)
            r0.<init>(r2, r2, r4, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOut = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r5 = 1054280253(0x3ed70a3d, float:0.42)
            r0.<init>(r5, r2, r3, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseIn = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r5, r2, r4, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOut = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1039516303(0x3df5c28f, float:0.12)
            r5 = 1053273620(0x3ec7ae14, float:0.39)
            r0.<init>(r4, r2, r5, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInSine = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1058810102(0x3f1c28f6, float:0.61)
            r5 = 1063339950(0x3f6147ae, float:0.88)
            r0.<init>(r4, r3, r5, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutSine = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1052602532(0x3ebd70a4, float:0.37)
            r5 = 1059145646(0x3f2147ae, float:0.63)
            r0.<init>(r4, r2, r5, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutSine = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1059816735(0x3f2b851f, float:0.67)
            r5 = 1050924810(0x3ea3d70a, float:0.32)
            r0.<init>(r5, r2, r4, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInCubic = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1051260355(0x3ea8f5c3, float:0.33)
            r6 = 1059984507(0x3f2e147b, float:0.68)
            r0.<init>(r4, r3, r6, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutCubic = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1059481190(0x3f266666, float:0.65)
            r7 = 1051931443(0x3eb33333, float:0.35)
            r0.<init>(r4, r2, r7, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutCubic = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1061662228(0x3f47ae14, float:0.78)
            r7 = 1059313418(0x3f23d70a, float:0.64)
            r0.<init>(r7, r2, r4, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInQuint = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1046562734(0x3e6147ae, float:0.22)
            r8 = 1052266988(0x3eb851ec, float:0.36)
            r0.<init>(r4, r3, r8, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutQuint = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1062501089(0x3f547ae1, float:0.83)
            r9 = 1043207291(0x3e2e147b, float:0.17)
            r0.<init>(r4, r2, r9, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutQuint = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1057803469(0x3f0ccccd, float:0.55)
            r9 = 1055286886(0x3ee66666, float:0.45)
            r0.<init>(r4, r2, r3, r9)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInCirc = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r2, r4, r9, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutCirc = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r10 = 1062836634(0x3f59999a, float:0.85)
            r11 = 1041865114(0x3e19999a, float:0.15)
            r0.<init>(r10, r2, r11, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutCirc = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r10 = 1038174126(0x3de147ae, float:0.11)
            r11 = 1056964608(0x3f000000, float:0.5)
            r0.<init>(r10, r2, r11, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInQuad = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r10 = 1063507722(0x3f63d70a, float:0.89)
            r0.<init>(r11, r3, r10, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutQuad = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r9, r2, r4, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutQuad = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r4 = 1061158912(0x3f400000, float:0.75)
            r0.<init>(r11, r2, r4, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInQuart = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r1, r3, r11, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutQuart = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1061326684(0x3f428f5c, float:0.76)
            r4 = 1047904911(0x3e75c28f, float:0.24)
            r0.<init>(r1, r2, r4, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutQuart = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1060320051(0x3f333333, float:0.7)
            r4 = 1062668861(0x3f570a3d, float:0.84)
            r0.<init>(r1, r2, r4, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInExpo = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1042536202(0x3e23d70a, float:0.16)
            r4 = 1050253722(0x3e99999a, float:0.3)
            r0.<init>(r1, r3, r4, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutExpo = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1063172178(0x3f5eb852, float:0.87)
            r4 = 1040522936(0x3e051eb8, float:0.13)
            r0.<init>(r1, r2, r4, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutExpo = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1059648963(0x3f28f5c3, float:0.66)
            r4 = -1089512407(0xffffffffbf0f5c29, float:-0.56)
            r0.<init>(r8, r2, r1, r4)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInBack = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1051595899(0x3eae147b, float:0.34)
            r2 = 1070050836(0x3fc7ae14, float:1.56)
            r0.<init>(r1, r2, r7, r3)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutBack = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = -1088841318(0xffffffffbf19999a, float:-0.6)
            r2 = 1070386381(0x3fcccccd, float:1.6)
            r0.<init>(r6, r1, r5, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutBack = r0
            androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda0
            r0.<init>()
            androidx.compose.animation.core.EasingFunctionsKt.EaseInElastic = r0
            androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda1 r0 = new androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda1
            r0.<init>()
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutElastic = r0
            androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda2 r0 = new androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda2
            r0.<init>()
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutElastic = r0
            androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda3 r0 = new androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda3
            r0.<init>()
            androidx.compose.animation.core.EasingFunctionsKt.EaseOutBounce = r0
            androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda4 r0 = new androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda4
            r0.<init>()
            androidx.compose.animation.core.EasingFunctionsKt.EaseInBounce = r0
            androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda5 r0 = new androidx.compose.animation.core.EasingFunctionsKt$$ExternalSyntheticLambda5
            r0.<init>()
            androidx.compose.animation.core.EasingFunctionsKt.EaseInOutBounce = r0
            return
    }

    private static final float EaseInBounce$lambda$4(float r3) {
            r0 = 1
            float r0 = (float) r0
            androidx.compose.animation.core.Easing r1 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutBounce
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r3
            float r3 = r1.transform(r2)
            float r0 = r0 - r3
            return r0
    }

    private static final float EaseInElastic$lambda$0(float r6) {
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            goto L2d
        L6:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 != 0) goto Ld
            goto L2d
        Ld:
            r0 = 1073741824(0x40000000, float:2.0)
            double r0 = (double) r0
            r2 = 1092616192(0x41200000, float:10.0)
            float r6 = r6 * r2
            float r2 = r6 - r2
            double r2 = (double) r2
            double r0 = java.lang.Math.pow(r0, r2)
            float r0 = (float) r0
            float r0 = -r0
            double r0 = (double) r0
            r2 = 1093402624(0x412c0000, float:10.75)
            float r6 = r6 - r2
            double r2 = (double) r6
            r4 = 4611898577301369701(0x4000c152382d7365, double:2.0943951023931953)
            double r2 = r2 * r4
            double r2 = java.lang.Math.sin(r2)
            double r0 = r0 * r2
            float r0 = (float) r0
        L2d:
            return r0
    }

    private static final float EaseInOutBounce$lambda$5(float r4) {
            double r0 = (double) r4
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 1
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 >= 0) goto L17
            float r0 = (float) r2
            androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutBounce
            float r4 = r4 * r3
            float r1 = r1 - r4
            float r4 = r2.transform(r1)
            float r0 = r0 - r4
            goto L21
        L17:
            float r0 = (float) r2
            androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutBounce
            float r4 = r4 * r3
            float r4 = r4 - r1
            float r4 = r2.transform(r4)
            float r0 = r0 + r4
        L21:
            float r0 = r0 / r3
            return r0
    }

    private static final float EaseInOutElastic$lambda$2(float r10) {
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            goto L55
        L6:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r2 != 0) goto Le
            r0 = r1
            goto L55
        Le:
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r2 = 1093795840(0x41320000, float:11.125)
            r3 = 1101004800(0x41a00000, float:20.0)
            r4 = 1092616192(0x41200000, float:10.0)
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 4608967030507783303(0x3ff657184ae74487, double:1.3962634015954636)
            if (r0 > 0) goto L3c
            r0 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 > 0) goto L3c
            double r0 = (double) r5
            float r10 = r10 * r3
            float r3 = r10 - r4
            double r3 = (double) r3
            double r3 = java.lang.Math.pow(r0, r3)
            float r3 = (float) r3
            double r3 = (double) r3
            float r10 = r10 - r2
            double r8 = (double) r10
            double r8 = r8 * r6
            double r5 = java.lang.Math.sin(r8)
            double r3 = r3 * r5
            double r2 = -r3
            double r2 = r2 / r0
            float r0 = (float) r2
            goto L55
        L3c:
            double r8 = (double) r5
            r0 = -1046478848(0xffffffffc1a00000, float:-20.0)
            float r0 = r0 * r10
            float r0 = r0 + r4
            double r4 = (double) r0
            double r4 = java.lang.Math.pow(r8, r4)
            float r0 = (float) r4
            double r4 = (double) r0
            float r10 = r10 * r3
            float r10 = r10 - r2
            double r2 = (double) r10
            double r2 = r2 * r6
            double r2 = java.lang.Math.sin(r2)
            double r4 = r4 * r2
            double r4 = r4 / r8
            float r10 = (float) r4
            float r0 = r10 + r1
        L55:
            return r0
    }

    private static final float EaseOutBounce$lambda$3(float r2) {
            r0 = 1052389004(0x3eba2e8c, float:0.36363637)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 1089601536(0x40f20000, float:7.5625)
            if (r0 >= 0) goto Lc
            float r1 = r1 * r2
            float r1 = r1 * r2
            goto L36
        Lc:
            r0 = 1060777612(0x3f3a2e8c, float:0.72727275)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1d
            r0 = 1057727209(0x3f0ba2e9, float:0.54545456)
            float r2 = r2 - r0
            float r1 = r1 * r2
            float r1 = r1 * r2
            r2 = 1061158912(0x3f400000, float:0.75)
        L1b:
            float r1 = r1 + r2
            goto L36
        L1d:
            r0 = 1063828015(0x3f68ba2f, float:0.90909094)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2d
            r0 = 1062302813(0x3f51745d, float:0.8181818)
            float r2 = r2 - r0
            float r1 = r1 * r2
            float r1 = r1 * r2
            r2 = 1064304640(0x3f700000, float:0.9375)
            goto L1b
        L2d:
            r0 = 1064590615(0x3f745d17, float:0.95454544)
            float r2 = r2 - r0
            float r1 = r1 * r2
            float r1 = r1 * r2
            r2 = 1065091072(0x3f7c0000, float:0.984375)
            goto L1b
        L36:
            return r1
    }

    private static final float EaseOutElastic$lambda$1(float r7) {
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            goto L2f
        L6:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 != 0) goto Ld
            goto L2f
        Ld:
            r1 = 1073741824(0x40000000, float:2.0)
            double r1 = (double) r1
            r3 = -1054867456(0xffffffffc1200000, float:-10.0)
            float r3 = r3 * r7
            double r3 = (double) r3
            double r1 = java.lang.Math.pow(r1, r3)
            float r1 = (float) r1
            double r1 = (double) r1
            r3 = 1092616192(0x41200000, float:10.0)
            float r7 = r7 * r3
            r3 = 1061158912(0x3f400000, float:0.75)
            float r7 = r7 - r3
            double r3 = (double) r7
            r5 = 4611898577301369701(0x4000c152382d7365, double:2.0943951023931953)
            double r3 = r3 * r5
            double r3 = java.lang.Math.sin(r3)
            double r1 = r1 * r3
            double r3 = (double) r0
            double r1 = r1 + r3
            float r0 = (float) r1
        L2f:
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEase() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.Ease
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseIn() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseIn
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInBack() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInBack
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInBounce() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInBounce
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInCirc() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInCirc
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInCubic() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInCubic
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInElastic() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInElastic
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInExpo() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInExpo
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOut() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOut
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutBack() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutBack
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutBounce() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutBounce
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutCirc() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutCirc
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutCubic() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutCubic
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutElastic() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutElastic
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutExpo() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutExpo
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutQuad() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutQuad
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutQuart() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutQuart
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutQuint() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutQuint
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInOutSine() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInOutSine
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInQuad() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInQuad
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInQuart() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInQuart
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInQuint() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInQuint
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseInSine() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseInSine
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOut() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOut
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutBack() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutBack
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutBounce() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutBounce
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutCirc() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutCirc
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutCubic() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutCubic
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutElastic() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutElastic
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutExpo() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutExpo
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutQuad() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutQuad
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutQuart() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutQuart
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutQuint() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutQuint
            return r0
    }

    public static final androidx.compose.animation.core.Easing getEaseOutSine() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingFunctionsKt.EaseOutSine
            return r0
    }
}
