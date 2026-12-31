package androidx.compose.material3;
/* compiled from: NavigationDrawer.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jb\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Landroidx/compose/material3/NavigationDrawerItemDefaults;", "", "()V", "ItemPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getItemPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "colors", "Landroidx/compose/material3/NavigationDrawerItemColors;", "selectedContainerColor", "Landroidx/compose/ui/graphics/Color;", "unselectedContainerColor", "selectedIconColor", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedBadgeColor", "unselectedBadgeColor", "colors-oq7We08", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationDrawerItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationDrawerItemDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.NavigationDrawerItemDefaults INSTANCE = null;
    private static final androidx.compose.foundation.layout.PaddingValues ItemPadding = null;

    static {
            androidx.compose.material3.NavigationDrawerItemDefaults r0 = new androidx.compose.material3.NavigationDrawerItemDefaults
            r0.<init>()
            androidx.compose.material3.NavigationDrawerItemDefaults.INSTANCE = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = 2
            r2 = 0
            r3 = 0
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m676PaddingValuesYgX7TsA$default(r0, r3, r1, r2)
            androidx.compose.material3.NavigationDrawerItemDefaults.ItemPadding = r0
            return
    }

    private NavigationDrawerItemDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: colors-oq7We08  reason: not valid java name */
    public final androidx.compose.material3.NavigationDrawerItemColors m1959colorsoq7We08(long r26, long r28, long r30, long r32, long r34, long r36, long r38, long r40, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r25 = this;
            r0 = r42
            r1 = r44
            java.lang.String r2 = "C(colors)P(1:c#ui.graphics.Color,5:c#ui.graphics.Color,2:c#ui.graphics.Color,6:c#ui.graphics.Color,3:c#ui.graphics.Color,7:c#ui.graphics.Color,0:c#ui.graphics.Color,4:c#ui.graphics.Color)1014@42017L5,1016@42159L5,1017@42244L5,1018@42330L5,1019@42420L5:NavigationDrawer.kt#uh7d8r"
            r3 = -1574983348(0xffffffffa21fa94c, float:-2.1638143E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            r4 = 6
            if (r2 == 0) goto L1e
            androidx.compose.material3.tokens.NavigationDrawerTokens r2 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveIndicatorColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r16 = r5
            goto L20
        L1e:
            r16 = r26
        L20:
            r2 = r1 & 2
            if (r2 == 0) goto L2d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r2.m3875getTransparent0d7_KjU()
            r18 = r5
            goto L2f
        L2d:
            r18 = r28
        L2f:
            r2 = r1 & 4
            if (r2 == 0) goto L3f
            androidx.compose.material3.tokens.NavigationDrawerTokens r2 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r8 = r5
            goto L41
        L3f:
            r8 = r30
        L41:
            r2 = r1 & 8
            if (r2 == 0) goto L51
            androidx.compose.material3.tokens.NavigationDrawerTokens r2 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r10 = r5
            goto L53
        L51:
            r10 = r32
        L53:
            r2 = r1 & 16
            if (r2 == 0) goto L63
            androidx.compose.material3.tokens.NavigationDrawerTokens r2 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getActiveLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r12 = r5
            goto L65
        L63:
            r12 = r34
        L65:
            r2 = r1 & 32
            if (r2 == 0) goto L75
            androidx.compose.material3.tokens.NavigationDrawerTokens r2 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getInactiveLabelTextColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r14 = r4
            goto L77
        L75:
            r14 = r36
        L77:
            r2 = r1 & 64
            if (r2 == 0) goto L7e
            r20 = r12
            goto L80
        L7e:
            r20 = r38
        L80:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L87
            r22 = r14
            goto L89
        L87:
            r22 = r40
        L89:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L97
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.NavigationDrawerItemDefaults.colors (NavigationDrawer.kt:1023)"
            r4 = r43
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r1, r2)
        L97:
            androidx.compose.material3.DefaultDrawerItemsColor r1 = new androidx.compose.material3.DefaultDrawerItemsColor
            r7 = r1
            r24 = 0
            r7.<init>(r8, r10, r12, r14, r16, r18, r20, r22, r24)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            androidx.compose.material3.NavigationDrawerItemColors r1 = (androidx.compose.material3.NavigationDrawerItemColors) r1
            return r1
    }

    public final androidx.compose.foundation.layout.PaddingValues getItemPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.NavigationDrawerItemDefaults.ItemPadding
            return r0
    }
}
