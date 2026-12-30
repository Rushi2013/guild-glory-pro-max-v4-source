package B0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f296a;

    /* renamed from: b  reason: collision with root package name */
    public int f297b;

    /* renamed from: c  reason: collision with root package name */
    public int f298c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.CharSequence f299d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f300e;

    public /* synthetic */ f() {
            r1 = this;
            r0 = 1
            r1.f296a = r0
            r1.<init>()
            return
    }

    public f(java.lang.CharSequence r3, int r4, java.util.Locale r5) {
            r2 = this;
            r0 = 0
            r2.f296a = r0
            r2.<init>()
            r2.f299d = r3
            int r0 = r3.length()
            if (r0 < 0) goto L42
            if (r4 < 0) goto L3a
            int r0 = r3.length()
            if (r4 > r0) goto L3a
            java.text.BreakIterator r5 = java.text.BreakIterator.getWordInstance(r5)
            r2.f300e = r5
            r0 = -50
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            r2.f297b = r0
            int r0 = r3.length()
            int r1 = r4 + 50
            int r0 = java.lang.Math.min(r0, r1)
            r2.f298c = r0
            A0.p r0 = new A0.p
            r0.<init>(r3, r4)
            r5.setText(r0)
            return
        L3a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "input end index is outside the CharSequence"
            r3.<init>(r4)
            throw r3
        L42:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "input start index is outside the CharSequence"
            r3.<init>(r4)
            throw r3
    }

    public void a(int r5) {
            r4 = this;
            int r0 = r4.f297b
            int r1 = r4.f298c
            if (r5 > r1) goto L9
            if (r0 > r5) goto L9
            return
        L9:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid offset: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = ". Valid range is ["
            r2.append(r5)
            r2.append(r0)
            java.lang.String r5 = " , "
            r2.append(r5)
            r5 = 93
            java.lang.String r5 = A.AbstractC0016m.g(r2, r1, r5)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    public int b() {
            r4 = this;
            java.lang.Object r0 = r4.f300e
            A.p r0 = (A.C0019p) r0
            if (r0 != 0) goto Lf
            java.lang.CharSequence r0 = r4.f299d
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            return r0
        Lf:
            java.lang.CharSequence r1 = r4.f299d
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            int r2 = r4.f298c
            int r3 = r4.f297b
            int r2 = r2 - r3
            int r1 = r1 - r2
            int r2 = r0.f176b
            int r0 = r0.b()
            int r2 = r2 - r0
            int r2 = r2 + r1
            return r2
    }

    public boolean c(int r4) {
            r3 = this;
            int r0 = r3.f297b
            r1 = 1
            int r0 = r0 + r1
            int r2 = r3.f298c
            if (r4 > r2) goto L17
            if (r0 > r4) goto L17
            java.lang.CharSequence r0 = r3.f299d
            int r4 = java.lang.Character.codePointBefore(r0, r4)
            boolean r4 = java.lang.Character.isLetterOrDigit(r4)
            if (r4 == 0) goto L17
            return r1
        L17:
            r4 = 0
            return r4
    }

    public boolean d(int r3) {
            r2 = this;
            int r0 = r2.f297b
            int r0 = r0 + 1
            int r1 = r2.f298c
            if (r3 > r1) goto L15
            if (r0 > r3) goto L15
            java.lang.CharSequence r0 = r2.f299d
            int r3 = java.lang.Character.codePointBefore(r0, r3)
            boolean r3 = a.AbstractC0220a.H(r3)
            return r3
        L15:
            r3 = 0
            return r3
    }

    public boolean e(int r2) {
            r1 = this;
            int r0 = r1.f298c
            if (r2 >= r0) goto L16
            int r0 = r1.f297b
            if (r0 > r2) goto L16
            java.lang.CharSequence r0 = r1.f299d
            int r2 = java.lang.Character.codePointAt(r0, r2)
            boolean r2 = java.lang.Character.isLetterOrDigit(r2)
            if (r2 == 0) goto L16
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }

    public boolean f(int r2) {
            r1 = this;
            int r0 = r1.f298c
            if (r2 >= r0) goto L13
            int r0 = r1.f297b
            if (r0 > r2) goto L13
            java.lang.CharSequence r0 = r1.f299d
            int r2 = java.lang.Character.codePointAt(r0, r2)
            boolean r2 = a.AbstractC0220a.H(r2)
            return r2
        L13:
            r2 = 0
            return r2
    }

    public void g(java.lang.String r9, int r10, int r11) {
            r8 = this;
            if (r10 > r11) goto L137
            if (r10 < 0) goto L127
            java.lang.Object r0 = r8.f300e
            A.p r0 = (A.C0019p) r0
            r1 = 0
            if (r0 != 0) goto L67
            int r0 = r9.length()
            int r0 = r0 + 128
            r2 = 255(0xff, float:3.57E-43)
            int r0 = java.lang.Math.max(r2, r0)
            char[] r2 = new char[r0]
            r3 = 64
            int r4 = java.lang.Math.min(r10, r3)
            java.lang.CharSequence r5 = r8.f299d
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            int r5 = r5 - r11
            int r3 = java.lang.Math.min(r5, r3)
            java.lang.CharSequence r5 = r8.f299d
            java.lang.String r5 = (java.lang.String) r5
            int r6 = r10 - r4
            java.lang.String r7 = "null cannot be cast to non-null type java.lang.String"
            D1.i.c(r5, r7)
            r5.getChars(r6, r10, r2, r1)
            java.lang.CharSequence r10 = r8.f299d
            java.lang.String r10 = (java.lang.String) r10
            int r5 = r0 - r3
            int r3 = r3 + r11
            D1.i.c(r10, r7)
            r10.getChars(r11, r3, r2, r5)
            int r10 = r9.length()
            r9.getChars(r1, r10, r2, r4)
            A.p r10 = new A.p
            int r9 = r9.length()
            int r9 = r9 + r4
            r10.<init>()
            r10.f176b = r0
            r10.f179e = r2
            r10.f177c = r9
            r10.f178d = r5
            r8.f300e = r10
            r8.f297b = r6
            r8.f298c = r3
            return
        L67:
            int r2 = r8.f297b
            int r3 = r10 - r2
            int r2 = r11 - r2
            if (r3 < 0) goto L115
            int r4 = r0.f176b
            int r5 = r0.b()
            int r4 = r4 - r5
            if (r2 <= r4) goto L7a
            goto L115
        L7a:
            int r10 = r9.length()
            int r11 = r2 - r3
            int r10 = r10 - r11
            int r11 = r0.b()
            if (r10 > r11) goto L88
            goto Lb8
        L88:
            int r11 = r0.b()
            int r10 = r10 - r11
            int r11 = r0.f176b
        L8f:
            int r11 = r11 * 2
            int r4 = r0.f176b
            int r4 = r11 - r4
            if (r4 >= r10) goto L98
            goto L8f
        L98:
            char[] r10 = new char[r11]
            java.lang.Object r4 = r0.f179e
            char[] r4 = (char[]) r4
            int r5 = r0.f177c
            s1.k.r0(r4, r10, r1, r1, r5)
            int r4 = r0.f176b
            int r5 = r0.f178d
            int r4 = r4 - r5
            int r6 = r11 - r4
            java.lang.Object r7 = r0.f179e
            char[] r7 = (char[]) r7
            int r4 = r4 + r5
            s1.k.r0(r7, r10, r6, r5, r4)
            r0.f179e = r10
            r0.f176b = r11
            r0.f178d = r6
        Lb8:
            int r10 = r0.f177c
            if (r3 >= r10) goto Ld2
            if (r2 > r10) goto Ld2
            int r11 = r10 - r2
            java.lang.Object r4 = r0.f179e
            char[] r4 = (char[]) r4
            int r5 = r0.f178d
            int r5 = r5 - r11
            s1.k.r0(r4, r4, r5, r2, r10)
            r0.f177c = r3
            int r10 = r0.f178d
            int r10 = r10 - r11
            r0.f178d = r10
            goto Lfe
        Ld2:
            if (r3 >= r10) goto Le0
            if (r2 < r10) goto Le0
            int r10 = r0.b()
            int r10 = r10 + r2
            r0.f178d = r10
            r0.f177c = r3
            goto Lfe
        Le0:
            int r10 = r0.b()
            int r10 = r10 + r3
            int r11 = r0.b()
            int r11 = r11 + r2
            int r2 = r0.f178d
            int r3 = r10 - r2
            java.lang.Object r4 = r0.f179e
            char[] r4 = (char[]) r4
            int r5 = r0.f177c
            s1.k.r0(r4, r4, r5, r2, r10)
            int r10 = r0.f177c
            int r10 = r10 + r3
            r0.f177c = r10
            r0.f178d = r11
        Lfe:
            java.lang.Object r10 = r0.f179e
            char[] r10 = (char[]) r10
            int r11 = r0.f177c
            int r2 = r9.length()
            r9.getChars(r1, r2, r10, r11)
            int r10 = r0.f177c
            int r9 = r9.length()
            int r9 = r9 + r10
            r0.f177c = r9
            return
        L115:
            java.lang.String r0 = r8.toString()
            r8.f299d = r0
            r0 = 0
            r8.f300e = r0
            r0 = -1
            r8.f297b = r0
            r8.f298c = r0
            r8.g(r9, r10, r11)
            return
        L127:
            java.lang.String r9 = "start must be non-negative, but was "
            java.lang.String r9 = A.AbstractC0016m.d(r9, r10)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L137:
            java.lang.String r9 = "start index must be less than or equal to end index: "
            java.lang.String r0 = " > "
            java.lang.String r9 = A.AbstractC0016m.e(r9, r10, r0, r11)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    public java.lang.String toString() {
            r5 = this;
            int r0 = r5.f296a
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.Object r0 = r5.f300e
            A.p r0 = (A.C0019p) r0
            if (r0 != 0) goto L15
            java.lang.CharSequence r0 = r5.f299d
            java.lang.String r0 = (java.lang.String) r0
            goto L4a
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.CharSequence r2 = r5.f299d
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r5.f297b
            r4 = 0
            r1.append(r2, r4, r3)
            java.lang.Object r2 = r0.f179e
            char[] r2 = (char[]) r2
            int r3 = r0.f177c
            r1.append(r2, r4, r3)
            java.lang.Object r2 = r0.f179e
            char[] r2 = (char[]) r2
            int r3 = r0.f178d
            int r0 = r0.f176b
            int r0 = r0 - r3
            r1.append(r2, r3, r0)
            java.lang.CharSequence r0 = r5.f299d
            java.lang.String r0 = (java.lang.String) r0
            int r2 = r5.f298c
            int r3 = r0.length()
            r1.append(r0, r2, r3)
            java.lang.String r0 = r1.toString()
        L4a:
            return r0
    }
}
