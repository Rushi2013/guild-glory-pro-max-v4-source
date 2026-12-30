package p;
/* renamed from: p.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0663p implements p.U {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p.C0665q f5838a;

    public C0663p(p.C0665q r1) {
            r0 = this;
            r0.<init>()
            r0.f5838a = r1
            return
    }

    @Override // p.U
    public final float a(float r7) {
            r6 = this;
            boolean r0 = java.lang.Float.isNaN(r7)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            p.q r0 = r6.f5838a
            D1.j r2 = r0.f5841a
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.Object r7 = r2.invoke(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            int r2 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 <= 0) goto L22
            r2 = r4
            goto L23
        L22:
            r2 = r3
        L23:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            G.j0 r5 = r0.f5845e
            r5.setValue(r2)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 >= 0) goto L31
            r3 = r4
        L31:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            G.j0 r0 = r0.f5846f
            r0.setValue(r1)
            return r7
    }
}
