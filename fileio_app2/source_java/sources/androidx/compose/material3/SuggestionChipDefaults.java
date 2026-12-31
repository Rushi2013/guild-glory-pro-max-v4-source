package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0014JN\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJN\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J0\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.J8\u0010(\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0014JN\u00104\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010\u001dJN\u00106\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b7\u0010'R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, d2 = {"Landroidx/compose/material3/SuggestionChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultElevatedSuggestionChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultElevatedSuggestionChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "elevatedSuggestionChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "iconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledIconContentColor", "elevatedSuggestionChipColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipColors;", "elevatedSuggestionChipElevation", "Landroidx/compose/material3/ChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "elevatedSuggestionChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "suggestionChipBorder", "Landroidx/compose/material3/ChipBorder;", "borderColor", "disabledBorderColor", "borderWidth", "suggestionChipBorder-d_3_b6Q", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "suggestionChipBorder-h1eT-Ww", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "suggestionChipColors", "suggestionChipColors-5tl4gsc", "suggestionChipElevation", "suggestionChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SuggestionChipDefaults {
    public static final int $stable = 0;
    private static final float Height = 0.0f;
    public static final androidx.compose.material3.SuggestionChipDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;

    static {
            androidx.compose.material3.SuggestionChipDefaults r0 = new androidx.compose.material3.SuggestionChipDefaults
            r0.<init>()
            androidx.compose.material3.SuggestionChipDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3186getContainerHeightD9Ej5fM()
            androidx.compose.material3.SuggestionChipDefaults.Height = r0
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3195getLeadingIconSizeD9Ej5fM()
            androidx.compose.material3.SuggestionChipDefaults.IconSize = r0
            return
    }

    private SuggestionChipDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.ChipColors elevatedSuggestionChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(elevatedSuggestionChipColors)1857@91554L11:Chip.kt#uh7d8r"
            r1 = 1671233087(0x639cfe3f, float:5.792025E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1857)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ChipColors r5 = r3.getDefaultElevatedSuggestionChipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: elevatedSuggestionChipColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.ChipColors m2215elevatedSuggestionChipColors5tl4gsc(long r23, long r25, long r27, long r29, long r31, long r33, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r22 = this;
            r0 = r35
            java.lang.String r1 = "C(elevatedSuggestionChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color)1879@92652L11:Chip.kt#uh7d8r"
            r2 = 1269423125(0x4ba9dc15, float:2.226385E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r37 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r23
        L18:
            r1 = r37 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r25
        L26:
            r1 = r37 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r27
        L34:
            r1 = r37 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L42
        L40:
            r14 = r29
        L42:
            r1 = r37 & 16
            if (r1 == 0) goto L4f
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r16 = r3
            goto L51
        L4f:
            r16 = r31
        L51:
            r1 = r37 & 32
            if (r1 == 0) goto L5e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r18 = r3
            goto L60
        L5e:
            r18 = r33
        L60:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L6e
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1879)"
            r4 = r36
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L6e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r22
            androidx.compose.material3.ChipColors r5 = r2.getDefaultElevatedSuggestionChipColors$material3_release(r1)
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r12 = r1.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r20 = r1.m3876getUnspecified0d7_KjU()
            androidx.compose.material3.ChipColors r1 = r5.m1535copyFD3wquc(r6, r8, r10, r12, r14, r16, r18, r20)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L94:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            return r1
    }

    /* renamed from: elevatedSuggestionChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m2216elevatedSuggestionChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(elevatedSuggestionChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = 1118088467(0x42a4ad13, float:82.338036)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3188getElevatedContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3192getElevatedPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r13
        L24:
            r0 = r20 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3190getElevatedFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r0 = r20 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3191getElevatedHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r15
        L3e:
            r0 = r20 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3187getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L4c
        L4a:
            r8 = r16
        L4c:
            r0 = r20 & 32
            if (r0 == 0) goto L58
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3189getElevatedDisabledContainerElevationD9Ej5fM()
            r9 = r0
            goto L5a
        L58:
            r9 = r17
        L5a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L68
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipElevation (Chip.kt:1932)"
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

    public final androidx.compose.material3.ChipColors getDefaultElevatedSuggestionChipColors$material3_release(androidx.compose.material3.ColorScheme r25) {
            r24 = this;
            r0 = r25
            androidx.compose.material3.ChipColors r1 = r25.getDefaultElevatedSuggestionChipColorsCached$material3_release()
            if (r1 != 0) goto L92
            androidx.compose.material3.ChipColors r1 = new androidx.compose.material3.ChipColors
            r2 = r1
            androidx.compose.material3.tokens.SuggestionChipTokens r3 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getElevatedContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.SuggestionChipTokens r5 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.SuggestionChipTokens r7 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r9.m3876getUnspecified0d7_KjU()
            androidx.compose.material3.tokens.SuggestionChipTokens r11 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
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
            androidx.compose.material3.tokens.SuggestionChipTokens r13 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.SuggestionChipTokens r13 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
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
            androidx.compose.ui.graphics.Color$Companion r17 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r17.m3876getUnspecified0d7_KjU()
            r19 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19)
            r0.setDefaultElevatedSuggestionChipColorsCached$material3_release(r1)
        L92:
            return r1
    }

    /* renamed from: getHeight-D9Ej5fM  reason: not valid java name */
    public final float m2217getHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SuggestionChipDefaults.Height
            return r0
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m2218getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SuggestionChipDefaults.IconSize
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1943@96240L5:Chip.kt#uh7d8r"
            r1 = 641188183(0x2637c157, float:6.3752904E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SuggestionChipDefaults.<get-shape> (Chip.kt:1943)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SuggestionChipTokens r5 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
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

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the suggestChipBorder functions instead", replaceWith = @kotlin.ReplaceWith(expression = "suggestionChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    /* renamed from: suggestionChipBorder-d_3_b6Q  reason: not valid java name */
    public final androidx.compose.material3.ChipBorder m2219suggestionChipBorderd_3_b6Q(long r18, long r20, float r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r17 = this;
            r0 = r23
            java.lang.String r1 = "C(suggestionChipBorder)P(0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1838@90873L5,1840@90975L5:Chip.kt#uh7d8r"
            r2 = 439283919(0x1a2ef0cf, float:3.617688E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r25 & 1
            r3 = 6
            if (r1 == 0) goto L1b
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatOutlineColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            r7 = r4
            goto L1d
        L1b:
            r7 = r18
        L1d:
            r1 = r25 & 2
            if (r1 == 0) goto L3e
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatDisabledOutlineColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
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
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r1 = r1.m3194getFlatOutlineWidthD9Ej5fM()
            r11 = r1
            goto L4e
        L4c:
            r11 = r22
        L4e:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5c
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1845)"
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

    /* renamed from: suggestionChipBorder-h1eT-Ww  reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m2220suggestionChipBorderh1eTWw(boolean r15, long r16, long r18, float r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            r14 = this;
            r0 = r21
            java.lang.String r1 = "C(suggestionChipBorder)P(3,0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1812@89713L5,1814@89815L5:Chip.kt#uh7d8r"
            r2 = -637354809(0xffffffffda02bcc7, float:-9.199827E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r23 & 2
            r3 = 6
            if (r1 == 0) goto L1a
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatOutlineColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            goto L1c
        L1a:
            r4 = r16
        L1c:
            r1 = r23 & 4
            if (r1 == 0) goto L3b
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getFlatDisabledOutlineColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r3)
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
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
            androidx.compose.material3.tokens.SuggestionChipTokens r1 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r1 = r1.m3194getFlatOutlineWidthD9Ej5fM()
            goto L4a
        L48:
            r1 = r20
        L4a:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L58
            r3 = -1
            java.lang.String r8 = "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1818)"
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

    public final androidx.compose.material3.ChipColors suggestionChipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(suggestionChipColors)1739@86258L11:Chip.kt#uh7d8r"
            r1 = 1918570697(0x725b10c9, float:4.3390406E30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1739)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ChipColors r5 = androidx.compose.material3.ChipKt.getDefaultSuggestionChipColors(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: suggestionChipColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.ChipColors m2221suggestionChipColors5tl4gsc(long r23, long r25, long r27, long r29, long r31, long r33, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r22 = this;
            r0 = r35
            java.lang.String r1 = "C(suggestionChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color)1761@87335L11:Chip.kt#uh7d8r"
            r2 = 1882647883(0x7036ed4b, float:2.2645257E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r37 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r23
        L18:
            r1 = r37 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r25
        L26:
            r1 = r37 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r27
        L34:
            r1 = r37 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L42
        L40:
            r14 = r29
        L42:
            r1 = r37 & 16
            if (r1 == 0) goto L4f
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r16 = r3
            goto L51
        L4f:
            r16 = r31
        L51:
            r1 = r37 & 32
            if (r1 == 0) goto L5e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r18 = r3
            goto L60
        L5e:
            r18 = r33
        L60:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L6e
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1761)"
            r4 = r36
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L6e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            androidx.compose.material3.ChipColors r5 = androidx.compose.material3.ChipKt.getDefaultSuggestionChipColors(r1)
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r12 = r1.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r20 = r1.m3876getUnspecified0d7_KjU()
            androidx.compose.material3.ChipColors r1 = r5.m1535copyFD3wquc(r6, r8, r10, r12, r14, r16, r18, r20)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L92:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            return r1
    }

    /* renamed from: suggestionChipElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m2222suggestionChipElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(suggestionChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r"
            r1 = 1929994057(0x73095f49, float:1.0883748E31)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3193getFlatContainerElevationD9Ej5fM()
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
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r0 = r0.m3187getDraggedContainerElevationD9Ej5fM()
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
            java.lang.String r3 = "androidx.compose.material3.SuggestionChipDefaults.suggestionChipElevation (Chip.kt:1792)"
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
}
