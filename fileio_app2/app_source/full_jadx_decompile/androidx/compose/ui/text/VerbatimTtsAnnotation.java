package androidx.compose.ui.text;
/* compiled from: TtsAnnotation.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/VerbatimTtsAnnotation;", "Landroidx/compose/ui/text/TtsAnnotation;", "verbatim", "", "(Ljava/lang/String;)V", "getVerbatim", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VerbatimTtsAnnotation extends androidx.compose.ui.text.TtsAnnotation {
    public static final int $stable = 0;
    private final java.lang.String verbatim;

    static {
            return
    }

    public VerbatimTtsAnnotation(java.lang.String r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.verbatim = r2
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.VerbatimTtsAnnotation
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r1 = r3.verbatim
            androidx.compose.ui.text.VerbatimTtsAnnotation r4 = (androidx.compose.ui.text.VerbatimTtsAnnotation) r4
            java.lang.String r4 = r4.verbatim
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.lang.String getVerbatim() {
            r1 = this;
            java.lang.String r0 = r1.verbatim
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.verbatim
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VerbatimTtsAnnotation(verbatim="
            r0.<init>(r1)
            java.lang.String r1 = r2.verbatim
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
