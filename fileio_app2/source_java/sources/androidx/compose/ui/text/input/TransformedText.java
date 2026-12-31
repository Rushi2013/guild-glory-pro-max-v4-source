package androidx.compose.ui.text.input;
/* compiled from: VisualTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/input/TransformedText;", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/input/OffsetMapping;)V", "getOffsetMapping", "()Landroidx/compose/ui/text/input/OffsetMapping;", "getText", "()Landroidx/compose/ui/text/AnnotatedString;", "equals", "", "other", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransformedText {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private final androidx.compose.ui.text.AnnotatedString text;

    static {
            return
    }

    public TransformedText(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.input.OffsetMapping r2) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.offsetMapping = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.input.TransformedText
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.AnnotatedString r1 = r4.text
            androidx.compose.ui.text.input.TransformedText r5 = (androidx.compose.ui.text.input.TransformedText) r5
            androidx.compose.ui.text.AnnotatedString r3 = r5.text
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.input.OffsetMapping r1 = r4.offsetMapping
            androidx.compose.ui.text.input.OffsetMapping r5 = r5.offsetMapping
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.ui.text.input.OffsetMapping getOffsetMapping() {
            r1 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r1.offsetMapping
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getText() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.text
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r2.text
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.input.OffsetMapping r1 = r2.offsetMapping
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformedText(text="
            r0.<init>(r1)
            androidx.compose.ui.text.AnnotatedString r1 = r2.text
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", offsetMapping="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.input.OffsetMapping r1 = r2.offsetMapping
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
