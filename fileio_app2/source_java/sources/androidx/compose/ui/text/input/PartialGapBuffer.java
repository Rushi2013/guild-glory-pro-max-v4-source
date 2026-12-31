package androidx.compose.ui.text.input;
/* compiled from: GapBuffer.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0086\u0002J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0004¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/input/PartialGapBuffer;", "", "text", "", "(Ljava/lang/String;)V", "bufEnd", "", "bufStart", "buffer", "Landroidx/compose/ui/text/input/GapBuffer;", "length", "getLength", "()I", "getText", "()Ljava/lang/String;", "setText", "get", "", "index", "replace", "", "start", "end", "toString", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PartialGapBuffer {
    public static final int $stable = 0;
    public static final int BUF_SIZE = 255;
    public static final androidx.compose.ui.text.input.PartialGapBuffer.Companion Companion = null;
    public static final int NOWHERE = -1;
    public static final int SURROUNDING_SIZE = 64;
    private int bufEnd;
    private int bufStart;
    private androidx.compose.ui.text.input.GapBuffer buffer;
    private java.lang.String text;

    /* compiled from: GapBuffer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/input/PartialGapBuffer$Companion;", "", "()V", "BUF_SIZE", "", "NOWHERE", "SURROUNDING_SIZE", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            androidx.compose.ui.text.input.PartialGapBuffer$Companion r0 = new androidx.compose.ui.text.input.PartialGapBuffer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.PartialGapBuffer.Companion = r0
            r0 = 8
            androidx.compose.ui.text.input.PartialGapBuffer.$stable = r0
            return
    }

    public PartialGapBuffer(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r1 = -1
            r0.bufStart = r1
            r0.bufEnd = r1
            return
    }

    public final char get(int r5) {
            r4 = this;
            androidx.compose.ui.text.input.GapBuffer r0 = r4.buffer
            if (r0 != 0) goto Lb
            java.lang.String r0 = r4.text
            char r5 = r0.charAt(r5)
            return r5
        Lb:
            int r1 = r4.bufStart
            if (r5 >= r1) goto L16
            java.lang.String r0 = r4.text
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
            java.lang.String r0 = r4.text
            int r3 = r4.bufEnd
            int r1 = r1 - r3
            int r1 = r1 + r2
            int r5 = r5 - r1
            char r5 = r0.charAt(r5)
            return r5
    }

    public final int getLength() {
            r4 = this;
            androidx.compose.ui.text.input.GapBuffer r0 = r4.buffer
            if (r0 != 0) goto Lb
            java.lang.String r0 = r4.text
            int r0 = r0.length()
            return r0
        Lb:
            java.lang.String r1 = r4.text
            int r1 = r1.length()
            int r2 = r4.bufEnd
            int r3 = r4.bufStart
            int r2 = r2 - r3
            int r1 = r1 - r2
            int r0 = r0.length()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String getText() {
            r1 = this;
            java.lang.String r0 = r1.text
            return r0
    }

    public final void replace(int r8, int r9, java.lang.String r10) {
            r7 = this;
            if (r8 > r9) goto L89
            if (r8 < 0) goto L6f
            androidx.compose.ui.text.input.GapBuffer r0 = r7.buffer
            if (r0 != 0) goto L4a
            int r0 = r10.length()
            int r0 = r0 + 128
            r1 = 255(0xff, float:3.57E-43)
            int r0 = java.lang.Math.max(r1, r0)
            char[] r1 = new char[r0]
            r2 = 64
            int r3 = java.lang.Math.min(r8, r2)
            java.lang.String r4 = r7.text
            int r4 = r4.length()
            int r4 = r4 - r9
            int r2 = java.lang.Math.min(r4, r2)
            java.lang.String r4 = r7.text
            int r5 = r8 - r3
            r6 = 0
            androidx.compose.ui.text.input.GapBuffer_jvmKt.toCharArray(r4, r1, r6, r5, r8)
            java.lang.String r8 = r7.text
            int r0 = r0 - r2
            int r2 = r2 + r9
            androidx.compose.ui.text.input.GapBuffer_jvmKt.toCharArray(r8, r1, r0, r9, r2)
            androidx.compose.ui.text.input.GapBufferKt.access$toCharArray(r10, r1, r3)
            androidx.compose.ui.text.input.GapBuffer r8 = new androidx.compose.ui.text.input.GapBuffer
            int r9 = r10.length()
            int r3 = r3 + r9
            r8.<init>(r1, r3, r0)
            r7.buffer = r8
            r7.bufStart = r5
            r7.bufEnd = r2
            return
        L4a:
            int r1 = r7.bufStart
            int r2 = r8 - r1
            int r1 = r9 - r1
            if (r2 < 0) goto L5d
            int r3 = r0.length()
            if (r1 <= r3) goto L59
            goto L5d
        L59:
            r0.replace(r2, r1, r10)
            return
        L5d:
            java.lang.String r0 = r7.toString()
            r7.text = r0
            r0 = 0
            r7.buffer = r0
            r0 = -1
            r7.bufStart = r0
            r7.bufEnd = r0
            r7.replace(r8, r9, r10)
            return
        L6f:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "start must be non-negative, but was "
            r9.<init>(r10)
            java.lang.StringBuilder r8 = r9.append(r8)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L89:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "start index must be less than or equal to end index: "
            r10.<init>(r0)
            java.lang.StringBuilder r8 = r10.append(r8)
            java.lang.String r10 = " > "
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    public final void setText(java.lang.String r1) {
            r0 = this;
            r0.text = r1
            return
    }

    public java.lang.String toString() {
            r5 = this;
            androidx.compose.ui.text.input.GapBuffer r0 = r5.buffer
            if (r0 != 0) goto L7
            java.lang.String r0 = r5.text
            return r0
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.text
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 0
            int r4 = r5.bufStart
            r1.append(r2, r3, r4)
            r0.append(r1)
            java.lang.String r0 = r5.text
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r3 = r5.bufEnd
            int r0 = r0.length()
            r1.append(r2, r3, r0)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
