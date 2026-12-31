package androidx.compose.material3;
/* compiled from: ExpressiveNavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/ExpressiveNavigationBarDefaults;", "", "()V", "arrangement", "Landroidx/compose/material3/NavigationBarArrangement;", "getArrangement-Ebr7WPU", "()I", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "contentColor", "getContentColor", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExpressiveNavigationBarDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.ExpressiveNavigationBarDefaults INSTANCE = null;

    static {
            androidx.compose.material3.ExpressiveNavigationBarDefaults r0 = new androidx.compose.material3.ExpressiveNavigationBarDefaults
            r0.<init>()
            androidx.compose.material3.ExpressiveNavigationBarDefaults.INSTANCE = r0
            return
    }

    private ExpressiveNavigationBarDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getArrangement-Ebr7WPU  reason: not valid java name */
    public final int m1774getArrangementEbr7WPU() {
            r1 = this;
            androidx.compose.material3.NavigationBarArrangement$Companion r0 = androidx.compose.material3.NavigationBarArrangement.Companion
            int r0 = r0.m1937getEqualWeightEbr7WPU()
            return r0
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C244@10416L5:ExpressiveNavigationBar.kt#uh7d8r"
            r1 = 1666471887(0x635457cf, float:3.917037E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ExpressiveNavigationBarDefaults.<get-containerColor> (ExpressiveNavigationBar.kt:244)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainer
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L24
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getContentColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C249@10617L5:ExpressiveNavigationBar.kt#uh7d8r"
            r1 = 190518351(0xb5b144f, float:4.2193144E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ExpressiveNavigationBarDefaults.<get-contentColor> (ExpressiveNavigationBar.kt:249)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurfaceVariant
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L24
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getWindowInsets(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C259@10976L29:ExpressiveNavigationBar.kt#uh7d8r"
            r1 = -1317880490(0xffffffffb172bd56, float:-3.532326E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ExpressiveNavigationBarDefaults.<get-windowInsets> (ExpressiveNavigationBar.kt:259)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.WindowInsets$Companion r5 = androidx.compose.foundation.layout.WindowInsets.Companion
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(r5, r4, r0)
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m774getHorizontalJoeWqyM()
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r1 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r1 = r1.m772getBottomJoeWqyM()
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.m764plusgK_yJZ4(r0, r1)
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.foundation.layout.WindowInsetsKt.m752onlybOOhFvg(r5, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L38
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
