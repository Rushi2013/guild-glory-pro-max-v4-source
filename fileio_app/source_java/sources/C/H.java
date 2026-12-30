package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H extends android.graphics.drawable.RippleDrawable {

    /* renamed from: d  reason: collision with root package name */
    public final boolean f337d;

    /* renamed from: e  reason: collision with root package name */
    public Z.C0218t f338e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Integer f339f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f340g;

    public H(boolean r5) {
            r4 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1 = 0
            if (r5 == 0) goto L10
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r3 = -1
            r2.<init>(r3)
            goto L11
        L10:
            r2 = r1
        L11:
            r4.<init>(r0, r1, r2)
            r4.f337d = r5
            return
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final android.graphics.Rect getDirtyBounds() {
            r2 = this;
            boolean r0 = r2.f337d
            if (r0 != 0) goto L7
            r0 = 1
            r2.f340g = r0
        L7:
            android.graphics.Rect r0 = super.getDirtyBounds()
            r1 = 0
            r2.f340g = r1
            return r0
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
            r1 = this;
            boolean r0 = r1.f340g
            return r0
    }
}
