package androidx.compose.material3;
/* compiled from: Card.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u0010(\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010\u001cJN\u0010*\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010'J\u0017\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H\u0007¢\u0006\u0002\u00100J\r\u00101\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u00101\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u0010\u001cJN\u00103\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u0010'R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0012\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"Landroidx/compose/material3/CardDefaults;", "", "()V", "elevatedShape", "Landroidx/compose/ui/graphics/Shape;", "getElevatedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape", "shape", "getShape", "defaultCardColors", "Landroidx/compose/material3/CardColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCardColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CardColors;", "defaultElevatedCardColors", "getDefaultElevatedCardColors$material3_release", "defaultOutlinedCardColors", "getDefaultOutlinedCardColors$material3_release", "cardColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CardColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "cardColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardColors;", "cardElevation", "Landroidx/compose/material3/CardElevation;", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "cardElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardElevation;", "elevatedCardColors", "elevatedCardColors-ro_MJ88", "elevatedCardElevation", "elevatedCardElevation-aqJV_2Y", "outlinedCardBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "outlinedCardColors", "outlinedCardColors-ro_MJ88", "outlinedCardElevation", "outlinedCardElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CardDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.CardDefaults INSTANCE = null;

    static {
            androidx.compose.material3.CardDefaults r0 = new androidx.compose.material3.CardDefaults
            r0.<init>()
            androidx.compose.material3.CardDefaults.INSTANCE = r0
            return
    }

    private CardDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.CardColors cardColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(cardColors)476@21292L11:Card.kt#uh7d8r"
            r1 = -1876034303(0xffffffff902dfd01, float:-3.431314E-29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CardDefaults.cardColors (Card.kt:476)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.CardColors r5 = r3.getDefaultCardColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: cardColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.CardColors m1508cardColorsro_MJ88(long r16, long r18, long r20, long r22, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r15 = this;
            r0 = r24
            r1 = r25
            java.lang.String r2 = "C(cardColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)490@21903L31,494@22109L11:Card.kt#uh7d8r"
            r3 = -1589582123(0xffffffffa140e6d5, float:-6.5357634E-19)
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
            if (r2 == 0) goto L57
            r2 = 14
            r4 = 0
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            r6 = 0
            r13 = 0
            r14 = 0
            r16 = r9
            r18 = r5
            r19 = r6
            r20 = r13
            r21 = r14
            r22 = r2
            r23 = r4
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            r13 = r4
            goto L59
        L57:
            r13 = r22
        L59:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L65
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.CardDefaults.cardColors (Card.kt:494)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L65:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r15
            androidx.compose.material3.CardColors r6 = r15.getDefaultCardColors$material3_release(r1)
            androidx.compose.material3.CardColors r1 = r6.m1503copyjRlVdoo(r7, r9, r11, r13)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L7e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r24)
            return r1
    }

    /* renamed from: cardElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.CardElevation m1509cardElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(cardElevation)P(0:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,1:c#ui.unit.Dp):Card.kt#uh7d8r"
            r1 = -574898487(0xffffffffddbbbec9, float:-1.6910589E18)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.FilledCardTokens r0 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r0 = r0.m2927getContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.FilledCardTokens r0 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r0 = r0.m2933getPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r13
        L24:
            r0 = r20 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.FilledCardTokens r0 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r0 = r0.m2930getFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r0 = r20 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.FilledCardTokens r0 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r0 = r0.m2931getHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r15
        L3e:
            r0 = r20 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.FilledCardTokens r0 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r0 = r0.m2929getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L4c
        L4a:
            r8 = r16
        L4c:
            r0 = r20 & 32
            if (r0 == 0) goto L58
            androidx.compose.material3.tokens.FilledCardTokens r0 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r0 = r0.m2928getDisabledContainerElevationD9Ej5fM()
            r9 = r0
            goto L5a
        L58:
            r9 = r17
        L5a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L68
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:405)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L68:
            androidx.compose.material3.CardElevation r0 = new androidx.compose.material3.CardElevation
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

    public final androidx.compose.material3.CardColors elevatedCardColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(elevatedCardColors)522@23477L11:Card.kt#uh7d8r"
            r1 = 1610137975(0x5ff8c177, float:3.5849478E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:522)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.CardColors r5 = r3.getDefaultElevatedCardColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: elevatedCardColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.CardColors m1510elevatedCardColorsro_MJ88(long r16, long r18, long r20, long r22, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r15 = this;
            r0 = r24
            r1 = r25
            java.lang.String r2 = "C(elevatedCardColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)536@24145L31,540@24351L11:Card.kt#uh7d8r"
            r3 = 139558303(0x8517d9f, float:6.3041317E-34)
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
            if (r2 == 0) goto L57
            r2 = 14
            r4 = 0
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            r6 = 0
            r13 = 0
            r14 = 0
            r16 = r9
            r18 = r5
            r19 = r6
            r20 = r13
            r21 = r14
            r22 = r2
            r23 = r4
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            r13 = r4
            goto L59
        L57:
            r13 = r22
        L59:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L65
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:540)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L65:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r15
            androidx.compose.material3.CardColors r6 = r15.getDefaultElevatedCardColors$material3_release(r1)
            androidx.compose.material3.CardColors r1 = r6.m1503copyjRlVdoo(r7, r9, r11, r13)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L7e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r24)
            return r1
    }

    /* renamed from: elevatedCardElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.CardElevation m1511elevatedCardElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(elevatedCardElevation)P(0:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,1:c#ui.unit.Dp):Card.kt#uh7d8r"
            r1 = 1154241939(0x44cc5593, float:1634.6742)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.ElevatedCardTokens r0 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r0 = r0.m2846getContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r20 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.ElevatedCardTokens r0 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r0 = r0.m2852getPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r13
        L24:
            r0 = r20 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.ElevatedCardTokens r0 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r0 = r0.m2849getFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r14
        L31:
            r0 = r20 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.ElevatedCardTokens r0 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r0 = r0.m2850getHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r15
        L3e:
            r0 = r20 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.ElevatedCardTokens r0 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r0 = r0.m2848getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L4c
        L4a:
            r8 = r16
        L4c:
            r0 = r20 & 32
            if (r0 == 0) goto L58
            androidx.compose.material3.tokens.ElevatedCardTokens r0 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r0 = r0.m2847getDisabledContainerElevationD9Ej5fM()
            r9 = r0
            goto L5a
        L58:
            r9 = r17
        L5a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L68
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:434)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L68:
            androidx.compose.material3.CardElevation r0 = new androidx.compose.material3.CardElevation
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

    public final androidx.compose.material3.CardColors getDefaultCardColors$material3_release(androidx.compose.material3.ColorScheme r20) {
            r19 = this;
            r0 = r20
            androidx.compose.material3.CardColors r1 = r20.getDefaultCardColorsCached$material3_release()
            if (r1 != 0) goto L6f
            androidx.compose.material3.CardColors r1 = new androidx.compose.material3.CardColors
            androidx.compose.material3.tokens.FilledCardTokens r2 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledCardTokens r2 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r5 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            androidx.compose.material3.tokens.FilledCardTokens r2 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledCardTokens r2 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledCardTokens r2 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r7 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r7, r9)
            androidx.compose.material3.tokens.FilledCardTokens r2 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r11 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r9)
            r17 = 14
            r18 = 0
            r13 = 1052938076(0x3ec28f5c, float:0.38)
            r14 = 0
            r15 = 0
            r16 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r11, r13, r14, r15, r16, r17, r18)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultCardColorsCached$material3_release(r1)
        L6f:
            return r1
    }

    public final androidx.compose.material3.CardColors getDefaultElevatedCardColors$material3_release(androidx.compose.material3.ColorScheme r20) {
            r19 = this;
            r0 = r20
            androidx.compose.material3.CardColors r1 = r20.getDefaultElevatedCardColorsCached$material3_release()
            if (r1 != 0) goto L6f
            androidx.compose.material3.CardColors r1 = new androidx.compose.material3.CardColors
            androidx.compose.material3.tokens.ElevatedCardTokens r2 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ElevatedCardTokens r2 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r5 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            androidx.compose.material3.tokens.ElevatedCardTokens r2 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ElevatedCardTokens r2 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.ElevatedCardTokens r2 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r7 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r7, r9)
            androidx.compose.material3.tokens.ElevatedCardTokens r2 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r11 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r9)
            r17 = 14
            r18 = 0
            r13 = 1052938076(0x3ec28f5c, float:0.38)
            r14 = 0
            r15 = 0
            r16 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r11, r13, r14, r15, r16, r17, r18)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultElevatedCardColorsCached$material3_release(r1)
        L6f:
            return r1
    }

    public final androidx.compose.material3.CardColors getDefaultOutlinedCardColors$material3_release(androidx.compose.material3.ColorScheme r20) {
            r19 = this;
            r0 = r20
            androidx.compose.material3.CardColors r1 = r20.getDefaultOutlinedCardColorsCached$material3_release()
            if (r1 != 0) goto L51
            androidx.compose.material3.CardColors r1 = new androidx.compose.material3.CardColors
            androidx.compose.material3.tokens.OutlinedCardTokens r2 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.OutlinedCardTokens r2 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r5 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r5)
            androidx.compose.material3.tokens.OutlinedCardTokens r2 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.OutlinedCardTokens r2 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            long r11 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r0, r9)
            r17 = 14
            r18 = 0
            r13 = 1052938076(0x3ec28f5c, float:0.38)
            r14 = 0
            r15 = 0
            r16 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r11, r13, r14, r15, r16, r17, r18)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultOutlinedCardColorsCached$material3_release(r1)
        L51:
            return r1
    }

    public final androidx.compose.ui.graphics.Shape getElevatedShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C380@16675L5:Card.kt#uh7d8r"
            r1 = -133496185(0xfffffffff80b0287, float:-1.1277821E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:380)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ElevatedCardTokens r5 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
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
            java.lang.String r0 = "C384@16820L5:Card.kt#uh7d8r"
            r1 = 1095404023(0x414a89f7, float:12.658683)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:384)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.OutlinedCardTokens r5 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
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

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C376@16530L5:Card.kt#uh7d8r"
            r1 = 1266660211(0x4b7fb373, float:1.6757619E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:376)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FilledCardTokens r5 = androidx.compose.material3.tokens.FilledCardTokens.INSTANCE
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

    public final androidx.compose.foundation.BorderStroke outlinedCardBorder(boolean r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r8 = this;
            java.lang.String r0 = "C(outlinedCardBorder)626@28402L72:Card.kt#uh7d8r"
            r1 = -392936593(0xffffffffe894436f, float:-5.6012334E24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            r0 = 1
            r12 = r12 & r0
            if (r12 == 0) goto Ld
            r9 = r0
        Ld:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L19
            r12 = -1
            java.lang.String r0 = "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:617)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r0)
        L19:
            r11 = 6
            if (r9 == 0) goto L35
            r9 = -134409770(0xfffffffff7fd11d6, float:-1.02657255E34)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "620@28131L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            androidx.compose.material3.tokens.OutlinedCardTokens r9 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getOutlineColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.getValue(r9, r10, r11)
            r10.endReplaceGroup()
            goto L68
        L35:
            r9 = -134330379(0xfffffffff7fe47f5, float:-1.0314866E34)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "622@28214L5,624@28366L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            androidx.compose.material3.tokens.OutlinedCardTokens r9 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getDisabledOutlineColor()
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r9, r10, r11)
            r6 = 14
            r7 = 0
            r2 = 1039516303(0x3df5c28f, float:0.12)
            r3 = 0
            r4 = 0
            r5 = 0
            long r0 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r0, r2, r3, r4, r5, r6, r7)
            androidx.compose.material3.tokens.ElevatedCardTokens r9 = androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getContainerColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.getValue(r9, r10, r11)
            long r11 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r0, r11)
            r10.endReplaceGroup()
        L68:
            r9 = -974156849(0xffffffffc5ef8bcf, float:-7665.476)
            java.lang.String r0 = "CC(remember):Card.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r9, r0)
            boolean r9 = r10.changed(r11)
            java.lang.Object r0 = r10.rememberedValue()
            if (r9 != 0) goto L82
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L8f
        L82:
            androidx.compose.material3.tokens.OutlinedCardTokens r9 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            float r9 = r9.m3032getOutlineWidthD9Ej5fM()
            androidx.compose.foundation.BorderStroke r0 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r9, r11)
            r10.updateRememberedValue(r0)
        L8f:
            androidx.compose.foundation.BorderStroke r0 = (androidx.compose.foundation.BorderStroke) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r0
    }

    public final androidx.compose.material3.CardColors outlinedCardColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(outlinedCardColors)571@25869L11:Card.kt#uh7d8r"
            r1 = -1204388929(0xffffffffb8367bbf, float:-4.350743E-5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:571)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.CardColors r5 = r3.getDefaultOutlinedCardColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: outlinedCardColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.CardColors m1512outlinedCardColorsro_MJ88(long r18, long r20, long r22, long r24, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r17 = this;
            r0 = r26
            r1 = r27
            java.lang.String r2 = "C(outlinedCardColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)585@26537L31,587@26667L31,589@26762L11:Card.kt#uh7d8r"
            r3 = -1112362409(0xffffffffbdb2b257, float:-0.08725422)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r28 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r18
        L1a:
            r2 = r28 & 2
            if (r2 == 0) goto L26
            r2 = r1 & 14
            long r4 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r0, r2)
            r9 = r4
            goto L28
        L26:
            r9 = r20
        L28:
            r2 = r28 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r22
        L36:
            r2 = r28 & 8
            if (r2 == 0) goto L5e
            r2 = r1 & 14
            long r4 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r0, r2)
            r2 = 14
            r6 = 0
            r13 = 1052938076(0x3ec28f5c, float:0.38)
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = r4
            r20 = r13
            r21 = r14
            r22 = r15
            r23 = r16
            r24 = r2
            r25 = r6
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r18, r20, r21, r22, r23, r24, r25)
            r13 = r4
            goto L60
        L5e:
            r13 = r24
        L60:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L6c
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:589)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L6c:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r17
            androidx.compose.material3.CardColors r6 = r2.getDefaultOutlinedCardColors$material3_release(r1)
            androidx.compose.material3.CardColors r1 = r6.m1503copyjRlVdoo(r7, r9, r11, r13)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L86
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L86:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            return r1
    }

    /* renamed from: outlinedCardElevation-aqJV_2Y  reason: not valid java name */
    public final androidx.compose.material3.CardElevation m1513outlinedCardElevationaqJV_2Y(float r12, float r13, float r14, float r15, float r16, float r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r11 = this;
            java.lang.String r0 = "C(outlinedCardElevation)P(0:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,1:c#ui.unit.Dp):Card.kt#uh7d8r"
            r1 = -97678773(0xfffffffffa2d8a4b, float:-2.2526807E35)
            r2 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r20 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.OutlinedCardTokens r0 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            float r0 = r0.m3026getContainerElevationD9Ej5fM()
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
            androidx.compose.material3.tokens.OutlinedCardTokens r0 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            float r0 = r0.m3028getDraggedContainerElevationD9Ej5fM()
            r8 = r0
            goto L3a
        L38:
            r8 = r16
        L3a:
            r0 = r20 & 32
            if (r0 == 0) goto L46
            androidx.compose.material3.tokens.OutlinedCardTokens r0 = androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE
            float r0 = r0.m3027getDisabledContainerElevationD9Ej5fM()
            r9 = r0
            goto L48
        L46:
            r9 = r17
        L48:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L56
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:463)"
            r10 = r19
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r3)
        L56:
            androidx.compose.material3.CardElevation r0 = new androidx.compose.material3.CardElevation
            r10 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L66
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L66:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }
}
