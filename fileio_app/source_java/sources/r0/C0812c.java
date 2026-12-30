package r0;
/* renamed from: r0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0812c extends r0.AbstractC0810b {

    /* renamed from: e  reason: collision with root package name */
    public static r0.C0812c f6773e;

    /* renamed from: f  reason: collision with root package name */
    public static r0.C0812c f6774f;

    /* renamed from: g  reason: collision with root package name */
    public static r0.C0812c f6775g;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6776c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object f6777d;

    public /* synthetic */ C0812c(int r1) {
            r0 = this;
            r0.f6776c = r1
            r0.<init>()
            return
    }

    @Override // r0.AbstractC0810b
    public final int[] a(int r6) {
            r5 = this;
            int r0 = r5.f6776c
            switch(r0) {
                case 0: goto Lcd;
                case 1: goto L6c;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto L11
            goto L63
        L11:
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            if (r6 < r0) goto L1c
            goto L63
        L1c:
            K0.f r0 = K0.f.f1827e
            java.lang.String r2 = "layoutResult"
            if (r6 >= 0) goto L32
            java.lang.Object r6 = r5.f6777d
            z0.D r6 = (z0.C1000D) r6
            if (r6 == 0) goto L2e
            r3 = 0
            int r6 = r6.e(r3)
            goto L46
        L2e:
            D1.i.h(r2)
            throw r1
        L32:
            java.lang.Object r3 = r5.f6777d
            z0.D r3 = (z0.C1000D) r3
            if (r3 == 0) goto L68
            int r3 = r3.e(r6)
            int r4 = r5.e(r3, r0)
            if (r4 != r6) goto L44
            r6 = r3
            goto L46
        L44:
            int r6 = r3 + 1
        L46:
            java.lang.Object r3 = r5.f6777d
            z0.D r3 = (z0.C1000D) r3
            if (r3 == 0) goto L64
            z0.m r2 = r3.f8096b
            int r2 = r2.f8158f
            if (r6 < r2) goto L53
            goto L63
        L53:
            int r0 = r5.e(r6, r0)
            K0.f r1 = K0.f.f1826d
            int r6 = r5.e(r6, r1)
            int r6 = r6 + 1
            int[] r1 = r5.b(r0, r6)
        L63:
            return r1
        L64:
            D1.i.h(r2)
            throw r1
        L68:
            D1.i.h(r2)
            throw r1
        L6c:
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto L78
            goto Lc8
        L78:
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            if (r6 < r0) goto L83
            goto Lc8
        L83:
            if (r6 >= 0) goto L86
            r6 = 0
        L86:
            boolean r0 = r5.h(r6)
            r2 = -1
            java.lang.String r3 = "impl"
            if (r0 != 0) goto Lb1
            boolean r0 = r5.h(r6)
            if (r0 == 0) goto La0
            if (r6 == 0) goto Lb1
            int r0 = r6 + (-1)
            boolean r0 = r5.h(r0)
            if (r0 != 0) goto La0
            goto Lb1
        La0:
            java.lang.Object r0 = r5.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto Lad
            int r6 = r0.following(r6)
            if (r6 != r2) goto L86
            goto Lc8
        Lad:
            D1.i.h(r3)
            throw r1
        Lb1:
            java.lang.Object r0 = r5.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto Lc9
            int r0 = r0.following(r6)
            if (r0 == r2) goto Lc8
            boolean r2 = r5.g(r0)
            if (r2 != 0) goto Lc4
            goto Lc8
        Lc4:
            int[] r1 = r5.b(r6, r0)
        Lc8:
            return r1
        Lc9:
            D1.i.h(r3)
            throw r1
        Lcd:
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Ld9
            goto L110
        Ld9:
            if (r6 < r0) goto Ldc
            goto L110
        Ldc:
            if (r6 >= 0) goto Ldf
            r6 = 0
        Ldf:
            java.lang.Object r0 = r5.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            java.lang.String r2 = "impl"
            if (r0 == 0) goto L115
            boolean r0 = r0.isBoundary(r6)
            r3 = -1
            if (r0 != 0) goto Lff
            java.lang.Object r0 = r5.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto Lfb
            int r6 = r0.following(r6)
            if (r6 != r3) goto Ldf
            goto L110
        Lfb:
            D1.i.h(r2)
            throw r1
        Lff:
            java.lang.Object r0 = r5.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto L111
            int r0 = r0.following(r6)
            if (r0 != r3) goto L10c
            goto L110
        L10c:
            int[] r1 = r5.b(r6, r0)
        L110:
            return r1
        L111:
            D1.i.h(r2)
            throw r1
        L115:
            D1.i.h(r2)
            throw r1
    }

    @Override // r0.AbstractC0810b
    public final int[] d(int r5) {
            r4 = this;
            int r0 = r4.f6776c
            switch(r0) {
                case 0: goto Lc2;
                case 1: goto L67;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = r4.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto L11
            goto L62
        L11:
            if (r5 > 0) goto L14
            goto L62
        L14:
            java.lang.String r0 = r4.c()
            int r0 = r0.length()
            K0.f r2 = K0.f.f1826d
            java.lang.String r3 = "layoutResult"
            if (r5 <= r0) goto L39
            java.lang.Object r5 = r4.f6777d
            z0.D r5 = (z0.C1000D) r5
            if (r5 == 0) goto L35
            java.lang.String r0 = r4.c()
            int r0 = r0.length()
            int r5 = r5.e(r0)
            goto L4f
        L35:
            D1.i.h(r3)
            throw r1
        L39:
            java.lang.Object r0 = r4.f6777d
            z0.D r0 = (z0.C1000D) r0
            if (r0 == 0) goto L63
            int r0 = r0.e(r5)
            int r3 = r4.e(r0, r2)
            int r3 = r3 + 1
            if (r3 != r5) goto L4d
            r5 = r0
            goto L4f
        L4d:
            int r5 = r0 + (-1)
        L4f:
            if (r5 >= 0) goto L52
            goto L62
        L52:
            K0.f r0 = K0.f.f1827e
            int r0 = r4.e(r5, r0)
            int r5 = r4.e(r5, r2)
            int r5 = r5 + 1
            int[] r1 = r4.b(r0, r5)
        L62:
            return r1
        L63:
            D1.i.h(r3)
            throw r1
        L67:
            java.lang.String r0 = r4.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto L73
            goto Lbd
        L73:
            if (r5 > 0) goto L76
            goto Lbd
        L76:
            if (r5 <= r0) goto L79
            r5 = r0
        L79:
            r0 = -1
            java.lang.String r2 = "impl"
            if (r5 <= 0) goto L9d
            int r3 = r5 + (-1)
            boolean r3 = r4.h(r3)
            if (r3 != 0) goto L9d
            boolean r3 = r4.g(r5)
            if (r3 != 0) goto L9d
            java.lang.Object r3 = r4.f6777d
            java.text.BreakIterator r3 = (java.text.BreakIterator) r3
            if (r3 == 0) goto L99
            int r5 = r3.preceding(r5)
            if (r5 != r0) goto L79
            goto Lbd
        L99:
            D1.i.h(r2)
            throw r1
        L9d:
            java.lang.Object r3 = r4.f6777d
            java.text.BreakIterator r3 = (java.text.BreakIterator) r3
            if (r3 == 0) goto Lbe
            int r2 = r3.preceding(r5)
            if (r2 == r0) goto Lbd
            boolean r0 = r4.h(r2)
            if (r0 == 0) goto Lbd
            if (r2 == 0) goto Lb9
            int r0 = r2 + (-1)
            boolean r0 = r4.h(r0)
            if (r0 != 0) goto Lbd
        Lb9:
            int[] r1 = r4.b(r2, r5)
        Lbd:
            return r1
        Lbe:
            D1.i.h(r2)
            throw r1
        Lc2:
            java.lang.String r0 = r4.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lce
            goto L105
        Lce:
            if (r5 > 0) goto Ld1
            goto L105
        Ld1:
            if (r5 <= r0) goto Ld4
            r5 = r0
        Ld4:
            java.lang.Object r0 = r4.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            java.lang.String r2 = "impl"
            if (r0 == 0) goto L10a
            boolean r0 = r0.isBoundary(r5)
            r3 = -1
            if (r0 != 0) goto Lf4
            java.lang.Object r0 = r4.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto Lf0
            int r5 = r0.preceding(r5)
            if (r5 != r3) goto Ld4
            goto L105
        Lf0:
            D1.i.h(r2)
            throw r1
        Lf4:
            java.lang.Object r0 = r4.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto L106
            int r0 = r0.preceding(r5)
            if (r0 != r3) goto L101
            goto L105
        L101:
            int[] r1 = r4.b(r0, r5)
        L105:
            return r1
        L106:
            D1.i.h(r2)
            throw r1
        L10a:
            D1.i.h(r2)
            throw r1
    }

    public int e(int r5, K0.f r6) {
            r4 = this;
            java.lang.Object r0 = r4.f6777d
            z0.D r0 = (z0.C1000D) r0
            r1 = 0
            java.lang.String r2 = "layoutResult"
            if (r0 == 0) goto L3e
            int r0 = r0.h(r5)
            java.lang.Object r3 = r4.f6777d
            z0.D r3 = (z0.C1000D) r3
            if (r3 == 0) goto L3a
            K0.f r0 = r3.i(r0)
            if (r6 == r0) goto L28
            java.lang.Object r6 = r4.f6777d
            z0.D r6 = (z0.C1000D) r6
            if (r6 == 0) goto L24
            int r5 = r6.h(r5)
            goto L35
        L24:
            D1.i.h(r2)
            throw r1
        L28:
            java.lang.Object r6 = r4.f6777d
            z0.D r6 = (z0.C1000D) r6
            if (r6 == 0) goto L36
            r0 = 0
            int r5 = r6.d(r5, r0)
            int r5 = r5 + (-1)
        L35:
            return r5
        L36:
            D1.i.h(r2)
            throw r1
        L3a:
            D1.i.h(r2)
            throw r1
        L3e:
            D1.i.h(r2)
            throw r1
    }

    public void f(java.lang.String r2) {
            r1 = this;
            int r0 = r1.f6776c
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            r1.f6758a = r2
            java.lang.Object r0 = r1.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto L11
            r0.setText(r2)
            return
        L11:
            java.lang.String r2 = "impl"
            D1.i.h(r2)
            r2 = 0
            throw r2
        L18:
            r1.f6758a = r2
            java.lang.Object r0 = r1.f6777d
            java.text.BreakIterator r0 = (java.text.BreakIterator) r0
            if (r0 == 0) goto L24
            r0.setText(r2)
            return
        L24:
            java.lang.String r2 = "impl"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    public boolean g(int r2) {
            r1 = this;
            if (r2 <= 0) goto L1c
            int r0 = r2 + (-1)
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto L1c
            java.lang.String r0 = r1.c()
            int r0 = r0.length()
            if (r2 == r0) goto L1a
            boolean r2 = r1.h(r2)
            if (r2 != 0) goto L1c
        L1a:
            r2 = 1
            goto L1d
        L1c:
            r2 = 0
        L1d:
            return r2
    }

    public boolean h(int r2) {
            r1 = this;
            if (r2 < 0) goto L19
            java.lang.String r0 = r1.c()
            int r0 = r0.length()
            if (r2 >= r0) goto L19
            java.lang.String r0 = r1.c()
            int r2 = r0.codePointAt(r2)
            boolean r2 = java.lang.Character.isLetterOrDigit(r2)
            return r2
        L19:
            r2 = 0
            return r2
    }
}
