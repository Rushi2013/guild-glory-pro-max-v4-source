package androidx.compose.foundation.text.input;
/* compiled from: InputTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B=\u00126\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\tJ9\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JC\u0010\r\u001a\u00020\u000028\b\u0002\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\f\u0010\u0016\u001a\u00020\u0017*\u00020\u0018H\u0016RA\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/input/InputTransformationByValue;", "Landroidx/compose/foundation/text/input/InputTransformation;", "transformation", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "current", "proposed", "(Lkotlin/jvm/functions/Function2;)V", "getTransformation", "()Lkotlin/jvm/functions/Function2;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "transformInput", "", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class InputTransformationByValue implements androidx.compose.foundation.text.input.InputTransformation {
    private final kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> transformation;

    public InputTransformationByValue(kotlin.jvm.functions.Function2<? super java.lang.CharSequence, ? super java.lang.CharSequence, ? extends java.lang.CharSequence> r1) {
            r0 = this;
            r0.<init>()
            r0.transformation = r1
            return
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.InputTransformationByValue copy$default(androidx.compose.foundation.text.input.InputTransformationByValue r0, kotlin.jvm.functions.Function2 r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r1 = r0.transformation
        L6:
            androidx.compose.foundation.text.input.InputTransformationByValue r0 = r0.copy(r1)
            return r0
    }

    public final kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> component1() {
            r1 = this;
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r0 = r1.transformation
            return r0
    }

    public final androidx.compose.foundation.text.input.InputTransformationByValue copy(kotlin.jvm.functions.Function2<? super java.lang.CharSequence, ? super java.lang.CharSequence, ? extends java.lang.CharSequence> r2) {
            r1 = this;
            androidx.compose.foundation.text.input.InputTransformationByValue r0 = new androidx.compose.foundation.text.input.InputTransformationByValue
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.text.input.InputTransformationByValue
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.InputTransformationByValue r4 = (androidx.compose.foundation.text.input.InputTransformationByValue) r4
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r1 = r3.transformation
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r4 = r4.transformation
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> getTransformation() {
            r1 = this;
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r0 = r1.transformation
            return r0
    }

    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r0 = r1.transformation
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InputTransformation.byValue(transformation="
            r0.<init>(r1)
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r1 = r2.transformation
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r7) {
            r6 = this;
            r4 = 3
            r5 = 0
            r1 = 0
            r3 = 0
            r0 = r7
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = androidx.compose.foundation.text.input.TextFieldBuffer.m1100toTextFieldCharSequenceudt6zUU$foundation_release$default(r0, r1, r3, r4, r5)
            kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence> r1 = r6.transformation
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r7.getOriginalValue$foundation_release()
            java.lang.Object r1 = r1.invoke(r2, r0)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 != r0) goto L19
            return
        L19:
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r7.getOriginalValue$foundation_release()
            if (r1 != r0) goto L23
            r7.revertAllChanges()
            goto L26
        L23:
            r7.setTextIfChanged$foundation_release(r1)
        L26:
            return
    }
}
