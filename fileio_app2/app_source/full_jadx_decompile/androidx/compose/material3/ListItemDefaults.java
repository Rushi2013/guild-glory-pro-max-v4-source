package androidx.compose.material3;
/* compiled from: ListItem.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jl\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/ListItemDefaults;", "", "()V", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM", "()F", "F", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "contentColor", "getContentColor", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/ListItemColors;", "headlineColor", "leadingIconColor", "overlineColor", "supportingColor", "trailingIconColor", "disabledHeadlineColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "colors-J08w3-E", "(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ListItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ListItemDefaults {
    public static final int $stable = 0;
    private static final float Elevation = 0.0f;
    public static final androidx.compose.material3.ListItemDefaults INSTANCE = null;

    static {
            androidx.compose.material3.ListItemDefaults r0 = new androidx.compose.material3.ListItemDefaults
            r0.<init>()
            androidx.compose.material3.ListItemDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.ListTokens r0 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r0 = r0.m2982getListItemContainerElevationD9Ej5fM()
            androidx.compose.material3.ListItemDefaults.Elevation = r0
            return
    }

    private ListItemDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: colors-J08w3-E  reason: not valid java name */
    public final androidx.compose.material3.ListItemColors m1873colorsJ08w3E(long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, androidx.compose.runtime.Composer r46, int r47, int r48) {
            r27 = this;
            r0 = r46
            r1 = r48
            java.lang.String r2 = "C(colors)P(0:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,8:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)563@22671L5,564@22743L5,565@22820L5,566@22891L5,567@22970L5,568@23049L5,570@23149L5,574@23342L5,578@23539L5:ListItem.kt#uh7d8r"
            r3 = -352515689(0xffffffffeafd0997, float:-1.5295176E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            r4 = 6
            if (r2 == 0) goto L1d
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r8 = r5
            goto L1f
        L1d:
            r8 = r28
        L1f:
            r2 = r1 & 2
            if (r2 == 0) goto L2f
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r10 = r5
            goto L31
        L2f:
            r10 = r30
        L31:
            r2 = r1 & 4
            if (r2 == 0) goto L41
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemLeadingIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r12 = r5
            goto L43
        L41:
            r12 = r32
        L43:
            r2 = r1 & 8
            if (r2 == 0) goto L53
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemOverlineColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r14 = r5
            goto L55
        L53:
            r14 = r34
        L55:
            r2 = r1 & 16
            if (r2 == 0) goto L66
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemSupportingTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r16 = r5
            goto L68
        L66:
            r16 = r36
        L68:
            r2 = r1 & 32
            if (r2 == 0) goto L79
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemTrailingIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r18 = r5
            goto L7b
        L79:
            r18 = r38
        L7b:
            r2 = r1 & 64
            if (r2 == 0) goto Lae
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemDisabledLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r2 = r2.getListItemDisabledLabelTextOpacity()
            r7 = 14
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r28 = r5
            r30 = r2
            r31 = r21
            r32 = r22
            r33 = r23
            r34 = r7
            r35 = r20
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r28, r30, r31, r32, r33, r34, r35)
            r20 = r5
            goto Lb0
        Lae:
            r20 = r40
        Lb0:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto Le3
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getListItemDisabledLeadingIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            androidx.compose.material3.tokens.ListTokens r2 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r2 = r2.getListItemDisabledLeadingIconOpacity()
            r7 = 14
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r28 = r5
            r30 = r2
            r31 = r23
            r32 = r24
            r33 = r25
            r34 = r7
            r35 = r22
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r28, r30, r31, r32, r33, r34, r35)
            r22 = r5
            goto Le5
        Le3:
            r22 = r42
        Le5:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L116
            androidx.compose.material3.tokens.ListTokens r1 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getListItemDisabledTrailingIconColor()
            long r1 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r4)
            androidx.compose.material3.tokens.ListTokens r4 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r4 = r4.getListItemDisabledTrailingIconOpacity()
            r5 = 14
            r6 = 0
            r7 = 0
            r24 = 0
            r25 = 0
            r28 = r1
            r30 = r4
            r31 = r7
            r32 = r24
            r33 = r25
            r34 = r5
            r35 = r6
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r28, r30, r31, r32, r33, r34, r35)
            r24 = r1
            goto L118
        L116:
            r24 = r44
        L118:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L126
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.ListItemDefaults.colors (ListItem.kt:582)"
            r4 = r47
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r1, r2)
        L126:
            androidx.compose.material3.ListItemColors r1 = new androidx.compose.material3.ListItemColors
            r7 = r1
            r26 = 0
            r7.<init>(r8, r10, r12, r14, r16, r18, r20, r22, r24, r26)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L137
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L137:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r46)
            return r1
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C539@21445L5:ListItem.kt#uh7d8r"
            r1 = -1253579929(0xffffffffb547e367, float:-7.446419E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ListItemDefaults.<get-containerColor> (ListItem.kt:539)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ListTokens r5 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getListItemContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getContentColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C543@21606L5:ListItem.kt#uh7d8r"
            r1 = 1076068327(0x40237fe7, float:2.5546815)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ListItemDefaults.<get-contentColor> (ListItem.kt:543)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ListTokens r5 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getListItemLabelTextColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m1874getElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ListItemDefaults.Elevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C535@21280L5:ListItem.kt#uh7d8r"
            r1 = -496871597(0xffffffffe2625753, float:-1.0438141E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ListItemDefaults.<get-shape> (ListItem.kt:535)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ListTokens r5 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getListItemContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
