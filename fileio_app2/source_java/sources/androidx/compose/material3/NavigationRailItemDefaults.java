package androidx.compose.material3;
/* compiled from: NavigationRail.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJD\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011JX\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/NavigationRailItemDefaults;", "", "()V", "defaultNavigationRailItemColors", "Landroidx/compose/material3/NavigationRailItemColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultNavigationRailItemColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/NavigationRailItemColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/NavigationRailItemColors;", "selectedIconColor", "Landroidx/compose/ui/graphics/Color;", "selectedTextColor", "indicatorColor", "unselectedIconColor", "unselectedTextColor", "colors-zjMxDiM", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationRailItemColors;", "disabledIconColor", "disabledTextColor", "colors-69fazGs", "(JJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationRailItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationRailItemDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.NavigationRailItemDefaults INSTANCE = null;

    static {
            androidx.compose.material3.NavigationRailItemDefaults r0 = new androidx.compose.material3.NavigationRailItemDefaults
            r0.<init>()
            androidx.compose.material3.NavigationRailItemDefaults.INSTANCE = r0
            return
    }

    private NavigationRailItemDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.NavigationRailItemColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)308@13112L11:NavigationRail.kt#uh7d8r"
            r1 = -2014332261(0xffffffff87efba9b, float:-3.60704E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:308)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.NavigationRailItemColors r5 = r3.getDefaultNavigationRailItemColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-69fazGs  reason: not valid java name */
    public final androidx.compose.material3.NavigationRailItemColors m2013colors69fazGs(long r22, long r24, long r26, long r28, long r30, long r32, long r34, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r21 = this;
            r0 = r36
            java.lang.String r1 = "C(colors)P(3:c#ui.graphics.Color,4:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)325@14138L5,326@14222L5,327@14303L5,328@14386L5,329@14474L5,333@14705L11:NavigationRail.kt#uh7d8r"
            r2 = -2104358508(0xffffffff82920994, float:-2.145827E-37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r38 & 1
            r3 = 6
            if (r1 == 0) goto L1b
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveIconColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r7 = r4
            goto L1d
        L1b:
            r7 = r22
        L1d:
            r1 = r38 & 2
            if (r1 == 0) goto L2d
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveLabelTextColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r9 = r4
            goto L2f
        L2d:
            r9 = r24
        L2f:
            r1 = r38 & 4
            if (r1 == 0) goto L3f
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveIndicatorColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r11 = r4
            goto L41
        L3f:
            r11 = r26
        L41:
            r1 = r38 & 8
            if (r1 == 0) goto L51
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getInactiveIconColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r13 = r4
            goto L53
        L51:
            r13 = r28
        L53:
            r1 = r38 & 16
            if (r1 == 0) goto L63
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getInactiveLabelTextColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r15 = r4
            goto L65
        L63:
            r15 = r30
        L65:
            r1 = r38 & 32
            if (r1 == 0) goto L89
            r1 = 14
            r4 = 0
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            r6 = 0
            r17 = 0
            r18 = 0
            r22 = r13
            r24 = r5
            r25 = r6
            r26 = r17
            r27 = r18
            r28 = r1
            r29 = r4
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r22, r24, r25, r26, r27, r28, r29)
            r17 = r4
            goto L8b
        L89:
            r17 = r32
        L8b:
            r1 = r38 & 64
            if (r1 == 0) goto Laf
            r1 = 14
            r4 = 0
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            r6 = 0
            r19 = 0
            r20 = 0
            r22 = r15
            r24 = r5
            r25 = r6
            r26 = r19
            r27 = r20
            r28 = r1
            r29 = r4
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r22, r24, r25, r26, r27, r28, r29)
            r19 = r4
            goto Lb1
        Laf:
            r19 = r34
        Lb1:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lbf
            r1 = -1
            java.lang.String r4 = "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:333)"
            r5 = r37
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r5, r1, r4)
        Lbf:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r3)
            r2 = r21
            androidx.compose.material3.NavigationRailItemColors r6 = r2.getDefaultNavigationRailItemColors$material3_release(r1)
            androidx.compose.material3.NavigationRailItemColors r1 = r6.m2002copy4JmcsL4(r7, r9, r11, r13, r15, r17, r19)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Ld8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r36)
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use overload with disabledIconColor and disabledTextColor")
    /* renamed from: colors-zjMxDiM  reason: not valid java name */
    public final /* synthetic */ androidx.compose.material3.NavigationRailItemColors m2014colorszjMxDiM(long r23, long r25, long r27, long r29, long r31, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r22 = this;
            r0 = r33
            java.lang.String r1 = "C(colors)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color,0:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color)370@16602L5,371@16686L5,372@16767L5,373@16850L5,374@16938L5:NavigationRail.kt#uh7d8r"
            r2 = 1621601574(0x60a7ad26, float:9.665884E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r35 & 1
            r3 = 6
            if (r1 == 0) goto L1b
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveIconColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r7 = r4
            goto L1d
        L1b:
            r7 = r23
        L1d:
            r1 = r35 & 2
            if (r1 == 0) goto L2d
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveLabelTextColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r9 = r4
            goto L2f
        L2d:
            r9 = r25
        L2f:
            r1 = r35 & 4
            if (r1 == 0) goto L3f
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveIndicatorColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r11 = r4
            goto L41
        L3f:
            r11 = r27
        L41:
            r1 = r35 & 8
            if (r1 == 0) goto L51
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getInactiveIconColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r13 = r4
            goto L53
        L51:
            r13 = r29
        L53:
            r1 = r35 & 16
            if (r1 == 0) goto L63
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getInactiveLabelTextColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r15 = r3
            goto L65
        L63:
            r15 = r31
        L65:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L73
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:376)"
            r4 = r34
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L73:
            androidx.compose.material3.NavigationRailItemColors r1 = new androidx.compose.material3.NavigationRailItemColors
            r2 = 14
            r3 = 0
            r4 = 1052938076(0x3ec28f5c, float:0.38)
            r5 = 0
            r6 = 0
            r17 = 0
            r23 = r13
            r25 = r4
            r26 = r5
            r27 = r6
            r28 = r17
            r29 = r2
            r30 = r3
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r23, r25, r26, r27, r28, r29, r30)
            r19 = 0
            r23 = r15
            r28 = r19
            long r19 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r23, r25, r26, r27, r28, r29, r30)
            r21 = 0
            r6 = r1
            r6.<init>(r7, r9, r11, r13, r15, r17, r19, r21)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Laa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Laa:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r33)
            return r1
    }

    public final androidx.compose.material3.NavigationRailItemColors getDefaultNavigationRailItemColors$material3_release(androidx.compose.material3.ColorScheme r24) {
            r23 = this;
            r0 = r24
            androidx.compose.material3.NavigationRailItemColors r1 = r24.getDefaultNavigationRailItemColorsCached$material3_release()
            if (r1 != 0) goto L79
            androidx.compose.material3.NavigationRailItemColors r1 = new androidx.compose.material3.NavigationRailItemColors
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveIconColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveIndicatorColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveLabelTextColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveIconColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r19 = 14
            r20 = 0
            r15 = 1052938076(0x3ec28f5c, float:0.38)
            r16 = 0
            r17 = 0
            r18 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r13, r15, r16, r17, r18, r19, r20)
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveLabelTextColor()
            long r15 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r21 = 14
            r22 = 0
            r17 = 1052938076(0x3ec28f5c, float:0.38)
            r19 = 0
            r20 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r15, r17, r18, r19, r20, r21, r22)
            r17 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17)
            r0.setDefaultNavigationRailItemColorsCached$material3_release(r1)
        L79:
            return r1
    }
}
