package androidx.compose.material3;
/* compiled from: ExpressiveNavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tR\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/material3/ExpressiveNavigationBarItemDefaults;", "", "()V", "defaultExpressiveNavigationBarItemColors", "Landroidx/compose/material3/NavigationItemColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultExpressiveNavigationBarItemColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/NavigationItemColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/NavigationItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExpressiveNavigationBarItemDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.ExpressiveNavigationBarItemDefaults INSTANCE = null;

    static {
            androidx.compose.material3.ExpressiveNavigationBarItemDefaults r0 = new androidx.compose.material3.ExpressiveNavigationBarItemDefaults
            r0.<init>()
            androidx.compose.material3.ExpressiveNavigationBarItemDefaults.INSTANCE = r0
            return
    }

    private ExpressiveNavigationBarItemDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.NavigationItemColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)272@11438L11:ExpressiveNavigationBar.kt#uh7d8r"
            r1 = 1959617551(0x74cd640f, float:1.3018192E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ExpressiveNavigationBarItemDefaults.colors (ExpressiveNavigationBar.kt:272)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.NavigationItemColors r5 = r3.getDefaultExpressiveNavigationBarItemColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.material3.NavigationItemColors getDefaultExpressiveNavigationBarItemColors$material3_release(androidx.compose.material3.ColorScheme r24) {
            r23 = this;
            r0 = r24
            androidx.compose.material3.NavigationItemColors r1 = r24.getDefaultExpressiveNavigationBarItemColorsCached$material3_release()
            if (r1 != 0) goto L6b
            androidx.compose.material3.NavigationItemColors r1 = new androidx.compose.material3.NavigationItemColors
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getActiveIconColor$p()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getActiveLabelTextColor$p()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getActiveIndicatorColor$p()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getInactiveIconColor$p()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getInactiveLabelTextColor$p()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getInactiveIconColor$p()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r19 = 14
            r20 = 0
            r15 = 1052938076(0x3ec28f5c, float:0.38)
            r16 = 0
            r17 = 0
            r18 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r13, r15, r16, r17, r18, r19, r20)
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = androidx.compose.material3.ExpressiveNavigationBarKt.access$getInactiveLabelTextColor$p()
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
            r0.setDefaultExpressiveNavigationBarItemColorsCached$material3_release(r1)
        L6b:
            return r1
    }
}
