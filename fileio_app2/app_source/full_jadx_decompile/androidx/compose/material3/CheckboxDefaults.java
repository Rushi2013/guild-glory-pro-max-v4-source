package androidx.compose.material3;
/* compiled from: Checkbox.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJN\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/CheckboxDefaults;", "", "()V", "defaultCheckboxColors", "Landroidx/compose/material3/CheckboxColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCheckboxColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CheckboxColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CheckboxColors;", "checkedColor", "Landroidx/compose/ui/graphics/Color;", "uncheckedColor", "checkmarkColor", "disabledCheckedColor", "disabledUncheckedColor", "disabledIndeterminateColor", "colors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CheckboxColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CheckboxDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.CheckboxDefaults INSTANCE = null;

    static {
            androidx.compose.material3.CheckboxDefaults r0 = new androidx.compose.material3.CheckboxDefaults
            r0.<init>()
            androidx.compose.material3.CheckboxDefaults.INSTANCE = r0
            return
    }

    private CheckboxDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.CheckboxColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)193@8111L11:Checkbox.kt#uh7d8r"
            r1 = -9530498(0xffffffffff6e937e, float:-3.1712209E38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:193)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.CheckboxColors r5 = r3.getDefaultCheckboxColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.CheckboxColors m1528colors5tl4gsc(long r31, long r33, long r35, long r37, long r39, long r41, androidx.compose.runtime.Composer r43, int r44, int r45) {
            r30 = this;
            r0 = r43
            java.lang.String r1 = "C(colors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.graphics.Color,3:c#ui.graphics.Color)219@9500L11:Checkbox.kt#uh7d8r"
            r2 = -89536160(0xfffffffffaa9c960, float:-4.4079127E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r45 & 1
            if (r1 == 0) goto L17
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r20 = r3
            goto L19
        L17:
            r20 = r31
        L19:
            r1 = r45 & 2
            if (r1 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r22 = r3
            goto L28
        L26:
            r22 = r33
        L28:
            r1 = r45 & 4
            if (r1 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L36
        L34:
            r6 = r35
        L36:
            r1 = r45 & 8
            if (r1 == 0) goto L43
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r24 = r3
            goto L45
        L43:
            r24 = r37
        L45:
            r1 = r45 & 16
            if (r1 == 0) goto L52
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r26 = r3
            goto L54
        L52:
            r26 = r39
        L54:
            r1 = r45 & 32
            if (r1 == 0) goto L61
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r28 = r3
            goto L63
        L61:
            r28 = r41
        L63:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L71
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:219)"
            r4 = r44
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L71:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r30
            androidx.compose.material3.CheckboxColors r5 = r2.getDefaultCheckboxColors$material3_release(r1)
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r1.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r12 = r1.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r1.m3875getTransparent0d7_KjU()
            r10 = r20
            r14 = r24
            r18 = r28
            androidx.compose.material3.CheckboxColors r1 = r5.m1515copy2qZNXz8(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La3:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r43)
            return r1
    }

    public final androidx.compose.material3.CheckboxColors getDefaultCheckboxColors$material3_release(androidx.compose.material3.ColorScheme r38) {
            r37 = this;
            r0 = r38
            androidx.compose.material3.CheckboxColors r1 = r38.getDefaultCheckboxColorsCached$material3_release()
            if (r1 != 0) goto Lbd
            androidx.compose.material3.CheckboxColors r1 = new androidx.compose.material3.CheckboxColors
            r2 = r1
            androidx.compose.material3.tokens.CheckboxTokens r3 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectedIconColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.CheckboxTokens r7 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getSelectedContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r9.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.CheckboxTokens r11 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getSelectedDisabledContainerColor()
            long r12 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r11)
            r18 = 14
            r19 = 0
            r14 = 1052938076(0x3ec28f5c, float:0.38)
            r15 = 0
            r16 = 0
            r17 = 0
            long r11 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r12, r14, r15, r16, r17, r18, r19)
            androidx.compose.ui.graphics.Color$Companion r13 = androidx.compose.ui.graphics.Color.Companion
            long r13 = r13.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.CheckboxTokens r15 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getSelectedDisabledContainerColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            r22 = 14
            r23 = 0
            r18 = 1052938076(0x3ec28f5c, float:0.38)
            r19 = 0
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.material3.tokens.CheckboxTokens r17 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            r28 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getSelectedContainerColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.CheckboxTokens r1 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getUnselectedOutlineColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.CheckboxTokens r1 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedDisabledContainerColor()
            long r29 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r35 = 14
            r36 = 0
            r31 = 1052938076(0x3ec28f5c, float:0.38)
            r32 = 0
            r33 = 0
            r34 = 0
            long r21 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r29, r31, r32, r33, r34, r35, r36)
            androidx.compose.material3.tokens.CheckboxTokens r1 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getUnselectedDisabledOutlineColor()
            long r29 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            long r23 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r29, r31, r32, r33, r34, r35, r36)
            androidx.compose.material3.tokens.CheckboxTokens r1 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSelectedDisabledContainerColor()
            long r29 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            long r25 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r29, r31, r32, r33, r34, r35, r36)
            r27 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27)
            r1 = r28
            r0.setDefaultCheckboxColorsCached$material3_release(r1)
        Lbd:
            return r1
    }
}
