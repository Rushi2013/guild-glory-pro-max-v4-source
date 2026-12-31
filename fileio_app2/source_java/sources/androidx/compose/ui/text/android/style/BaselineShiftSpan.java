package androidx.compose.ui.text.android.style;
/* compiled from: BaselineShiftSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/android/style/BaselineShiftSpan;", "Landroid/text/style/MetricAffectingSpan;", "multiplier", "", "(F)V", "getMultiplier", "()F", "updateDrawState", "", "textPaint", "Landroid/text/TextPaint;", "updateMeasureState", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class BaselineShiftSpan extends android.text.style.MetricAffectingSpan {
    public static final int $stable = 0;
    private final float multiplier;

    static {
            return
    }

    public BaselineShiftSpan(float r1) {
            r0 = this;
            r0.<init>()
            r0.multiplier = r1
            return
    }

    public final float getMultiplier() {
            r1 = this;
            float r0 = r1.multiplier
            return r0
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r4) {
            r3 = this;
            int r0 = r4.baselineShift
            float r1 = r4.ascent()
            float r2 = r3.multiplier
            float r1 = r1 * r2
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            int r0 = r0 + r1
            r4.baselineShift = r0
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(android.text.TextPaint r4) {
            r3 = this;
            int r0 = r4.baselineShift
            float r1 = r4.ascent()
            float r2 = r3.multiplier
            float r1 = r1 * r2
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            int r0 = r0 + r1
            r4.baselineShift = r0
            return
    }
}
