package androidx.compose.ui.text.android.style;
/* compiled from: TypefaceSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/android/style/TypefaceSpan;", "Landroid/text/style/MetricAffectingSpan;", "typeface", "Landroid/graphics/Typeface;", "(Landroid/graphics/Typeface;)V", "getTypeface", "()Landroid/graphics/Typeface;", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "updateMeasureState", "paint", "updateTypeface", "Landroid/graphics/Paint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TypefaceSpan extends android.text.style.MetricAffectingSpan {
    public static final int $stable = 8;
    private final android.graphics.Typeface typeface;

    static {
            return
    }

    public TypefaceSpan(android.graphics.Typeface r1) {
            r0 = this;
            r0.<init>()
            r0.typeface = r1
            return
    }

    private final void updateTypeface(android.graphics.Paint r2) {
            r1 = this;
            android.graphics.Typeface r0 = r1.typeface
            r2.setTypeface(r0)
            return
    }

    public final android.graphics.Typeface getTypeface() {
            r1 = this;
            android.graphics.Typeface r0 = r1.typeface
            return r0
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r1) {
            r0 = this;
            android.graphics.Paint r1 = (android.graphics.Paint) r1
            r0.updateTypeface(r1)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(android.text.TextPaint r1) {
            r0 = this;
            android.graphics.Paint r1 = (android.graphics.Paint) r1
            r0.updateTypeface(r1)
            return
    }
}
