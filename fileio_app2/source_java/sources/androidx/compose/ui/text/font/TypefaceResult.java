package androidx.compose.ui.text.font;
/* compiled from: FontFamilyResolver.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0007\bR\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceResult;", "Landroidx/compose/runtime/State;", "", "cacheable", "", "getCacheable", "()Z", "Async", "Immutable", "Landroidx/compose/ui/text/font/TypefaceResult$Async;", "Landroidx/compose/ui/text/font/TypefaceResult$Immutable;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TypefaceResult extends androidx.compose.runtime.State<java.lang.Object> {

    /* compiled from: FontFamilyResolver.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u0003X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceResult$Async;", "Landroidx/compose/ui/text/font/TypefaceResult;", "Landroidx/compose/runtime/State;", "", "current", "Landroidx/compose/ui/text/font/AsyncFontListLoader;", "(Landroidx/compose/ui/text/font/AsyncFontListLoader;)V", "cacheable", "", "getCacheable", "()Z", "getCurrent$ui_text_release", "()Landroidx/compose/ui/text/font/AsyncFontListLoader;", "value", "getValue", "()Ljava/lang/Object;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Async implements androidx.compose.ui.text.font.TypefaceResult, androidx.compose.runtime.State<java.lang.Object> {
        public static final int $stable = 0;
        private final androidx.compose.ui.text.font.AsyncFontListLoader current;

        static {
                return
        }

        public Async(androidx.compose.ui.text.font.AsyncFontListLoader r1) {
                r0 = this;
                r0.<init>()
                r0.current = r1
                return
        }

        @Override // androidx.compose.ui.text.font.TypefaceResult
        public boolean getCacheable() {
                r1 = this;
                androidx.compose.ui.text.font.AsyncFontListLoader r0 = r1.current
                boolean r0 = r0.getCacheable$ui_text_release()
                return r0
        }

        public final androidx.compose.ui.text.font.AsyncFontListLoader getCurrent$ui_text_release() {
                r1 = this;
                androidx.compose.ui.text.font.AsyncFontListLoader r0 = r1.current
                return r0
        }

        @Override // androidx.compose.runtime.State
        public java.lang.Object getValue() {
                r1 = this;
                androidx.compose.ui.text.font.AsyncFontListLoader r0 = r1.current
                java.lang.Object r0 = r0.getValue()
                return r0
        }
    }

    /* compiled from: FontFamilyResolver.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceResult$Immutable;", "Landroidx/compose/ui/text/font/TypefaceResult;", "value", "", "cacheable", "", "(Ljava/lang/Object;Z)V", "getCacheable", "()Z", "getValue", "()Ljava/lang/Object;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Immutable implements androidx.compose.ui.text.font.TypefaceResult {
        public static final int $stable = 0;
        private final boolean cacheable;
        private final java.lang.Object value;

        static {
                return
        }

        public Immutable(java.lang.Object r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                r0.cacheable = r2
                return
        }

        public /* synthetic */ Immutable(java.lang.Object r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r3 = r3 & 2
                if (r3 == 0) goto L5
                r2 = 1
            L5:
                r0.<init>(r1, r2)
                return
        }

        @Override // androidx.compose.ui.text.font.TypefaceResult
        public boolean getCacheable() {
                r1 = this;
                boolean r0 = r1.cacheable
                return r0
        }

        @Override // androidx.compose.runtime.State
        public java.lang.Object getValue() {
                r1 = this;
                java.lang.Object r0 = r1.value
                return r0
        }
    }

    boolean getCacheable();
}
