package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends android.text.style.MetricAffectingSpan {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f430a;

    /* renamed from: b  reason: collision with root package name */
    public final float f431b;

    public /* synthetic */ a(float r1, int r2) {
            r0 = this;
            r0.f430a = r2
            r0.<init>()
            r0.f431b = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r4) {
            r3 = this;
            int r0 = r3.f430a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            float r0 = r4.getTextSkewX()
            float r1 = r3.f431b
            float r0 = r0 + r1
            r4.setTextSkewX(r0)
            return
        L10:
            int r0 = r4.baselineShift
            float r1 = r4.ascent()
            float r2 = r3.f431b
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
    public final void updateMeasureState(android.text.TextPaint r4) {
            r3 = this;
            int r0 = r3.f430a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            float r0 = r4.getTextSkewX()
            float r1 = r3.f431b
            float r0 = r0 + r1
            r4.setTextSkewX(r0)
            return
        L10:
            int r0 = r4.baselineShift
            float r1 = r4.ascent()
            float r2 = r3.f431b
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
