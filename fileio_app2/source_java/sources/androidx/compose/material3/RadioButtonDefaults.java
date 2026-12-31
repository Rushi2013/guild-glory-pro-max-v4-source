package androidx.compose.material3;
/* compiled from: RadioButton.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJ:\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/RadioButtonDefaults;", "", "()V", "defaultRadioButtonColors", "Landroidx/compose/material3/RadioButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultRadioButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/RadioButtonColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RadioButtonColors;", "selectedColor", "Landroidx/compose/ui/graphics/Color;", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "colors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/RadioButtonColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RadioButtonDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.RadioButtonDefaults INSTANCE = null;

    static {
            androidx.compose.material3.RadioButtonDefaults r0 = new androidx.compose.material3.RadioButtonDefaults
            r0.<init>()
            androidx.compose.material3.RadioButtonDefaults.INSTANCE = r0
            return
    }

    private RadioButtonDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.RadioButtonColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)140@5777L11:RadioButton.kt#uh7d8r"
            r1 = -1191566130(0xffffffffb8fa24ce, float:-1.1927784E-4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:140)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.RadioButtonColors r5 = r3.getDefaultRadioButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.RadioButtonColors m2074colorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(colors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)160@6748L11:RadioButton.kt#uh7d8r"
            r2 = -351083046(0xffffffffeb12e5da, float:-1.7758861E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r25 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L17
        L16:
            r6 = r15
        L17:
            r1 = r25 & 2
            if (r1 == 0) goto L23
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L25
        L23:
            r8 = r17
        L25:
            r1 = r25 & 4
            if (r1 == 0) goto L31
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L33
        L31:
            r10 = r19
        L33:
            r1 = r25 & 8
            if (r1 == 0) goto L3f
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L41
        L3f:
            r12 = r21
        L41:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4f
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:160)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.RadioButtonColors r5 = r14.getDefaultRadioButtonColors$material3_release(r1)
            androidx.compose.material3.RadioButtonColors r1 = r5.m2069copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    public final androidx.compose.material3.RadioButtonColors getDefaultRadioButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.RadioButtonColors r1 = r18.getDefaultRadioButtonColorsCached$material3_release()
            if (r1 != 0) goto L54
            androidx.compose.material3.RadioButtonColors r1 = new androidx.compose.material3.RadioButtonColors
            androidx.compose.material3.tokens.RadioButtonTokens r2 = androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedIconColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.RadioButtonTokens r2 = androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedIconColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.RadioButtonTokens r2 = androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledSelectedIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r13 = 14
            r14 = 0
            r9 = 1052938076(0x3ec28f5c, float:0.38)
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.RadioButtonTokens r2 = androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledUnselectedIconColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r15 = 14
            r16 = 0
            r11 = 1052938076(0x3ec28f5c, float:0.38)
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultRadioButtonColorsCached$material3_release(r1)
        L54:
            return r1
    }
}
