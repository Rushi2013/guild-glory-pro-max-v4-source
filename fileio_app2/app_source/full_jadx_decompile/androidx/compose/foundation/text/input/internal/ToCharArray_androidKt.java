package androidx.compose.foundation.text.input.internal;
/* compiled from: ToCharArray.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¨\u0006\t"}, d2 = {"toCharArray", "", "", "destination", "", "destinationOffset", "", "startIndex", "endIndex", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ToCharArray_androidKt {
    public static final void toCharArray(java.lang.CharSequence r2, char[] r3, int r4, int r5, int r6) {
            boolean r0 = r2 instanceof androidx.compose.foundation.text.input.TextFieldCharSequence
            if (r0 == 0) goto La
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = (androidx.compose.foundation.text.input.TextFieldCharSequence) r2
            r2.toCharArray(r3, r4, r5, r6)
            goto L18
        La:
            if (r5 >= r6) goto L18
            int r0 = r4 + 1
            char r1 = r2.charAt(r5)
            r3[r4] = r1
            int r5 = r5 + 1
            r4 = r0
            goto La
        L18:
            return
    }
}
