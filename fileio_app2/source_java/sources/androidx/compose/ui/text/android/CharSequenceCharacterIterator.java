package androidx.compose.ui.text.android;
/* compiled from: CharSequenceCharacterIterator.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\t\u0010\u0013\u001a\u00020\rH\u0096\u0002J\b\u0010\u0014\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/android/CharSequenceCharacterIterator;", "Ljava/lang/Object;", "Ljava/text/CharacterIterator;", "charSequence", "", "start", "", "end", "(Ljava/lang/CharSequence;II)V", "index", "clone", "", "current", "", "first", "getBeginIndex", "getEndIndex", "getIndex", "last", "next", "previous", "setIndex", "position", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CharSequenceCharacterIterator implements java.text.CharacterIterator {
    public static final int $stable = 8;
    private final java.lang.CharSequence charSequence;
    private final int end;
    private int index;
    private final int start;

    static {
            return
    }

    public CharSequenceCharacterIterator(java.lang.CharSequence r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.charSequence = r1
            r0.start = r2
            r0.end = r3
            r0.index = r2
            return
    }

    @Override // java.text.CharacterIterator
    public java.lang.Object clone() {
            r1 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L5
            return r0
        L5:
            java.lang.InternalError r0 = new java.lang.InternalError
            r0.<init>()
            throw r0
    }

    @Override // java.text.CharacterIterator
    public char current() {
            r2 = this;
            int r0 = r2.index
            int r1 = r2.end
            if (r0 != r1) goto La
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L10
        La:
            java.lang.CharSequence r1 = r2.charSequence
            char r0 = r1.charAt(r0)
        L10:
            return r0
    }

    @Override // java.text.CharacterIterator
    public char first() {
            r1 = this;
            int r0 = r1.start
            r1.index = r0
            char r0 = r1.current()
            return r0
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
            r1 = this;
            int r0 = r1.start
            return r0
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
            r1 = this;
            int r0 = r1.end
            return r0
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    @Override // java.text.CharacterIterator
    public char last() {
            r2 = this;
            int r0 = r2.start
            int r1 = r2.end
            if (r0 != r1) goto Lc
            r2.index = r1
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L16
        Lc:
            int r1 = r1 + (-1)
            r2.index = r1
            java.lang.CharSequence r0 = r2.charSequence
            char r0 = r0.charAt(r1)
        L16:
            return r0
    }

    @Override // java.text.CharacterIterator
    public char next() {
            r2 = this;
            int r0 = r2.index
            int r0 = r0 + 1
            r2.index = r0
            int r1 = r2.end
            if (r0 < r1) goto L10
            r2.index = r1
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L16
        L10:
            java.lang.CharSequence r1 = r2.charSequence
            char r0 = r1.charAt(r0)
        L16:
            return r0
    }

    @Override // java.text.CharacterIterator
    public char previous() {
            r2 = this;
            int r0 = r2.index
            int r1 = r2.start
            if (r0 > r1) goto La
            r0 = 65535(0xffff, float:9.1834E-41)
            goto L14
        La:
            int r0 = r0 + (-1)
            r2.index = r0
            java.lang.CharSequence r1 = r2.charSequence
            char r0 = r1.charAt(r0)
        L14:
            return r0
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int r3) {
            r2 = this;
            int r0 = r2.start
            int r1 = r2.end
            if (r3 > r1) goto Lf
            if (r0 > r3) goto Lf
            r2.index = r3
            char r3 = r2.current()
            return r3
        Lf:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid position"
            r3.<init>(r0)
            throw r3
    }
}
