package androidx.compose.material3.internal;
/* compiled from: CalendarModel.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/internal/DateInputFormat;", "", "patternWithDelimiters", "", "delimiter", "", "(Ljava/lang/String;C)V", "getDelimiter", "()C", "getPatternWithDelimiters", "()Ljava/lang/String;", "patternWithoutDelimiters", "getPatternWithoutDelimiters", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DateInputFormat {
    public static final int $stable = 0;
    private final char delimiter;
    private final java.lang.String patternWithDelimiters;
    private final java.lang.String patternWithoutDelimiters;

    static {
            return
    }

    public DateInputFormat(java.lang.String r7, char r8) {
            r6 = this;
            r6.<init>()
            r6.patternWithDelimiters = r7
            r6.delimiter = r8
            java.lang.String r1 = java.lang.String.valueOf(r8)
            r4 = 4
            r5 = 0
            java.lang.String r2 = ""
            r3 = 0
            r0 = r7
            java.lang.String r7 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            r6.patternWithoutDelimiters = r7
            return
    }

    public static /* synthetic */ androidx.compose.material3.internal.DateInputFormat copy$default(androidx.compose.material3.internal.DateInputFormat r0, java.lang.String r1, char r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.patternWithDelimiters
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            char r2 = r0.delimiter
        Lc:
            androidx.compose.material3.internal.DateInputFormat r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r1 = this;
            java.lang.String r0 = r1.patternWithDelimiters
            return r0
    }

    public final char component2() {
            r1 = this;
            char r0 = r1.delimiter
            return r0
    }

    public final androidx.compose.material3.internal.DateInputFormat copy(java.lang.String r2, char r3) {
            r1 = this;
            androidx.compose.material3.internal.DateInputFormat r0 = new androidx.compose.material3.internal.DateInputFormat
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.internal.DateInputFormat
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.internal.DateInputFormat r5 = (androidx.compose.material3.internal.DateInputFormat) r5
            java.lang.String r1 = r4.patternWithDelimiters
            java.lang.String r3 = r5.patternWithDelimiters
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            char r1 = r4.delimiter
            char r5 = r5.delimiter
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final char getDelimiter() {
            r1 = this;
            char r0 = r1.delimiter
            return r0
    }

    public final java.lang.String getPatternWithDelimiters() {
            r1 = this;
            java.lang.String r0 = r1.patternWithDelimiters
            return r0
    }

    public final java.lang.String getPatternWithoutDelimiters() {
            r1 = this;
            java.lang.String r0 = r1.patternWithoutDelimiters
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.patternWithDelimiters
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            char r1 = r2.delimiter
            int r1 = java.lang.Character.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DateInputFormat(patternWithDelimiters="
            r0.<init>(r1)
            java.lang.String r1 = r2.patternWithDelimiters
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", delimiter="
            java.lang.StringBuilder r0 = r0.append(r1)
            char r1 = r2.delimiter
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
