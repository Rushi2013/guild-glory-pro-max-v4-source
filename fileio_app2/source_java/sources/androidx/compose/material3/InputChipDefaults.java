package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J^\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010$J\u0094\u0001\u0010#\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020\u001b2\b\b\u0002\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020\u001b2\b\b\u0002\u0010)\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020\u001b2\b\b\u0002\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020\u001b2\b\b\u0002\u0010-\u001a\u00020\u001b2\b\b\u0002\u0010.\u001a\u00020\u001b2\b\b\u0002\u0010/\u001a\u00020\u001b2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103JN\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00042\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u00042\b\b\u0002\u0010;\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006>"}, d2 = {"Landroidx/compose/material3/InputChipDefaults;", "", "()V", "AvatarSize", "Landroidx/compose/ui/unit/Dp;", "getAvatarSize-D9Ej5fM", "()F", "F", "Height", "getHeight-D9Ej5fM", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultInputChipColors", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultInputChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "inputChipBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "selected", "borderColor", "Landroidx/compose/ui/graphics/Color;", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "inputChipBorder-_7El2pE", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "inputChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "containerColor", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "inputChipColors-kwJvTHA", "(JJJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SelectableChipColors;", "inputChipElevation", "Landroidx/compose/material3/SelectableChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "inputChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InputChipDefaults {
    public static final int $stable = 0;
    private static final float AvatarSize = 0.0f;
    private static final float Height = 0.0f;
    public static final androidx.compose.material3.InputChipDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;

    static {
            androidx.compose.material3.InputChipDefaults r0 = new androidx.compose.material3.InputChipDefaults
            r0.<init>()
            androidx.compose.material3.InputChipDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.InputChipTokens r0 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r0 = r0.m2974getContainerHeightD9Ej5fM()
            androidx.compose.material3.InputChipDefaults.Height = r0
            androidx.compose.material3.tokens.InputChipTokens r0 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r0 = r0.m2976getLeadingIconSizeD9Ej5fM()
            androidx.compose.material3.InputChipDefaults.IconSize = r0
            androidx.compose.material3.tokens.InputChipTokens r0 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r0 = r0.m2972getAvatarSizeD9Ej5fM()
            androidx.compose.material3.InputChipDefaults.AvatarSize = r0
            return
    }

    private InputChipDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getAvatarSize-D9Ej5fM  reason: not valid java name */
    public final float m1841getAvatarSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.InputChipDefaults.AvatarSize
            return r0
    }

    public final androidx.compose.material3.SelectableChipColors getDefaultInputChipColors$material3_release(androidx.compose.material3.ColorScheme r32) {
            r31 = this;
            r0 = r32
            androidx.compose.material3.SelectableChipColors r1 = r32.getDefaultInputChipColorsCached$material3_release()
            if (r1 != 0) goto Lcf
            androidx.compose.material3.SelectableChipColors r1 = new androidx.compose.material3.SelectableChipColors
            r2 = r1
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r3.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.InputChipTokens r5 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getUnselectedLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.InputChipTokens r7 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getUnselectedLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.material3.tokens.InputChipTokens r9 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getUnselectedTrailingIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.ui.graphics.Color$Companion r11 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r11.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.InputChipTokens r13 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            r20 = 14
            r21 = 0
            r16 = 1052938076(0x3ec28f5c, float:0.38)
            r17 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            androidx.compose.material3.tokens.InputChipTokens r15 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getDisabledLeadingIconColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            r22 = 14
            r23 = 0
            r18 = 1052938076(0x3ec28f5c, float:0.38)
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.material3.tokens.InputChipTokens r17 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            r30 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getDisabledTrailingIconColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r23 = 14
            r24 = 0
            r19 = 1052938076(0x3ec28f5c, float:0.38)
            r22 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            androidx.compose.material3.tokens.InputChipTokens r1 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedContainerColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.InputChipTokens r1 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledSelectedContainerColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r27 = 14
            r28 = 0
            r23 = 1039516303(0x3df5c28f, float:0.12)
            r24 = 0
            r25 = 0
            r26 = 0
            long r21 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r21, r23, r24, r25, r26, r27, r28)
            androidx.compose.material3.tokens.InputChipTokens r1 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLabelTextColor()
            long r23 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.InputChipTokens r1 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedLeadingIconColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.InputChipTokens r1 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedTrailingIconColor()
            long r27 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r29 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29)
            r1 = r30
            r0.setDefaultInputChipColorsCached$material3_release(r1)
        Lcf:
            return r1
    }

    /* renamed from: getHeight-D9Ej5fM  reason: not valid java name */
    public final float m1842getHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.InputChipDefaults.Height
            return r0
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m1843getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.InputChipDefaults.IconSize
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1721@85639L5:Chip.kt#uh7d8r"
            r1 = 1052444143(0x3ebb05ef, float:0.36527964)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.InputChipDefaults.<get-shape> (Chip.kt:1721)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.InputChipTokens r5 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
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

    /* renamed from: inputChipBorder-_7El2pE  reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1844inputChipBorder_7El2pE(boolean r18, boolean r19, long r20, long r22, long r24, long r26, float r28, float r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r17 = this;
            r0 = r30
            r1 = r32
            java.lang.String r2 = "C(inputChipBorder)P(4,5,0:c#ui.graphics.Color,6:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,1:c#ui.unit.Dp,7:c#ui.unit.Dp)1700@84707L5,1703@84866L5:Chip.kt#uh7d8r"
            r3 = 2050575347(0x7a394bf3, float:2.4052884E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 4
            r4 = 6
            if (r2 == 0) goto L1c
            androidx.compose.material3.tokens.InputChipTokens r2 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedOutlineColor()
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
            if (r2 == 0) goto L48
            androidx.compose.material3.tokens.InputChipTokens r2 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledUnselectedOutlineColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r15 = 14
            r16 = 0
            r11 = 1039516303(0x3df5c28f, float:0.12)
            r12 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            goto L4a
        L48:
            r9 = r24
        L4a:
            r2 = r1 & 32
            if (r2 == 0) goto L55
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r2.m3875getTransparent0d7_KjU()
            goto L57
        L55:
            r11 = r26
        L57:
            r2 = r1 & 64
            if (r2 == 0) goto L62
            androidx.compose.material3.tokens.InputChipTokens r2 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r2 = r2.m2979getUnselectedOutlineWidthD9Ej5fM()
            goto L64
        L62:
            r2 = r28
        L64:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L6f
            androidx.compose.material3.tokens.InputChipTokens r1 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r1 = r1.m2977getSelectedOutlineWidthD9Ej5fM()
            goto L71
        L6f:
            r1 = r29
        L71:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L7f
            r4 = -1
            java.lang.String r13 = "androidx.compose.material3.InputChipDefaults.inputChipBorder (Chip.kt:1709)"
            r14 = r31
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r14, r4, r13)
        L7f:
            if (r18 == 0) goto L85
            if (r19 == 0) goto L8a
            r5 = r7
            goto L8a
        L85:
            if (r19 == 0) goto L89
            r5 = r11
            goto L8a
        L89:
            r5 = r9
        L8a:
            if (r19 == 0) goto L8d
            r2 = r1
        L8d:
            androidx.compose.foundation.BorderStroke r1 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r2, r5)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L9a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            return r1
    }

    public final androidx.compose.material3.SelectableChipColors inputChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(inputChipColors)1568@77247L11:Chip.kt#uh7d8r"
            r1 = -770375587(0xffffffffd215005d, float:-1.5998906E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1568)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.SelectableChipColors r5 = r3.getDefaultInputChipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: inputChipColors-kwJvTHA  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1845inputChipColorskwJvTHA(long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, androidx.compose.runtime.Composer r60, int r61, int r62, int r63) {
            r33 = this;
            r0 = r60
            r1 = r63
            java.lang.String r2 = "C(inputChipColors)P(0:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,12:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,4:c#ui.graphics.Color,9:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color)1605@79387L11:Chip.kt#uh7d8r"
            r3 = 1312840646(0x4e405bc6, float:8.0681E8)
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
            r11 = r4
            goto L36
        L34:
            r11 = r38
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r40
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r42
        L52:
            r2 = r1 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r44
        L61:
            r2 = r1 & 64
            if (r2 == 0) goto L6e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L70
        L6e:
            r19 = r46
        L70:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L7d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r21 = r4
            goto L7f
        L7d:
            r21 = r48
        L7f:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8c
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r23 = r4
            goto L8e
        L8c:
            r23 = r50
        L8e:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L9b
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r25 = r4
            goto L9d
        L9b:
            r25 = r52
        L9d:
            r2 = r1 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Laa
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r27 = r4
            goto Lac
        Laa:
            r27 = r54
        Lac:
            r2 = r1 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto Lb9
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r29 = r4
            goto Lbb
        Lb9:
            r29 = r56
        Lbb:
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto Lc8
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r31 = r1
            goto Lca
        Lc8:
            r31 = r58
        Lca:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Ld9
            java.lang.String r1 = "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1605)"
            r2 = r61
            r4 = r62
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r1)
        Ld9:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r33
            androidx.compose.material3.SelectableChipColors r6 = r2.getDefaultInputChipColors$material3_release(r1)
            androidx.compose.material3.SelectableChipColors r1 = r6.m2140copydaRQuJA(r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lf3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf3:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r60)
            return r1
    }

    /* renamed from: inputChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipElevation m1846inputChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(inputChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = 1745270109(0x6806b55d, float:2.5445707E24)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.InputChipTokens r0 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r0 = r0.m2973getContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L1d
            r5 = r4
            goto L1e
        L1d:
            r5 = r13
        L1e:
            r0 = r20 & 4
            if (r0 == 0) goto L24
            r6 = r4
            goto L25
        L24:
            r6 = r14
        L25:
            r0 = r20 & 8
            if (r0 == 0) goto L2b
            r7 = r4
            goto L2c
        L2b:
            r7 = r15
        L2c:
            r0 = r20 & 16
            if (r0 == 0) goto L38
            androidx.compose.material3.tokens.InputChipTokens r0 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            float r0 = r0.m2975getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L3a
        L38:
            r8 = r16
        L3a:
            r0 = r20 & 32
            if (r0 == 0) goto L40
            r9 = r4
            goto L42
        L40:
            r9 = r17
        L42:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L50
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.InputChipDefaults.inputChipElevation (Chip.kt:1672)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L50:
            androidx.compose.material3.SelectableChipElevation r0 = new androidx.compose.material3.SelectableChipElevation
            r10 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L60:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }
}
