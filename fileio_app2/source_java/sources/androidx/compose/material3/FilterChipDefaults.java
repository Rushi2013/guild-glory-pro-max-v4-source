package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0016J\u008a\u0001\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%JN\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010/J^\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00182\b\b\u0002\u00106\u001a\u00020\u00182\b\b\u0002\u00107\u001a\u00020\u00182\b\b\u0002\u00108\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0016J\u008a\u0001\u0010=\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010%JN\u0010?\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010/R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, d2 = {"Landroidx/compose/material3/FilterChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultElevatedFilterChipColors", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultElevatedFilterChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "defaultFilterChipColors", "getDefaultFilterChipColors$material3_release", "elevatedFilterChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "iconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "elevatedFilterChipColors-XqyqHi0", "(JJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SelectableChipColors;", "elevatedFilterChipElevation", "Landroidx/compose/material3/SelectableChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "elevatedFilterChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "filterChipBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "selected", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "filterChipBorder-_7El2pE", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "filterChipColors", "filterChipColors-XqyqHi0", "filterChipElevation", "filterChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FilterChipDefaults {
    public static final int $stable = 0;
    private static final float Height = 0.0f;
    public static final androidx.compose.material3.FilterChipDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;

    static {
            androidx.compose.material3.FilterChipDefaults r0 = new androidx.compose.material3.FilterChipDefaults
            r0.<init>()
            androidx.compose.material3.FilterChipDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2953getContainerHeightD9Ej5fM()
            androidx.compose.material3.FilterChipDefaults.Height = r0
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2969getIconSizeD9Ej5fM()
            androidx.compose.material3.FilterChipDefaults.IconSize = r0
            return
    }

    private FilterChipDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.SelectableChipColors elevatedFilterChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(elevatedFilterChipColors)1430@69720L11:Chip.kt#uh7d8r"
            r1 = 1082953289(0x408c8e49, float:4.392369)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1430)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.SelectableChipColors r5 = r3.getDefaultElevatedFilterChipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: elevatedFilterChipColors-XqyqHi0  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1788elevatedFilterChipColorsXqyqHi0(long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, androidx.compose.runtime.Composer r58, int r59, int r60, int r61) {
            r33 = this;
            r0 = r58
            r1 = r61
            java.lang.String r2 = "C(elevatedFilterChipColors)P(0:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,4:c#ui.graphics.Color,9:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color)1465@71739L11:Chip.kt#uh7d8r"
            r3 = -915841711(0xffffffffc9695d51, float:-955861.06)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r34
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r36
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L36
        L34:
            r13 = r38
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L44
        L42:
            r15 = r40
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L51
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L53
        L51:
            r17 = r42
        L53:
            r2 = r1 & 32
            if (r2 == 0) goto L60
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L62
        L60:
            r19 = r44
        L62:
            r2 = r1 & 64
            if (r2 == 0) goto L6f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r21 = r4
            goto L71
        L6f:
            r21 = r46
        L71:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L7e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r23 = r4
            goto L80
        L7e:
            r23 = r48
        L80:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r25 = r4
            goto L8f
        L8d:
            r25 = r50
        L8f:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L9c
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r27 = r4
            goto L9e
        L9c:
            r27 = r52
        L9e:
            r2 = r1 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Lab
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r29 = r4
            goto Lad
        Lab:
            r29 = r54
        Lad:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lba
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r31 = r1
            goto Lbc
        Lba:
            r31 = r56
        Lbc:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lcb
            java.lang.String r1 = "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1465)"
            r2 = r59
            r4 = r60
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r1)
        Lcb:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r33
            androidx.compose.material3.SelectableChipColors r6 = r2.getDefaultElevatedFilterChipColors$material3_release(r1)
            r11 = r13
            androidx.compose.material3.SelectableChipColors r1 = r6.m2140copydaRQuJA(r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Le6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r58)
            return r1
    }

    /* renamed from: elevatedFilterChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipElevation m1789elevatedFilterChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(elevatedFilterChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = 684803697(0x28d14671, float:2.323421E-14)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2955getElevatedContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2959getElevatedPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r13
        L24:
            r0 = r20 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2957getElevatedFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r0 = r20 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2958getElevatedHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r15
        L3e:
            r0 = r20 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2954getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L4c
        L4a:
            r8 = r16
        L4c:
            r0 = r20 & 32
            if (r0 == 0) goto L58
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2956getElevatedDisabledContainerElevationD9Ej5fM()
            r9 = r0
            goto L5a
        L58:
            r9 = r17
        L5a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L68
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipElevation (Chip.kt:1536)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L68:
            androidx.compose.material3.SelectableChipElevation r0 = new androidx.compose.material3.SelectableChipElevation
            r10 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    /* renamed from: filterChipBorder-_7El2pE  reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1790filterChipBorder_7El2pE(boolean r18, boolean r19, long r20, long r22, long r24, long r26, float r28, float r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r17 = this;
            r0 = r30
            r1 = r32
            java.lang.String r2 = "C(filterChipBorder)P(4,5,0:c#ui.graphics.Color,6:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,1:c#ui.unit.Dp,7:c#ui.unit.Dp)1406@68670L5,1409@68834L5:Chip.kt#uh7d8r"
            r3 = -1138342447(0xffffffffbc2645d1, float:-0.0101484815)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 4
            r4 = 6
            if (r2 == 0) goto L1c
            androidx.compose.material3.tokens.FilterChipTokens r2 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getFlatUnselectedOutlineColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            goto L1e
        L1c:
            r5 = r20
        L1e:
            r2 = r1 & 8
            if (r2 == 0) goto L29
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r2.m3875getTransparent0d7_KjU()
            goto L2b
        L29:
            r7 = r22
        L2b:
            r2 = r1 & 16
            if (r2 == 0) goto L4b
            androidx.compose.material3.tokens.FilterChipTokens r2 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getFlatDisabledUnselectedOutlineColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            androidx.compose.material3.tokens.FilterChipTokens r2 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r11 = r2.getFlatDisabledUnselectedOutlineOpacity()
            r15 = 14
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            goto L4d
        L4b:
            r9 = r24
        L4d:
            r2 = r1 & 32
            if (r2 == 0) goto L58
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r2.m3875getTransparent0d7_KjU()
            goto L5a
        L58:
            r11 = r26
        L5a:
            r2 = r1 & 64
            if (r2 == 0) goto L65
            androidx.compose.material3.tokens.FilterChipTokens r2 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r2 = r2.m2967getFlatUnselectedOutlineWidthD9Ej5fM()
            goto L67
        L65:
            r2 = r28
        L67:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L72
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r1 = r1.m2963getFlatSelectedOutlineWidthD9Ej5fM()
            goto L74
        L72:
            r1 = r29
        L74:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L82
            r4 = -1
            java.lang.String r13 = "androidx.compose.material3.FilterChipDefaults.filterChipBorder (Chip.kt:1415)"
            r14 = r31
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r14, r4, r13)
        L82:
            if (r18 == 0) goto L88
            if (r19 == 0) goto L8d
            r5 = r7
            goto L8d
        L88:
            if (r19 == 0) goto L8c
            r5 = r11
            goto L8d
        L8c:
            r5 = r9
        L8d:
            if (r19 == 0) goto L90
            r2 = r1
        L90:
            androidx.compose.foundation.BorderStroke r1 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r2, r5)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            return r1
    }

    public final androidx.compose.material3.SelectableChipColors filterChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(filterChipColors)1273@61089L11:Chip.kt#uh7d8r"
            r1 = -1743772077(0xffffffff98102653, float:-1.8630913E-24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1273)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.SelectableChipColors r5 = r3.getDefaultFilterChipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: filterChipColors-XqyqHi0  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1791filterChipColorsXqyqHi0(long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, androidx.compose.runtime.Composer r58, int r59, int r60, int r61) {
            r33 = this;
            r0 = r58
            r1 = r61
            java.lang.String r2 = "C(filterChipColors)P(0:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,4:c#ui.graphics.Color,9:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color)1308@63087L11:Chip.kt#uh7d8r"
            r3 = -1831479801(0xffffffff92d5d607, float:-1.3494952E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r34
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r36
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L36
        L34:
            r13 = r38
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L44
        L42:
            r15 = r40
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L51
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L53
        L51:
            r17 = r42
        L53:
            r2 = r1 & 32
            if (r2 == 0) goto L60
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L62
        L60:
            r19 = r44
        L62:
            r2 = r1 & 64
            if (r2 == 0) goto L6f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r21 = r4
            goto L71
        L6f:
            r21 = r46
        L71:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L7e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r23 = r4
            goto L80
        L7e:
            r23 = r48
        L80:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r25 = r4
            goto L8f
        L8d:
            r25 = r50
        L8f:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L9c
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r27 = r4
            goto L9e
        L9c:
            r27 = r52
        L9e:
            r2 = r1 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Lab
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r29 = r4
            goto Lad
        Lab:
            r29 = r54
        Lad:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lba
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r31 = r1
            goto Lbc
        Lba:
            r31 = r56
        Lbc:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lcb
            java.lang.String r1 = "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1308)"
            r2 = r59
            r4 = r60
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r1)
        Lcb:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r33
            androidx.compose.material3.SelectableChipColors r6 = r2.getDefaultFilterChipColors$material3_release(r1)
            r11 = r13
            androidx.compose.material3.SelectableChipColors r1 = r6.m2140copydaRQuJA(r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Le6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r58)
            return r1
    }

    /* renamed from: filterChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipElevation m1792filterChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(filterChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = -757972185(0xffffffffd2d24327, float:-4.5153488E11)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2960getFlatContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2964getFlatSelectedPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r13
        L24:
            r0 = r20 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2961getFlatSelectedFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r0 = r20 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2962getFlatSelectedHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r15
        L3e:
            r0 = r20 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.FilterChipTokens r0 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r0 = r0.m2954getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L4c
        L4a:
            r8 = r16
        L4c:
            r0 = r20 & 32
            if (r0 == 0) goto L52
            r9 = r4
            goto L54
        L52:
            r9 = r17
        L54:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L62
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.FilterChipDefaults.filterChipElevation (Chip.kt:1378)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L62:
            androidx.compose.material3.SelectableChipElevation r0 = new androidx.compose.material3.SelectableChipElevation
            r10 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L72
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L72:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    public final androidx.compose.material3.SelectableChipColors getDefaultElevatedFilterChipColors$material3_release(androidx.compose.material3.ColorScheme r32) {
            r31 = this;
            r0 = r32
            androidx.compose.material3.SelectableChipColors r1 = r32.getDefaultElevatedFilterChipColorsCached$material3_release()
            if (r1 != 0) goto Lf4
            androidx.compose.material3.SelectableChipColors r1 = new androidx.compose.material3.SelectableChipColors
            r2 = r1
            androidx.compose.material3.tokens.FilterChipTokens r3 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getElevatedUnselectedContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.FilterChipTokens r5 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getUnselectedLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.FilterChipTokens r7 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getUnselectedLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.material3.tokens.FilterChipTokens r9 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getUnselectedLeadingIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.material3.tokens.FilterChipTokens r11 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getElevatedDisabledContainerColor()
            long r12 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r11)
            androidx.compose.material3.tokens.FilterChipTokens r11 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r14 = r11.getElevatedDisabledContainerOpacity()
            r18 = 14
            r19 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            long r11 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r12, r14, r15, r16, r17, r18, r19)
            androidx.compose.material3.tokens.FilterChipTokens r13 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.FilterChipTokens r13 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r16 = r13.getDisabledLabelTextOpacity()
            r20 = 14
            r21 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            androidx.compose.material3.tokens.FilterChipTokens r15 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getDisabledLeadingIconColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.FilterChipTokens r15 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r18 = r15.getDisabledLeadingIconOpacity()
            r22 = 14
            r23 = 0
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.material3.tokens.FilterChipTokens r17 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            r30 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getDisabledLeadingIconColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r19 = r1.getDisabledLeadingIconOpacity()
            r23 = 14
            r24 = 0
            r22 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getElevatedSelectedContainerColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getElevatedDisabledContainerColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r23 = r1.getElevatedDisabledContainerOpacity()
            r27 = 14
            r28 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            long r21 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r21, r23, r24, r25, r26, r27, r28)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLabelTextColor()
            long r23 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLeadingIconColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLeadingIconColor()
            long r27 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r29 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29)
            r1 = r30
            r0.setDefaultElevatedFilterChipColorsCached$material3_release(r1)
        Lf4:
            return r1
    }

    public final androidx.compose.material3.SelectableChipColors getDefaultFilterChipColors$material3_release(androidx.compose.material3.ColorScheme r32) {
            r31 = this;
            r0 = r32
            androidx.compose.material3.SelectableChipColors r1 = r32.getDefaultFilterChipColorsCached$material3_release()
            if (r1 != 0) goto Ldb
            androidx.compose.material3.SelectableChipColors r1 = new androidx.compose.material3.SelectableChipColors
            r2 = r1
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r3.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.FilterChipTokens r5 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getUnselectedLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.FilterChipTokens r7 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getUnselectedLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.material3.tokens.FilterChipTokens r9 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getUnselectedLeadingIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.ui.graphics.Color$Companion r11 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r11.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.FilterChipTokens r13 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.FilterChipTokens r13 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r16 = r13.getDisabledLabelTextOpacity()
            r20 = 14
            r21 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            androidx.compose.material3.tokens.FilterChipTokens r15 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getDisabledLeadingIconColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.FilterChipTokens r15 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r18 = r15.getDisabledLeadingIconOpacity()
            r22 = 14
            r23 = 0
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.material3.tokens.FilterChipTokens r17 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            r30 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getDisabledLeadingIconColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r19 = r1.getDisabledLeadingIconOpacity()
            r23 = 14
            r24 = 0
            r22 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatSelectedContainerColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatDisabledSelectedContainerColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            float r23 = r1.getFlatDisabledSelectedContainerOpacity()
            r27 = 14
            r28 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            long r21 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r21, r23, r24, r25, r26, r27, r28)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLabelTextColor()
            long r23 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLeadingIconColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.FilterChipTokens r1 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLeadingIconColor()
            long r27 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r29 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29)
            r1 = r30
            r0.setDefaultFilterChipColorsCached$material3_release(r1)
        Ldb:
            return r1
    }

    /* renamed from: getHeight-D9Ej5fM  reason: not valid java name */
    public final float m1793getHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.FilterChipDefaults.Height
            return r0
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m1794getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.FilterChipDefaults.IconSize
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1547@76563L5:Chip.kt#uh7d8r"
            r1 = -1598643637(0xffffffffa0b6a24b, float:-3.0939396E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FilterChipDefaults.<get-shape> (Chip.kt:1547)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FilterChipTokens r5 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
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
}
