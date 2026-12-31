package androidx.compose.ui.text.input;
/* compiled from: VisualTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bç\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/input/VisualTransformation;", "", "filter", "Landroidx/compose/ui/text/input/TransformedText;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface VisualTransformation {
    public static final androidx.compose.ui.text.input.VisualTransformation.Companion Companion = null;

    /* compiled from: VisualTransformation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/input/VisualTransformation$Companion;", "", "()V", "None", "Landroidx/compose/ui/text/input/VisualTransformation;", "getNone$annotations", "getNone", "()Landroidx/compose/ui/text/input/VisualTransformation;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.text.input.VisualTransformation.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.text.input.VisualTransformation None = null;

        /* renamed from: $r8$lambda$lVQGM-qHtfjm-EwPaE6dqnfDBlU  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.text.input.TransformedText m6035$r8$lambda$lVQGMqHtfjmEwPaE6dqnfDBlU(androidx.compose.ui.text.AnnotatedString r0) {
                androidx.compose.ui.text.input.TransformedText r0 = None$lambda$0(r0)
                return r0
        }

        static {
                androidx.compose.ui.text.input.VisualTransformation$Companion r0 = new androidx.compose.ui.text.input.VisualTransformation$Companion
                r0.<init>()
                androidx.compose.ui.text.input.VisualTransformation.Companion.$$INSTANCE = r0
                androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0
                r0.<init>()
                androidx.compose.ui.text.input.VisualTransformation.Companion.None = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        private static final androidx.compose.ui.text.input.TransformedText None$lambda$0(androidx.compose.ui.text.AnnotatedString r2) {
                androidx.compose.ui.text.input.TransformedText r0 = new androidx.compose.ui.text.input.TransformedText
                androidx.compose.ui.text.input.OffsetMapping$Companion r1 = androidx.compose.ui.text.input.OffsetMapping.Companion
                androidx.compose.ui.text.input.OffsetMapping r1 = r1.getIdentity()
                r0.<init>(r2, r1)
                return r0
        }

        public static /* synthetic */ void getNone$annotations() {
                return
        }

        public final androidx.compose.ui.text.input.VisualTransformation getNone() {
                r1 = this;
                androidx.compose.ui.text.input.VisualTransformation r0 = androidx.compose.ui.text.input.VisualTransformation.Companion.None
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.VisualTransformation$Companion r0 = androidx.compose.ui.text.input.VisualTransformation.Companion.$$INSTANCE
            androidx.compose.ui.text.input.VisualTransformation.Companion = r0
            return
    }

    androidx.compose.ui.text.input.TransformedText filter(androidx.compose.ui.text.AnnotatedString r1);
}
