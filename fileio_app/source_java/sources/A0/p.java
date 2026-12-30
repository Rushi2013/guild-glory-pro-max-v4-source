package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p implements java.text.CharacterIterator {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.CharSequence f267d;

    /* renamed from: e  reason: collision with root package name */
    public final int f268e;

    /* renamed from: f  reason: collision with root package name */
    public int f269f;

    public p(java.lang.CharSequence r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f267d = r1
            r0.f268e = r2
            r1 = 0
            r0.f269f = r1
            return
    }

    @Override // java.text.CharacterIterator
    public final java.lang.Object clone() {
            r1 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L5
            return r0
        L5:
            java.lang.InternalError r0 = new java.lang.InternalError
            r0.<init>()
            throw r0
    }

    @Override // java.text.CharacterIterator
    public final char current() {
            r2 = this;
            int r0 = r2.f269f
            int r1 = r2.f268e
            if (r0 != r1) goto La
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L10
        La:
            java.lang.CharSequence r1 = r2.f267d
            char r0 = r1.charAt(r0)
        L10:
            return r0
    }

    @Override // java.text.CharacterIterator
    public final char first() {
            r1 = this;
            r0 = 0
            r1.f269f = r0
            char r0 = r1.current()
            return r0
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
            r1 = this;
            int r0 = r1.f268e
            return r0
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
            r1 = this;
            int r0 = r1.f269f
            return r0
    }

    @Override // java.text.CharacterIterator
    public final char last() {
            r2 = this;
            int r0 = r2.f268e
            if (r0 != 0) goto La
            r2.f269f = r0
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L14
        La:
            int r0 = r0 + (-1)
            r2.f269f = r0
            java.lang.CharSequence r1 = r2.f267d
            char r0 = r1.charAt(r0)
        L14:
            return r0
    }

    @Override // java.text.CharacterIterator
    public final char next() {
            r2 = this;
            int r0 = r2.f269f
            int r0 = r0 + 1
            r2.f269f = r0
            int r1 = r2.f268e
            if (r0 < r1) goto L10
            r2.f269f = r1
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L16
        L10:
            java.lang.CharSequence r1 = r2.f267d
            char r0 = r1.charAt(r0)
        L16:
            return r0
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
            r2 = this;
            int r0 = r2.f269f
            if (r0 > 0) goto L8
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L12
        L8:
            int r0 = r0 + (-1)
            r2.f269f = r0
            java.lang.CharSequence r1 = r2.f267d
            char r0 = r1.charAt(r0)
        L12:
            return r0
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int r2) {
            r1 = this;
            int r0 = r1.f268e
            if (r2 > r0) goto Ld
            if (r2 < 0) goto Ld
            r1.f269f = r2
            char r2 = r1.current()
            return r2
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid position"
            r2.<init>(r0)
            throw r2
    }
}
