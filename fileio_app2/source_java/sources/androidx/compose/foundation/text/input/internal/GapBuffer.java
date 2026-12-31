package androidx.compose.foundation.text.input.internal;
/* compiled from: GapBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0002J\u0011\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0086\u0002J\u0006\u0010\u0018\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J2\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u0005J\b\u0010 \u001a\u00020!H\u0016R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/input/internal/GapBuffer;", "", "initBuffer", "", "initGapStart", "", "initGapEnd", "([CII)V", "buffer", "capacity", "gapEnd", "gapStart", "append", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "delete", "start", "end", "gapLength", "get", "", "index", "length", "makeSureAvailableSpace", "requestSize", "replace", "text", "", "textStart", "textEnd", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GapBuffer {
    private char[] buffer;
    private int capacity;
    private int gapEnd;
    private int gapStart;

    public GapBuffer(char[] r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            int r0 = r2.length
            r1.capacity = r0
            r1.buffer = r2
            r1.gapStart = r3
            r1.gapEnd = r4
            return
    }

    private final void delete(int r5, int r6) {
            r4 = this;
            int r0 = r4.gapStart
            if (r5 >= r0) goto L18
            if (r6 > r0) goto L18
            int r1 = r0 - r6
            char[] r2 = r4.buffer
            int r3 = r4.gapEnd
            int r3 = r3 - r1
            kotlin.collections.ArraysKt.copyInto(r2, r2, r3, r6, r0)
            r4.gapStart = r5
            int r5 = r4.gapEnd
            int r5 = r5 - r1
            r4.gapEnd = r5
            goto L42
        L18:
            if (r5 >= r0) goto L26
            if (r6 < r0) goto L26
            int r0 = r4.gapLength()
            int r6 = r6 + r0
            r4.gapEnd = r6
            r4.gapStart = r5
            goto L42
        L26:
            int r0 = r4.gapLength()
            int r5 = r5 + r0
            int r0 = r4.gapLength()
            int r6 = r6 + r0
            int r0 = r4.gapEnd
            int r1 = r5 - r0
            char[] r2 = r4.buffer
            int r3 = r4.gapStart
            kotlin.collections.ArraysKt.copyInto(r2, r2, r3, r0, r5)
            int r5 = r4.gapStart
            int r5 = r5 + r1
            r4.gapStart = r5
            r4.gapEnd = r6
        L42:
            return
    }

    private final int gapLength() {
            r2 = this;
            int r0 = r2.gapEnd
            int r1 = r2.gapStart
            int r0 = r0 - r1
            return r0
    }

    private final void makeSureAvailableSpace(int r6) {
            r5 = this;
            int r0 = r5.gapLength()
            if (r6 > r0) goto L7
            return
        L7:
            int r0 = r5.gapLength()
            int r6 = r6 - r0
            int r0 = r5.capacity
        Le:
            int r0 = r0 * 2
            int r1 = r5.capacity
            int r1 = r0 - r1
            if (r1 >= r6) goto L17
            goto Le
        L17:
            char[] r6 = new char[r0]
            char[] r1 = r5.buffer
            int r2 = r5.gapStart
            r3 = 0
            kotlin.collections.ArraysKt.copyInto(r1, r6, r3, r3, r2)
            int r1 = r5.capacity
            int r2 = r5.gapEnd
            int r1 = r1 - r2
            int r3 = r0 - r1
            char[] r4 = r5.buffer
            int r1 = r1 + r2
            kotlin.collections.ArraysKt.copyInto(r4, r6, r3, r2, r1)
            r5.buffer = r6
            r5.capacity = r0
            r5.gapEnd = r3
            return
    }

    public static /* synthetic */ void replace$default(androidx.compose.foundation.text.input.internal.GapBuffer r6, int r7, int r8, java.lang.CharSequence r9, int r10, int r11, int r12, java.lang.Object r13) {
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

    public final void append(java.lang.StringBuilder r5) {
            r4 = this;
            char[] r0 = r4.buffer
            r1 = 0
            int r2 = r4.gapStart
            java.lang.StringBuilder r0 = r5.append(r0, r1, r2)
            java.lang.String r1 = "this.append(value, start…x, endIndex - startIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            char[] r0 = r4.buffer
            int r2 = r4.gapEnd
            int r3 = r4.capacity
            int r3 = r3 - r2
            java.lang.StringBuilder r5 = r5.append(r0, r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            return
    }

    public final char get(int r3) {
            r2 = this;
            int r0 = r2.gapStart
            if (r3 >= r0) goto L9
            char[] r0 = r2.buffer
            char r3 = r0[r3]
            return r3
        L9:
            char[] r1 = r2.buffer
            int r3 = r3 - r0
            int r0 = r2.gapEnd
            int r3 = r3 + r0
            char r3 = r1[r3]
            return r3
    }

    public final int length() {
            r2 = this;
            int r0 = r2.capacity
            int r1 = r2.gapLength()
            int r0 = r0 - r1
            return r0
    }

    public final void replace(int r3, int r4, java.lang.CharSequence r5, int r6, int r7) {
            r2 = this;
            int r0 = r7 - r6
            int r1 = r4 - r3
            int r1 = r0 - r1
            r2.makeSureAvailableSpace(r1)
            r2.delete(r3, r4)
            char[] r3 = r2.buffer
            int r4 = r2.gapStart
            androidx.compose.foundation.text.input.internal.ToCharArray_androidKt.toCharArray(r5, r3, r4, r6, r7)
            int r3 = r2.gapStart
            int r3 = r3 + r0
            r2.gapStart = r3
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
