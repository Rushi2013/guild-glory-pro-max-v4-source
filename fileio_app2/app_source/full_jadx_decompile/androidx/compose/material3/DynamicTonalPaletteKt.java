package androidx.compose.material3;
/* compiled from: DynamicTonalPalette.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0001\u001a\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0001\u001a\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0002\u001a \u0010\u0012\u001a\u00020\u0013*\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"delinearized", "", "rgbComponent", "", "dynamicDarkColorScheme", "Landroidx/compose/material3/ColorScheme;", "context", "Landroid/content/Context;", "dynamicDarkColorScheme31", "tonalPalette", "Landroidx/compose/material3/TonalPalette;", "dynamicDarkColorScheme34", "dynamicLightColorScheme", "dynamicLightColorScheme31", "dynamicLightColorScheme34", "dynamicTonalPalette", "labInvf", "ft", "setLuminance", "Landroidx/compose/ui/graphics/Color;", "newLuminance", "setLuminance-DxMtmZc", "(JF)J", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DynamicTonalPaletteKt {
    private static final int delinearized(float r4) {
            r0 = 100
            float r0 = (float) r0
            float r4 = r4 / r0
            double r0 = (double) r4
            r2 = 4569365555819558681(0x3f69a5c37387b719, double:0.0031308)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L15
            r2 = 4623462931452961751(0x4029d70a3d70a3d7, double:12.92)
            double r0 = r0 * r2
            goto L2a
        L15:
            r2 = 4601177619296856747(0x3fdaaaaaaaaaaaab, double:0.4166666666666667)
            double r0 = java.lang.Math.pow(r0, r2)
            r2 = 4607430116779522785(0x3ff0e147ae147ae1, double:1.055)
            double r0 = r0 * r2
            r2 = 4588087156379966505(0x3fac28f5c28f5c29, double:0.055)
            double r0 = r0 - r2
        L2a:
            r2 = 4643176031446892544(0x406fe00000000000, double:255.0)
            double r0 = r0 * r2
            int r4 = kotlin.math.MathKt.roundToInt(r0)
            r0 = 0
            r1 = 255(0xff, float:3.57E-43)
            int r4 = androidx.core.math.MathUtils.clamp(r4, r0, r1)
            return r4
    }

    public static final androidx.compose.material3.ColorScheme dynamicDarkColorScheme(android.content.Context r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lb
            androidx.compose.material3.ColorScheme r2 = dynamicDarkColorScheme34(r2)
            goto L13
        Lb:
            androidx.compose.material3.TonalPalette r2 = dynamicTonalPalette(r2)
            androidx.compose.material3.ColorScheme r2 = dynamicDarkColorScheme31(r2)
        L13:
            return r2
    }

    public static final androidx.compose.material3.ColorScheme dynamicDarkColorScheme31(androidx.compose.material3.TonalPalette r75) {
            long r0 = r75.m2490getPrimary800d7_KjU()
            long r2 = r75.m2484getPrimary200d7_KjU()
            long r4 = r75.m2485getPrimary300d7_KjU()
            long r6 = r75.m2491getPrimary900d7_KjU()
            long r8 = r75.m2486getPrimary400d7_KjU()
            long r10 = r75.m2503getSecondary800d7_KjU()
            long r12 = r75.m2497getSecondary200d7_KjU()
            long r14 = r75.m2498getSecondary300d7_KjU()
            long r16 = r75.m2504getSecondary900d7_KjU()
            long r18 = r75.m2516getTertiary800d7_KjU()
            long r20 = r75.m2510getTertiary200d7_KjU()
            long r22 = r75.m2511getTertiary300d7_KjU()
            long r24 = r75.m2517getTertiary900d7_KjU()
            long r26 = r75.m2469getNeutralVariant60d7_KjU()
            long r28 = r75.m2474getNeutralVariant900d7_KjU()
            long r30 = r75.m2469getNeutralVariant60d7_KjU()
            long r32 = r75.m2474getNeutralVariant900d7_KjU()
            long r34 = r75.m2465getNeutralVariant300d7_KjU()
            long r36 = r75.m2472getNeutralVariant800d7_KjU()
            long r40 = r75.m2474getNeutralVariant900d7_KjU()
            long r42 = r75.m2462getNeutralVariant200d7_KjU()
            long r52 = r75.m2470getNeutralVariant600d7_KjU()
            long r54 = r75.m2465getNeutralVariant300d7_KjU()
            long r56 = r75.m2457getNeutralVariant00d7_KjU()
            long r58 = r75.m2464getNeutralVariant240d7_KjU()
            long r70 = r75.m2469getNeutralVariant60d7_KjU()
            long r60 = r75.m2460getNeutralVariant120d7_KjU()
            long r62 = r75.m2461getNeutralVariant170d7_KjU()
            long r64 = r75.m2463getNeutralVariant220d7_KjU()
            long r66 = r75.m2458getNeutralVariant100d7_KjU()
            long r68 = r75.m2466getNeutralVariant40d7_KjU()
            long r38 = r75.m2490getPrimary800d7_KjU()
            r73 = 0
            r74 = 0
            r44 = 0
            r46 = 0
            r48 = 0
            r50 = 0
            r72 = 62914560(0x3c00000, float:1.1284746E-36)
            androidx.compose.material3.ColorScheme r0 = androidx.compose.material3.ColorSchemeKt.m1611darkColorSchemeCXl9yA$default(r0, r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r73, r74)
            return r0
    }

    public static final androidx.compose.material3.ColorScheme dynamicDarkColorScheme34(android.content.Context r78) {
            r0 = r78
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170571(0x106008b, float:2.4612303E-38)
            long r3 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r5 = 17170572(0x106008c, float:2.4612305E-38)
            long r5 = r1.m1566getColorWaAFU9c(r0, r5)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r7 = 17170569(0x1060089, float:2.4612297E-38)
            long r7 = r1.m1566getColorWaAFU9c(r0, r7)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r9 = 17170570(0x106008a, float:2.46123E-38)
            long r9 = r1.m1566getColorWaAFU9c(r0, r9)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r11 = 17170528(0x1060060, float:2.4612182E-38)
            long r11 = r1.m1566getColorWaAFU9c(r0, r11)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r13 = 17170575(0x106008f, float:2.4612314E-38)
            long r13 = r1.m1566getColorWaAFU9c(r0, r13)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r15 = 17170576(0x1060090, float:2.4612317E-38)
            long r15 = r1.m1566getColorWaAFU9c(r0, r15)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170573(0x106008d, float:2.4612308E-38)
            long r17 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170574(0x106008e, float:2.461231E-38)
            long r19 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170579(0x1060093, float:2.4612325E-38)
            long r21 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170580(0x1060094, float:2.4612328E-38)
            long r23 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170577(0x1060091, float:2.461232E-38)
            long r25 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170578(0x1060092, float:2.4612322E-38)
            long r27 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170581(0x1060095, float:2.461233E-38)
            long r29 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170582(0x1060096, float:2.4612333E-38)
            long r31 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170583(0x1060097, float:2.4612336E-38)
            long r33 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170584(0x1060098, float:2.461234E-38)
            long r35 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170592(0x10600a0, float:2.461236E-38)
            long r37 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170593(0x10600a1, float:2.4612364E-38)
            long r39 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170540(0x106006c, float:2.4612216E-38)
            long r43 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170541(0x106006d, float:2.4612218E-38)
            long r45 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170594(0x10600a2, float:2.4612367E-38)
            long r55 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170625(0x10600c1, float:2.4612454E-38)
            long r57 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170590(0x106009e, float:2.4612356E-38)
            long r61 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170591(0x106009f, float:2.4612359E-38)
            long r73 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170587(0x106009b, float:2.4612347E-38)
            long r63 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170588(0x106009c, float:2.461235E-38)
            long r65 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170589(0x106009d, float:2.4612353E-38)
            long r67 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170585(0x1060099, float:2.4612342E-38)
            long r69 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170586(0x106009a, float:2.4612345E-38)
            long r71 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170571(0x106008b, float:2.4612303E-38)
            long r41 = r1.m1566getColorWaAFU9c(r0, r2)
            r76 = 0
            r77 = 0
            r47 = 0
            r49 = 0
            r51 = 0
            r53 = 0
            r59 = 0
            r75 = 331350016(0x13c00000, float:4.8467614E-27)
            androidx.compose.material3.ColorScheme r0 = androidx.compose.material3.ColorSchemeKt.m1611darkColorSchemeCXl9yA$default(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r75, r76, r77)
            return r0
    }

    public static final androidx.compose.material3.ColorScheme dynamicLightColorScheme(android.content.Context r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lb
            androidx.compose.material3.ColorScheme r2 = dynamicLightColorScheme34(r2)
            goto L13
        Lb:
            androidx.compose.material3.TonalPalette r2 = dynamicTonalPalette(r2)
            androidx.compose.material3.ColorScheme r2 = dynamicLightColorScheme31(r2)
        L13:
            return r2
    }

    public static final androidx.compose.material3.ColorScheme dynamicLightColorScheme31(androidx.compose.material3.TonalPalette r75) {
            long r0 = r75.m2486getPrimary400d7_KjU()
            long r2 = r75.m2483getPrimary1000d7_KjU()
            long r4 = r75.m2491getPrimary900d7_KjU()
            long r6 = r75.m2482getPrimary100d7_KjU()
            long r8 = r75.m2490getPrimary800d7_KjU()
            long r10 = r75.m2499getSecondary400d7_KjU()
            long r12 = r75.m2496getSecondary1000d7_KjU()
            long r14 = r75.m2504getSecondary900d7_KjU()
            long r16 = r75.m2495getSecondary100d7_KjU()
            long r18 = r75.m2512getTertiary400d7_KjU()
            long r20 = r75.m2509getTertiary1000d7_KjU()
            long r22 = r75.m2517getTertiary900d7_KjU()
            long r24 = r75.m2508getTertiary100d7_KjU()
            long r26 = r75.m2479getNeutralVariant980d7_KjU()
            long r28 = r75.m2458getNeutralVariant100d7_KjU()
            long r30 = r75.m2479getNeutralVariant980d7_KjU()
            long r32 = r75.m2458getNeutralVariant100d7_KjU()
            long r34 = r75.m2474getNeutralVariant900d7_KjU()
            long r36 = r75.m2465getNeutralVariant300d7_KjU()
            long r40 = r75.m2462getNeutralVariant200d7_KjU()
            long r42 = r75.m2477getNeutralVariant950d7_KjU()
            long r52 = r75.m2468getNeutralVariant500d7_KjU()
            long r54 = r75.m2472getNeutralVariant800d7_KjU()
            long r56 = r75.m2457getNeutralVariant00d7_KjU()
            long r58 = r75.m2479getNeutralVariant980d7_KjU()
            long r70 = r75.m2473getNeutralVariant870d7_KjU()
            long r60 = r75.m2476getNeutralVariant940d7_KjU()
            long r62 = r75.m2475getNeutralVariant920d7_KjU()
            long r64 = r75.m2474getNeutralVariant900d7_KjU()
            long r66 = r75.m2478getNeutralVariant960d7_KjU()
            long r68 = r75.m2459getNeutralVariant1000d7_KjU()
            long r38 = r75.m2486getPrimary400d7_KjU()
            r73 = 0
            r74 = 0
            r44 = 0
            r46 = 0
            r48 = 0
            r50 = 0
            r72 = 62914560(0x3c00000, float:1.1284746E-36)
            androidx.compose.material3.ColorScheme r0 = androidx.compose.material3.ColorSchemeKt.m1615lightColorSchemeCXl9yA$default(r0, r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r73, r74)
            return r0
    }

    public static final androidx.compose.material3.ColorScheme dynamicLightColorScheme34(android.content.Context r78) {
            r0 = r78
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170528(0x1060060, float:2.4612182E-38)
            long r3 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r5 = 17170529(0x1060061, float:2.4612185E-38)
            long r5 = r1.m1566getColorWaAFU9c(r0, r5)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r7 = 17170526(0x106005e, float:2.4612176E-38)
            long r7 = r1.m1566getColorWaAFU9c(r0, r7)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r9 = 17170527(0x106005f, float:2.461218E-38)
            long r9 = r1.m1566getColorWaAFU9c(r0, r9)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r11 = 17170571(0x106008b, float:2.4612303E-38)
            long r11 = r1.m1566getColorWaAFU9c(r0, r11)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r13 = 17170532(0x1060064, float:2.4612193E-38)
            long r13 = r1.m1566getColorWaAFU9c(r0, r13)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r15 = 17170533(0x1060065, float:2.4612196E-38)
            long r15 = r1.m1566getColorWaAFU9c(r0, r15)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170530(0x1060062, float:2.4612188E-38)
            long r17 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170531(0x1060063, float:2.461219E-38)
            long r19 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170536(0x1060068, float:2.4612204E-38)
            long r21 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170537(0x1060069, float:2.4612207E-38)
            long r23 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170534(0x1060066, float:2.46122E-38)
            long r25 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170535(0x1060067, float:2.4612202E-38)
            long r27 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170538(0x106006a, float:2.461221E-38)
            long r29 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170539(0x106006b, float:2.4612213E-38)
            long r31 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170540(0x106006c, float:2.4612216E-38)
            long r33 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170541(0x106006d, float:2.4612218E-38)
            long r35 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170549(0x1060075, float:2.461224E-38)
            long r37 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170550(0x1060076, float:2.4612244E-38)
            long r39 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170583(0x1060097, float:2.4612336E-38)
            long r43 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170584(0x1060098, float:2.461234E-38)
            long r45 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170551(0x1060077, float:2.4612246E-38)
            long r55 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170624(0x10600c0, float:2.461245E-38)
            long r57 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170547(0x1060073, float:2.4612235E-38)
            long r61 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170548(0x1060074, float:2.4612238E-38)
            long r73 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170544(0x1060070, float:2.4612227E-38)
            long r63 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170545(0x1060071, float:2.461223E-38)
            long r65 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170546(0x1060072, float:2.4612232E-38)
            long r67 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170542(0x106006e, float:2.461222E-38)
            long r69 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170543(0x106006f, float:2.4612224E-38)
            long r71 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170528(0x1060060, float:2.4612182E-38)
            long r41 = r1.m1566getColorWaAFU9c(r0, r2)
            r76 = 0
            r77 = 0
            r47 = 0
            r49 = 0
            r51 = 0
            r53 = 0
            r59 = 0
            r75 = 331350016(0x13c00000, float:4.8467614E-27)
            androidx.compose.material3.ColorScheme r0 = androidx.compose.material3.ColorSchemeKt.m1615lightColorSchemeCXl9yA$default(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r75, r76, r77)
            return r0
    }

    public static final androidx.compose.material3.TonalPalette dynamicTonalPalette(android.content.Context r183) {
            r0 = r183
            androidx.compose.material3.TonalPalette r177 = new androidx.compose.material3.TonalPalette
            r1 = r177
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r3 = 17170461(0x106001d, float:2.4611994E-38)
            long r2 = r2.m1566getColorWaAFU9c(r0, r3)
            androidx.compose.material3.ColorResourceHelper r4 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r5 = 17170462(0x106001e, float:2.4611997E-38)
            long r4 = r4.m1566getColorWaAFU9c(r0, r5)
            androidx.compose.material3.ColorResourceHelper r6 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r14 = 17170469(0x1060025, float:2.4612017E-38)
            long r6 = r6.m1566getColorWaAFU9c(r0, r14)
            r15 = 1120141312(0x42c40000, float:98.0)
            long r6 = m1758setLuminanceDxMtmZc(r6, r15)
            androidx.compose.material3.ColorResourceHelper r8 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r8 = r8.m1566getColorWaAFU9c(r0, r14)
            r12 = 1119879168(0x42c00000, float:96.0)
            long r8 = m1758setLuminanceDxMtmZc(r8, r12)
            androidx.compose.material3.ColorResourceHelper r10 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r11 = 17170463(0x106001f, float:2.4612E-38)
            long r10 = r10.m1566getColorWaAFU9c(r0, r11)
            androidx.compose.material3.ColorResourceHelper r13 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r12 = r13.m1566getColorWaAFU9c(r0, r14)
            r14 = 1119617024(0x42bc0000, float:94.0)
            long r12 = m1758setLuminanceDxMtmZc(r12, r14)
            r178 = r1
            r1 = 1119879168(0x42c00000, float:96.0)
            androidx.compose.material3.ColorResourceHelper r14 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r179 = r2
            r15 = 17170469(0x1060025, float:2.4612017E-38)
            long r1 = r14.m1566getColorWaAFU9c(r0, r15)
            r14 = 1119354880(0x42b80000, float:92.0)
            long r1 = m1758setLuminanceDxMtmZc(r1, r14)
            r3 = r15
            r14 = r1
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170464(0x1060020, float:2.4612003E-38)
            long r16 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r1 = r1.m1566getColorWaAFU9c(r0, r3)
            r3 = 1118699520(0x42ae0000, float:87.0)
            long r18 = m1758setLuminanceDxMtmZc(r1, r3)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170465(0x1060021, float:2.4612005E-38)
            long r20 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170466(0x1060022, float:2.4612008E-38)
            long r22 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170467(0x1060023, float:2.461201E-38)
            long r24 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170468(0x1060024, float:2.4612014E-38)
            long r26 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170469(0x1060025, float:2.4612017E-38)
            long r28 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r3 = 17170470(0x1060026, float:2.461202E-38)
            long r30 = r1.m1566getColorWaAFU9c(r0, r3)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r181 = r4
            long r3 = r1.m1566getColorWaAFU9c(r0, r2)
            r1 = 1103101952(0x41c00000, float:24.0)
            long r32 = m1758setLuminanceDxMtmZc(r3, r1)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r3 = r3.m1566getColorWaAFU9c(r0, r2)
            r5 = 1102053376(0x41b00000, float:22.0)
            long r34 = m1758setLuminanceDxMtmZc(r3, r5)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170471(0x1060027, float:2.4612022E-38)
            long r36 = r3.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r3 = r3.m1566getColorWaAFU9c(r0, r2)
            r5 = 1099431936(0x41880000, float:17.0)
            long r38 = m1758setLuminanceDxMtmZc(r3, r5)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r3 = r3.m1566getColorWaAFU9c(r0, r2)
            r5 = 1094713344(0x41400000, float:12.0)
            long r40 = m1758setLuminanceDxMtmZc(r3, r5)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170472(0x1060028, float:2.4612025E-38)
            long r42 = r3.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r3 = r3.m1566getColorWaAFU9c(r0, r2)
            r5 = 1086324736(0x40c00000, float:6.0)
            long r44 = m1758setLuminanceDxMtmZc(r3, r5)
            androidx.compose.material3.ColorResourceHelper r3 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r2 = r3.m1566getColorWaAFU9c(r0, r2)
            r4 = 1082130432(0x40800000, float:4.0)
            long r46 = m1758setLuminanceDxMtmZc(r2, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r3 = 17170473(0x1060029, float:2.4612028E-38)
            long r48 = r2.m1566getColorWaAFU9c(r0, r3)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r3 = 17170474(0x106002a, float:2.461203E-38)
            long r50 = r2.m1566getColorWaAFU9c(r0, r3)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r3 = 17170475(0x106002b, float:2.4612033E-38)
            long r52 = r2.m1566getColorWaAFU9c(r0, r3)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r3 = 17170482(0x1060032, float:2.4612053E-38)
            long r4 = r2.m1566getColorWaAFU9c(r0, r3)
            r2 = 1120141312(0x42c40000, float:98.0)
            long r54 = m1758setLuminanceDxMtmZc(r4, r2)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r4 = r2.m1566getColorWaAFU9c(r0, r3)
            r2 = 1119879168(0x42c00000, float:96.0)
            long r56 = m1758setLuminanceDxMtmZc(r4, r2)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170476(0x106002c, float:2.4612036E-38)
            long r58 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r4 = r2.m1566getColorWaAFU9c(r0, r3)
            r2 = 1119617024(0x42bc0000, float:94.0)
            long r60 = m1758setLuminanceDxMtmZc(r4, r2)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r4 = r2.m1566getColorWaAFU9c(r0, r3)
            r2 = 1119354880(0x42b80000, float:92.0)
            long r62 = m1758setLuminanceDxMtmZc(r4, r2)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170477(0x106002d, float:2.461204E-38)
            long r64 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r4 = r2.m1566getColorWaAFU9c(r0, r3)
            r2 = 1118699520(0x42ae0000, float:87.0)
            long r66 = m1758setLuminanceDxMtmZc(r4, r2)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170478(0x106002e, float:2.4612042E-38)
            long r68 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170479(0x106002f, float:2.4612045E-38)
            long r70 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170480(0x1060030, float:2.4612047E-38)
            long r72 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170481(0x1060031, float:2.461205E-38)
            long r74 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r76 = r2.m1566getColorWaAFU9c(r0, r3)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r4 = 17170483(0x1060033, float:2.4612056E-38)
            long r78 = r2.m1566getColorWaAFU9c(r0, r4)
            androidx.compose.material3.ColorResourceHelper r2 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r4 = r2.m1566getColorWaAFU9c(r0, r3)
            long r80 = m1758setLuminanceDxMtmZc(r4, r1)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r1 = r1.m1566getColorWaAFU9c(r0, r3)
            r4 = 1102053376(0x41b00000, float:22.0)
            long r82 = m1758setLuminanceDxMtmZc(r1, r4)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170484(0x1060034, float:2.461206E-38)
            long r84 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r1 = r1.m1566getColorWaAFU9c(r0, r3)
            r4 = 1099431936(0x41880000, float:17.0)
            long r86 = m1758setLuminanceDxMtmZc(r1, r4)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r1 = r1.m1566getColorWaAFU9c(r0, r3)
            r4 = 1094713344(0x41400000, float:12.0)
            long r88 = m1758setLuminanceDxMtmZc(r1, r4)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170485(0x1060035, float:2.4612062E-38)
            long r90 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r1 = r1.m1566getColorWaAFU9c(r0, r3)
            r4 = 1086324736(0x40c00000, float:6.0)
            long r92 = m1758setLuminanceDxMtmZc(r1, r4)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            long r1 = r1.m1566getColorWaAFU9c(r0, r3)
            r3 = 1082130432(0x40800000, float:4.0)
            long r94 = m1758setLuminanceDxMtmZc(r1, r3)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170486(0x1060036, float:2.4612064E-38)
            long r96 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170487(0x1060037, float:2.4612067E-38)
            long r98 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170488(0x1060038, float:2.461207E-38)
            long r100 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170489(0x1060039, float:2.4612073E-38)
            long r102 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170490(0x106003a, float:2.4612076E-38)
            long r104 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170491(0x106003b, float:2.4612078E-38)
            long r106 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170492(0x106003c, float:2.461208E-38)
            long r108 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170493(0x106003d, float:2.4612084E-38)
            long r110 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170494(0x106003e, float:2.4612087E-38)
            long r112 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170495(0x106003f, float:2.461209E-38)
            long r114 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170496(0x1060040, float:2.4612092E-38)
            long r116 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170497(0x1060041, float:2.4612095E-38)
            long r118 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170498(0x1060042, float:2.4612098E-38)
            long r120 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170499(0x1060043, float:2.46121E-38)
            long r122 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170500(0x1060044, float:2.4612104E-38)
            long r124 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170501(0x1060045, float:2.4612106E-38)
            long r126 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170502(0x1060046, float:2.461211E-38)
            long r128 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170503(0x1060047, float:2.4612112E-38)
            long r130 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170504(0x1060048, float:2.4612115E-38)
            long r132 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170505(0x1060049, float:2.4612118E-38)
            long r134 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170506(0x106004a, float:2.461212E-38)
            long r136 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170507(0x106004b, float:2.4612123E-38)
            long r138 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170508(0x106004c, float:2.4612126E-38)
            long r140 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170509(0x106004d, float:2.461213E-38)
            long r142 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170510(0x106004e, float:2.4612132E-38)
            long r144 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170511(0x106004f, float:2.4612134E-38)
            long r146 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170512(0x1060050, float:2.4612137E-38)
            long r148 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170513(0x1060051, float:2.461214E-38)
            long r150 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170514(0x1060052, float:2.4612143E-38)
            long r152 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170515(0x1060053, float:2.4612146E-38)
            long r154 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170516(0x1060054, float:2.4612148E-38)
            long r156 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170517(0x1060055, float:2.461215E-38)
            long r158 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170518(0x1060056, float:2.4612154E-38)
            long r160 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170519(0x1060057, float:2.4612157E-38)
            long r162 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170520(0x1060058, float:2.461216E-38)
            long r164 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170521(0x1060059, float:2.4612162E-38)
            long r166 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170522(0x106005a, float:2.4612165E-38)
            long r168 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170523(0x106005b, float:2.4612168E-38)
            long r170 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170524(0x106005c, float:2.461217E-38)
            long r172 = r1.m1566getColorWaAFU9c(r0, r2)
            androidx.compose.material3.ColorResourceHelper r1 = androidx.compose.material3.ColorResourceHelper.INSTANCE
            r2 = 17170525(0x106005d, float:2.4612174E-38)
            long r174 = r1.m1566getColorWaAFU9c(r0, r2)
            r176 = 0
            r1 = r178
            r2 = r179
            r4 = r181
            r1.<init>(r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r84, r86, r88, r90, r92, r94, r96, r98, r100, r102, r104, r106, r108, r110, r112, r114, r116, r118, r120, r122, r124, r126, r128, r130, r132, r134, r136, r138, r140, r142, r144, r146, r148, r150, r152, r154, r156, r158, r160, r162, r164, r166, r168, r170, r172, r174, r176)
            return r177
    }

    private static final float labInvf(float r2) {
            float r0 = r2 * r2
            float r0 = r0 * r2
            r1 = 1007753895(0x3c111aa7, float:0.008856452)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto Lb
            goto L17
        Lb:
            r0 = 116(0x74, float:1.63E-43)
            float r0 = (float) r0
            float r0 = r0 * r2
            r2 = 16
            float r2 = (float) r2
            float r0 = r0 - r2
            r2 = 1147261687(0x4461d2f7, float:903.2963)
            float r0 = r0 / r2
        L17:
            return r0
    }

    /* renamed from: setLuminance-DxMtmZc  reason: not valid java name */
    public static final long m1758setLuminanceDxMtmZc(long r7, float r9) {
            double r0 = (double) r9
            r2 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r2 >= 0) goto Le
            r2 = r3
            goto Lf
        Le:
            r2 = r4
        Lf:
            r5 = 4636737284317761870(0x4058fffe5c91d14e, double:99.9999)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L19
            goto L1a
        L19:
            r3 = r4
        L1a:
            r0 = r2 | r3
            if (r0 == 0) goto L3d
            r7 = 100
            float r7 = (float) r7
            r8 = 16
            float r8 = (float) r8
            float r9 = r9 + r8
            r8 = 116(0x74, float:1.63E-43)
            float r8 = (float) r8
            float r9 = r9 / r8
            float r8 = labInvf(r9)
            float r7 = r7 * r8
            int r2 = delinearized(r7)
            r4 = 8
            r5 = 0
            r3 = 0
            r0 = r2
            r1 = r2
            long r7 = androidx.compose.ui.graphics.ColorKt.Color$default(r0, r1, r2, r3, r4, r5)
            return r7
        L3d:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r0.getCieLab()
            long r7 = androidx.compose.ui.graphics.Color.m3837convertvNxB06k(r7, r0)
            float r1 = androidx.compose.ui.graphics.Color.m3845getGreenimpl(r7)
            float r2 = androidx.compose.ui.graphics.Color.m3843getBlueimpl(r7)
            androidx.compose.ui.graphics.colorspace.ColorSpaces r7 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r4 = r7.getCieLab()
            r5 = 8
            r6 = 0
            r3 = 0
            r0 = r9
            long r7 = androidx.compose.ui.graphics.ColorKt.Color$default(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.graphics.colorspace.ColorSpaces r9 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r9 = r9.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r9 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r9
            long r7 = androidx.compose.ui.graphics.Color.m3837convertvNxB06k(r7, r9)
            return r7
    }
}
