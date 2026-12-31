package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010#Jb\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-JN\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010#Jb\u00108\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010-JN\u0010:\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b;\u00107R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, d2 = {"Landroidx/compose/material3/AssistChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultAssistChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultAssistChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "defaultElevatedAssistChipColors", "getDefaultElevatedAssistChipColors$material3_release", "assistChipBorder", "Landroidx/compose/material3/ChipBorder;", "borderColor", "Landroidx/compose/ui/graphics/Color;", "disabledBorderColor", "borderWidth", "assistChipBorder-d_3_b6Q", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "assistChipBorder-h1eT-Ww", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "assistChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "containerColor", "labelColor", "leadingIconContentColor", "trailingIconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconContentColor", "disabledTrailingIconContentColor", "assistChipColors-oq7We08", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipColors;", "assistChipElevation", "Landroidx/compose/material3/ChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "assistChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "elevatedAssistChipColors", "elevatedAssistChipColors-oq7We08", "elevatedAssistChipElevation", "elevatedAssistChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AssistChipDefaults {
    public static final int $stable = 0;
    private static final float Height = 0.0f;
    public static final androidx.compose.material3.AssistChipDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;

    static {
            androidx.compose.material3.AssistChipDefaults r0 = new androidx.compose.material3.AssistChipDefaults
            r0.<init>()
            androidx.compose.material3.AssistChipDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2684getContainerHeightD9Ej5fM()
            androidx.compose.material3.AssistChipDefaults.Height = r0
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2693getIconSizeD9Ej5fM()
            androidx.compose.material3.AssistChipDefaults.IconSize = r0
            return
    }

    private AssistChipDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the assistChipBorder function that returns BorderStroke instead", replaceWith = @kotlin.ReplaceWith(expression = "assistChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    /* renamed from: assistChipBorder-d_3_b6Q  reason: not valid java name */
    public final androidx.compose.material3.ChipBorder m1460assistChipBorderd_3_b6Q(long r18, long r20, float r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r17 = this;
            r0 = r23
            java.lang.String r1 = "C(assistChipBorder)P(0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1145@54691L5,1147@54789L5:Chip.kt#uh7d8r"
            r2 = 382372847(0x16ca8bef, float:3.272317E-25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r25 & 1
            r3 = 6
            if (r1 == 0) goto L1b
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatOutlineColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r7 = r4
            goto L1d
        L1b:
            r7 = r18
        L1d:
            r1 = r25 & 2
            if (r1 == 0) goto L3e
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatDisabledOutlineColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r11 = r1.getFlatDisabledOutlineOpacity()
            r15 = 14
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            long r3 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r9 = r3
            goto L40
        L3e:
            r9 = r20
        L40:
            r1 = r25 & 4
            if (r1 == 0) goto L4c
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r1 = r1.m2692getFlatOutlineWidthD9Ej5fM()
            r11 = r1
            goto L4e
        L4c:
            r11 = r22
        L4e:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5c
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1152)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L5c:
            androidx.compose.material3.ChipBorder r1 = new androidx.compose.material3.ChipBorder
            r12 = 0
            r6 = r1
            r6.<init>(r7, r9, r11, r12)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L6c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    /* renamed from: assistChipBorder-h1eT-Ww  reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1461assistChipBorderh1eTWw(boolean r15, long r16, long r18, float r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            r14 = this;
            r0 = r21
            java.lang.String r1 = "C(assistChipBorder)P(3,0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1118@53518L5,1120@53616L5:Chip.kt#uh7d8r"
            r2 = -1458649561(0xffffffffa90ec627, float:-3.1702204E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r23 & 2
            r3 = 6
            if (r1 == 0) goto L1a
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatOutlineColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            goto L1c
        L1a:
            r4 = r16
        L1c:
            r1 = r23 & 4
            if (r1 == 0) goto L3b
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatDisabledOutlineColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r8 = r1.getFlatDisabledOutlineOpacity()
            r12 = 14
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r6, r8, r9, r10, r11, r12, r13)
            goto L3d
        L3b:
            r6 = r18
        L3d:
            r1 = r23 & 8
            if (r1 == 0) goto L48
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r1 = r1.m2692getFlatOutlineWidthD9Ej5fM()
            goto L4a
        L48:
            r1 = r20
        L4a:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L58
            r3 = -1
            java.lang.String r8 = "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1124)"
            r9 = r22
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r3, r8)
        L58:
            if (r15 == 0) goto L5b
            goto L5c
        L5b:
            r4 = r6
        L5c:
            androidx.compose.foundation.BorderStroke r1 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r1, r4)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            return r1
    }

    public final androidx.compose.material3.ChipColors assistChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(assistChipColors)1019@48412L11:Chip.kt#uh7d8r"
            r1 = 1961061417(0x74e36c29, float:1.4414613E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:1019)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ChipColors r5 = r3.getDefaultAssistChipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: assistChipColors-oq7We08  reason: not valid java name */
    public final androidx.compose.material3.ChipColors m1462assistChipColorsoq7We08(long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, androidx.compose.runtime.Composer r40, int r41, int r42) {
            r23 = this;
            r0 = r40
            r1 = r42
            java.lang.String r2 = "C(assistChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color)1045@49833L11:Chip.kt#uh7d8r"
            r3 = -391745725(0xffffffffe8a66f43, float:-6.287722E24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r24
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r26
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r28
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r30
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r32
        L52:
            r2 = r1 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r34
        L61:
            r2 = r1 & 64
            if (r2 == 0) goto L6e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L70
        L6e:
            r19 = r36
        L70:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L7d
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r21 = r1
            goto L7f
        L7d:
            r21 = r38
        L7f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L8d
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:1045)"
            r4 = r41
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r1, r2)
        L8d:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r23
            androidx.compose.material3.ChipColors r6 = r2.getDefaultAssistChipColors$material3_release(r1)
            androidx.compose.material3.ChipColors r1 = r6.m1535copyFD3wquc(r7, r9, r11, r13, r15, r17, r19, r21)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto La7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La7:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r40)
            return r1
    }

    /* renamed from: assistChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m1463assistChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(assistChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = 245366099(0xe9ffd53, float:3.944047E-30)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2691getFlatContainerElevationD9Ej5fM()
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
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2685getDraggedContainerElevationD9Ej5fM()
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
            java.lang.String r3 = "androidx.compose.material3.AssistChipDefaults.assistChipElevation (Chip.kt:1098)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L50:
            androidx.compose.material3.ChipElevation r0 = new androidx.compose.material3.ChipElevation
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

    public final androidx.compose.material3.ChipColors elevatedAssistChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(elevatedAssistChipColors)1163@55344L11:Chip.kt#uh7d8r"
            r1 = 655175583(0x270d2f9f, float:1.9593496E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1163)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ChipColors r5 = r3.getDefaultElevatedAssistChipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: elevatedAssistChipColors-oq7We08  reason: not valid java name */
    public final androidx.compose.material3.ChipColors m1464elevatedAssistChipColorsoq7We08(long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, androidx.compose.runtime.Composer r40, int r41, int r42) {
            r23 = this;
            r0 = r40
            r1 = r42
            java.lang.String r2 = "C(elevatedAssistChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color)1189@56785L11:Chip.kt#uh7d8r"
            r3 = -535762675(0xffffffffe010e90d, float:-4.1767566E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r24
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r26
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r28
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r30
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r32
        L52:
            r2 = r1 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r34
        L61:
            r2 = r1 & 64
            if (r2 == 0) goto L6e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L70
        L6e:
            r19 = r36
        L70:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L7d
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r21 = r1
            goto L7f
        L7d:
            r21 = r38
        L7f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L8d
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1189)"
            r4 = r41
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r1, r2)
        L8d:
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.material3.MaterialTheme r2 = androidx.compose.material3.MaterialTheme.INSTANCE
            r3 = 6
            androidx.compose.material3.ColorScheme r2 = r2.getColorScheme(r0, r3)
            androidx.compose.material3.ChipColors r6 = r1.getDefaultElevatedSuggestionChipColors$material3_release(r2)
            androidx.compose.material3.ChipColors r1 = r6.m1535copyFD3wquc(r7, r9, r11, r13, r15, r17, r19, r21)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La7:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r40)
            return r1
    }

    /* renamed from: elevatedAssistChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m1465elevatedAssistChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(elevatedAssistChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = 1457698077(0x56e2b51d, float:1.2463375E14)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2686getElevatedContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2690getElevatedPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r13
        L24:
            r0 = r20 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2688getElevatedFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r0 = r20 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2689getElevatedHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r15
        L3e:
            r0 = r20 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2685getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L4c
        L4a:
            r8 = r16
        L4c:
            r0 = r20 & 32
            if (r0 == 0) goto L58
            androidx.compose.material3.tokens.AssistChipTokens r0 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r0 = r0.m2687getElevatedDisabledContainerElevationD9Ej5fM()
            r9 = r0
            goto L5a
        L58:
            r9 = r17
        L5a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L68
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipElevation (Chip.kt:1244)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L68:
            androidx.compose.material3.ChipElevation r0 = new androidx.compose.material3.ChipElevation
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

    public final androidx.compose.material3.ChipColors getDefaultAssistChipColors$material3_release(androidx.compose.material3.ColorScheme r30) {
            r29 = this;
            r0 = r30
            androidx.compose.material3.ChipColors r1 = r30.getDefaultAssistChipColorsCached$material3_release()
            if (r1 != 0) goto L99
            androidx.compose.material3.ChipColors r1 = new androidx.compose.material3.ChipColors
            r2 = r1
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r3.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.AssistChipTokens r5 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.AssistChipTokens r7 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.material3.tokens.AssistChipTokens r9 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.ui.graphics.Color$Companion r11 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r11.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.AssistChipTokens r13 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.AssistChipTokens r13 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r16 = r13.getDisabledLabelTextOpacity()
            r20 = 14
            r21 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            androidx.compose.material3.tokens.AssistChipTokens r15 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getDisabledIconColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.AssistChipTokens r15 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r18 = r15.getDisabledIconOpacity()
            r22 = 14
            r23 = 0
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.material3.tokens.AssistChipTokens r17 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            r20 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getDisabledIconColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r23 = r1.getDisabledIconOpacity()
            r27 = 14
            r28 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r21, r23, r24, r25, r26, r27, r28)
            r19 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19)
            r1 = r20
            r0.setDefaultAssistChipColorsCached$material3_release(r1)
        L99:
            return r1
    }

    public final androidx.compose.material3.ChipColors getDefaultElevatedAssistChipColors$material3_release(androidx.compose.material3.ColorScheme r30) {
            r29 = this;
            r0 = r30
            androidx.compose.material3.ChipColors r1 = r30.getDefaultElevatedAssistChipColorsCached$material3_release()
            if (r1 != 0) goto Lb2
            androidx.compose.material3.ChipColors r1 = new androidx.compose.material3.ChipColors
            r2 = r1
            androidx.compose.material3.tokens.AssistChipTokens r3 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getElevatedContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.AssistChipTokens r5 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.AssistChipTokens r7 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.material3.tokens.AssistChipTokens r9 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.material3.tokens.AssistChipTokens r11 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getElevatedDisabledContainerColor()
            long r12 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r11)
            androidx.compose.material3.tokens.AssistChipTokens r11 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r14 = r11.getElevatedDisabledContainerOpacity()
            r18 = 14
            r19 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            long r11 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r12, r14, r15, r16, r17, r18, r19)
            androidx.compose.material3.tokens.AssistChipTokens r13 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.AssistChipTokens r13 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r16 = r13.getDisabledLabelTextOpacity()
            r20 = 14
            r21 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            androidx.compose.material3.tokens.AssistChipTokens r15 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getDisabledIconColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.AssistChipTokens r15 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r18 = r15.getDisabledIconOpacity()
            r22 = 14
            r23 = 0
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.material3.tokens.AssistChipTokens r17 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            r20 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getDisabledIconColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.AssistChipTokens r1 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            float r23 = r1.getDisabledIconOpacity()
            r27 = 14
            r28 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r21, r23, r24, r25, r26, r27, r28)
            r19 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19)
            r1 = r20
            r0.setDefaultElevatedAssistChipColorsCached$material3_release(r1)
        Lb2:
            return r1
    }

    /* renamed from: getHeight-D9Ej5fM  reason: not valid java name */
    public final float m1466getHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.AssistChipDefaults.Height
            return r0
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m1467getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.AssistChipDefaults.IconSize
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1255@60496L5:Chip.kt#uh7d8r"
            r1 = 1988153916(0x7680d23c, float:1.3064025E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.AssistChipDefaults.<get-shape> (Chip.kt:1255)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.AssistChipTokens r5 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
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
