package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends android.text.style.MetricAffectingSpan {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f432a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f433b;

    public /* synthetic */ b(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f432a = r1
            r0.<init>()
            r0.f433b = r2
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            int r0 = r1.f432a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f433b
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            r2.setTypeface(r0)
            return
        Ld:
            java.lang.Object r0 = r1.f433b
            java.lang.String r0 = (java.lang.String) r0
            r2.setFontFeatureSettings(r0)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r2) {
            r1 = this;
            int r0 = r1.f432a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f433b
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            r2.setTypeface(r0)
            return
        Ld:
            java.lang.Object r0 = r1.f433b
            java.lang.String r0 = (java.lang.String) r0
            r2.setFontFeatureSettings(r0)
            return
    }
}
