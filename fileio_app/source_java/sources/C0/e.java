package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends android.text.style.MetricAffectingSpan {

    /* renamed from: a  reason: collision with root package name */
    public final float f435a;

    public e(float r1) {
            r0 = this;
            r0.<init>()
            r0.f435a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r1.f435a
            r2.setLetterSpacing(r0)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r1.f435a
            r2.setLetterSpacing(r0)
            return
    }
}
