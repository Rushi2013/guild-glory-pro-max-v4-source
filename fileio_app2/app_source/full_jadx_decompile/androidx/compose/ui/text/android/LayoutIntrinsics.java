package androidx.compose.ui.text.android;
/* compiled from: LayoutIntrinsics.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/android/LayoutIntrinsics;", "", "charSequence", "", "textPaint", "Landroid/text/TextPaint;", "textDirectionHeuristic", "", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V", "_boringMetrics", "Landroid/text/BoringLayout$Metrics;", "_maxIntrinsicWidth", "", "_minIntrinsicWidth", "boringMetrics", "getBoringMetrics", "()Landroid/text/BoringLayout$Metrics;", "boringMetricsIsInit", "", "maxIntrinsicWidth", "getMaxIntrinsicWidth", "()F", "minIntrinsicWidth", "getMinIntrinsicWidth", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutIntrinsics {
    public static final int $stable = 8;
    private android.text.BoringLayout.Metrics _boringMetrics;
    private float _maxIntrinsicWidth;
    private float _minIntrinsicWidth;
    private boolean boringMetricsIsInit;
    private final java.lang.CharSequence charSequence;
    private final int textDirectionHeuristic;
    private final android.text.TextPaint textPaint;

    static {
            return
    }

    public LayoutIntrinsics(java.lang.CharSequence r1, android.text.TextPaint r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.charSequence = r1
            r0.textPaint = r2
            r0.textDirectionHeuristic = r3
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0._maxIntrinsicWidth = r1
            r0._minIntrinsicWidth = r1
            return
    }

    public final android.text.BoringLayout.Metrics getBoringMetrics() {
            r4 = this;
            boolean r0 = r4.boringMetricsIsInit
            if (r0 != 0) goto L19
            int r0 = r4.textDirectionHeuristic
            android.text.TextDirectionHeuristic r0 = androidx.compose.ui.text.android.TextLayout_androidKt.getTextDirectionHeuristic(r0)
            androidx.compose.ui.text.android.BoringLayoutFactory r1 = androidx.compose.ui.text.android.BoringLayoutFactory.INSTANCE
            java.lang.CharSequence r2 = r4.charSequence
            android.text.TextPaint r3 = r4.textPaint
            android.text.BoringLayout$Metrics r0 = r1.measure(r2, r3, r0)
            r4._boringMetrics = r0
            r0 = 1
            r4.boringMetricsIsInit = r0
        L19:
            android.text.BoringLayout$Metrics r0 = r4._boringMetrics
            return r0
    }

    public final float getMaxIntrinsicWidth() {
            r4 = this;
            float r0 = r4._maxIntrinsicWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r0 = r4._maxIntrinsicWidth
            goto L3d
        Lb:
            android.text.BoringLayout$Metrics r0 = r4.getBoringMetrics()
            if (r0 == 0) goto L14
            int r0 = r0.width
            goto L15
        L14:
            r0 = -1
        L15:
            float r0 = (float) r0
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto L2e
            java.lang.CharSequence r0 = r4.charSequence
            int r1 = r0.length()
            android.text.TextPaint r2 = r4.textPaint
            r3 = 0
            float r0 = android.text.Layout.getDesiredWidth(r0, r3, r1, r2)
            double r0 = (double) r0
            double r0 = java.lang.Math.ceil(r0)
            float r0 = (float) r0
        L2e:
            java.lang.CharSequence r1 = r4.charSequence
            android.text.TextPaint r2 = r4.textPaint
            boolean r1 = androidx.compose.ui.text.android.LayoutIntrinsics_androidKt.access$shouldIncreaseMaxIntrinsic(r0, r1, r2)
            if (r1 == 0) goto L3b
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
        L3b:
            r4._maxIntrinsicWidth = r0
        L3d:
            return r0
    }

    public final float getMinIntrinsicWidth() {
            r2 = this;
            float r0 = r2._minIntrinsicWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r0 = r2._minIntrinsicWidth
            goto L15
        Lb:
            java.lang.CharSequence r0 = r2.charSequence
            android.text.TextPaint r1 = r2.textPaint
            float r0 = androidx.compose.ui.text.android.LayoutIntrinsics_androidKt.minIntrinsicWidth(r0, r1)
            r2._minIntrinsicWidth = r0
        L15:
            return r0
    }
}
