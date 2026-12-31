package androidx.compose.ui.text.platform.style;
/* compiled from: DrawStyleSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0016\u0010\f\u001a\u00020\r*\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/platform/style/DrawStyleSpan;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "(Landroidx/compose/ui/graphics/drawscope/DrawStyle;)V", "getDrawStyle", "()Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "updateDrawState", "", "textPaint", "Landroid/text/TextPaint;", "toAndroidCap", "Landroid/graphics/Paint$Cap;", "Landroidx/compose/ui/graphics/StrokeCap;", "toAndroidCap-BeK7IIE", "(I)Landroid/graphics/Paint$Cap;", "toAndroidJoin", "Landroid/graphics/Paint$Join;", "Landroidx/compose/ui/graphics/StrokeJoin;", "toAndroidJoin-Ww9F2mQ", "(I)Landroid/graphics/Paint$Join;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawStyleSpan extends android.text.style.CharacterStyle implements android.text.style.UpdateAppearance {
    public static final int $stable = 8;
    private final androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle;

    static {
            return
    }

    public DrawStyleSpan(androidx.compose.ui.graphics.drawscope.DrawStyle r1) {
            r0 = this;
            r0.<init>()
            r0.drawStyle = r1
            return
    }

    /* renamed from: toAndroidCap-BeK7IIE  reason: not valid java name */
    private final android.graphics.Paint.Cap m6068toAndroidCapBeK7IIE(int r2) {
            r1 = this;
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4193getButtKaPHkGw()
            boolean r0 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r2, r0)
            if (r0 == 0) goto Lf
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            goto L2f
        Lf:
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4194getRoundKaPHkGw()
            boolean r0 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r2, r0)
            if (r0 == 0) goto L1e
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.ROUND
            goto L2f
        L1e:
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4195getSquareKaPHkGw()
            boolean r2 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r2, r0)
            if (r2 == 0) goto L2d
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.SQUARE
            goto L2f
        L2d:
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
        L2f:
            return r2
    }

    /* renamed from: toAndroidJoin-Ww9F2mQ  reason: not valid java name */
    private final android.graphics.Paint.Join m6069toAndroidJoinWw9F2mQ(int r2) {
            r1 = this;
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4204getMiterLxFBmk8()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r2, r0)
            if (r0 == 0) goto Lf
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
            goto L2f
        Lf:
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4205getRoundLxFBmk8()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r2, r0)
            if (r0 == 0) goto L1e
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.ROUND
            goto L2f
        L1e:
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4203getBevelLxFBmk8()
            boolean r2 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r2, r0)
            if (r2 == 0) goto L2d
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.BEVEL
            goto L2f
        L2d:
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
        L2f:
            return r2
    }

    public final androidx.compose.ui.graphics.drawscope.DrawStyle getDrawStyle() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r1.drawStyle
            return r0
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r3) {
            r2 = this;
            if (r3 == 0) goto L62
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.drawStyle
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L12
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r3.setStyle(r0)
            goto L62
        L12:
            boolean r0 = r0 instanceof androidx.compose.ui.graphics.drawscope.Stroke
            if (r0 == 0) goto L62
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r3.setStyle(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.drawStyle
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            float r0 = r0.getWidth()
            r3.setStrokeWidth(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.drawStyle
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            float r0 = r0.getMiter()
            r3.setStrokeMiter(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.drawStyle
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            int r0 = r0.m4466getJoinLxFBmk8()
            android.graphics.Paint$Join r0 = r2.m6069toAndroidJoinWw9F2mQ(r0)
            r3.setStrokeJoin(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.drawStyle
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            int r0 = r0.m4465getCapKaPHkGw()
            android.graphics.Paint$Cap r0 = r2.m6068toAndroidCapBeK7IIE(r0)
            r3.setStrokeCap(r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r2.drawStyle
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            androidx.compose.ui.graphics.PathEffect r0 = r0.getPathEffect()
            if (r0 == 0) goto L5e
            android.graphics.PathEffect r0 = androidx.compose.ui.graphics.AndroidPathEffect_androidKt.asAndroidPathEffect(r0)
            goto L5f
        L5e:
            r0 = 0
        L5f:
            r3.setPathEffect(r0)
        L62:
            return
    }
}
