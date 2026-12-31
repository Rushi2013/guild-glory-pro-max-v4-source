package androidx.compose.foundation.text.input;
/* compiled from: InputTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/input/AllCapsTransformation;", "Landroidx/compose/foundation/text/input/InputTransformation;", "locale", "Landroidx/compose/ui/text/intl/Locale;", "(Landroidx/compose/ui/text/intl/Locale;)V", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "getKeyboardOptions", "()Landroidx/compose/foundation/text/KeyboardOptions;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "transformInput", "", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AllCapsTransformation implements androidx.compose.foundation.text.input.InputTransformation {
    private final androidx.compose.foundation.text.KeyboardOptions keyboardOptions;
    private final androidx.compose.ui.text.intl.Locale locale;

    public AllCapsTransformation(androidx.compose.ui.text.intl.Locale r11) {
            r10 = this;
            r10.<init>()
            r10.locale = r11
            androidx.compose.foundation.text.KeyboardOptions r11 = new androidx.compose.foundation.text.KeyboardOptions
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r0.m5994getCharactersIUNYP9k()
            r8 = 126(0x7e, float:1.77E-43)
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.keyboardOptions = r11
            return
    }

    private final androidx.compose.ui.text.intl.Locale component1() {
            r1 = this;
            androidx.compose.ui.text.intl.Locale r0 = r1.locale
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.AllCapsTransformation copy$default(androidx.compose.foundation.text.input.AllCapsTransformation r0, androidx.compose.ui.text.intl.Locale r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            androidx.compose.ui.text.intl.Locale r1 = r0.locale
        L6:
            androidx.compose.foundation.text.input.AllCapsTransformation r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.foundation.text.input.AllCapsTransformation copy(androidx.compose.ui.text.intl.Locale r2) {
            r1 = this;
            androidx.compose.foundation.text.input.AllCapsTransformation r0 = new androidx.compose.foundation.text.input.AllCapsTransformation
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.text.input.AllCapsTransformation
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.AllCapsTransformation r4 = (androidx.compose.foundation.text.input.AllCapsTransformation) r4
            androidx.compose.ui.text.intl.Locale r1 = r3.locale
            androidx.compose.ui.text.intl.Locale r4 = r4.locale
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public androidx.compose.foundation.text.KeyboardOptions getKeyboardOptions() {
            r1 = this;
            androidx.compose.foundation.text.KeyboardOptions r0 = r1.keyboardOptions
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.ui.text.intl.Locale r0 = r1.locale
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InputTransformation.allCaps(locale="
            r0.<init>(r1)
            androidx.compose.ui.text.intl.Locale r1 = r2.locale
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r8) {
            r7 = this;
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r0 = r8.getChanges()
            r1 = 0
        L5:
            int r2 = r0.getChangeCount()
            if (r1 >= r2) goto L36
            long r2 = r0.mo1106getRangejx7JFs(r1)
            r0.mo1105getOriginalRangejx7JFs(r1)
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r4 != 0) goto L33
            int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
            java.lang.CharSequence r6 = r8.asCharSequence()
            java.lang.String r2 = androidx.compose.ui.text.TextRangeKt.m5791substringFDrldGo(r6, r2)
            androidx.compose.ui.text.intl.Locale r3 = r7.locale
            java.lang.String r2 = androidx.compose.ui.text.StringKt.toUpperCase(r2, r3)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r8.replace(r4, r5, r2)
        L33:
            int r1 = r1 + 1
            goto L5
        L36:
            return
    }
}
