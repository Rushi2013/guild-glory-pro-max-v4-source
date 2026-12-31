package androidx.compose.material3;
/* compiled from: Tooltip.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010\u001f\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\"J:\u0010!\u001a\u00020\u00152\b\b\u0002\u0010#\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u0010&\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\u0014\u001a\u00020\u0015*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, d2 = {"Landroidx/compose/material3/TooltipDefaults;", "", "()V", "caretSize", "Landroidx/compose/ui/unit/DpSize;", "getCaretSize-MYxV2XQ", "()J", "J", "plainTooltipContainerColor", "Landroidx/compose/ui/graphics/Color;", "getPlainTooltipContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "plainTooltipContainerShape", "Landroidx/compose/ui/graphics/Shape;", "getPlainTooltipContainerShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "plainTooltipContentColor", "getPlainTooltipContentColor", "richTooltipContainerShape", "getRichTooltipContainerShape", "defaultRichTooltipColors", "Landroidx/compose/material3/RichTooltipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultRichTooltipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/RichTooltipColors;", "rememberPlainTooltipPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/unit/Dp;", "rememberPlainTooltipPositionProvider-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/PopupPositionProvider;", "rememberRichTooltipPositionProvider", "rememberRichTooltipPositionProvider-kHDZbjc", "richTooltipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RichTooltipColors;", "containerColor", "contentColor", "titleContentColor", "actionContentColor", "richTooltipColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/RichTooltipColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TooltipDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.TooltipDefaults INSTANCE = null;
    private static final long caretSize = 0;

    static {
            androidx.compose.material3.TooltipDefaults r0 = new androidx.compose.material3.TooltipDefaults
            r0.<init>()
            androidx.compose.material3.TooltipDefaults.INSTANCE = r0
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = 8
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            long r0 = androidx.compose.ui.unit.DpKt.m6321DpSizeYgX7TsA(r0, r1)
            androidx.compose.material3.TooltipDefaults.caretSize = r0
            return
    }

    private TooltipDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getCaretSize-MYxV2XQ  reason: not valid java name */
    public final long m2520getCaretSizeMYxV2XQ() {
            r2 = this;
            long r0 = androidx.compose.material3.TooltipDefaults.caretSize
            return r0
    }

    public final androidx.compose.material3.RichTooltipColors getDefaultRichTooltipColors$material3_release(androidx.compose.material3.ColorScheme r12) {
            r11 = this;
            androidx.compose.material3.RichTooltipColors r0 = r12.getDefaultRichTooltipColorsCached$material3_release()
            if (r0 != 0) goto L38
            androidx.compose.material3.RichTooltipColors r0 = new androidx.compose.material3.RichTooltipColors
            androidx.compose.material3.tokens.RichTooltipTokens r1 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getContainerColor()
            long r2 = androidx.compose.material3.ColorSchemeKt.fromToken(r12, r1)
            androidx.compose.material3.tokens.RichTooltipTokens r1 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSupportingTextColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.fromToken(r12, r1)
            androidx.compose.material3.tokens.RichTooltipTokens r1 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getSubheadColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.fromToken(r12, r1)
            androidx.compose.material3.tokens.RichTooltipTokens r1 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getActionLabelTextColor()
            long r8 = androidx.compose.material3.ColorSchemeKt.fromToken(r12, r1)
            r10 = 0
            r1 = r0
            r1.<init>(r2, r4, r6, r8, r10)
            r12.setDefaultRichTooltipColorsCached$material3_release(r0)
        L38:
            return r0
    }

    public final long getPlainTooltipContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C244@10694L5:Tooltip.kt#uh7d8r"
            r1 = 102696215(0x61f0517, float:2.9908316E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:244)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PlainTooltipTokens r5 = androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getPlainTooltipContainerShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C240@10518L5:Tooltip.kt#uh7d8r"
            r1 = 49570325(0x2f46215, float:3.5908874E-37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:240)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PlainTooltipTokens r5 = androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE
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

    public final long getPlainTooltipContentColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C248@10882L5:Tooltip.kt#uh7d8r"
            r1 = -1982928937(0xffffffff89cee7d7, float:-4.9810717E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:248)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PlainTooltipTokens r5 = androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getSupportingTextColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getRichTooltipContainerShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C252@11055L5:Tooltip.kt#uh7d8r"
            r1 = 1138709783(0x43df5517, float:446.66476)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TooltipDefaults.<get-richTooltipContainerShape> (Tooltip.kt:252)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.RichTooltipTokens r5 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE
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

    /* renamed from: rememberPlainTooltipPositionProvider-kHDZbjc  reason: not valid java name */
    public final androidx.compose.ui.window.PopupPositionProvider m2521rememberPlainTooltipPositionProviderkHDZbjc(float r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            r2 = this;
            java.lang.String r0 = "C(rememberPlainTooltipPositionProvider)P(0:c#ui.unit.Dp)*304@13227L7,305@13298L897:Tooltip.kt#uh7d8r"
            r1 = 1047866909(0x3e752e1d, float:0.23943372)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            r6 = r6 & 1
            if (r6 == 0) goto L10
            float r3 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
        L10:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1c
            r6 = -1
            java.lang.String r0 = "androidx.compose.material3.TooltipDefaults.rememberPlainTooltipPositionProvider (Tooltip.kt:302)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r6, r0)
        L1c:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r6 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r0)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
            int r3 = r5.mo367roundToPx0680j_4(r3)
            r5 = 1994502237(0x76e1b05d, float:2.2887575E33)
            java.lang.String r6 = "CC(remember):Tooltip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r6)
            boolean r5 = r4.changed(r3)
            java.lang.Object r6 = r4.rememberedValue()
            if (r5 != 0) goto L51
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L59
        L51:
            androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 r6 = new androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1
            r6.<init>(r3)
            r4.updateRememberedValue(r6)
        L59:
            androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 r6 = (androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L67
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L67:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.window.PopupPositionProvider r6 = (androidx.compose.ui.window.PopupPositionProvider) r6
            return r6
    }

    /* renamed from: rememberRichTooltipPositionProvider-kHDZbjc  reason: not valid java name */
    public final androidx.compose.ui.window.PopupPositionProvider m2522rememberRichTooltipPositionProviderkHDZbjc(float r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            r2 = this;
            java.lang.String r0 = "C(rememberRichTooltipPositionProvider)P(0:c#ui.unit.Dp)*337@14707L7,338@14778L1457:Tooltip.kt#uh7d8r"
            r1 = -1538806795(0xffffffffa447abf5, float:-4.32969E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            r6 = r6 & 1
            if (r6 == 0) goto L10
            float r3 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
        L10:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1c
            r6 = -1
            java.lang.String r0 = "androidx.compose.material3.TooltipDefaults.rememberRichTooltipPositionProvider (Tooltip.kt:335)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r6, r0)
        L1c:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r6 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r0)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
            int r3 = r5.mo367roundToPx0680j_4(r3)
            r5 = -1778011319(0xffffffff9605b349, float:-1.0800227E-25)
            java.lang.String r6 = "CC(remember):Tooltip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r6)
            boolean r5 = r4.changed(r3)
            java.lang.Object r6 = r4.rememberedValue()
            if (r5 != 0) goto L51
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L59
        L51:
            androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1 r6 = new androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1
            r6.<init>(r3)
            r4.updateRememberedValue(r6)
        L59:
            androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1 r6 = (androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L67
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L67:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.window.PopupPositionProvider r6 = (androidx.compose.ui.window.PopupPositionProvider) r6
            return r6
    }

    public final androidx.compose.material3.RichTooltipColors richTooltipColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(richTooltipColors)261@11362L11:Tooltip.kt#uh7d8r"
            r1 = -1622312141(0xffffffff9f4d7b33, float:-4.3512347E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:261)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.RichTooltipColors r5 = r3.getDefaultRichTooltipColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: richTooltipColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.RichTooltipColors m2523richTooltipColorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(richTooltipColors)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color)274@11844L11:Tooltip.kt#uh7d8r"
            r2 = 1498555081(0x595222c9, float:3.6967495E15)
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
            java.lang.String r3 = "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:274)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.RichTooltipColors r5 = r14.getDefaultRichTooltipColors$material3_release(r1)
            androidx.compose.material3.RichTooltipColors r1 = r5.m2077copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }
}
