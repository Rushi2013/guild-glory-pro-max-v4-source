package androidx.compose.foundation.text.input;
/* compiled from: InputTransformation.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÖ\u0001J\b\u0010\f\u001a\u00020\rH\u0016J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0016J\f\u0010\u0011\u001a\u00020\u000f*\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/text/input/MaxLengthFilter;", "Landroidx/compose/foundation/text/input/InputTransformation;", "maxLength", "", "(I)V", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "applySemantics", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "transformInput", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MaxLengthFilter implements androidx.compose.foundation.text.input.InputTransformation {
    private final int maxLength;

    public MaxLengthFilter(int r3) {
            r2 = this;
            r2.<init>()
            r2.maxLength = r3
            if (r3 < 0) goto L8
            return
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "maxLength must be at least zero, was "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private final int component1() {
            r1 = this;
            int r0 = r1.maxLength
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.MaxLengthFilter copy$default(androidx.compose.foundation.text.input.MaxLengthFilter r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.maxLength
        L6:
            androidx.compose.foundation.text.input.MaxLengthFilter r0 = r0.copy(r1)
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            r1 = this;
            int r0 = r1.maxLength
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setMaxTextLength(r2, r0)
            return
    }

    public final androidx.compose.foundation.text.input.MaxLengthFilter copy(int r2) {
            r1 = this;
            androidx.compose.foundation.text.input.MaxLengthFilter r0 = new androidx.compose.foundation.text.input.MaxLengthFilter
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.text.input.MaxLengthFilter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.MaxLengthFilter r4 = (androidx.compose.foundation.text.input.MaxLengthFilter) r4
            int r1 = r3.maxLength
            int r4 = r4.maxLength
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.maxLength
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InputTransformation.maxLength("
            r0.<init>(r1)
            int r1 = r2.maxLength
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r3) {
            r2 = this;
            int r0 = r3.getLength()
            int r1 = r2.maxLength
            if (r0 <= r1) goto Lb
            r3.revertAllChanges()
        Lb:
            return
    }
}
