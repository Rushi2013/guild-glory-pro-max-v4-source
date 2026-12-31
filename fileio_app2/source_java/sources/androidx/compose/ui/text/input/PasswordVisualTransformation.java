package androidx.compose.ui.text.input;
/* compiled from: VisualTransformation.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/input/PasswordVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "mask", "", "(C)V", "getMask", "()C", "equals", "", "other", "", "filter", "Landroidx/compose/ui/text/input/TransformedText;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "hashCode", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PasswordVisualTransformation implements androidx.compose.ui.text.input.VisualTransformation {
    public static final int $stable = 0;
    private final char mask;

    static {
            return
    }

    public PasswordVisualTransformation() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public PasswordVisualTransformation(char r1) {
            r0 = this;
            r0.<init>()
            r0.mask = r1
            return
    }

    public /* synthetic */ PasswordVisualTransformation(char r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 8226(0x2022, float:1.1527E-41)
        L6:
            r0.<init>(r1)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.input.PasswordVisualTransformation
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            char r1 = r3.mask
            androidx.compose.ui.text.input.PasswordVisualTransformation r4 = (androidx.compose.ui.text.input.PasswordVisualTransformation) r4
            char r4 = r4.mask
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public androidx.compose.ui.text.input.TransformedText filter(androidx.compose.ui.text.AnnotatedString r9) {
            r8 = this;
            androidx.compose.ui.text.input.TransformedText r0 = new androidx.compose.ui.text.input.TransformedText
            androidx.compose.ui.text.AnnotatedString r7 = new androidx.compose.ui.text.AnnotatedString
            char r1 = r8.mask
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r9 = r9.getText()
            int r9 = r9.length()
            java.lang.String r2 = kotlin.text.StringsKt.repeat(r1, r9)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.ui.text.input.OffsetMapping$Companion r9 = androidx.compose.ui.text.input.OffsetMapping.Companion
            androidx.compose.ui.text.input.OffsetMapping r9 = r9.getIdentity()
            r0.<init>(r7, r9)
            return r0
    }

    public final char getMask() {
            r1 = this;
            char r0 = r1.mask
            return r0
    }

    public int hashCode() {
            r1 = this;
            char r0 = r1.mask
            int r0 = java.lang.Character.hashCode(r0)
            return r0
    }
}
