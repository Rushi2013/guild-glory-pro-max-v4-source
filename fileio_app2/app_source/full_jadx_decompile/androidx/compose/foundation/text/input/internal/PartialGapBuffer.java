package androidx.compose.foundation.text.input.internal;
/* compiled from: GapBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001J\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0096\u0002J2\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005J\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "", "text", "(Ljava/lang/CharSequence;)V", "bufEnd", "", "bufStart", "buffer", "Landroidx/compose/foundation/text/input/internal/GapBuffer;", "length", "getLength", "()I", "contentEquals", "", "other", "get", "", "index", "replace", "", "start", "end", "textStart", "textEnd", "subSequence", "startIndex", "endIndex", "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PartialGapBuffer implements java.lang.CharSequence {
    public static final int $stable = 0;
    public static final int BUF_SIZE = 255;
    public static final androidx.compose.foundation.text.input.internal.PartialGapBuffer.Companion Companion = null;
    public static final int NOWHERE = -1;
    public static final int SURROUNDING_SIZE = 64;
    private int bufEnd;
    private int bufStart;
    private androidx.compose.foundation.text.input.internal.GapBuffer buffer;
    private java.lang.CharSequence text;

    /* compiled from: GapBuffer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/PartialGapBuffer$Companion;", "", "()V", "BUF_SIZE", "", "NOWHERE", "SURROUNDING_SIZE", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.PartialGapBuffer$Companion r0 = new androidx.compose.foundation.text.input.internal.PartialGapBuffer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.$stable = r0
            return
    }

    public PartialGapBuffer(java.lang.CharSequence r1) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r1 = -1
            r0.bufStart = r1
            r0.bufEnd = r1
            return
    }

    public static /* synthetic */ void replace$default(androidx.compose.foundation.text.input.internal.PartialGapBuffer r6, int r7, int r8, java.lang.CharSequence r9, int r10, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 8
            if (r13 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r10 = r12 & 16
            if (r10 == 0) goto Le
            int r11 = r9.length()
        Le:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.replace(r1, r2, r3, r4, r5)
            return
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int r1) {
            r0 = this;
            char r1 = r0.get(r1)
            return r1
    }

    public final boolean contentEquals(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.String r0 = r1.toString()
            java.lang.String r2 = r2.toString()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    public char get(int r5) {
            r4 = this;
            androidx.compose.foundation.text.input.internal.GapBuffer r0 = r4.buffer
            if (r0 != 0) goto Lb
            java.lang.CharSequence r0 = r4.text
            char r5 = r0.charAt(r5)
            return r5
        Lb:
            int r1 = r4.bufStart
            if (r5 >= r1) goto L16
            java.lang.CharSequence r0 = r4.text
            char r5 = r0.charAt(r5)
            return r5
        L16:
            int r1 = r0.length()
            int r2 = r4.bufStart
            int r3 = r1 + r2
            if (r5 >= r3) goto L26
            int r5 = r5 - r2
            char r5 = r0.get(r5)
            return r5
        L26:
            java.lang.CharSequence r0 = r4.text
            int r3 = r4.bufEnd
            int r1 = r1 - r3
            int r1 = r1 + r2
            int r5 = r5 - r1
            char r5 = r0.charAt(r5)
            return r5
    }

    public int getLength() {
            r4 = this;
            androidx.compose.foundation.text.input.internal.GapBuffer r0 = r4.buffer
            if (r0 != 0) goto Lb
            java.lang.CharSequence r0 = r4.text
            int r0 = r0.length()
            return r0
        Lb:
            java.lang.CharSequence r1 = r4.text
            int r1 = r1.length()
            int r2 = r4.bufEnd
            int r3 = r4.bufStart
            int r2 = r2 - r3
            int r1 = r1 - r2
            int r0 = r0.length()
            int r1 = r1 + r0
            return r1
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
            r1 = this;
            int r0 = r1.getLength()
            return r0
    }

    public final void replace(int r9, int r10, java.lang.CharSequence r11, int r12, int r13) {
            r8 = this;
            if (r9 > r10) goto Lcc
            if (r12 > r13) goto La8
            if (r9 < 0) goto L8e
            if (r12 < 0) goto L74
            androidx.compose.foundation.text.input.internal.GapBuffer r0 = r8.buffer
            int r1 = r13 - r12
            if (r0 != 0) goto L48
            int r0 = r1 + 128
            r2 = 255(0xff, float:3.57E-43)
            int r0 = java.lang.Math.max(r2, r0)
            char[] r2 = new char[r0]
            r3 = 64
            int r4 = java.lang.Math.min(r9, r3)
            java.lang.CharSequence r5 = r8.text
            int r5 = r5.length()
            int r5 = r5 - r10
            int r3 = java.lang.Math.min(r5, r3)
            java.lang.CharSequence r5 = r8.text
            int r6 = r9 - r4
            r7 = 0
            androidx.compose.foundation.text.input.internal.ToCharArray_androidKt.toCharArray(r5, r2, r7, r6, r9)
            java.lang.CharSequence r9 = r8.text
            int r0 = r0 - r3
            int r3 = r3 + r10
            androidx.compose.foundation.text.input.internal.ToCharArray_androidKt.toCharArray(r9, r2, r0, r10, r3)
            androidx.compose.foundation.text.input.internal.ToCharArray_androidKt.toCharArray(r11, r2, r4, r12, r13)
            androidx.compose.foundation.text.input.internal.GapBuffer r9 = new androidx.compose.foundation.text.input.internal.GapBuffer
            int r4 = r4 + r1
            r9.<init>(r2, r4, r0)
            r8.buffer = r9
            r8.bufStart = r6
            r8.bufEnd = r3
            return
        L48:
            int r1 = r8.bufStart
            int r2 = r9 - r1
            int r3 = r10 - r1
            if (r2 < 0) goto L60
            int r1 = r0.length()
            if (r3 <= r1) goto L57
            goto L60
        L57:
            r1 = r2
            r2 = r3
            r3 = r11
            r4 = r12
            r5 = r13
            r0.replace(r1, r2, r3, r4, r5)
            return
        L60:
            java.lang.String r0 = r8.toString()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r8.text = r0
            r0 = 0
            r8.buffer = r0
            r0 = -1
            r8.bufStart = r0
            r8.bufEnd = r0
            r8.replace(r9, r10, r11, r12, r13)
            return
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "textStart must be non-negative, but was "
            r9.<init>(r10)
            java.lang.StringBuilder r9 = r9.append(r12)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L8e:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "start must be non-negative, but was "
            r10.<init>(r11)
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        La8:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "textStart="
            r9.<init>(r10)
            java.lang.StringBuilder r9 = r9.append(r12)
            java.lang.String r10 = " > textEnd="
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r9 = r9.append(r13)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        Lcc:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "start="
            r11.<init>(r12)
            java.lang.StringBuilder r9 = r11.append(r9)
            java.lang.String r11 = " > end="
            java.lang.StringBuilder r9 = r9.append(r11)
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    @Override // java.lang.CharSequence
    public java.lang.CharSequence subSequence(int r2, int r3) {
            r1 = this;
            java.lang.String r0 = r1.toString()
            java.lang.CharSequence r2 = r0.subSequence(r2, r3)
            return r2
    }

    @Override // java.lang.CharSequence
    public java.lang.String toString() {
            r5 = this;
            androidx.compose.foundation.text.input.internal.GapBuffer r0 = r5.buffer
            if (r0 != 0) goto Lb
            java.lang.CharSequence r0 = r5.text
            java.lang.String r0 = r0.toString()
            return r0
        Lb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.CharSequence r2 = r5.text
            r3 = 0
            int r4 = r5.bufStart
            r1.append(r2, r3, r4)
            r0.append(r1)
            java.lang.CharSequence r0 = r5.text
            int r2 = r5.bufEnd
            int r3 = r0.length()
            r1.append(r0, r2, r3)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
