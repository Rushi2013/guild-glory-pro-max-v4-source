package androidx.compose.foundation.text.input.internal;
/* compiled from: CodepointTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0001\u001a\u001c\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0000¨\u0006\u000b"}, d2 = {"mask", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation$Companion;", "character", "", "toVisualText", "", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "codepointTransformation", "offsetMappingCalculator", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CodepointTransformationKt {
    public static final androidx.compose.foundation.text.input.internal.CodepointTransformation mask(androidx.compose.foundation.text.input.internal.CodepointTransformation.Companion r0, char r1) {
            androidx.compose.foundation.text.input.internal.MaskCodepointTransformation r0 = new androidx.compose.foundation.text.input.internal.MaskCodepointTransformation
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.CodepointTransformation r0 = (androidx.compose.foundation.text.input.internal.CodepointTransformation) r0
            return r0
    }

    public static final java.lang.CharSequence toVisualText(androidx.compose.foundation.text.input.TextFieldCharSequence r8, androidx.compose.foundation.text.input.internal.CodepointTransformation r9, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r10) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        L8:
            int r4 = r8.length()
            if (r1 >= r4) goto L37
            r4 = r8
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = androidx.compose.foundation.text.input.internal.CodepointHelpers_jvmKt.codePointAt(r4, r1)
            int r5 = r9.transform(r3, r4)
            int r6 = androidx.compose.foundation.text.input.internal.CodepointHelpers_jvmKt.charCount(r4)
            if (r5 == r4) goto L30
            int r2 = androidx.compose.foundation.text.input.internal.CodepointHelpers_jvmKt.charCount(r5)
            int r4 = r0.length()
            int r7 = r0.length()
            int r7 = r7 + r6
            r10.recordEditOperation(r4, r7, r2)
            r2 = 1
        L30:
            androidx.compose.foundation.text.StringHelpers_jvmKt.appendCodePointX(r0, r5)
            int r1 = r1 + r6
            int r3 = r3 + 1
            goto L8
        L37:
            java.lang.String r9 = r0.toString()
            java.lang.String r10 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            if (r2 == 0) goto L45
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            goto L48
        L45:
            r9 = r8
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
        L48:
            return r9
    }
}
