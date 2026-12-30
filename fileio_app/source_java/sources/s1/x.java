package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x extends s1.b {

    /* renamed from: f  reason: collision with root package name */
    public int f7172f;

    /* renamed from: g  reason: collision with root package name */
    public int f7173g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ s1.y f7174h;

    public x(s1.y r2) {
            r1 = this;
            r1.<init>()
            r1.f7174h = r2
            int r0 = r2.a()
            r1.f7172f = r0
            int r2 = r2.f7177f
            r1.f7173g = r2
            return
    }

    @Override // s1.b
    public final void a() {
            r4 = this;
            int r0 = r4.f7172f
            if (r0 != 0) goto L8
            r0 = 2
            r4.f7156d = r0
            goto L1f
        L8:
            s1.y r1 = r4.f7174h
            java.lang.Object[] r2 = r1.f7175d
            int r3 = r4.f7173g
            r2 = r2[r3]
            r4.f7157e = r2
            r2 = 1
            r4.f7156d = r2
            int r3 = r3 + r2
            int r1 = r1.f7176e
            int r3 = r3 % r1
            r4.f7173g = r3
            int r0 = r0 + (-1)
            r4.f7172f = r0
        L1f:
            return
    }
}
