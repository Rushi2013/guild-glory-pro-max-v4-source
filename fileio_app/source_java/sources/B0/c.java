package B0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c extends F1.a {

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.CharSequence f293j;

    /* renamed from: k  reason: collision with root package name */
    public final android.text.TextPaint f294k;

    public c(java.lang.CharSequence r1, android.text.TextPaint r2) {
            r0 = this;
            r0.<init>()
            r0.f293j = r1
            r0.f294k = r2
            return
    }

    @Override // F1.a
    public final int T(int r4) {
            r3 = this;
            java.lang.CharSequence r0 = r3.f293j
            int r1 = r0.length()
            android.text.TextPaint r2 = r3.f294k
            int r4 = A0.j.r(r2, r0, r1, r4)
            return r4
    }

    @Override // F1.a
    public final int W(int r4) {
            r3 = this;
            java.lang.CharSequence r0 = r3.f293j
            int r1 = r0.length()
            android.text.TextPaint r2 = r3.f294k
            int r4 = A0.j.b(r2, r0, r1, r4)
            return r4
    }
}
