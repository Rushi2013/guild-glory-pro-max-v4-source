package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends android.text.style.CharacterStyle {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f456a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f457b;

    public j(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f456a = r1
            r0.f457b = r2
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            boolean r0 = r1.f456a
            r2.setUnderlineText(r0)
            boolean r0 = r1.f457b
            r2.setStrikeThruText(r0)
            return
    }
}
