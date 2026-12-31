package androidx.compose.foundation.text;
/* compiled from: ValidatingOffsetMapping.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/ValidatingOffsetMapping;", "Landroidx/compose/ui/text/input/OffsetMapping;", "delegate", "originalLength", "", "transformedLength", "(Landroidx/compose/ui/text/input/OffsetMapping;II)V", "originalToTransformed", "offset", "transformedToOriginal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ValidatingOffsetMapping implements androidx.compose.ui.text.input.OffsetMapping {
    private final androidx.compose.ui.text.input.OffsetMapping delegate;
    private final int originalLength;
    private final int transformedLength;

    public ValidatingOffsetMapping(androidx.compose.ui.text.input.OffsetMapping r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.delegate = r1
            r0.originalLength = r2
            r0.transformedLength = r3
            return
    }

    @Override // androidx.compose.ui.text.input.OffsetMapping
    public int originalToTransformed(int r3) {
            r2 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r2.delegate
            int r0 = r0.originalToTransformed(r3)
            if (r3 < 0) goto L11
            int r1 = r2.originalLength
            if (r3 > r1) goto L11
            int r1 = r2.transformedLength
            androidx.compose.foundation.text.ValidatingOffsetMappingKt.access$validateOriginalToTransformed(r0, r1, r3)
        L11:
            return r0
    }

    @Override // androidx.compose.ui.text.input.OffsetMapping
    public int transformedToOriginal(int r3) {
            r2 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r2.delegate
            int r0 = r0.transformedToOriginal(r3)
            if (r3 < 0) goto L11
            int r1 = r2.transformedLength
            if (r3 > r1) goto L11
            int r1 = r2.originalLength
            androidx.compose.foundation.text.ValidatingOffsetMappingKt.access$validateTransformedToOriginal(r0, r1, r3)
        L11:
            return r0
    }
}
