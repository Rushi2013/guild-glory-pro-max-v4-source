package androidx.compose.material3;
/* compiled from: DateInput.kt */
@kotlin.Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\b\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/DateVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "dateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "(Landroidx/compose/material3/internal/DateInputFormat;)V", "dateFormatLength", "", "dateOffsetTranslator", "androidx/compose/material3/DateVisualTransformation$dateOffsetTranslator$1", "Landroidx/compose/material3/DateVisualTransformation$dateOffsetTranslator$1;", "firstDelimiterOffset", "secondDelimiterOffset", "filter", "Landroidx/compose/ui/text/input/TransformedText;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DateVisualTransformation implements androidx.compose.ui.text.input.VisualTransformation {
    private final int dateFormatLength;
    private final androidx.compose.material3.internal.DateInputFormat dateInputFormat;
    private final androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1 dateOffsetTranslator;
    private final int firstDelimiterOffset;
    private final int secondDelimiterOffset;

    public DateVisualTransformation(androidx.compose.material3.internal.DateInputFormat r8) {
            r7 = this;
            r7.<init>()
            r7.dateInputFormat = r8
            java.lang.String r0 = r8.getPatternWithDelimiters()
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r2 = r8.getDelimiter()
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            int r0 = kotlin.text.StringsKt.indexOf$default(r1, r2, r3, r4, r5, r6)
            r7.firstDelimiterOffset = r0
            java.lang.String r0 = r8.getPatternWithDelimiters()
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r2 = r8.getDelimiter()
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r1, r2, r3, r4, r5, r6)
            r7.secondDelimiterOffset = r0
            java.lang.String r8 = r8.getPatternWithoutDelimiters()
            int r8 = r8.length()
            r7.dateFormatLength = r8
            androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1 r8 = new androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1
            r8.<init>(r7)
            r7.dateOffsetTranslator = r8
            return
    }

    public static final /* synthetic */ int access$getDateFormatLength$p(androidx.compose.material3.DateVisualTransformation r0) {
            int r0 = r0.dateFormatLength
            return r0
    }

    public static final /* synthetic */ int access$getFirstDelimiterOffset$p(androidx.compose.material3.DateVisualTransformation r0) {
            int r0 = r0.firstDelimiterOffset
            return r0
    }

    public static final /* synthetic */ int access$getSecondDelimiterOffset$p(androidx.compose.material3.DateVisualTransformation r0) {
            int r0 = r0.secondDelimiterOffset
            return r0
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public androidx.compose.ui.text.input.TransformedText filter(androidx.compose.ui.text.AnnotatedString r10) {
            r9 = this;
            java.lang.String r0 = r10.getText()
            int r0 = r0.length()
            int r1 = r9.dateFormatLength
            r2 = 0
            if (r0 <= r1) goto L1c
            java.lang.String r10 = r10.getText()
            int r0 = r9.dateFormatLength
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r2, r0)
            java.lang.String r10 = kotlin.text.StringsKt.substring(r10, r0)
            goto L20
        L1c:
            java.lang.String r10 = r10.getText()
        L20:
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            java.lang.String r0 = ""
            r4 = r0
            r0 = r2
        L26:
            int r1 = r10.length()
            if (r2 >= r1) goto L6c
            char r1 = r10.charAt(r2)
            int r3 = r0 + 1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r1 = r1.toString()
            int r4 = r9.firstDelimiterOffset
            if (r3 == r4) goto L50
            int r0 = r0 + 2
            int r4 = r9.secondDelimiterOffset
            if (r0 != r4) goto L4e
            goto L50
        L4e:
            r4 = r1
            goto L68
        L50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.material3.internal.DateInputFormat r1 = r9.dateInputFormat
            char r1 = r1.getDelimiter()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4 = r0
        L68:
            int r2 = r2 + 1
            r0 = r3
            goto L26
        L6c:
            androidx.compose.ui.text.input.TransformedText r10 = new androidx.compose.ui.text.input.TransformedText
            androidx.compose.ui.text.AnnotatedString r0 = new androidx.compose.ui.text.AnnotatedString
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1 r1 = r9.dateOffsetTranslator
            androidx.compose.ui.text.input.OffsetMapping r1 = (androidx.compose.ui.text.input.OffsetMapping) r1
            r10.<init>(r0, r1)
            return r10
    }
}
