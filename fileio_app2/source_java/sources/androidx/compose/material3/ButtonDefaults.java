package androidx.compose.material3;
/* compiled from: Button.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010:\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010:\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bA\u0010BJD\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010L\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010BJD\u0010N\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bO\u0010KJ\r\u0010P\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010P\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bQ\u0010BJD\u0010R\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bS\u0010KJ\u0017\u0010#\u001a\u00020$2\b\b\u0002\u0010T\u001a\u00020UH\u0007¢\u0006\u0002\u0010VJ\r\u0010W\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010W\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bX\u0010BJ\r\u0010Y\u001a\u00020.H\u0007¢\u0006\u0002\u0010;J:\u0010Y\u001a\u00020.2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020=H\u0007ø\u0001\u0000¢\u0006\u0004\bZ\u0010BR\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR\u0016\u0010\u0019\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\nR\u0016\u0010\u001c\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u001d\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0011\u0010#\u001a\u00020$8G¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0011\u0010)\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b*\u0010 R\u0011\u0010+\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b,\u0010 R\u0018\u0010-\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0018\u00102\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u0018\u00104\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0018\u00106\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00101R\u0018\u00108\u001a\u00020.*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, d2 = {"Landroidx/compose/material3/ButtonDefaults;", "", "()V", "ButtonHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ButtonVerticalPadding", "ButtonWithIconContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getButtonWithIconContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "ButtonWithIconHorizontalStartPadding", "ContentPadding", "getContentPadding", "IconSize", "getIconSize-D9Ej5fM", "()F", "IconSpacing", "getIconSpacing-D9Ej5fM", "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "TextButtonContentPadding", "getTextButtonContentPadding", "TextButtonHorizontalPadding", "TextButtonWithIconContentPadding", "getTextButtonWithIconContentPadding", "TextButtonWithIconHorizontalEndPadding", "elevatedShape", "Landroidx/compose/ui/graphics/Shape;", "getElevatedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "filledTonalShape", "getFilledTonalShape", "outlinedButtonBorder", "Landroidx/compose/foundation/BorderStroke;", "getOutlinedButtonBorder", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedShape", "getOutlinedShape", "shape", "getShape", "textShape", "getTextShape", "defaultButtonColors", "Landroidx/compose/material3/ButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ButtonColors;", "defaultElevatedButtonColors", "getDefaultElevatedButtonColors$material3_release", "defaultFilledTonalButtonColors", "getDefaultFilledTonalButtonColors$material3_release", "defaultOutlinedButtonColors", "getDefaultOutlinedButtonColors$material3_release", "defaultTextButtonColors", "getDefaultTextButtonColors$material3_release", "buttonColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ButtonColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "buttonColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonColors;", "buttonElevation", "Landroidx/compose/material3/ButtonElevation;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "buttonElevation-R_JCAzs", "(FFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonElevation;", "elevatedButtonColors", "elevatedButtonColors-ro_MJ88", "elevatedButtonElevation", "elevatedButtonElevation-R_JCAzs", "filledTonalButtonColors", "filledTonalButtonColors-ro_MJ88", "filledTonalButtonElevation", "filledTonalButtonElevation-R_JCAzs", "enabled", "", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "outlinedButtonColors", "outlinedButtonColors-ro_MJ88", "textButtonColors", "textButtonColors-ro_MJ88", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ButtonDefaults {
    public static final int $stable = 0;
    private static final float ButtonHorizontalPadding = 0.0f;
    private static final float ButtonVerticalPadding = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues ButtonWithIconContentPadding = null;
    private static final float ButtonWithIconHorizontalStartPadding = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues ContentPadding = null;
    public static final androidx.compose.material3.ButtonDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;
    private static final float IconSpacing = 0.0f;
    private static final float MinHeight = 0.0f;
    private static final float MinWidth = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues TextButtonContentPadding = null;
    private static final float TextButtonHorizontalPadding = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues TextButtonWithIconContentPadding = null;
    private static final float TextButtonWithIconHorizontalEndPadding = 0.0f;

    static {
            androidx.compose.material3.ButtonDefaults r0 = new androidx.compose.material3.ButtonDefaults
            r0.<init>()
            androidx.compose.material3.ButtonDefaults.INSTANCE = r0
            r0 = 24
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ButtonDefaults.ButtonHorizontalPadding = r0
            r1 = 8
            float r1 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.ButtonDefaults.ButtonVerticalPadding = r2
            androidx.compose.foundation.layout.PaddingValues r3 = androidx.compose.foundation.layout.PaddingKt.m677PaddingValuesa9UjIt4(r0, r2, r0, r2)
            androidx.compose.material3.ButtonDefaults.ContentPadding = r3
            r4 = 16
            float r4 = (float) r4
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.material3.ButtonDefaults.ButtonWithIconHorizontalStartPadding = r5
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m677PaddingValuesa9UjIt4(r5, r2, r0, r2)
            androidx.compose.material3.ButtonDefaults.ButtonWithIconContentPadding = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ButtonDefaults.TextButtonHorizontalPadding = r0
            float r2 = r3.mo634calculateTopPaddingD9Ej5fM()
            float r5 = r3.mo631calculateBottomPaddingD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r2 = androidx.compose.foundation.layout.PaddingKt.m677PaddingValuesa9UjIt4(r0, r2, r0, r5)
            androidx.compose.material3.ButtonDefaults.TextButtonContentPadding = r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.material3.ButtonDefaults.TextButtonWithIconHorizontalEndPadding = r2
            float r4 = r3.mo634calculateTopPaddingD9Ej5fM()
            float r3 = r3.mo631calculateBottomPaddingD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m677PaddingValuesa9UjIt4(r0, r4, r2, r3)
            androidx.compose.material3.ButtonDefaults.TextButtonWithIconContentPadding = r0
            r0 = 58
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ButtonDefaults.MinWidth = r0
            r0 = 40
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ButtonDefaults.MinHeight = r0
            androidx.compose.material3.tokens.FilledButtonTokens r0 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            float r0 = r0.m2925getIconSizeD9Ej5fM()
            androidx.compose.material3.ButtonDefaults.IconSize = r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.ButtonDefaults.IconSpacing = r0
            return
    }

    private ButtonDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.ButtonColors buttonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(buttonColors)564@26242L11:Button.kt#uh7d8r"
            r1 = 1449248637(0x5661c77d, float:6.206173E13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:564)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ButtonColors r5 = r3.getDefaultButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: buttonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.ButtonColors m1488buttonColorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(buttonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)582@27048L11:Button.kt#uh7d8r"
            r2 = -339300779(0xffffffffebc6ae55, float:-4.8038114E26)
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
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:582)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.ButtonColors r5 = r14.getDefaultButtonColors$material3_release(r1)
            androidx.compose.material3.ButtonColors r1 = r5.m1483copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    /* renamed from: buttonElevation-R_JCAzs  reason: not valid java name */
    public final androidx.compose.material3.ButtonElevation m1489buttonElevationR_JCAzs(float r11, float r12, float r13, float r14, float r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r10 = this;
            java.lang.String r0 = "C(buttonElevation)P(0:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp):Button.kt#uh7d8r"
            r1 = 1827791191(0x6cf1e157, float:2.3393221E27)
            r2 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r18 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.FilledButtonTokens r0 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            float r0 = r0.m2920getContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r11
        L17:
            r0 = r18 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.FilledButtonTokens r0 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            float r0 = r0.m2926getPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r12
        L24:
            r0 = r18 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.FilledButtonTokens r0 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            float r0 = r0.m2923getFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r13
        L31:
            r0 = r18 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.FilledButtonTokens r0 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            float r0 = r0.m2924getHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r14
        L3e:
            r0 = r18 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.FilledButtonTokens r0 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            float r0 = r0.m2922getDisabledContainerElevationD9Ej5fM()
            r8 = r0
            goto L4b
        L4a:
            r8 = r15
        L4b:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L59
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:802)"
            r9 = r17
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r3)
        L59:
            androidx.compose.material3.ButtonElevation r0 = new androidx.compose.material3.ButtonElevation
            r9 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    public final androidx.compose.material3.ButtonColors elevatedButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(elevatedButtonColors)609@28364L11:Button.kt#uh7d8r"
            r1 = 2025043443(0x78b3b5f3, float:2.9159735E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:609)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ButtonColors r5 = r3.getDefaultElevatedButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: elevatedButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.ButtonColors m1490elevatedButtonColorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(elevatedButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)627@29223L11:Button.kt#uh7d8r"
            r2 = 1507908383(0x59e0db1f, float:7.911415E15)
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
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:627)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.ButtonColors r5 = r14.getDefaultElevatedButtonColors$material3_release(r1)
            androidx.compose.material3.ButtonColors r1 = r5.m1483copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    /* renamed from: elevatedButtonElevation-R_JCAzs  reason: not valid java name */
    public final androidx.compose.material3.ButtonElevation m1491elevatedButtonElevationR_JCAzs(float r11, float r12, float r13, float r14, float r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r10 = this;
            java.lang.String r0 = "C(elevatedButtonElevation)P(0:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp):Button.kt#uh7d8r"
            r1 = 1065482445(0x3f81f8cd, float:1.0154053)
            r2 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r18 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.ElevatedButtonTokens r0 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r0 = r0.m2839getContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r11
        L17:
            r0 = r18 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.ElevatedButtonTokens r0 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r0 = r0.m2845getPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r12
        L24:
            r0 = r18 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.ElevatedButtonTokens r0 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r0 = r0.m2842getFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r13
        L31:
            r0 = r18 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.ElevatedButtonTokens r0 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r0 = r0.m2843getHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r14
        L3e:
            r0 = r18 & 16
            if (r0 == 0) goto L4a
            androidx.compose.material3.tokens.ElevatedButtonTokens r0 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r0 = r0.m2841getDisabledContainerElevationD9Ej5fM()
            r8 = r0
            goto L4b
        L4a:
            r8 = r15
        L4b:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L59
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.elevatedButtonElevation (Button.kt:829)"
            r9 = r17
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r3)
        L59:
            androidx.compose.material3.ButtonElevation r0 = new androidx.compose.material3.ButtonElevation
            r9 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    public final androidx.compose.material3.ButtonColors filledTonalButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(filledTonalButtonColors)655@30593L11:Button.kt#uh7d8r"
            r1 = 824987837(0x312c50bd, float:2.5075189E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:655)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ButtonColors r5 = r3.getDefaultFilledTonalButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: filledTonalButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.ButtonColors m1492filledTonalButtonColorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(filledTonalButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)674@31482L11:Button.kt#uh7d8r"
            r2 = 1670757653(0x6395bd15, float:5.5243793E21)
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
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:674)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.ButtonColors r5 = r14.getDefaultFilledTonalButtonColors$material3_release(r1)
            androidx.compose.material3.ButtonColors r1 = r5.m1483copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    /* renamed from: filledTonalButtonElevation-R_JCAzs  reason: not valid java name */
    public final androidx.compose.material3.ButtonElevation m1493filledTonalButtonElevationR_JCAzs(float r11, float r12, float r13, float r14, float r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r10 = this;
            java.lang.String r0 = "C(filledTonalButtonElevation)P(0:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp):Button.kt#uh7d8r"
            r1 = 5982871(0x5b4a97, float:8.383788E-39)
            r2 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r0)
            r0 = r18 & 1
            if (r0 == 0) goto L16
            androidx.compose.material3.tokens.FilledTonalButtonTokens r0 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            float r0 = r0.m2943getContainerElevationD9Ej5fM()
            r4 = r0
            goto L17
        L16:
            r4 = r11
        L17:
            r0 = r18 & 2
            if (r0 == 0) goto L23
            androidx.compose.material3.tokens.FilledTonalButtonTokens r0 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            float r0 = r0.m2949getPressedContainerElevationD9Ej5fM()
            r5 = r0
            goto L24
        L23:
            r5 = r12
        L24:
            r0 = r18 & 4
            if (r0 == 0) goto L30
            androidx.compose.material3.tokens.FilledTonalButtonTokens r0 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            float r0 = r0.m2946getFocusContainerElevationD9Ej5fM()
            r6 = r0
            goto L31
        L30:
            r6 = r13
        L31:
            r0 = r18 & 8
            if (r0 == 0) goto L3d
            androidx.compose.material3.tokens.FilledTonalButtonTokens r0 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            float r0 = r0.m2947getHoverContainerElevationD9Ej5fM()
            r7 = r0
            goto L3e
        L3d:
            r7 = r14
        L3e:
            r0 = r18 & 16
            if (r0 == 0) goto L4a
            r0 = 0
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r8 = r0
            goto L4b
        L4a:
            r8 = r15
        L4b:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L59
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.filledTonalButtonElevation (Button.kt:859)"
            r9 = r17
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r3)
        L59:
            androidx.compose.material3.ButtonElevation r0 = new androidx.compose.material3.ButtonElevation
            r9 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    public final androidx.compose.foundation.layout.PaddingValues getButtonWithIconContentPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.ButtonDefaults.ButtonWithIconContentPadding
            return r0
    }

    public final androidx.compose.foundation.layout.PaddingValues getContentPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.ButtonDefaults.ContentPadding
            return r0
    }

    public final androidx.compose.material3.ButtonColors getDefaultButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.ButtonColors r1 = r18.getDefaultButtonColorsCached$material3_release()
            if (r1 != 0) goto L54
            androidx.compose.material3.ButtonColors r1 = new androidx.compose.material3.ButtonColors
            androidx.compose.material3.tokens.FilledButtonTokens r2 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledButtonTokens r2 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledButtonTokens r2 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r13 = 14
            r14 = 0
            r9 = 1039516303(0x3df5c28f, float:0.12)
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledButtonTokens r2 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledLabelTextColor()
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
            r0.setDefaultButtonColorsCached$material3_release(r1)
        L54:
            return r1
    }

    public final androidx.compose.material3.ButtonColors getDefaultElevatedButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.ButtonColors r1 = r18.getDefaultElevatedButtonColorsCached$material3_release()
            if (r1 != 0) goto L5a
            androidx.compose.material3.ButtonColors r1 = new androidx.compose.material3.ButtonColors
            androidx.compose.material3.tokens.ElevatedButtonTokens r2 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ElevatedButtonTokens r2 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ElevatedButtonTokens r2 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ElevatedButtonTokens r2 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r9 = r2.getDisabledContainerOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.ElevatedButtonTokens r2 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledLabelTextColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.ElevatedButtonTokens r2 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
            float r11 = r2.getDisabledLabelTextOpacity()
            r15 = 14
            r16 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultElevatedButtonColorsCached$material3_release(r1)
        L5a:
            return r1
    }

    public final androidx.compose.material3.ButtonColors getDefaultFilledTonalButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.ButtonColors r1 = r18.getDefaultFilledTonalButtonColorsCached$material3_release()
            if (r1 != 0) goto L54
            androidx.compose.material3.ButtonColors r1 = new androidx.compose.material3.ButtonColors
            androidx.compose.material3.tokens.FilledTonalButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.material3.tokens.FilledTonalButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledContainerColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r13 = 14
            r14 = 0
            r9 = 1039516303(0x3df5c28f, float:0.12)
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.tokens.FilledTonalButtonTokens r2 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledLabelTextColor()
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
            r0.setDefaultFilledTonalButtonColorsCached$material3_release(r1)
        L54:
            return r1
    }

    public final androidx.compose.material3.ButtonColors getDefaultOutlinedButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.ButtonColors r1 = r18.getDefaultOutlinedButtonColorsCached$material3_release()
            if (r1 != 0) goto L40
            androidx.compose.material3.ButtonColors r1 = new androidx.compose.material3.ButtonColors
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.OutlinedButtonTokens r2 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.OutlinedButtonTokens r2 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledLabelTextColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r15 = 14
            r16 = 0
            r11 = 1052938076(0x3ec28f5c, float:0.38)
            r12 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultOutlinedButtonColorsCached$material3_release(r1)
        L40:
            return r1
    }

    public final androidx.compose.material3.ButtonColors getDefaultTextButtonColors$material3_release(androidx.compose.material3.ColorScheme r18) {
            r17 = this;
            r0 = r18
            androidx.compose.material3.ButtonColors r1 = r18.getDefaultTextButtonColorsCached$material3_release()
            if (r1 != 0) goto L40
            androidx.compose.material3.ButtonColors r1 = new androidx.compose.material3.ButtonColors
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.TextButtonTokens r2 = androidx.compose.material3.tokens.TextButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r2.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.TextButtonTokens r2 = androidx.compose.material3.tokens.TextButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledLabelTextColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r2)
            r15 = 14
            r16 = 0
            r11 = 1052938076(0x3ec28f5c, float:0.38)
            r12 = 0
            r13 = 0
            r14 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r9, r11, r12, r13, r14, r15, r16)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r5, r7, r9, r11)
            r0.setDefaultTextButtonColorsCached$material3_release(r1)
        L40:
            return r1
    }

    public final androidx.compose.ui.graphics.Shape getElevatedShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C546@25609L5:Button.kt#uh7d8r"
            r1 = 2143958791(0x7fca3707, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.<get-elevatedShape> (Button.kt:546)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ElevatedButtonTokens r5 = androidx.compose.material3.tokens.ElevatedButtonTokens.INSTANCE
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

    public final androidx.compose.ui.graphics.Shape getFilledTonalShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C550@25767L5:Button.kt#uh7d8r"
            r1 = -886584987(0xffffffffcb27c965, float:-1.0996069E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.<get-filledTonalShape> (Button.kt:550)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FilledTonalButtonTokens r5 = androidx.compose.material3.tokens.FilledTonalButtonTokens.INSTANCE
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

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m1494getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ButtonDefaults.IconSize
            return r0
    }

    /* renamed from: getIconSpacing-D9Ej5fM  reason: not valid java name */
    public final float m1495getIconSpacingD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ButtonDefaults.IconSpacing
            return r0
    }

    /* renamed from: getMinHeight-D9Ej5fM  reason: not valid java name */
    public final float m1496getMinHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ButtonDefaults.MinHeight
            return r0
    }

    /* renamed from: getMinWidth-D9Ej5fM  reason: not valid java name */
    public final float m1497getMinWidthD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.ButtonDefaults.MinWidth
            return r0
    }

    @kotlin.Deprecated(message = "Please use the version that takes an `enabled` param to get the `BorderStroke` with the correct opacity", replaceWith = @kotlin.ReplaceWith(expression = "outlinedButtonBorder(enabled)", imports = {}))
    public final androidx.compose.foundation.BorderStroke getOutlinedButtonBorder(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C879@41501L5:Button.kt#uh7d8r"
            r1 = -563957672(0xffffffffde62b058, float:-4.0836632E18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.<get-outlinedButtonBorder> (Button.kt:877)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.OutlinedButtonTokens r5 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            float r5 = r5.m3025getOutlineWidthD9Ej5fM()
            androidx.compose.material3.tokens.OutlinedButtonTokens r0 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = r0.getOutlineColor()
            r1 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r0, r4, r1)
            androidx.compose.foundation.BorderStroke r5 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r5, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L32
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L32:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.ui.graphics.Shape getOutlinedShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C554@25916L5:Button.kt#uh7d8r"
            r1 = -2045213065(0xffffffff86188677, float:-2.8686812E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.<get-outlinedShape> (Button.kt:554)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.OutlinedButtonTokens r5 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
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
            java.lang.String r0 = "C542@25460L5:Button.kt#uh7d8r"
            r1 = -1234923021(0xffffffffb66491f3, float:-3.4059601E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:542)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FilledButtonTokens r5 = androidx.compose.material3.tokens.FilledButtonTokens.INSTANCE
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

    public final androidx.compose.foundation.layout.PaddingValues getTextButtonContentPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.ButtonDefaults.TextButtonContentPadding
            return r0
    }

    public final androidx.compose.foundation.layout.PaddingValues getTextButtonWithIconContentPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.ButtonDefaults.TextButtonWithIconContentPadding
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getTextShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C558@26052L5:Button.kt#uh7d8r"
            r1 = -349121587(0xffffffffeb30d3cd, float:-2.1377115E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:558)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.TextButtonTokens r5 = androidx.compose.material3.tokens.TextButtonTokens.INSTANCE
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

    public final androidx.compose.foundation.BorderStroke outlinedButtonBorder(boolean r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r8 = this;
            java.lang.String r0 = "C(outlinedButtonBorder):Button.kt#uh7d8r"
            r1 = -626854767(0xffffffffdaa2f491, float:-2.2933925E16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            r0 = 1
            r12 = r12 & r0
            if (r12 == 0) goto Ld
            r9 = r0
        Ld:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L19
            r12 = -1
            java.lang.String r0 = "androidx.compose.material3.ButtonDefaults.outlinedButtonBorder (Button.kt:889)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r0)
        L19:
            androidx.compose.material3.tokens.OutlinedButtonTokens r11 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            float r11 = r11.m3025getOutlineWidthD9Ej5fM()
            r12 = 6
            if (r9 == 0) goto L3b
            r9 = -855870548(0xffffffffccfc73ac, float:-1.3235747E8)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "893@41926L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            androidx.compose.material3.tokens.OutlinedButtonTokens r9 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getOutlineColor()
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r9, r10, r12)
            r10.endReplaceGroup()
            goto L60
        L3b:
            r9 = -855783004(0xffffffffccfdc9a4, float:-1.3305782E8)
            r10.startReplaceGroup(r9)
            java.lang.String r9 = "895@42011L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r9)
            androidx.compose.material3.tokens.OutlinedButtonTokens r9 = androidx.compose.material3.tokens.OutlinedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r9 = r9.getOutlineColor()
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r9, r10, r12)
            r6 = 14
            r7 = 0
            r2 = 1039516303(0x3df5c28f, float:0.12)
            r3 = 0
            r4 = 0
            r5 = 0
            long r0 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r0, r2, r3, r4, r5, r6, r7)
            r10.endReplaceGroup()
        L60:
            androidx.compose.foundation.BorderStroke r9 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r11, r0)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L6d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r9
    }

    public final androidx.compose.material3.ButtonColors outlinedButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(outlinedButtonColors)701@32872L11:Button.kt#uh7d8r"
            r1 = -1344886725(0xffffffffafd6a83b, float:-3.9045908E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:701)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ButtonColors r5 = r3.getDefaultOutlinedButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: outlinedButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.ButtonColors m1498outlinedButtonColorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(outlinedButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)719@33731L11:Button.kt#uh7d8r"
            r2 = -1778526249(0xffffffff95fdd7d7, float:-1.0252642E-25)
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
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:719)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.ButtonColors r5 = r14.getDefaultOutlinedButtonColors$material3_release(r1)
            androidx.compose.material3.ButtonColors r1 = r5.m1483copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    public final androidx.compose.material3.ButtonColors textButtonColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(textButtonColors)744@34895L11:Button.kt#uh7d8r"
            r1 = 1880341584(0x7013bc50, float:1.828878E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:744)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.ButtonColors r5 = r3.getDefaultTextButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: textButtonColors-ro_MJ88  reason: not valid java name */
    public final androidx.compose.material3.ButtonColors m1499textButtonColorsro_MJ88(long r15, long r17, long r19, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r14 = this;
            r0 = r23
            java.lang.String r1 = "C(textButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)762@35725L11:Button.kt#uh7d8r"
            r2 = -1402274782(0xffffffffac6afc22, float:-3.3393362E-12)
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
            java.lang.String r3 = "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:762)"
            r4 = r24
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L4f:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r14
            androidx.compose.material3.ButtonColors r5 = r14.getDefaultTextButtonColors$material3_release(r1)
            androidx.compose.material3.ButtonColors r1 = r5.m1483copyjRlVdoo(r6, r8, r10, r12)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }
}
