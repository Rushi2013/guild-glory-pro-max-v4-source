package t;
/* renamed from: t.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0910l implements p0.InterfaceC0688f {

    /* renamed from: f  reason: collision with root package name */
    public static final t.C0908j f7250f = null;

    /* renamed from: a  reason: collision with root package name */
    public final s.C0877e f7251a;

    /* renamed from: b  reason: collision with root package name */
    public final k0.C0400h f7252b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7253c;

    /* renamed from: d  reason: collision with root package name */
    public final L0.k f7254d;

    /* renamed from: e  reason: collision with root package name */
    public final p.EnumC0631N f7255e;

    static {
            t.j r0 = new t.j
            r0.<init>()
            t.C0910l.f7250f = r0
            return
    }

    public C0910l(s.C0877e r1, k0.C0400h r2, boolean r3, L0.k r4, p.EnumC0631N r5) {
            r0 = this;
            r0.<init>()
            r0.f7251a = r1
            r0.f7252b = r2
            r0.f7253c = r3
            r0.f7254d = r4
            r0.f7255e = r5
            return
    }

    @Override // p0.InterfaceC0688f
    public final p0.C0690h getKey() {
            r1 = this;
            p0.h r0 = o0.AbstractC0554f.f5268a
            return r0
    }

    @Override // p0.InterfaceC0688f
    public final java.lang.Object getValue() {
            r0 = this;
            return r0
    }

    public final boolean k(t.C0907i r5, int r6) {
            r4 = this;
            r0 = 5
            boolean r0 = o0.AbstractC0542S.f(r6, r0)
            r1 = 1
            if (r0 == 0) goto La
            r0 = r1
            goto Lf
        La:
            r0 = 6
            boolean r0 = o0.AbstractC0542S.f(r6, r0)
        Lf:
            p.N r2 = r4.f7255e
            r3 = 0
            if (r0 == 0) goto L1c
            p.N r0 = p.EnumC0631N.f5647e
            if (r2 != r0) goto L1a
        L18:
            r0 = r1
            goto L41
        L1a:
            r0 = r3
            goto L41
        L1c:
            r0 = 3
            boolean r0 = o0.AbstractC0542S.f(r6, r0)
            if (r0 == 0) goto L25
            r0 = r1
            goto L2a
        L25:
            r0 = 4
            boolean r0 = o0.AbstractC0542S.f(r6, r0)
        L2a:
            if (r0 == 0) goto L31
            p.N r0 = p.EnumC0631N.f5646d
            if (r2 != r0) goto L1a
            goto L18
        L31:
            boolean r0 = o0.AbstractC0542S.f(r6, r1)
            if (r0 == 0) goto L39
            r0 = r1
            goto L3e
        L39:
            r0 = 2
            boolean r0 = o0.AbstractC0542S.f(r6, r0)
        L3e:
            if (r0 == 0) goto L61
            goto L1a
        L41:
            if (r0 == 0) goto L44
            return r3
        L44:
            boolean r6 = r4.l(r6)
            if (r6 == 0) goto L5c
            int r5 = r5.f7246b
            s.e r6 = r4.f7251a
            s.u r6 = r6.f7039a
            s.l r6 = r6.g()
            int r6 = r6.f7092m
            int r6 = r6 - r1
            if (r5 >= r6) goto L5a
            goto L60
        L5a:
            r1 = r3
            goto L60
        L5c:
            int r5 = r5.f7245a
            if (r5 <= 0) goto L5a
        L60:
            return r1
        L61:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Lazy list does not support beyond bounds layout for the specified direction"
            r5.<init>(r6)
            throw r5
    }

    public final boolean l(int r6) {
            r5 = this;
            r0 = 1
            boolean r1 = o0.AbstractC0542S.f(r6, r0)
            r2 = 0
            if (r1 == 0) goto La
        L8:
            r0 = r2
            goto L59
        La:
            r1 = 2
            boolean r1 = o0.AbstractC0542S.f(r6, r1)
            if (r1 == 0) goto L12
            goto L59
        L12:
            r1 = 5
            boolean r1 = o0.AbstractC0542S.f(r6, r1)
            boolean r3 = r5.f7253c
            if (r1 == 0) goto L1d
        L1b:
            r0 = r3
            goto L59
        L1d:
            r1 = 6
            boolean r1 = o0.AbstractC0542S.f(r6, r1)
            if (r1 == 0) goto L27
            if (r3 != 0) goto L8
            goto L59
        L27:
            r1 = 3
            boolean r1 = o0.AbstractC0542S.f(r6, r1)
            L0.k r4 = r5.f7254d
            if (r1 == 0) goto L41
            int r6 = r4.ordinal()
            if (r6 == 0) goto L1b
            if (r6 != r0) goto L3b
            if (r3 != 0) goto L8
            goto L59
        L3b:
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
        L41:
            r1 = 4
            boolean r6 = o0.AbstractC0542S.f(r6, r1)
            if (r6 == 0) goto L5a
            int r6 = r4.ordinal()
            if (r6 == 0) goto L57
            if (r6 != r0) goto L51
            goto L1b
        L51:
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
        L57:
            if (r3 != 0) goto L8
        L59:
            return r0
        L5a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Lazy list does not support beyond bounds layout for the specified direction"
            r6.<init>(r0)
            throw r6
    }
}
