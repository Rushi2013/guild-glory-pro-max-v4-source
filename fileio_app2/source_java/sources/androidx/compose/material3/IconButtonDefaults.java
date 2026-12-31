package androidx.compose.material3;
/* compiled from: IconButton.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017J:\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010 JN\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017J:\u0010%\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010\u001eJ\r\u0010'\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010 JN\u0010'\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017J:\u0010)\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010\u001eJ\r\u0010+\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010 JN\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010$J\u0015\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0007¢\u0006\u0002\u00101J\r\u00102\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017J:\u00102\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u0010\u001eJ\u001f\u00104\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u0002002\u0006\u00105\u001a\u000200H\u0007¢\u0006\u0002\u00106J\r\u00107\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010 JN\u00107\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b8\u0010$J\u001e\u00109\u001a\u00020\n*\u00020\u000b2\u0006\u0010:\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u001e\u0010=\u001a\u00020\u000f*\u00020\u000b2\u0006\u0010:\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u001e\u0010@\u001a\u00020\n*\u00020\u000b2\u0006\u0010:\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\bA\u0010<J\u001e\u0010B\u001a\u00020\u000f*\u00020\u000b2\u0006\u0010:\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\bC\u0010?R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u00020\n*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0018\u0010\u0014\u001a\u00020\u000f*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, d2 = {"Landroidx/compose/material3/IconButtonDefaults;", "", "()V", "filledShape", "Landroidx/compose/ui/graphics/Shape;", "getFilledShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape", "defaultFilledIconButtonColors", "Landroidx/compose/material3/IconButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultFilledIconButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/IconButtonColors;", "defaultFilledIconToggleButtonColors", "Landroidx/compose/material3/IconToggleButtonColors;", "getDefaultFilledIconToggleButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/IconToggleButtonColors;", "defaultFilledTonalIconButtonColors", "getDefaultFilledTonalIconButtonColors$material3_release", "defaultFilledTonalIconToggleButtonColors", "getDefaultFilledTonalIconToggleButtonColors$material3_release", "filledIconButtonColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "filledIconButtonColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/IconButtonColors;", "filledIconToggleButtonColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconToggleButtonColors;", "checkedContainerColor", "checkedContentColor", "filledIconToggleButtonColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/IconToggleButtonColors;", "filledTonalIconButtonColors", "filledTonalIconButtonColors-ro_MJ88", "filledTonalIconToggleButtonColors", "filledTonalIconToggleButtonColors-5tl4gsc", "iconButtonColors", "iconButtonColors-ro_MJ88", "iconToggleButtonColors", "iconToggleButtonColors-5tl4gsc", "outlinedIconButtonBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedIconButtonColors", "outlinedIconButtonColors-ro_MJ88", "outlinedIconToggleButtonBorder", "checked", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedIconToggleButtonColors", "outlinedIconToggleButtonColors-5tl4gsc", "defaultIconButtonColors", "localContentColor", "defaultIconButtonColors-4WTKRHQ$material3_release", "(Landroidx/compose/material3/ColorScheme;J)Landroidx/compose/material3/IconButtonColors;", "defaultIconToggleButtonColors", "defaultIconToggleButtonColors-4WTKRHQ$material3_release", "(Landroidx/compose/material3/ColorScheme;J)Landroidx/compose/material3/IconToggleButtonColors;", "defaultOutlinedIconButtonColors", "defaultOutlinedIconButtonColors-4WTKRHQ$material3_release", "defaultOutlinedIconToggleButtonColors", "defaultOutlinedIconToggleButtonColors-4WTKRHQ$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IconButtonDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.IconButtonDefaults INSTANCE = null;

    static {
            androidx.compose.material3.IconButtonDefaults r0 = new androidx.compose.material3.IconButtonDefaults
            r0.<init>()
            androidx.compose.material3.IconButtonDefaults.INSTANCE = r0
            return
    }

    private IconButtonDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: defaultIconButtonColors-4WTKRHQ$material3_release  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1816defaultIconButtonColors4WTKRHQ$material3_release(androidx.compose.material3.ColorScheme r17, long r18) {
            r16 = this;
            androidx.compose.material3.IconButtonColors r0 = r17.getDefaultIconButtonColorsCached$material3_release()
            if (r0 != 0) goto L2f
            androidx.compose.material3.IconButtonColors r0 = new androidx.compose.material3.IconButtonColors
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r1.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r6 = r1.m3875getTransparent0d7_KjU()
            r14 = 14
            r15 = 0
            r10 = 1052938076(0x3ec28f5c, float:0.38)
            r11 = 0
            r12 = 0
            r13 = 0
            r8 = r18
            long r8 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r8, r10, r11, r12, r13, r14, r15)
            r10 = 0
            r1 = r0
            r4 = r18
            r1.<init>(r2, r4, r6, r8, r10)
            r1 = r17
            r1.setDefaultIconButtonColorsCached$material3_release(r0)
        L2f:
            return r0
    }

    /* renamed from: defaultIconToggleButtonColors-4WTKRHQ$material3_release  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1817defaultIconToggleButtonColors4WTKRHQ$material3_release(androidx.compose.material3.ColorScheme r18, long r19) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.IconToggleButtonColors r1 = r18.getDefaultIconToggleButtonColorsCached$material3_release()
            if (r1 != 0) goto L40
            androidx.compose.material3.IconToggleButtonColors r1 = new androidx.compose.material3.IconToggleButtonColors
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r2.m3875getTransparent0d7_KjU()
            r15 = 14
            r16 = 0
            r11 = 1052938076(0x3ec28f5c, float:0.38)
            r12 = 0
            r13 = 0
            r14 = 0
            r9 = r19
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.IconButtonTokens r2 = androidx.compose.material3.tokens.IconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedIconColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r15 = 0
            r2 = r1
            r5 = r19
            r2.<init>(r3, r5, r7, r9, r11, r13, r15)
            r0.setDefaultIconToggleButtonColorsCached$material3_release(r1)
        L40:
            return r1
    }

    /* renamed from: defaultOutlinedIconButtonColors-4WTKRHQ$material3_release  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1818defaultOutlinedIconButtonColors4WTKRHQ$material3_release(androidx.compose.material3.ColorScheme r17, long r18) {
            r16 = this;
            androidx.compose.material3.IconButtonColors r0 = r17.getDefaultOutlinedIconButtonColorsCached$material3_release()
            if (r0 != 0) goto L2f
            androidx.compose.material3.IconButtonColors r0 = new androidx.compose.material3.IconButtonColors
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r1.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r6 = r1.m3875getTransparent0d7_KjU()
            r14 = 14
            r15 = 0
            r10 = 1052938076(0x3ec28f5c, float:0.38)
            r11 = 0
            r12 = 0
            r13 = 0
            r8 = r18
            long r8 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r8, r10, r11, r12, r13, r14, r15)
            r10 = 0
            r1 = r0
            r4 = r18
            r1.<init>(r2, r4, r6, r8, r10)
            r1 = r17
            r1.setDefaultOutlinedIconButtonColorsCached$material3_release(r0)
        L2f:
            return r0
    }

    /* renamed from: defaultOutlinedIconToggleButtonColors-4WTKRHQ$material3_release  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1819defaultOutlinedIconToggleButtonColors4WTKRHQ$material3_release(androidx.compose.material3.ColorScheme r18, long r19) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.IconToggleButtonColors r1 = r18.getDefaultIconToggleButtonColorsCached$material3_release()
            if (r1 != 0) goto L48
            androidx.compose.material3.IconToggleButtonColors r1 = new androidx.compose.material3.IconToggleButtonColors
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r2.m3875getTransparent0d7_KjU()
            r15 = 14
            r16 = 0
            r11 = 1052938076(0x3ec28f5c, float:0.38)
            r12 = 0
            r13 = 0
            r14 = 0
            r9 = r19
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            androidx.compose.material3.tokens.OutlinedIconButtonTokens r2 = androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedContainerColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.OutlinedIconButtonTokens r2 = androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r13 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            r15 = 0
            r2 = r1
            r5 = r19
            r2.<init>(r3, r5, r7, r9, r11, r13, r15)
            r0.setDefaultOutlinedIconToggleButtonColorsCached$material3_release(r1)
        L48:
            return r1
    }

    public final androidx.compose.material3.IconButtonColors filledIconButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(filledIconButtonColors)719@33486L11:IconButton.kt#uh7d8r"
            r1 = -1857395287(0xffffffff914a65a9, float:-1.5966317E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButton.kt:719)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.IconButtonColors r5 = r3.getDefaultFilledIconButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: filledIconButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1820filledIconButtonColorsro_MJ88(long r16, long r18, long r20, long r22, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r15 = this;
            r0 = r24
            r1 = r25
            java.lang.String r2 = "C(filledIconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)732@34130L31,736@34326L11:IconButton.kt#uh7d8r"
            r3 = -669858473(0xffffffffd812c557, float:-6.4550506E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r26 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r16
        L1a:
            r2 = r26 & 2
            if (r2 == 0) goto L26
            r2 = r1 & 14
            long r4 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r0, r2)
            r9 = r4
            goto L28
        L26:
            r9 = r18
        L28:
            r2 = r26 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r20
        L36:
            r2 = r26 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r22
        L44:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L50
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButton.kt:736)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L50:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r15
            androidx.compose.material3.IconButtonColors r6 = r15.getDefaultFilledIconButtonColors$material3_release(r1)
            androidx.compose.material3.IconButtonColors r1 = r6.m1811copyjRlVdoo(r7, r9, r11, r13)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r24)
            return r1
    }

    public final androidx.compose.material3.IconToggleButtonColors filledIconToggleButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(filledIconToggleButtonColors)766@35781L11:IconButton.kt#uh7d8r"
            r1 = -1554706367(0xffffffffa3551041, float:-1.1550195E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButton.kt:766)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.IconToggleButtonColors r5 = r3.getDefaultFilledIconToggleButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: filledIconToggleButtonColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1821filledIconToggleButtonColors5tl4gsc(long r20, long r22, long r24, long r26, long r28, long r30, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r19 = this;
            r0 = r32
            r1 = r33
            java.lang.String r2 = "C(filledIconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)788@36995L38,790@37088L11:IconButton.kt#uh7d8r"
            r3 = 1887173701(0x707bfc45, float:3.1194285E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r34 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r20
        L1a:
            r2 = r34 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r22
        L28:
            r2 = r34 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r24
        L36:
            r2 = r34 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r26
        L44:
            r2 = r34 & 16
            if (r2 == 0) goto L4f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            goto L51
        L4f:
            r4 = r28
        L51:
            r2 = r34 & 32
            if (r2 == 0) goto L60
            int r2 = r1 >> 12
            r2 = r2 & 14
            long r15 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r4, r0, r2)
            r17 = r15
            goto L62
        L60:
            r17 = r30
        L62:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L6e
            r2 = -1
            java.lang.String r6 = "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButton.kt:790)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r6)
        L6e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r19
            androidx.compose.material3.IconToggleButtonColors r6 = r2.getDefaultFilledIconToggleButtonColors$material3_release(r1)
            r15 = r4
            androidx.compose.material3.IconToggleButtonColors r1 = r6.m1834copytNS2XkQ(r7, r9, r11, r13, r15, r17)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L89
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L89:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            return r1
    }

    public final androidx.compose.material3.IconButtonColors filledTonalIconButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(filledTonalIconButtonColors)830@39188L11:IconButton.kt#uh7d8r"
            r1 = -1099140437(0xffffffffbe7c72ab, float:-0.24653117)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButton.kt:830)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.IconButtonColors r5 = r3.getDefaultFilledTonalIconButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: filledTonalIconButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1822filledTonalIconButtonColorsro_MJ88(long r16, long r18, long r20, long r22, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r15 = this;
            r0 = r24
            r1 = r25
            java.lang.String r2 = "C(filledTonalIconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)844@39854L31,848@40050L11:IconButton.kt#uh7d8r"
            r3 = -18532843(0xfffffffffee53615, float:-1.5233701E38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r26 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r16
        L1a:
            r2 = r26 & 2
            if (r2 == 0) goto L26
            r2 = r1 & 14
            long r4 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r0, r2)
            r9 = r4
            goto L28
        L26:
            r9 = r18
        L28:
            r2 = r26 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r20
        L36:
            r2 = r26 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r22
        L44:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L50
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButton.kt:848)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L50:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r15
            androidx.compose.material3.IconButtonColors r6 = r15.getDefaultFilledTonalIconButtonColors$material3_release(r1)
            androidx.compose.material3.IconButtonColors r1 = r6.m1811copyjRlVdoo(r7, r9, r11, r13)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r24)
            return r1
    }

    public final androidx.compose.material3.IconToggleButtonColors filledTonalIconToggleButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(filledTonalIconToggleButtonColors)878@41565L11:IconButton.kt#uh7d8r"
            r1 = 434219587(0x19e1aa43, float:2.3333223E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButton.kt:878)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.IconToggleButtonColors r5 = r3.getDefaultFilledTonalIconToggleButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: filledTonalIconToggleButtonColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1823filledTonalIconToggleButtonColors5tl4gsc(long r20, long r22, long r24, long r26, long r28, long r30, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r19 = this;
            r0 = r32
            r1 = r33
            java.lang.String r2 = "C(filledTonalIconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)894@42431L31,900@42747L11:IconButton.kt#uh7d8r"
            r3 = -19426557(0xfffffffffed79303, float:-1.4327367E38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r34 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r20
        L1a:
            r2 = r34 & 2
            if (r2 == 0) goto L26
            r2 = r1 & 14
            long r4 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r0, r2)
            r9 = r4
            goto L28
        L26:
            r9 = r22
        L28:
            r2 = r34 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r24
        L36:
            r2 = r34 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r26
        L44:
            r2 = r34 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r28
        L52:
            r2 = r34 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r30
        L61:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L6d
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButton.kt:900)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L6d:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r19
            androidx.compose.material3.IconToggleButtonColors r6 = r2.getDefaultFilledTonalIconToggleButtonColors$material3_release(r1)
            androidx.compose.material3.IconToggleButtonColors r1 = r6.m1834copytNS2XkQ(r7, r9, r11, r13, r15, r17)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L87
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L87:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            return r1
    }

    public final androidx.compose.material3.IconButtonColors getDefaultFilledIconButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.IconButtonColors r1 = r18.getDefaultFilledIconButtonColorsCached$material3_release()
            if (r1 != 0) goto L5e
            androidx.compose.material3.IconButtonColors r1 = new androidx.compose.material3.IconButtonColors
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r5 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            float r11 = r2.getDisabledOpacity()
            r15 = 14
            r16 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultFilledIconButtonColorsCached$material3_release(r1)
        L5e:
            return r1
    }

    public final androidx.compose.material3.IconToggleButtonColors getDefaultFilledIconToggleButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.IconToggleButtonColors r1 = r18.getDefaultFilledIconToggleButtonColorsCached$material3_release()
            if (r1 != 0) goto L72
            androidx.compose.material3.IconToggleButtonColors r1 = new androidx.compose.material3.IconToggleButtonColors
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getToggleUnselectedColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            float r11 = r2.getDisabledOpacity()
            r15 = 14
            r16 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedContainerColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledIconButtonTokens r2 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedContainerColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r13 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r13)
            r15 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11, r13, r15)
            r0.setDefaultFilledIconToggleButtonColorsCached$material3_release(r1)
        L72:
            return r1
    }

    public final androidx.compose.material3.IconButtonColors getDefaultFilledTonalIconButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.IconButtonColors r1 = r18.getDefaultFilledTonalIconButtonColorsCached$material3_release()
            if (r1 != 0) goto L5e
            androidx.compose.material3.IconButtonColors r1 = new androidx.compose.material3.IconButtonColors
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r5 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            float r11 = r2.getDisabledOpacity()
            r15 = 14
            r16 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultFilledTonalIconButtonColorsCached$material3_release(r1)
        L5e:
            return r1
    }

    public final androidx.compose.material3.IconToggleButtonColors getDefaultFilledTonalIconToggleButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.IconToggleButtonColors r1 = r18.getDefaultFilledTonalIconToggleButtonColorsCached$material3_release()
            if (r1 != 0) goto L72
            androidx.compose.material3.IconToggleButtonColors r1 = new androidx.compose.material3.IconToggleButtonColors
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getUnselectedContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r5 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            float r11 = r2.getDisabledOpacity()
            r15 = 14
            r16 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getSelectedContainerColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalIconButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getToggleSelectedColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r15 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11, r13, r15)
            r0.setDefaultFilledTonalIconToggleButtonColorsCached$material3_release(r1)
        L72:
            return r1
    }

    public final androidx.compose.ui.graphics.Shape getFilledShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C584@27553L5:IconButton.kt#uh7d8r"
            r1 = 1265841879(0x4b7336d7, float:1.5939287E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButton.kt:584)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FilledIconButtonTokens r5 = androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE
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

    public final androidx.compose.ui.graphics.Shape getOutlinedShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C588@27711L5:IconButton.kt#uh7d8r"
            r1 = 1327125527(0x4f1a5417, float:2.5892022E9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.<get-outlinedShape> (IconButton.kt:588)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.OutlinedIconButtonTokens r5 = androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE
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

    public final androidx.compose.material3.IconButtonColors iconButtonColors(androidx.compose.runtime.Composer r18, int r19) {
            r17 = this;
            r0 = r18
            r1 = -1519621781(0xffffffffa56c696b, float:-2.0505454E-16)
            r0.startReplaceGroup(r1)
            java.lang.String r2 = "C(iconButtonColors)593@27925L7,594@27968L11:IconButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButton.kt:592)"
            r4 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r2, r3)
        L1b:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r10 = r1.m3850unboximpl()
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r13 = r17
            androidx.compose.material3.IconButtonColors r1 = r13.m1816defaultIconButtonColors4WTKRHQ$material3_release(r1, r10)
            long r2 = r1.m1813getContentColor0d7_KjU()
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r10)
            if (r2 == 0) goto L5a
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            r18.endReplaceGroup()
            return r1
        L5a:
            r8 = 14
            r9 = 0
            r4 = 1052938076(0x3ec28f5c, float:0.38)
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            long r14 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
            r12 = 5
            r16 = 0
            r3 = 0
            r7 = 0
            r2 = r1
            r5 = r10
            r9 = r14
            r11 = r12
            r12 = r16
            androidx.compose.material3.IconButtonColors r1 = androidx.compose.material3.IconButtonColors.m1808copyjRlVdoo$default(r2, r3, r5, r7, r9, r11, r12)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L82
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L82:
            r18.endReplaceGroup()
            return r1
    }

    /* renamed from: iconButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1824iconButtonColorsro_MJ88(long r17, long r19, long r21, long r23, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r16 = this;
            r0 = r25
            java.lang.String r1 = "C(iconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)617@28950L7,622@29180L11,623@29247L7:IconButton.kt#uh7d8r"
            r2 = 999008085(0x3b8ba755, float:0.004261891)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r27 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r17
        L18:
            r1 = r27 & 2
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r1 == 0) goto L38
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r8 = r1.m3850unboximpl()
            goto L3a
        L38:
            r8 = r19
        L3a:
            r1 = r27 & 4
            if (r1 == 0) goto L45
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r1.m3876getUnspecified0d7_KjU()
            goto L47
        L45:
            r10 = r21
        L47:
            r1 = r27 & 8
            if (r1 == 0) goto L67
            r1 = 14
            r5 = 0
            r12 = 1052938076(0x3ec28f5c, float:0.38)
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = r8
            r19 = r12
            r20 = r13
            r21 = r14
            r22 = r15
            r23 = r1
            r24 = r5
            long r12 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            goto L69
        L67:
            r12 = r23
        L69:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L77
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButton.kt:622)"
            r14 = r26
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r14, r1, r5)
        L77:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r2 = r2.m3850unboximpl()
            r4 = r16
            androidx.compose.material3.IconButtonColors r5 = r4.m1816defaultIconButtonColors4WTKRHQ$material3_release(r1, r2)
            androidx.compose.material3.IconButtonColors r1 = r5.m1811copyjRlVdoo(r6, r8, r10, r12)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La7:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            return r1
    }

    public final androidx.compose.material3.IconToggleButtonColors iconToggleButtonColors(androidx.compose.runtime.Composer r23, int r24) {
            r22 = this;
            r0 = r23
            r1 = -589987581(0xffffffffdcd58103, float:-4.8076816E17)
            r0.startReplaceGroup(r1)
            java.lang.String r2 = "C(iconToggleButtonColors)651@30397L7,652@30440L11:IconButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButton.kt:650)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r2, r3)
        L1b:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r10 = r1.m3850unboximpl()
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r15 = r22
            androidx.compose.material3.IconToggleButtonColors r1 = r15.m1817defaultIconToggleButtonColors4WTKRHQ$material3_release(r1, r10)
            long r2 = r1.m1838getContentColor0d7_KjU()
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r10)
            if (r2 == 0) goto L5a
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            r23.endReplaceGroup()
            return r1
        L5a:
            r8 = 14
            r9 = 0
            r4 = 1052938076(0x3ec28f5c, float:0.38)
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            long r12 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
            r16 = 53
            r17 = 0
            r3 = 0
            r7 = 0
            r18 = 0
            r20 = 0
            r2 = r1
            r5 = r10
            r9 = r12
            r11 = r18
            r13 = r20
            r15 = r16
            r16 = r17
            androidx.compose.material3.IconToggleButtonColors r1 = androidx.compose.material3.IconToggleButtonColors.m1833copytNS2XkQ$default(r2, r3, r5, r7, r9, r11, r13, r15, r16)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L8c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8c:
            r23.endReplaceGroup()
            return r1
    }

    /* renamed from: iconToggleButtonColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1825iconToggleButtonColors5tl4gsc(long r19, long r21, long r23, long r25, long r27, long r29, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r18 = this;
            r0 = r31
            java.lang.String r1 = "C(iconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)678@31629L7,685@31979L11,686@32052L7:IconButton.kt#uh7d8r"
            r2 = -2020719549(0xffffffff878e4443, float:-2.1405906E-34)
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
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r1 == 0) goto L38
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r8 = r1.m3850unboximpl()
            goto L3a
        L38:
            r8 = r21
        L3a:
            r1 = r33 & 4
            if (r1 == 0) goto L45
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r1.m3876getUnspecified0d7_KjU()
            goto L47
        L45:
            r10 = r23
        L47:
            r1 = r33 & 8
            if (r1 == 0) goto L67
            r1 = 14
            r5 = 0
            r12 = 1052938076(0x3ec28f5c, float:0.38)
            r13 = 0
            r14 = 0
            r15 = 0
            r19 = r8
            r21 = r12
            r22 = r13
            r23 = r14
            r24 = r15
            r25 = r1
            r26 = r5
            long r12 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r19, r21, r22, r23, r24, r25, r26)
            goto L69
        L67:
            r12 = r25
        L69:
            r1 = r33 & 16
            if (r1 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r14 = r1.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r14 = r27
        L76:
            r1 = r33 & 32
            if (r1 == 0) goto L81
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r1.m3876getUnspecified0d7_KjU()
            goto L83
        L81:
            r16 = r29
        L83:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L91
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButton.kt:685)"
            r4 = r32
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r5)
        L91:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r2 = r2.m3850unboximpl()
            r4 = r18
            androidx.compose.material3.IconToggleButtonColors r5 = r4.m1817defaultIconToggleButtonColors4WTKRHQ$material3_release(r1, r2)
            androidx.compose.material3.IconToggleButtonColors r1 = r5.m1834copytNS2XkQ(r6, r8, r10, r12, r14, r16)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lc4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            return r1
    }

    public final androidx.compose.foundation.BorderStroke outlinedIconButtonBorder(boolean r9, androidx.compose.runtime.Composer r10, int r11) {
            r8 = this;
            java.lang.String r0 = "C(outlinedIconButtonBorder)1100@51643L108:IconButton.kt#uh7d8r"
            r1 = -511461558(0xffffffffe183b74a, float:-3.0371636E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonBorder (IconButton.kt:1091)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r0, r2)
        L14:
            java.lang.String r11 = "CC:CompositionLocal.kt#9igjgp"
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r9 == 0) goto L40
            r9 = 1186104514(0x46b284c2, float:22850.379)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "1094@51433L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r11)
            java.lang.Object r9 = r10.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.ui.graphics.Color r9 = (androidx.compose.ui.graphics.Color) r9
            long r0 = r9.m3850unboximpl()
            r10.endReplaceGroup()
            goto L71
        L40:
            r9 = 1186170420(0x46b38634, float:22979.102)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "1096@51496L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r11)
            java.lang.Object r9 = r10.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.ui.graphics.Color r9 = (androidx.compose.ui.graphics.Color) r9
            long r0 = r9.m3850unboximpl()
            r6 = 14
            r7 = 0
            r2 = 1039516303(0x3df5c28f, float:0.12)
            r3 = 0
            r4 = 0
            r5 = 0
            long r0 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r0, r2, r3, r4, r5, r6, r7)
            r10.endReplaceGroup()
        L71:
            r9 = 176816691(0xa8a0233, float:1.3289744E-32)
            java.lang.String r11 = "CC(remember):IconButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r9, r11)
            boolean r9 = r10.changed(r0)
            java.lang.Object r11 = r10.rememberedValue()
            if (r9 != 0) goto L8b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r11 != r9) goto L98
        L8b:
            androidx.compose.material3.tokens.OutlinedIconButtonTokens r9 = androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE
            float r9 = r9.m3036getUnselectedOutlineWidthD9Ej5fM()
            androidx.compose.foundation.BorderStroke r11 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r9, r0)
            r10.updateRememberedValue(r11)
        L98:
            androidx.compose.foundation.BorderStroke r11 = (androidx.compose.foundation.BorderStroke) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto La6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r11
    }

    public final androidx.compose.material3.IconButtonColors outlinedIconButtonColors(androidx.compose.runtime.Composer r19, int r20) {
            r18 = this;
            r0 = r19
            r1 = 389287465(0x17340e29, float:5.817901E-25)
            r0.startReplaceGroup(r1)
            java.lang.String r2 = "C(outlinedIconButtonColors)940@44790L11,940@44852L7,941@44906L7:IconButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButton.kt:938)"
            r4 = r20
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r2, r3)
        L1b:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r19)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r5 = r2.m3850unboximpl()
            r2 = r18
            androidx.compose.material3.IconButtonColors r7 = r2.m1818defaultOutlinedIconButtonColors4WTKRHQ$material3_release(r1, r5)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r19)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r3 = r1.m3850unboximpl()
            long r5 = r7.m1813getContentColor0d7_KjU()
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r5, r3)
            if (r1 == 0) goto L70
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L6c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6c:
            r19.endReplaceGroup()
            return r7
        L70:
            r14 = 14
            r15 = 0
            r10 = 1052938076(0x3ec28f5c, float:0.38)
            r11 = 0
            r12 = 0
            r13 = 0
            r8 = r3
            long r14 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r8, r10, r11, r12, r13, r14, r15)
            r16 = 5
            r17 = 0
            r8 = 0
            r12 = 0
            r10 = r3
            androidx.compose.material3.IconButtonColors r1 = androidx.compose.material3.IconButtonColors.m1808copyjRlVdoo$default(r7, r8, r10, r12, r14, r16, r17)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L94:
            r19.endReplaceGroup()
            return r1
    }

    /* renamed from: outlinedIconButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1826outlinedIconButtonColorsro_MJ88(long r17, long r19, long r21, long r23, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r16 = this;
            r0 = r25
            java.lang.String r1 = "C(outlinedIconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)965@45873L7,970@46107L11,971@46182L7:IconButton.kt#uh7d8r"
            r2 = -1030517545(0xffffffffc2938cd7, float:-73.77508)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r27 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r17
        L18:
            r1 = r27 & 2
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r1 == 0) goto L38
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r8 = r1.m3850unboximpl()
            goto L3a
        L38:
            r8 = r19
        L3a:
            r1 = r27 & 4
            if (r1 == 0) goto L45
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r1.m3876getUnspecified0d7_KjU()
            goto L47
        L45:
            r10 = r21
        L47:
            r1 = r27 & 8
            if (r1 == 0) goto L67
            r1 = 14
            r5 = 0
            r12 = 1052938076(0x3ec28f5c, float:0.38)
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = r8
            r19 = r12
            r20 = r13
            r21 = r14
            r22 = r15
            r23 = r1
            r24 = r5
            long r12 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            goto L69
        L67:
            r12 = r23
        L69:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L77
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButton.kt:970)"
            r14 = r26
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r14, r1, r5)
        L77:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r2 = r2.m3850unboximpl()
            r4 = r16
            androidx.compose.material3.IconButtonColors r5 = r4.m1818defaultOutlinedIconButtonColors4WTKRHQ$material3_release(r1, r2)
            androidx.compose.material3.IconButtonColors r1 = r5.m1811copyjRlVdoo(r6, r8, r10, r12)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La7:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            return r1
    }

    public final androidx.compose.foundation.BorderStroke outlinedIconToggleButtonBorder(boolean r4, boolean r5, androidx.compose.runtime.Composer r6, int r7) {
            r3 = this;
            r0 = 1244729690(0x4a31115a, float:2901078.5)
            r6.startReplaceGroup(r0)
            java.lang.String r1 = "C(outlinedIconToggleButtonBorder)P(1)1082@51041L33:IconButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonBorder (IconButton.kt:1078)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r1, r2)
        L17:
            if (r5 == 0) goto L27
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L22
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22:
            r6.endReplaceGroup()
            r4 = 0
            return r4
        L27:
            r5 = r7 & 14
            int r7 = r7 >> 3
            r7 = r7 & 112(0x70, float:1.57E-43)
            r5 = r5 | r7
            androidx.compose.foundation.BorderStroke r4 = r3.outlinedIconButtonBorder(r4, r6, r5)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L3b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3b:
            r6.endReplaceGroup()
            return r4
    }

    public final androidx.compose.material3.IconToggleButtonColors outlinedIconToggleButtonColors(androidx.compose.runtime.Composer r23, int r24) {
            r22 = this;
            r0 = r23
            r1 = -779749183(0xffffffffd185f8c1, float:-7.192551E10)
            r0.startReplaceGroup(r1)
            java.lang.String r2 = "C(outlinedIconToggleButtonColors)1001@47390L7,1002@47433L11:IconButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButton.kt:1000)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r2, r3)
        L1b:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r10 = r1.m3850unboximpl()
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r15 = r22
            androidx.compose.material3.IconToggleButtonColors r1 = r15.m1819defaultOutlinedIconToggleButtonColors4WTKRHQ$material3_release(r1, r10)
            long r2 = r1.m1838getContentColor0d7_KjU()
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r10)
            if (r2 == 0) goto L5a
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            r23.endReplaceGroup()
            return r1
        L5a:
            r8 = 14
            r9 = 0
            r4 = 1052938076(0x3ec28f5c, float:0.38)
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            long r12 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
            r16 = 53
            r17 = 0
            r3 = 0
            r7 = 0
            r18 = 0
            r20 = 0
            r2 = r1
            r5 = r10
            r9 = r12
            r11 = r18
            r13 = r20
            r15 = r16
            r16 = r17
            androidx.compose.material3.IconToggleButtonColors r1 = androidx.compose.material3.IconToggleButtonColors.m1833copytNS2XkQ$default(r2, r3, r5, r7, r9, r11, r13, r15, r16)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L8c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8c:
            r23.endReplaceGroup()
            return r1
    }

    /* renamed from: outlinedIconToggleButtonColors-5tl4gsc  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1827outlinedIconToggleButtonColors5tl4gsc(long r20, long r22, long r24, long r26, long r28, long r30, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r19 = this;
            r0 = r32
            r1 = r33
            java.lang.String r2 = "C(outlinedIconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)1028@48650L7,1033@48932L38,1035@49025L11,1036@49106L7:IconButton.kt#uh7d8r"
            r3 = 2130592709(0x7efe43c5, float:1.689879E38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r34 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r20
        L1a:
            r2 = r34 & 2
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r2 == 0) goto L3a
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r4)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r9 = r2.m3850unboximpl()
            goto L3c
        L3a:
            r9 = r22
        L3c:
            r2 = r34 & 4
            if (r2 == 0) goto L47
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r2.m3876getUnspecified0d7_KjU()
            goto L49
        L47:
            r11 = r24
        L49:
            r2 = r34 & 8
            if (r2 == 0) goto L6a
            r2 = 14
            r6 = 0
            r13 = 1052938076(0x3ec28f5c, float:0.38)
            r14 = 0
            r15 = 0
            r16 = 0
            r20 = r9
            r22 = r13
            r23 = r14
            r24 = r15
            r25 = r16
            r26 = r2
            r27 = r6
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r20, r22, r23, r24, r25, r26, r27)
            goto L6c
        L6a:
            r13 = r26
        L6c:
            r2 = r34 & 16
            if (r2 == 0) goto L78
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r15 = r2.m3876getUnspecified0d7_KjU()
            r5 = r15
            goto L7a
        L78:
            r5 = r28
        L7a:
            r2 = r34 & 32
            if (r2 == 0) goto L89
            int r2 = r1 >> 12
            r2 = r2 & 14
            long r15 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r0, r2)
            r17 = r15
            goto L8b
        L89:
            r17 = r30
        L8b:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L97
            r2 = -1
            java.lang.String r15 = "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButton.kt:1035)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r15)
        L97:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r2 = r2.m3850unboximpl()
            r4 = r19
            androidx.compose.material3.IconToggleButtonColors r1 = r4.m1819defaultOutlinedIconToggleButtonColors4WTKRHQ$material3_release(r1, r2)
            r15 = r5
            r6 = r1
            androidx.compose.material3.IconToggleButtonColors r1 = r6.m1834copytNS2XkQ(r7, r9, r11, r13, r15, r17)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lcc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lcc:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r32)
            return r1
    }
}
