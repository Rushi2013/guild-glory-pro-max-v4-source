package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i extends android.text.style.CharacterStyle {

    /* renamed from: a  reason: collision with root package name */
    public final int f452a;

    /* renamed from: b  reason: collision with root package name */
    public final float f453b;

    /* renamed from: c  reason: collision with root package name */
    public final float f454c;

    /* renamed from: d  reason: collision with root package name */
    public final float f455d;

    public i(float r1, float r2, float r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f452a = r4
            r0.f453b = r1
            r0.f454c = r2
            r0.f455d = r3
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r5) {
            r4 = this;
            float r0 = r4.f454c
            int r1 = r4.f452a
            float r2 = r4.f455d
            float r3 = r4.f453b
            r5.setShadowLayer(r2, r3, r0, r1)
            return
    }
}
