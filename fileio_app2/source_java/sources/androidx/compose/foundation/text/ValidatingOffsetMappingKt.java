package androidx.compose.foundation.text;
/* compiled from: ValidatingOffsetMapping.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002\u001a \u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002\u001a\u0014\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\u001e\u0010\u0012\u001a\u00020\u0005*\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0001\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0014"}, d2 = {"ValidatingEmptyOffsetMappingIdentity", "Landroidx/compose/ui/text/input/OffsetMapping;", "getValidatingEmptyOffsetMappingIdentity", "()Landroidx/compose/ui/text/input/OffsetMapping;", "validateOriginalToTransformed", "", "transformedOffset", "", "transformedLength", "offset", "validateTransformedToOriginal", "originalOffset", "originalLength", "filterWithValidation", "Landroidx/compose/ui/text/input/TransformedText;", "Landroidx/compose/ui/text/input/VisualTransformation;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "throwIfNotValidTransform", "limit", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ValidatingOffsetMappingKt {
    private static final androidx.compose.ui.text.input.OffsetMapping ValidatingEmptyOffsetMappingIdentity = null;

    static {
            androidx.compose.foundation.text.ValidatingOffsetMapping r0 = new androidx.compose.foundation.text.ValidatingOffsetMapping
            androidx.compose.ui.text.input.OffsetMapping$Companion r1 = androidx.compose.ui.text.input.OffsetMapping.Companion
            androidx.compose.ui.text.input.OffsetMapping r1 = r1.getIdentity()
            r2 = 0
            r0.<init>(r1, r2, r2)
            androidx.compose.ui.text.input.OffsetMapping r0 = (androidx.compose.ui.text.input.OffsetMapping) r0
            androidx.compose.foundation.text.ValidatingOffsetMappingKt.ValidatingEmptyOffsetMappingIdentity = r0
            return
    }

    public static final /* synthetic */ void access$validateOriginalToTransformed(int r0, int r1, int r2) {
            validateOriginalToTransformed(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$validateTransformedToOriginal(int r0, int r1, int r2) {
            validateTransformedToOriginal(r0, r1, r2)
            return
    }

    public static final androidx.compose.ui.text.input.TransformedText filterWithValidation(androidx.compose.ui.text.input.VisualTransformation r4, androidx.compose.ui.text.AnnotatedString r5) {
            androidx.compose.ui.text.input.TransformedText r4 = r4.filter(r5)
            int r0 = r5.length()
            r1 = 2
            r2 = 0
            r3 = 0
            throwIfNotValidTransform$default(r4, r0, r3, r1, r2)
            androidx.compose.ui.text.input.TransformedText r0 = new androidx.compose.ui.text.input.TransformedText
            androidx.compose.ui.text.AnnotatedString r1 = r4.getText()
            androidx.compose.foundation.text.ValidatingOffsetMapping r2 = new androidx.compose.foundation.text.ValidatingOffsetMapping
            androidx.compose.ui.text.input.OffsetMapping r3 = r4.getOffsetMapping()
            int r5 = r5.length()
            androidx.compose.ui.text.AnnotatedString r4 = r4.getText()
            int r4 = r4.length()
            r2.<init>(r3, r5, r4)
            androidx.compose.ui.text.input.OffsetMapping r2 = (androidx.compose.ui.text.input.OffsetMapping) r2
            r0.<init>(r1, r2)
            return r0
    }

    public static final androidx.compose.ui.text.input.OffsetMapping getValidatingEmptyOffsetMappingIdentity() {
            androidx.compose.ui.text.input.OffsetMapping r0 = androidx.compose.foundation.text.ValidatingOffsetMappingKt.ValidatingEmptyOffsetMappingIdentity
            return r0
    }

    public static final void throwIfNotValidTransform(androidx.compose.ui.text.input.TransformedText r5, int r6, int r7) {
            androidx.compose.ui.text.AnnotatedString r0 = r5.getText()
            int r0 = r0.length()
            int r1 = java.lang.Math.min(r6, r7)
            r2 = 0
            r3 = r2
        Le:
            if (r3 >= r1) goto L1e
            androidx.compose.ui.text.input.OffsetMapping r4 = r5.getOffsetMapping()
            int r4 = r4.originalToTransformed(r3)
            validateOriginalToTransformed(r4, r0, r3)
            int r3 = r3 + 1
            goto Le
        L1e:
            androidx.compose.ui.text.input.OffsetMapping r1 = r5.getOffsetMapping()
            int r1 = r1.originalToTransformed(r6)
            validateOriginalToTransformed(r1, r0, r6)
            int r7 = java.lang.Math.min(r0, r7)
        L2d:
            if (r2 >= r7) goto L3d
            androidx.compose.ui.text.input.OffsetMapping r1 = r5.getOffsetMapping()
            int r1 = r1.transformedToOriginal(r2)
            validateTransformedToOriginal(r1, r6, r2)
            int r2 = r2 + 1
            goto L2d
        L3d:
            androidx.compose.ui.text.input.OffsetMapping r5 = r5.getOffsetMapping()
            int r5 = r5.transformedToOriginal(r0)
            validateTransformedToOriginal(r5, r6, r0)
            return
    }

    public static /* synthetic */ void throwIfNotValidTransform$default(androidx.compose.ui.text.input.TransformedText r0, int r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            r2 = 100
        L6:
            throwIfNotValidTransform(r0, r1, r2)
            return
    }

    private static final void validateOriginalToTransformed(int r2, int r3, int r4) {
            if (r2 < 0) goto L5
            if (r2 > r3) goto L5
            return
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetMapping.originalToTransformed returned invalid mapping: "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " -> "
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = " is not in range of transformed text [0, "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 93
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    private static final void validateTransformedToOriginal(int r2, int r3, int r4) {
            if (r2 < 0) goto L5
            if (r2 > r3) goto L5
            return
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetMapping.transformedToOriginal returned invalid mapping: "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " -> "
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = " is not in range of original text [0, "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 93
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
