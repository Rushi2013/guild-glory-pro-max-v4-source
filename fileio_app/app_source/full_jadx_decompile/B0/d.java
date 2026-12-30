package B0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends F1.a {

    /* renamed from: j  reason: collision with root package name */
    public final java.text.BreakIterator f295j;

    public d(java.lang.CharSequence r2) {
            r1 = this;
            r1.<init>()
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            java.lang.String r2 = r2.toString()
            r0.setText(r2)
            r1.f295j = r0
            return
    }

    @Override // F1.a
    public final int T(int r2) {
            r1 = this;
            java.text.BreakIterator r0 = r1.f295j
            int r2 = r0.following(r2)
            return r2
    }

    @Override // F1.a
    public final int W(int r2) {
            r1 = this;
            java.text.BreakIterator r0 = r1.f295j
            int r2 = r0.preceding(r2)
            return r2
    }
}
