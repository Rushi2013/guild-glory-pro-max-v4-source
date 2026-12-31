package androidx.compose.material3;
/* compiled from: Menu.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u001b\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u001cJN\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u001e\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\f\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u000e\u001a\u00020\u000f8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0017*\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, d2 = {"Landroidx/compose/material3/MenuDefaults;", "", "()V", "DropdownMenuItemContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getDropdownMenuItemContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "ShadowElevation", "Landroidx/compose/ui/unit/Dp;", "getShadowElevation-D9Ej5fM", "()F", "F", "TonalElevation", "getTonalElevation-D9Ej5fM", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultMenuItemColors", "Landroidx/compose/material3/MenuItemColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultMenuItemColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/MenuItemColors;", "itemColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/MenuItemColors;", "textColor", "leadingIconColor", "trailingIconColor", "disabledTextColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "itemColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/MenuItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MenuDefaults {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.layout.PaddingValues DropdownMenuItemContentPadding = null;
    public static final androidx.compose.material3.MenuDefaults INSTANCE = null;
    private static final float ShadowElevation = 0.0f;
    private static final float TonalElevation = 0.0f;

    static {
            androidx.compose.material3.MenuDefaults r0 = new androidx.compose.material3.MenuDefaults
            r0.<init>()
            androidx.compose.material3.MenuDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.ElevationTokens r0 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r0 = r0.m2853getLevel0D9Ej5fM()
            androidx.compose.material3.MenuDefaults.TonalElevation = r0
            androidx.compose.material3.tokens.MenuTokens r0 = androidx.compose.material3.tokens.MenuTokens.INSTANCE
            float r0 = r0.m2997getContainerElevationD9Ej5fM()
            androidx.compose.material3.MenuDefaults.ShadowElevation = r0
            float r0 = androidx.compose.material3.MenuKt.access$getDropdownMenuItemHorizontalPadding$p()
            r1 = 0
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m675PaddingValuesYgX7TsA(r0, r1)
            androidx.compose.material3.MenuDefaults.DropdownMenuItemContentPadding = r0
            return
    }

    private MenuDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C198@9634L5:Menu.kt#uh7d8r"
            r1 = -1787427929(0xffffffff957603a7, float:-4.9682186E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.MenuDefaults.<get-containerColor> (Menu.kt:198)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.MenuTokens r5 = androidx.compose.material3.tokens.MenuTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final androidx.compose.material3.MenuItemColors getDefaultMenuItemColors$material3_release(androidx.compose.material3.ColorScheme r22) {
            r21 = this;
            r0 = r22
            androidx.compose.material3.MenuItemColors r1 = r22.getDefaultMenuItemColorsCached$material3_release()
            if (r1 != 0) goto L82
            androidx.compose.material3.MenuItemColors r1 = new androidx.compose.material3.MenuItemColors
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemLabelTextColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemLeadingIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemTrailingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemDisabledLabelTextColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r11 = r2.getListItemDisabledLabelTextOpacity()
            r15 = 14
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemDisabledLeadingIconColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r13 = r2.getListItemDisabledLeadingIconOpacity()
            r17 = 14
            r18 = 0
            r15 = 0
            r16 = 0
            long r11 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r11, r13, r14, r15, r16, r17, r18)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemDisabledTrailingIconColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r15 = r2.getListItemDisabledTrailingIconOpacity()
            r19 = 14
            r20 = 0
            r17 = 0
            r18 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r13, r15, r16, r17, r18, r19, r20)
            r15 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11, r13, r15)
            r0.setDefaultMenuItemColorsCached$material3_release(r1)
        L82:
            return r1
    }

    public final androidx.compose.foundation.layout.PaddingValues getDropdownMenuItemContentPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.MenuDefaults.DropdownMenuItemContentPadding
            return r0
    }

    /* renamed from: getShadowElevation-D9Ej5fM  reason: not valid java name */
    public final float m1907getShadowElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.MenuDefaults.ShadowElevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C194@9499L5:Menu.kt#uh7d8r"
            r1 = 218702739(0xd092393, float:4.2259205E-31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.MenuDefaults.<get-shape> (Menu.kt:194)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.MenuTokens r5 = androidx.compose.material3.tokens.MenuTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getTonalElevation-D9Ej5fM  reason: not valid java name */
    public final float m1908getTonalElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.MenuDefaults.TonalElevation
            return r0
    }

    public final androidx.compose.material3.MenuItemColors itemColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(itemColors)204@9833L11:Menu.kt#uh7d8r"
            r1 = 1326531516(0x4f1143bc, float:2.4371354E9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:204)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.MenuItemColors r5 = r3.getDefaultMenuItemColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: itemColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.MenuItemColors m1909itemColors5tl4gsc(long r19, long r21, long r23, long r25, long r27, long r29, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r18 = this;
            r0 = r31
            java.lang.String r1 = "C(itemColors)P(4:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.graphics.Color,2:c#ui.graphics.Color)229@11073L11:Menu.kt#uh7d8r"
            r2 = -1278543580(0xffffffffb3caf924, float:-9.4516764E-8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r33 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r19
        L18:
            r1 = r33 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r21
        L26:
            r1 = r33 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r23
        L34:
            r1 = r33 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L42
        L40:
            r12 = r25
        L42:
            r1 = r33 & 16
            if (r1 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L50
        L4e:
            r14 = r27
        L50:
            r1 = r33 & 32
            if (r1 == 0) goto L5d
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r16 = r3
            goto L5f
        L5d:
            r16 = r29
        L5f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L6d
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:229)"
            r4 = r32
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L6d:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r18
            androidx.compose.material3.MenuItemColors r5 = r2.getDefaultMenuItemColors$material3_release(r1)
            androidx.compose.material3.MenuItemColors r1 = r5.m1911copytNS2XkQ(r6, r8, r10, r12, r14, r16)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L87
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L87:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            return r1
    }
}
