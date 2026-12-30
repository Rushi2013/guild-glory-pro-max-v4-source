package q0;
/* renamed from: q0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0755g implements X.k {

    /* renamed from: a  reason: collision with root package name */
    public static final q0.C0755g f6301a = null;

    /* renamed from: b  reason: collision with root package name */
    public static java.lang.Boolean f6302b;

    static {
            q0.g r0 = new q0.g
            r0.<init>()
            q0.C0755g.f6301a = r0
            return
    }

    @Override // X.k
    public final boolean a() {
            r1 = this;
            java.lang.Boolean r0 = q0.C0755g.f6302b
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            java.lang.String r0 = "canFocus is read before it is written"
            Y.h.J(r0)
            r0 = 0
            throw r0
    }

    @Override // X.k
    public final void b(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            q0.C0755g.f6302b = r1
            return
    }
}
