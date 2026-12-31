package androidx.compose.material3;
/* compiled from: Switch.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000eJ²\u0001\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u00020\t*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/material3/SwitchDefaults;", "", "()V", "IconSize", "Landroidx/compose/ui/unit/Dp;", "getIconSize-D9Ej5fM", "()F", "F", "defaultSwitchColors", "Landroidx/compose/material3/SwitchColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSwitchColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SwitchColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SwitchColors;", "checkedThumbColor", "Landroidx/compose/ui/graphics/Color;", "checkedTrackColor", "checkedBorderColor", "checkedIconColor", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedBorderColor", "uncheckedIconColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledCheckedBorderColor", "disabledCheckedIconColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "disabledUncheckedBorderColor", "disabledUncheckedIconColor", "colors-V1nXRL4", "(JJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SwitchColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SwitchDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SwitchDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;

    static {
            androidx.compose.material3.SwitchDefaults r0 = new androidx.compose.material3.SwitchDefaults
            r0.<init>()
            androidx.compose.material3.SwitchDefaults.INSTANCE = r0
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SwitchDefaults.IconSize = r0
            return
    }

    private SwitchDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.SwitchColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)299@11393L11:Switch.kt#uh7d8r"
            r1 = 435552781(0x19f6020d, float:2.5436632E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:299)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.SwitchColors r5 = r3.getDefaultSwitchColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-V1nXRL4  reason: not valid java name */
    public final androidx.compose.material3.SwitchColors m2255colorsV1nXRL4(long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62, long r64, long r66, long r68, long r70, long r72, androidx.compose.runtime.Composer r74, int r75, int r76, int r77) {
            r41 = this;
            r0 = r74
            r1 = r77
            java.lang.String r2 = "C(colors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color,14:c#ui.graphics.Color,15:c#ui.graphics.Color,12:c#ui.graphics.Color,13:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color,8:c#ui.graphics.Color,9:c#ui.graphics.Color)324@13145L5,325@13219L5,327@13346L5,328@13425L5,329@13503L5,330@13594L5,331@13670L5,333@13773L5,335@13898L11,337@14015L5,339@14131L11,342@14309L5,344@14432L11,346@14554L5,348@14681L11,350@14802L5,352@14918L11,354@15047L5,356@15163L11,358@15282L5,360@15407L11:Switch.kt#uh7d8r"
            r3 = 1937926421(0x73826915, float:2.0664365E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            r4 = 6
            if (r2 == 0) goto L1d
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedHandleColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r8 = r5
            goto L1f
        L1d:
            r8 = r42
        L1f:
            r2 = r1 & 2
            if (r2 == 0) goto L2f
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedTrackColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r10 = r5
            goto L31
        L2f:
            r10 = r44
        L31:
            r2 = r1 & 4
            if (r2 == 0) goto L3d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r2.m3875getTransparent0d7_KjU()
            r12 = r5
            goto L3f
        L3d:
            r12 = r46
        L3f:
            r2 = r1 & 8
            if (r2 == 0) goto L4f
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r14 = r5
            goto L51
        L4f:
            r14 = r48
        L51:
            r2 = r1 & 16
            if (r2 == 0) goto L62
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedHandleColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r16 = r5
            goto L64
        L62:
            r16 = r50
        L64:
            r2 = r1 & 32
            if (r2 == 0) goto L75
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedTrackColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r18 = r5
            goto L77
        L75:
            r18 = r52
        L77:
            r2 = r1 & 64
            if (r2 == 0) goto L88
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedFocusTrackOutlineColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r20 = r5
            goto L8a
        L88:
            r20 = r54
        L8a:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L9b
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r22 = r5
            goto L9d
        L9b:
            r22 = r56
        L9d:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto Ldc
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledSelectedHandleColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            androidx.compose.material3.tokens.SwitchTokens r2 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r2 = r2.getDisabledSelectedHandleOpacity()
            r7 = 14
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r42 = r5
            r44 = r2
            r45 = r25
            r46 = r26
            r47 = r27
            r48 = r7
            r49 = r24
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r42, r44, r45, r46, r47, r48, r49)
            androidx.compose.material3.MaterialTheme r2 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r2 = r2.getColorScheme(r0, r4)
            long r3 = r2.m1595getSurface0d7_KjU()
            long r2 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r5, r3)
            goto Lde
        Ldc:
            r2 = r58
        Lde:
            r4 = r1 & 512(0x200, float:7.17E-43)
            if (r4 == 0) goto L120
            androidx.compose.material3.tokens.SwitchTokens r4 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = r4.getDisabledSelectedTrackColor()
            r5 = 6
            long r25 = androidx.compose.material3.ColorSchemeKt.getValue(r4, r0, r5)
            androidx.compose.material3.tokens.SwitchTokens r4 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r4 = r4.getDisabledTrackOpacity()
            r5 = 14
            r6 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r42 = r25
            r44 = r4
            r45 = r27
            r46 = r28
            r47 = r29
            r48 = r5
            r49 = r6
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r42, r44, r45, r46, r47, r48, r49)
            androidx.compose.material3.MaterialTheme r6 = androidx.compose.material3.MaterialTheme.INSTANCE
            r7 = 6
            androidx.compose.material3.ColorScheme r6 = r6.getColorScheme(r0, r7)
            long r6 = r6.m1595getSurface0d7_KjU()
            long r4 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r4, r6)
            r26 = r4
            goto L122
        L120:
            r26 = r60
        L122:
            r4 = r1 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L12f
            androidx.compose.ui.graphics.Color$Companion r4 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r4.m3875getTransparent0d7_KjU()
            r28 = r4
            goto L131
        L12f:
            r28 = r62
        L131:
            r4 = r1 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L174
            androidx.compose.material3.tokens.SwitchTokens r4 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = r4.getDisabledSelectedIconColor()
            r5 = 6
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r4, r0, r5)
            androidx.compose.material3.tokens.SwitchTokens r4 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r4 = r4.getDisabledSelectedIconOpacity()
            r5 = 14
            r25 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r43 = r6
            r45 = r4
            r46 = r30
            r47 = r31
            r48 = r32
            r49 = r5
            r50 = r25
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r43, r45, r46, r47, r48, r49, r50)
            androidx.compose.material3.MaterialTheme r6 = androidx.compose.material3.MaterialTheme.INSTANCE
            r7 = 6
            androidx.compose.material3.ColorScheme r6 = r6.getColorScheme(r0, r7)
            r30 = r8
            long r7 = r6.m1595getSurface0d7_KjU()
            long r4 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r4, r7)
            goto L178
        L174:
            r30 = r8
            r4 = r64
        L178:
            r6 = r1 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L1bd
            androidx.compose.material3.tokens.SwitchTokens r6 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r6 = r6.getDisabledUnselectedHandleColor()
            r7 = 6
            long r8 = androidx.compose.material3.ColorSchemeKt.getValue(r6, r0, r7)
            androidx.compose.material3.tokens.SwitchTokens r6 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r6 = r6.getDisabledUnselectedHandleOpacity()
            r7 = 14
            r25 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r43 = r8
            r45 = r6
            r46 = r32
            r47 = r33
            r48 = r34
            r49 = r7
            r50 = r25
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r43, r45, r46, r47, r48, r49, r50)
            androidx.compose.material3.MaterialTheme r8 = androidx.compose.material3.MaterialTheme.INSTANCE
            r9 = 6
            androidx.compose.material3.ColorScheme r8 = r8.getColorScheme(r0, r9)
            r43 = r10
            long r9 = r8.m1595getSurface0d7_KjU()
            long r6 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r6, r9)
            r32 = r6
            goto L1c1
        L1bd:
            r43 = r10
            r32 = r66
        L1c1:
            r6 = r1 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L202
            androidx.compose.material3.tokens.SwitchTokens r6 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r6 = r6.getDisabledUnselectedTrackColor()
            r7 = 6
            long r8 = androidx.compose.material3.ColorSchemeKt.getValue(r6, r0, r7)
            androidx.compose.material3.tokens.SwitchTokens r6 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r6 = r6.getDisabledTrackOpacity()
            r7 = 14
            r10 = 0
            r11 = 0
            r25 = 0
            r34 = 0
            r45 = r8
            r47 = r6
            r48 = r11
            r49 = r25
            r50 = r34
            r51 = r7
            r52 = r10
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r45, r47, r48, r49, r50, r51, r52)
            androidx.compose.material3.MaterialTheme r8 = androidx.compose.material3.MaterialTheme.INSTANCE
            r9 = 6
            androidx.compose.material3.ColorScheme r8 = r8.getColorScheme(r0, r9)
            long r10 = r8.m1595getSurface0d7_KjU()
            long r6 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r6, r10)
            r34 = r6
            goto L205
        L202:
            r9 = 6
            r34 = r68
        L205:
            r6 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L245
            androidx.compose.material3.tokens.SwitchTokens r6 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r6 = r6.getDisabledUnselectedTrackOutlineColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r6, r0, r9)
            androidx.compose.material3.tokens.SwitchTokens r8 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r8 = r8.getDisabledTrackOpacity()
            r9 = 14
            r10 = 0
            r11 = 0
            r25 = 0
            r36 = 0
            r45 = r6
            r47 = r8
            r48 = r11
            r49 = r25
            r50 = r36
            r51 = r9
            r52 = r10
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r45, r47, r48, r49, r50, r51, r52)
            androidx.compose.material3.MaterialTheme r8 = androidx.compose.material3.MaterialTheme.INSTANCE
            r9 = 6
            androidx.compose.material3.ColorScheme r8 = r8.getColorScheme(r0, r9)
            long r10 = r8.m1595getSurface0d7_KjU()
            long r6 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r6, r10)
            r36 = r6
            goto L247
        L245:
            r36 = r70
        L247:
            r6 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r6
            if (r1 == 0) goto L288
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledUnselectedIconColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r9)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r1 = r1.getDisabledUnselectedIconOpacity()
            r8 = 14
            r9 = 0
            r10 = 0
            r11 = 0
            r25 = 0
            r45 = r6
            r47 = r1
            r48 = r10
            r49 = r11
            r50 = r25
            r51 = r8
            r52 = r9
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r45, r47, r48, r49, r50, r51, r52)
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r8 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r8)
            long r8 = r1.m1595getSurface0d7_KjU()
            long r6 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r6, r8)
            r38 = r6
            goto L28a
        L288:
            r38 = r72
        L28a:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L29c
            java.lang.String r1 = "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:362)"
            r6 = r75
            r7 = r76
            r8 = 1937926421(0x73826915, float:2.0664365E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r6, r7, r1)
        L29c:
            androidx.compose.material3.SwitchColors r1 = new androidx.compose.material3.SwitchColors
            r7 = r1
            r40 = 0
            r8 = r30
            r10 = r43
            r24 = r2
            r30 = r4
            r7.<init>(r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2b5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b5:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r74)
            return r1
    }

    public final androidx.compose.material3.SwitchColors getDefaultSwitchColors$material3_release(androidx.compose.material3.ColorScheme r49) {
            r48 = this;
            r0 = r49
            androidx.compose.material3.SwitchColors r1 = r49.getDefaultSwitchColorsCached$material3_release()
            if (r1 != 0) goto L163
            androidx.compose.material3.SwitchColors r1 = new androidx.compose.material3.SwitchColors
            r2 = r1
            androidx.compose.material3.tokens.SwitchTokens r3 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectedHandleColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.SwitchTokens r5 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getSelectedTrackColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.ui.graphics.Color$Companion r7 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r7.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.SwitchTokens r9 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getSelectedIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r9)
            androidx.compose.material3.tokens.SwitchTokens r11 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getUnselectedHandleColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r11)
            androidx.compose.material3.tokens.SwitchTokens r13 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getUnselectedTrackColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.SwitchTokens r15 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getUnselectedFocusTrackOutlineColor()
            long r15 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.SwitchTokens r17 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            r36 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getUnselectedIconColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledSelectedHandleColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r21 = r1.getDisabledSelectedHandleOpacity()
            r25 = 14
            r26 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r37 = r2
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r19, r21, r22, r23, r24, r25, r26)
            r38 = r3
            long r3 = r49.m1595getSurface0d7_KjU()
            long r19 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledSelectedTrackColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r23 = r1.getDisabledTrackOpacity()
            r27 = 14
            r28 = 0
            r25 = 0
            r26 = 0
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r21, r23, r24, r25, r26, r27, r28)
            long r3 = r49.m1595getSurface0d7_KjU()
            long r21 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r23 = r1.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledSelectedIconColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r27 = r1.getDisabledSelectedIconOpacity()
            r31 = 14
            r32 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r25, r27, r28, r29, r30, r31, r32)
            long r3 = r49.m1595getSurface0d7_KjU()
            long r25 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledUnselectedHandleColor()
            long r27 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r29 = r1.getDisabledUnselectedHandleOpacity()
            r33 = 14
            r34 = 0
            r31 = 0
            r32 = 0
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r27, r29, r30, r31, r32, r33, r34)
            long r3 = r49.m1595getSurface0d7_KjU()
            long r27 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledUnselectedTrackColor()
            long r40 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r42 = r1.getDisabledTrackOpacity()
            r46 = 14
            r47 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r40, r42, r43, r44, r45, r46, r47)
            long r3 = r49.m1595getSurface0d7_KjU()
            long r29 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledUnselectedTrackOutlineColor()
            long r40 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r42 = r1.getDisabledTrackOpacity()
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r40, r42, r43, r44, r45, r46, r47)
            long r3 = r49.m1595getSurface0d7_KjU()
            long r31 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledUnselectedIconColor()
            long r40 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r42 = r1.getDisabledUnselectedIconOpacity()
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r40, r42, r43, r44, r45, r46, r47)
            long r3 = r49.m1595getSurface0d7_KjU()
            long r33 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r1, r3)
            r35 = 0
            r2 = r37
            r3 = r38
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35)
            r1 = r36
            r0.setDefaultSwitchColorsCached$material3_release(r1)
        L163:
            return r1
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m2256getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SwitchDefaults.IconSize
            return r0
    }
}
