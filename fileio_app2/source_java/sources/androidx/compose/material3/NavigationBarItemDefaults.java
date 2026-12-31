package androidx.compose.material3;
/* compiled from: NavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJD\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011JX\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/NavigationBarItemDefaults;", "", "()V", "defaultNavigationBarItemColors", "Landroidx/compose/material3/NavigationBarItemColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultNavigationBarItemColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/NavigationBarItemColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/NavigationBarItemColors;", "selectedIconColor", "Landroidx/compose/ui/graphics/Color;", "selectedTextColor", "indicatorColor", "unselectedIconColor", "unselectedTextColor", "colors-zjMxDiM", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationBarItemColors;", "disabledIconColor", "disabledTextColor", "colors-69fazGs", "(JJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationBarItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationBarItemDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.NavigationBarItemDefaults INSTANCE = null;

    static {
            androidx.compose.material3.NavigationBarItemDefaults r0 = new androidx.compose.material3.NavigationBarItemDefaults
            r0.<init>()
            androidx.compose.material3.NavigationBarItemDefaults.INSTANCE = r0
            return
    }

    private NavigationBarItemDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.NavigationBarItemColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)311@13475L11:NavigationBar.kt#uh7d8r"
            r1 = 1018883954(0x3cbaef72, float:0.022819255)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:311)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.NavigationBarItemColors r5 = r3.getDefaultNavigationBarItemColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-69fazGs  reason: not valid java name */
    public final androidx.compose.material3.NavigationBarItemColors m1951colors69fazGs(long r21, long r23, long r25, long r27, long r29, long r31, long r33, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r20 = this;
            r0 = r35
            java.lang.String r1 = "C(colors)P(3:c#ui.graphics.Color,4:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)336@14859L11:NavigationBar.kt#uh7d8r"
            r2 = -1618564327(0xffffffff9f86ab19, float:-5.7034265E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r37 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r21
        L18:
            r1 = r37 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r23
        L26:
            r1 = r37 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r25
        L34:
            r1 = r37 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L42
        L40:
            r12 = r27
        L42:
            r1 = r37 & 16
            if (r1 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L50
        L4e:
            r14 = r29
        L50:
            r1 = r37 & 32
            if (r1 == 0) goto L5d
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r16 = r3
            goto L5f
        L5d:
            r16 = r31
        L5f:
            r1 = r37 & 64
            if (r1 == 0) goto L6c
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r18 = r3
            goto L6e
        L6c:
            r18 = r33
        L6e:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L7c
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:336)"
            r4 = r36
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L7c:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r20
            androidx.compose.material3.NavigationBarItemColors r5 = r2.getDefaultNavigationBarItemColors$material3_release(r1)
            androidx.compose.material3.NavigationBarItemColors r1 = r5.m1940copy4JmcsL4(r6, r8, r10, r12, r14, r16, r18)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L96:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use overload with disabledIconColor and disabledTextColor")
    /* renamed from: colors-zjMxDiM  reason: not valid java name */
    public final /* synthetic */ androidx.compose.material3.NavigationBarItemColors m1952colorszjMxDiM(long r23, long r25, long r27, long r29, long r31, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r22 = this;
            r0 = r33
            java.lang.String r1 = "C(colors)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color,0:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color)372@16714L5,373@16797L5,374@16877L5,375@16959L5,376@17046L5:NavigationBar.kt#uh7d8r"
            r2 = -213647161(0xfffffffff34400c7, float:-1.552896E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r35 & 1
            r3 = 6
            if (r1 == 0) goto L1b
            androidx.compose.material3.tokens.NavigationBarTokens r1 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveIconColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r7 = r4
            goto L1d
        L1b:
            r7 = r23
        L1d:
            r1 = r35 & 2
            if (r1 == 0) goto L2d
            androidx.compose.material3.tokens.NavigationBarTokens r1 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveLabelTextColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r9 = r4
            goto L2f
        L2d:
            r9 = r25
        L2f:
            r1 = r35 & 4
            if (r1 == 0) goto L3f
            androidx.compose.material3.tokens.NavigationBarTokens r1 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActiveIndicatorColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r11 = r4
            goto L41
        L3f:
            r11 = r27
        L41:
            r1 = r35 & 8
            if (r1 == 0) goto L51
            androidx.compose.material3.tokens.NavigationBarTokens r1 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getInactiveIconColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r13 = r4
            goto L53
        L51:
            r13 = r29
        L53:
            r1 = r35 & 16
            if (r1 == 0) goto L63
            androidx.compose.material3.tokens.NavigationBarTokens r1 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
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
            java.lang.String r3 = "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:378)"
            r4 = r34
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L73:
            androidx.compose.material3.NavigationBarItemColors r1 = new androidx.compose.material3.NavigationBarItemColors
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

    public final androidx.compose.material3.NavigationBarItemColors getDefaultNavigationBarItemColors$material3_release(androidx.compose.material3.ColorScheme r24) {
            r23 = this;
            r0 = r24
            androidx.compose.material3.NavigationBarItemColors r1 = r24.getDefaultNavigationBarItemColorsCached$material3_release()
            if (r1 != 0) goto L79
            androidx.compose.material3.NavigationBarItemColors r1 = new androidx.compose.material3.NavigationBarItemColors
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveIconColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveIndicatorColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveLabelTextColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveIconColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r19 = 14
            r20 = 0
            r15 = 1052938076(0x3ec28f5c, float:0.38)
            r16 = 0
            r17 = 0
            r18 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r13, r15, r16, r17, r18, r19, r20)
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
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
            r0.setDefaultNavigationBarItemColorsCached$material3_release(r1)
        L79:
            return r1
    }
}
