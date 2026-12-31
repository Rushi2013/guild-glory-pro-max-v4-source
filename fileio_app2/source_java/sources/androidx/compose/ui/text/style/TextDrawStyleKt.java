package androidx.compose.ui.text.style;
/* compiled from: TextForegroundStyle.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001a\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"lerp", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "start", "stop", "fraction", "", "modulate", "Landroidx/compose/ui/graphics/Color;", "alpha", "modulate-DxMtmZc", "(JF)J", "takeOrElse", "block", "Lkotlin/Function0;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextDrawStyleKt {
    public static final /* synthetic */ float access$takeOrElse(float r0, kotlin.jvm.functions.Function0 r1) {
            float r0 = takeOrElse(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.text.style.TextForegroundStyle lerp(androidx.compose.ui.text.style.TextForegroundStyle r3, androidx.compose.ui.text.style.TextForegroundStyle r4, float r5) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r0 != 0) goto L1b
            boolean r1 = r4 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r1 != 0) goto L1b
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r0 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            long r1 = r3.mo6086getColor0d7_KjU()
            long r3 = r4.mo6086getColor0d7_KjU()
            long r3 = androidx.compose.ui.graphics.ColorKt.m3891lerpjxsXWHM(r1, r3, r5)
            androidx.compose.ui.text.style.TextForegroundStyle r3 = r0.m6209from8_81llA(r3)
            goto L4e
        L1b:
            if (r0 == 0) goto L48
            boolean r0 = r4 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r0 == 0) goto L48
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r0 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            r1 = r3
            androidx.compose.ui.text.style.BrushStyle r1 = (androidx.compose.ui.text.style.BrushStyle) r1
            androidx.compose.ui.graphics.Brush r1 = r1.getBrush()
            r2 = r4
            androidx.compose.ui.text.style.BrushStyle r2 = (androidx.compose.ui.text.style.BrushStyle) r2
            androidx.compose.ui.graphics.Brush r2 = r2.getBrush()
            java.lang.Object r1 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r1, r2, r5)
            androidx.compose.ui.graphics.Brush r1 = (androidx.compose.ui.graphics.Brush) r1
            float r3 = r3.getAlpha()
            float r4 = r4.getAlpha()
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r5)
            androidx.compose.ui.text.style.TextForegroundStyle r3 = r0.from(r1, r3)
            goto L4e
        L48:
            java.lang.Object r3 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r3, r4, r5)
            androidx.compose.ui.text.style.TextForegroundStyle r3 = (androidx.compose.ui.text.style.TextForegroundStyle) r3
        L4e:
            return r3
    }

    /* renamed from: modulate-DxMtmZc  reason: not valid java name */
    public static final long m6208modulateDxMtmZc(long r9, float r11) {
            boolean r0 = java.lang.Float.isNaN(r11)
            if (r0 != 0) goto L1e
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 < 0) goto Ld
            goto L1e
        Ld:
            float r0 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r9)
            float r3 = r0 * r11
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r1, r3, r4, r5, r6, r7, r8)
        L1e:
            return r9
    }

    private static final float takeOrElse(float r1, kotlin.jvm.functions.Function0<java.lang.Float> r2) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 == 0) goto L10
            java.lang.Object r1 = r2.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
        L10:
            return r1
    }
}
