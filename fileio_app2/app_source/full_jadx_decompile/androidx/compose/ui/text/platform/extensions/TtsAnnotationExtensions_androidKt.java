package androidx.compose.ui.text.platform.extensions;
/* compiled from: TtsAnnotationExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"toSpan", "Landroid/text/style/TtsSpan;", "Landroidx/compose/ui/text/TtsAnnotation;", "Landroidx/compose/ui/text/VerbatimTtsAnnotation;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TtsAnnotationExtensions_androidKt {
    public static final android.text.style.TtsSpan toSpan(androidx.compose.ui.text.TtsAnnotation r1) {
            boolean r0 = r1 instanceof androidx.compose.ui.text.VerbatimTtsAnnotation
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.VerbatimTtsAnnotation r1 = (androidx.compose.ui.text.VerbatimTtsAnnotation) r1
            android.text.style.TtsSpan r1 = toSpan(r1)
            return r1
        Lb:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
    }

    public static final android.text.style.TtsSpan toSpan(androidx.compose.ui.text.VerbatimTtsAnnotation r1) {
            android.text.style.TtsSpan$VerbatimBuilder r0 = new android.text.style.TtsSpan$VerbatimBuilder
            java.lang.String r1 = r1.getVerbatim()
            r0.<init>(r1)
            android.text.style.TtsSpan r1 = r0.build()
            return r1
    }
}
