package u;
/* renamed from: u.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0919c {

    /* renamed from: a  reason: collision with root package name */
    public final I.d f7313a;

    public C0919c() {
            r2 = this;
            r2.<init>()
            I.d r0 = new I.d
            r1 = 16
            u.d[] r1 = new u.C0920d[r1]
            r0.<init>(r1)
            r2.f7313a = r0
            return
    }

    public final java.lang.Object a(Y.e r8, x1.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof u.C0918b
            if (r0 == 0) goto L13
            r0 = r9
            u.b r0 = (u.C0918b) r0
            int r1 = r0.f7312m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7312m = r1
            goto L18
        L13:
            u.b r0 = new u.b
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f7310k
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f7312m
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r8 = r0.f7309j
            int r2 = r0.f7308i
            java.lang.Object[] r4 = r0.f7307h
            Y.e r5 = r0.f7306g
            Y.d.o0(r9)
            r9 = r5
            goto L5d
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            Y.d.o0(r9)
            I.d r9 = r7.f7313a
            int r2 = r9.f1755f
            if (r2 <= 0) goto L60
            java.lang.Object[] r9 = r9.f1753d
            r4 = 0
            r6 = r9
            r9 = r8
            r8 = r4
            r4 = r6
        L48:
            r5 = r4[r8]
            u.d r5 = (u.C0920d) r5
            r0.f7306g = r9
            r0.f7307h = r4
            r0.f7308i = r2
            r0.f7309j = r8
            r0.f7312m = r3
            java.lang.Object r5 = Y.d.j0(r5, r9, r0)
            if (r5 != r1) goto L5d
            return r1
        L5d:
            int r8 = r8 + r3
            if (r8 < r2) goto L48
        L60:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
