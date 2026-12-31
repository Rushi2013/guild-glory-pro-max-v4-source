package androidx.compose.foundation.text.input;
/* compiled from: InputTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0002\u0010\u0004J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0016J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/input/FilterChain;", "Landroidx/compose/foundation/text/input/InputTransformation;", "first", "second", "(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)V", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "getKeyboardOptions", "()Landroidx/compose/foundation/text/KeyboardOptions;", "equals", "", "other", "", "hashCode", "", "toString", "", "applySemantics", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "transformInput", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FilterChain implements androidx.compose.foundation.text.input.InputTransformation {
    private final androidx.compose.foundation.text.input.InputTransformation first;
    private final androidx.compose.foundation.text.input.InputTransformation second;

    public FilterChain(androidx.compose.foundation.text.input.InputTransformation r1, androidx.compose.foundation.text.input.InputTransformation r2) {
            r0 = this;
            r0.<init>()
            r0.first = r1
            r0.second = r2
            return
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            r1 = this;
            androidx.compose.foundation.text.input.InputTransformation r0 = r1.first
            r0.applySemantics(r2)
            androidx.compose.foundation.text.input.InputTransformation r0 = r1.second
            r0.applySemantics(r2)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.foundation.text.input.FilterChain r5 = (androidx.compose.foundation.text.input.FilterChain) r5
            androidx.compose.foundation.text.input.InputTransformation r2 = r4.first
            androidx.compose.foundation.text.input.InputTransformation r3 = r5.first
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L20
            return r1
        L20:
            androidx.compose.foundation.text.input.InputTransformation r2 = r4.second
            androidx.compose.foundation.text.input.InputTransformation r3 = r5.second
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L2b
            return r1
        L2b:
            androidx.compose.foundation.text.KeyboardOptions r2 = r4.getKeyboardOptions()
            androidx.compose.foundation.text.KeyboardOptions r5 = r5.getKeyboardOptions()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r5 != 0) goto L3a
            return r1
        L3a:
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public androidx.compose.foundation.text.KeyboardOptions getKeyboardOptions() {
            r2 = this;
            androidx.compose.foundation.text.input.InputTransformation r0 = r2.second
            androidx.compose.foundation.text.KeyboardOptions r0 = r0.getKeyboardOptions()
            if (r0 == 0) goto L14
            androidx.compose.foundation.text.input.InputTransformation r1 = r2.first
            androidx.compose.foundation.text.KeyboardOptions r1 = r1.getKeyboardOptions()
            androidx.compose.foundation.text.KeyboardOptions r0 = r0.fillUnspecifiedValuesWith$foundation_release(r1)
            if (r0 != 0) goto L1a
        L14:
            androidx.compose.foundation.text.input.InputTransformation r0 = r2.first
            androidx.compose.foundation.text.KeyboardOptions r0 = r0.getKeyboardOptions()
        L1a:
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.text.input.InputTransformation r0 = r2.first
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.InputTransformation r1 = r2.second
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 32
            androidx.compose.foundation.text.KeyboardOptions r1 = r2.getKeyboardOptions()
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            androidx.compose.foundation.text.input.InputTransformation r1 = r2.first
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".then("
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.InputTransformation r1 = r2.second
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r2) {
            r1 = this;
            androidx.compose.foundation.text.input.InputTransformation r0 = r1.first
            r0.transformInput(r2)
            androidx.compose.foundation.text.input.InputTransformation r0 = r1.second
            r0.transformInput(r2)
            return
    }
}
