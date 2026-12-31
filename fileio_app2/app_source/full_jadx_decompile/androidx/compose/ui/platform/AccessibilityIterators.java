package androidx.compose.ui.platform;
/* compiled from: AccessibilityIterators.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0005¢\u0006\u0002\u0010\u0002¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators;", "", "()V", "AbstractTextSegmentIterator", "CharacterTextSegmentIterator", "LineTextSegmentIterator", "PageTextSegmentIterator", "ParagraphTextSegmentIterator", "TextSegmentIterator", "WordTextSegmentIterator", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AccessibilityIterators {
    public static final int $stable = 0;

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "()V", "segment", "", "text", "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getRange", "start", "", "end", "initialize", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static abstract class AbstractTextSegmentIterator implements androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator {
        public static final int $stable = 8;
        private final int[] segment;
        protected java.lang.String text;

        static {
                return
        }

        public AbstractTextSegmentIterator() {
                r1 = this;
                r1.<init>()
                r0 = 2
                int[] r0 = new int[r0]
                r1.segment = r0
                return
        }

        protected final int[] getRange(int r3, int r4) {
                r2 = this;
                if (r3 < 0) goto L10
                if (r4 < 0) goto L10
                if (r3 != r4) goto L7
                goto L10
            L7:
                int[] r0 = r2.segment
                r1 = 0
                r0[r1] = r3
                r3 = 1
                r0[r3] = r4
                return r0
            L10:
                r3 = 0
                return r3
        }

        protected final java.lang.String getText() {
                r1 = this;
                java.lang.String r0 = r1.text
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "text"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = 0
                return r0
        }

        public void initialize(java.lang.String r1) {
                r0 = this;
                r0.setText(r1)
                return
        }

        protected final void setText(java.lang.String r1) {
                r0 = this;
                r0.text = r1
                return
        }
    }

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "locale", "Ljava/util/Locale;", "(Ljava/util/Locale;)V", "impl", "Ljava/text/BreakIterator;", "following", "", "current", "", "initialize", "", "text", "", "onLocaleChanged", "preceding", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static class CharacterTextSegmentIterator extends androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.Companion Companion = null;
        private static androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator instance;
        private java.text.BreakIterator impl;

        /* compiled from: AccessibilityIterators.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator$Companion;", "", "()V", "instance", "Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "getInstance", "locale", "Ljava/util/Locale;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator getInstance(java.util.Locale r3) {
                    r2 = this;
                    androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.access$getInstance$cp()
                    if (r0 != 0) goto Lf
                    androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator r0 = new androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator
                    r1 = 0
                    r0.<init>(r3, r1)
                    androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.access$setInstance$cp(r0)
                Lf:
                    androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator r3 = androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.access$getInstance$cp()
                    java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                    return r3
            }
        }

        static {
                androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator$Companion r0 = new androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.Companion = r0
                r0 = 8
                androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.$stable = r0
                return
        }

        private CharacterTextSegmentIterator(java.util.Locale r1) {
                r0 = this;
                r0.<init>()
                r0.onLocaleChanged(r1)
                return
        }

        public /* synthetic */ CharacterTextSegmentIterator(java.util.Locale r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public static final /* synthetic */ androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator access$getInstance$cp() {
                androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.instance
                return r0
        }

        public static final /* synthetic */ void access$setInstance$cp(androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator r0) {
                androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.instance = r0
                return
        }

        private final void onLocaleChanged(java.util.Locale r1) {
                r0 = this;
                java.text.BreakIterator r1 = java.text.BreakIterator.getCharacterInstance(r1)
                r0.impl = r1
                return
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] following(int r5) {
                r4 = this;
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r5 < r0) goto Lf
                return r1
            Lf:
                if (r5 >= 0) goto L12
                r5 = 0
            L12:
                java.text.BreakIterator r0 = r4.impl
                java.lang.String r2 = "impl"
                if (r0 != 0) goto L1c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L1c:
                boolean r0 = r0.isBoundary(r5)
                r3 = -1
                if (r0 != 0) goto L32
                java.text.BreakIterator r0 = r4.impl
                if (r0 != 0) goto L2b
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L2b:
                int r5 = r0.following(r5)
                if (r5 != r3) goto L12
                return r1
            L32:
                java.text.BreakIterator r0 = r4.impl
                if (r0 != 0) goto L3a
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L3a:
                int r0 = r0.following(r5)
                if (r0 != r3) goto L41
                return r1
            L41:
                int[] r5 = r4.getRange(r5, r0)
                return r5
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator
        public void initialize(java.lang.String r2) {
                r1 = this;
                super.initialize(r2)
                java.text.BreakIterator r0 = r1.impl
                if (r0 != 0) goto Ld
                java.lang.String r0 = "impl"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = 0
            Ld:
                r0.setText(r2)
                return
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] preceding(int r5) {
                r4 = this;
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r5 > 0) goto Lf
                return r1
            Lf:
                if (r5 <= r0) goto L12
                r5 = r0
            L12:
                java.text.BreakIterator r0 = r4.impl
                java.lang.String r2 = "impl"
                if (r0 != 0) goto L1c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L1c:
                boolean r0 = r0.isBoundary(r5)
                r3 = -1
                if (r0 != 0) goto L32
                java.text.BreakIterator r0 = r4.impl
                if (r0 != 0) goto L2b
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L2b:
                int r5 = r0.preceding(r5)
                if (r5 != r3) goto L12
                return r1
            L32:
                java.text.BreakIterator r0 = r4.impl
                if (r0 != 0) goto L3a
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L3a:
                int r0 = r0.preceding(r5)
                if (r0 != r3) goto L41
                return r1
            L41:
                int[] r5 = r4.getRange(r0, r5)
                return r5
        }
    }

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "()V", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "following", "", "current", "", "getLineEdgeIndex", "lineNumber", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "initialize", "", "text", "", "preceding", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class LineTextSegmentIterator extends androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.Companion Companion = null;
        private static final androidx.compose.ui.text.style.ResolvedTextDirection DirectionEnd = null;
        private static final androidx.compose.ui.text.style.ResolvedTextDirection DirectionStart = null;
        private static androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator lineInstance;
        private androidx.compose.ui.text.TextLayoutResult layoutResult;

        /* compiled from: AccessibilityIterators.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator$Companion;", "", "()V", "DirectionEnd", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "DirectionStart", "lineInstance", "Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "getInstance", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator getInstance() {
                    r2 = this;
                    androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.access$getLineInstance$cp()
                    if (r0 != 0) goto Lf
                    androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r0 = new androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator
                    r1 = 0
                    r0.<init>(r1)
                    androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.access$setLineInstance$cp(r0)
                Lf:
                    androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.access$getLineInstance$cp()
                    java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                    return r0
            }
        }

        static {
                androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator$Companion r0 = new androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.Companion = r0
                r0 = 8
                androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.$stable = r0
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
                androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionStart = r0
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
                androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionEnd = r0
                return
        }

        private LineTextSegmentIterator() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ LineTextSegmentIterator(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator access$getLineInstance$cp() {
                androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.lineInstance
                return r0
        }

        public static final /* synthetic */ void access$setLineInstance$cp(androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator r0) {
                androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.lineInstance = r0
                return
        }

        private final int getLineEdgeIndex(int r5, androidx.compose.ui.text.style.ResolvedTextDirection r6) {
                r4 = this;
                androidx.compose.ui.text.TextLayoutResult r0 = r4.layoutResult
                java.lang.String r1 = "layoutResult"
                r2 = 0
                if (r0 != 0) goto Lb
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r0 = r2
            Lb:
                int r0 = r0.getLineStart(r5)
                androidx.compose.ui.text.TextLayoutResult r3 = r4.layoutResult
                if (r3 != 0) goto L17
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r3 = r2
            L17:
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = r3.getParagraphDirection(r0)
                if (r6 == r0) goto L2b
                androidx.compose.ui.text.TextLayoutResult r6 = r4.layoutResult
                if (r6 != 0) goto L25
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                goto L26
            L25:
                r2 = r6
            L26:
                int r5 = r2.getLineStart(r5)
                goto L3b
            L2b:
                androidx.compose.ui.text.TextLayoutResult r6 = r4.layoutResult
                if (r6 != 0) goto L33
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r6 = r2
            L33:
                r0 = 0
                r1 = 2
                int r5 = androidx.compose.ui.text.TextLayoutResult.getLineEnd$default(r6, r5, r0, r1, r2)
                int r5 = r5 + (-1)
            L3b:
                return r5
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] following(int r5) {
                r4 = this;
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                if (r5 < r0) goto L17
                return r1
            L17:
                java.lang.String r0 = "layoutResult"
                if (r5 >= 0) goto L29
                androidx.compose.ui.text.TextLayoutResult r5 = r4.layoutResult
                if (r5 != 0) goto L23
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r5 = r1
            L23:
                r2 = 0
                int r5 = r5.getLineForOffset(r2)
                goto L41
            L29:
                androidx.compose.ui.text.TextLayoutResult r2 = r4.layoutResult
                if (r2 != 0) goto L31
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r2 = r1
            L31:
                int r2 = r2.getLineForOffset(r5)
                androidx.compose.ui.text.style.ResolvedTextDirection r3 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionStart
                int r3 = r4.getLineEdgeIndex(r2, r3)
                if (r3 != r5) goto L3f
                r5 = r2
                goto L41
            L3f:
                int r5 = r2 + 1
            L41:
                androidx.compose.ui.text.TextLayoutResult r2 = r4.layoutResult
                if (r2 != 0) goto L49
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r2 = r1
            L49:
                int r0 = r2.getLineCount()
                if (r5 < r0) goto L50
                return r1
            L50:
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionStart
                int r0 = r4.getLineEdgeIndex(r5, r0)
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionEnd
                int r5 = r4.getLineEdgeIndex(r5, r1)
                int r5 = r5 + 1
                int[] r5 = r4.getRange(r0, r5)
                return r5
        }

        public final void initialize(java.lang.String r1, androidx.compose.ui.text.TextLayoutResult r2) {
                r0 = this;
                r0.setText(r1)
                r0.layoutResult = r2
                return
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] preceding(int r4) {
                r3 = this;
                java.lang.String r0 = r3.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r4 > 0) goto Lf
                return r1
            Lf:
                java.lang.String r0 = r3.getText()
                int r0 = r0.length()
                java.lang.String r2 = "layoutResult"
                if (r4 <= r0) goto L30
                androidx.compose.ui.text.TextLayoutResult r4 = r3.layoutResult
                if (r4 != 0) goto L23
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r4 = r1
            L23:
                java.lang.String r0 = r3.getText()
                int r0 = r0.length()
                int r4 = r4.getLineForOffset(r0)
                goto L4a
            L30:
                androidx.compose.ui.text.TextLayoutResult r0 = r3.layoutResult
                if (r0 != 0) goto L38
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L38:
                int r0 = r0.getLineForOffset(r4)
                androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionEnd
                int r2 = r3.getLineEdgeIndex(r0, r2)
                int r2 = r2 + 1
                if (r2 != r4) goto L48
                r4 = r0
                goto L4a
            L48:
                int r4 = r0 + (-1)
            L4a:
                if (r4 >= 0) goto L4d
                return r1
            L4d:
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionStart
                int r0 = r3.getLineEdgeIndex(r4, r0)
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.DirectionEnd
                int r4 = r3.getLineEdgeIndex(r4, r1)
                int r4 = r4 + 1
                int[] r4 = r3.getRange(r0, r4)
                return r4
        }
    }

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "()V", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "tempRect", "Landroid/graphics/Rect;", "following", "", "current", "", "getLineEdgeIndex", "lineNumber", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "initialize", "", "text", "", "preceding", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PageTextSegmentIterator extends androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.Companion Companion = null;
        private static final androidx.compose.ui.text.style.ResolvedTextDirection DirectionEnd = null;
        private static final androidx.compose.ui.text.style.ResolvedTextDirection DirectionStart = null;
        private static androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator pageInstance;
        private androidx.compose.ui.text.TextLayoutResult layoutResult;
        private androidx.compose.ui.semantics.SemanticsNode node;
        private android.graphics.Rect tempRect;

        /* compiled from: AccessibilityIterators.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator$Companion;", "", "()V", "DirectionEnd", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "DirectionStart", "pageInstance", "Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "getInstance", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator getInstance() {
                    r2 = this;
                    androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.access$getPageInstance$cp()
                    if (r0 != 0) goto Lf
                    androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r0 = new androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator
                    r1 = 0
                    r0.<init>(r1)
                    androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.access$setPageInstance$cp(r0)
                Lf:
                    androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.access$getPageInstance$cp()
                    java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                    return r0
            }
        }

        static {
                androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator$Companion r0 = new androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.Companion = r0
                r0 = 8
                androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.$stable = r0
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
                androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.DirectionStart = r0
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
                androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.DirectionEnd = r0
                return
        }

        private PageTextSegmentIterator() {
                r1 = this;
                r1.<init>()
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.tempRect = r0
                return
        }

        public /* synthetic */ PageTextSegmentIterator(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator access$getPageInstance$cp() {
                androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.pageInstance
                return r0
        }

        public static final /* synthetic */ void access$setPageInstance$cp(androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator r0) {
                androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.pageInstance = r0
                return
        }

        private final int getLineEdgeIndex(int r5, androidx.compose.ui.text.style.ResolvedTextDirection r6) {
                r4 = this;
                androidx.compose.ui.text.TextLayoutResult r0 = r4.layoutResult
                java.lang.String r1 = "layoutResult"
                r2 = 0
                if (r0 != 0) goto Lb
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r0 = r2
            Lb:
                int r0 = r0.getLineStart(r5)
                androidx.compose.ui.text.TextLayoutResult r3 = r4.layoutResult
                if (r3 != 0) goto L17
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r3 = r2
            L17:
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = r3.getParagraphDirection(r0)
                if (r6 == r0) goto L2b
                androidx.compose.ui.text.TextLayoutResult r6 = r4.layoutResult
                if (r6 != 0) goto L25
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                goto L26
            L25:
                r2 = r6
            L26:
                int r5 = r2.getLineStart(r5)
                goto L3b
            L2b:
                androidx.compose.ui.text.TextLayoutResult r6 = r4.layoutResult
                if (r6 != 0) goto L33
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r6 = r2
            L33:
                r0 = 0
                r1 = 2
                int r5 = androidx.compose.ui.text.TextLayoutResult.getLineEnd$default(r6, r5, r0, r1, r2)
                int r5 = r5 + (-1)
            L3b:
                return r5
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] following(int r6) {
                r5 = this;
                java.lang.String r0 = r5.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                java.lang.String r0 = r5.getText()
                int r0 = r0.length()
                if (r6 < r0) goto L17
                return r1
            L17:
                androidx.compose.ui.semantics.SemanticsNode r0 = r5.node     // Catch: java.lang.IllegalStateException -> L96
                if (r0 != 0) goto L21
                java.lang.String r0 = "node"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.IllegalStateException -> L96
                r0 = r1
            L21:
                androidx.compose.ui.geometry.Rect r0 = r0.getBoundsInRoot()     // Catch: java.lang.IllegalStateException -> L96
                float r0 = r0.getHeight()     // Catch: java.lang.IllegalStateException -> L96
                int r0 = java.lang.Math.round(r0)     // Catch: java.lang.IllegalStateException -> L96
                r2 = 0
                int r6 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r6)
                androidx.compose.ui.text.TextLayoutResult r2 = r5.layoutResult
                java.lang.String r3 = "layoutResult"
                if (r2 != 0) goto L3c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r2 = r1
            L3c:
                int r2 = r2.getLineForOffset(r6)
                androidx.compose.ui.text.TextLayoutResult r4 = r5.layoutResult
                if (r4 != 0) goto L48
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r4 = r1
            L48:
                float r2 = r4.getLineTop(r2)
                float r0 = (float) r0
                float r2 = r2 + r0
                androidx.compose.ui.text.TextLayoutResult r0 = r5.layoutResult
                if (r0 != 0) goto L56
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r0 = r1
            L56:
                androidx.compose.ui.text.TextLayoutResult r4 = r5.layoutResult
                if (r4 != 0) goto L5e
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r4 = r1
            L5e:
                int r4 = r4.getLineCount()
                int r4 = r4 + (-1)
                float r0 = r0.getLineTop(r4)
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 >= 0) goto L7a
                androidx.compose.ui.text.TextLayoutResult r0 = r5.layoutResult
                if (r0 != 0) goto L74
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                goto L75
            L74:
                r1 = r0
            L75:
                int r0 = r1.getLineForVerticalPosition(r2)
                goto L87
            L7a:
                androidx.compose.ui.text.TextLayoutResult r0 = r5.layoutResult
                if (r0 != 0) goto L82
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                goto L83
            L82:
                r1 = r0
            L83:
                int r0 = r1.getLineCount()
            L87:
                int r0 = r0 + (-1)
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.DirectionEnd
                int r0 = r5.getLineEdgeIndex(r0, r1)
                int r0 = r0 + 1
                int[] r6 = r5.getRange(r6, r0)
                return r6
            L96:
                return r1
        }

        public final void initialize(java.lang.String r1, androidx.compose.ui.text.TextLayoutResult r2, androidx.compose.ui.semantics.SemanticsNode r3) {
                r0 = this;
                r0.setText(r1)
                r0.layoutResult = r2
                r0.node = r3
                return
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] preceding(int r6) {
                r5 = this;
                java.lang.String r0 = r5.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r6 > 0) goto Lf
                return r1
            Lf:
                androidx.compose.ui.semantics.SemanticsNode r0 = r5.node     // Catch: java.lang.IllegalStateException -> L7a
                if (r0 != 0) goto L19
                java.lang.String r0 = "node"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.IllegalStateException -> L7a
                r0 = r1
            L19:
                androidx.compose.ui.geometry.Rect r0 = r0.getBoundsInRoot()     // Catch: java.lang.IllegalStateException -> L7a
                float r0 = r0.getHeight()     // Catch: java.lang.IllegalStateException -> L7a
                int r0 = java.lang.Math.round(r0)     // Catch: java.lang.IllegalStateException -> L7a
                java.lang.String r2 = r5.getText()
                int r2 = r2.length()
                int r6 = kotlin.ranges.RangesKt.coerceAtMost(r2, r6)
                androidx.compose.ui.text.TextLayoutResult r2 = r5.layoutResult
                java.lang.String r3 = "layoutResult"
                if (r2 != 0) goto L3b
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r2 = r1
            L3b:
                int r2 = r2.getLineForOffset(r6)
                androidx.compose.ui.text.TextLayoutResult r4 = r5.layoutResult
                if (r4 != 0) goto L47
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r4 = r1
            L47:
                float r4 = r4.getLineTop(r2)
                float r0 = (float) r0
                float r4 = r4 - r0
                r0 = 0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 <= 0) goto L60
                androidx.compose.ui.text.TextLayoutResult r0 = r5.layoutResult
                if (r0 != 0) goto L5a
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                goto L5b
            L5a:
                r1 = r0
            L5b:
                int r0 = r1.getLineForVerticalPosition(r4)
                goto L61
            L60:
                r0 = 0
            L61:
                java.lang.String r1 = r5.getText()
                int r1 = r1.length()
                if (r6 != r1) goto L6f
                if (r0 >= r2) goto L6f
                int r0 = r0 + 1
            L6f:
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.DirectionStart
                int r0 = r5.getLineEdgeIndex(r0, r1)
                int[] r6 = r5.getRange(r0, r6)
                return r6
            L7a:
                return r1
        }
    }

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "()V", "following", "", "current", "", "isEndBoundary", "", "index", "isStartBoundary", "preceding", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ParagraphTextSegmentIterator extends androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.Companion Companion = null;
        private static androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator instance;

        /* compiled from: AccessibilityIterators.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator$Companion;", "", "()V", "instance", "Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "getInstance", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator getInstance() {
                    r2 = this;
                    androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.access$getInstance$cp()
                    if (r0 != 0) goto Lf
                    androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator r0 = new androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator
                    r1 = 0
                    r0.<init>(r1)
                    androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.access$setInstance$cp(r0)
                Lf:
                    androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.access$getInstance$cp()
                    java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                    return r0
            }
        }

        static {
                androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator$Companion r0 = new androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.Companion = r0
                return
        }

        private ParagraphTextSegmentIterator() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ ParagraphTextSegmentIterator(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator access$getInstance$cp() {
                androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.instance
                return r0
        }

        public static final /* synthetic */ void access$setInstance$cp(androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator r0) {
                androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.instance = r0
                return
        }

        private final boolean isEndBoundary(int r3) {
                r2 = this;
                if (r3 <= 0) goto L26
                java.lang.String r0 = r2.getText()
                int r1 = r3 + (-1)
                char r0 = r0.charAt(r1)
                r1 = 10
                if (r0 == r1) goto L26
                java.lang.String r0 = r2.getText()
                int r0 = r0.length()
                if (r3 == r0) goto L24
                java.lang.String r0 = r2.getText()
                char r3 = r0.charAt(r3)
                if (r3 != r1) goto L26
            L24:
                r3 = 1
                goto L27
            L26:
                r3 = 0
            L27:
                return r3
        }

        private final boolean isStartBoundary(int r4) {
                r3 = this;
                java.lang.String r0 = r3.getText()
                char r0 = r0.charAt(r4)
                r1 = 10
                if (r0 == r1) goto L1b
                r0 = 1
                if (r4 == 0) goto L1c
                java.lang.String r2 = r3.getText()
                int r4 = r4 - r0
                char r4 = r2.charAt(r4)
                if (r4 != r1) goto L1b
                goto L1c
            L1b:
                r0 = 0
            L1c:
                return r0
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] following(int r5) {
                r4 = this;
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r5 < r0) goto Lf
                return r1
            Lf:
                if (r5 >= 0) goto L12
                r5 = 0
            L12:
                if (r5 >= r0) goto L29
                java.lang.String r2 = r4.getText()
                char r2 = r2.charAt(r5)
                r3 = 10
                if (r2 != r3) goto L29
                boolean r2 = r4.isStartBoundary(r5)
                if (r2 != 0) goto L29
                int r5 = r5 + 1
                goto L12
            L29:
                if (r5 < r0) goto L2c
                return r1
            L2c:
                int r1 = r5 + 1
            L2e:
                if (r1 >= r0) goto L39
                boolean r2 = r4.isEndBoundary(r1)
                if (r2 != 0) goto L39
                int r1 = r1 + 1
                goto L2e
            L39:
                int[] r5 = r4.getRange(r5, r1)
                return r5
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] preceding(int r4) {
                r3 = this;
                java.lang.String r0 = r3.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r4 > 0) goto Lf
                return r1
            Lf:
                if (r4 <= r0) goto L12
                r4 = r0
            L12:
                if (r4 <= 0) goto L2b
                java.lang.String r0 = r3.getText()
                int r2 = r4 + (-1)
                char r0 = r0.charAt(r2)
                r2 = 10
                if (r0 != r2) goto L2b
                boolean r0 = r3.isEndBoundary(r4)
                if (r0 != 0) goto L2b
                int r4 = r4 + (-1)
                goto L12
            L2b:
                if (r4 > 0) goto L2e
                return r1
            L2e:
                int r0 = r4 + (-1)
            L30:
                if (r0 <= 0) goto L3b
                boolean r1 = r3.isStartBoundary(r0)
                if (r1 != 0) goto L3b
                int r0 = r0 + (-1)
                goto L30
            L3b:
                int[] r4 = r3.getRange(r0, r4)
                return r4
        }
    }

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "", "following", "", "current", "", "preceding", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface TextSegmentIterator {
        int[] following(int r1);

        int[] preceding(int r1);
    }

    /* compiled from: AccessibilityIterators.android.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "locale", "Ljava/util/Locale;", "(Ljava/util/Locale;)V", "impl", "Ljava/text/BreakIterator;", "following", "", "current", "", "initialize", "", "text", "", "isEndBoundary", "", "index", "isLetterOrDigit", "isStartBoundary", "onLocaleChanged", "preceding", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WordTextSegmentIterator extends androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.Companion Companion = null;
        private static androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator instance;
        private java.text.BreakIterator impl;

        /* compiled from: AccessibilityIterators.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator$Companion;", "", "()V", "instance", "Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "getInstance", "locale", "Ljava/util/Locale;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator getInstance(java.util.Locale r3) {
                    r2 = this;
                    androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.access$getInstance$cp()
                    if (r0 != 0) goto Lf
                    androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator r0 = new androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator
                    r1 = 0
                    r0.<init>(r3, r1)
                    androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.access$setInstance$cp(r0)
                Lf:
                    androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator r3 = androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.access$getInstance$cp()
                    java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                    return r3
            }
        }

        static {
                androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator$Companion r0 = new androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.Companion = r0
                r0 = 8
                androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.$stable = r0
                return
        }

        private WordTextSegmentIterator(java.util.Locale r1) {
                r0 = this;
                r0.<init>()
                r0.onLocaleChanged(r1)
                return
        }

        public /* synthetic */ WordTextSegmentIterator(java.util.Locale r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public static final /* synthetic */ androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator access$getInstance$cp() {
                androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator r0 = androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.instance
                return r0
        }

        public static final /* synthetic */ void access$setInstance$cp(androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator r0) {
                androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.instance = r0
                return
        }

        private final boolean isEndBoundary(int r2) {
                r1 = this;
                if (r2 <= 0) goto L1c
                int r0 = r2 + (-1)
                boolean r0 = r1.isLetterOrDigit(r0)
                if (r0 == 0) goto L1c
                java.lang.String r0 = r1.getText()
                int r0 = r0.length()
                if (r2 == r0) goto L1a
                boolean r2 = r1.isLetterOrDigit(r2)
                if (r2 != 0) goto L1c
            L1a:
                r2 = 1
                goto L1d
            L1c:
                r2 = 0
            L1d:
                return r2
        }

        private final boolean isLetterOrDigit(int r2) {
                r1 = this;
                if (r2 < 0) goto L19
                java.lang.String r0 = r1.getText()
                int r0 = r0.length()
                if (r2 >= r0) goto L19
                java.lang.String r0 = r1.getText()
                int r2 = r0.codePointAt(r2)
                boolean r2 = java.lang.Character.isLetterOrDigit(r2)
                return r2
            L19:
                r2 = 0
                return r2
        }

        private final boolean isStartBoundary(int r2) {
                r1 = this;
                boolean r0 = r1.isLetterOrDigit(r2)
                if (r0 == 0) goto L11
                r0 = 1
                if (r2 == 0) goto L12
                int r2 = r2 - r0
                boolean r2 = r1.isLetterOrDigit(r2)
                if (r2 != 0) goto L11
                goto L12
            L11:
                r0 = 0
            L12:
                return r0
        }

        private final void onLocaleChanged(java.util.Locale r1) {
                r0 = this;
                java.text.BreakIterator r1 = java.text.BreakIterator.getWordInstance(r1)
                r0.impl = r1
                return
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] following(int r5) {
                r4 = this;
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                if (r5 < r0) goto L17
                return r1
            L17:
                if (r5 >= 0) goto L1a
                r5 = 0
            L1a:
                boolean r0 = r4.isLetterOrDigit(r5)
                java.lang.String r2 = "impl"
                r3 = -1
                if (r0 != 0) goto L38
                boolean r0 = r4.isStartBoundary(r5)
                if (r0 != 0) goto L38
                java.text.BreakIterator r0 = r4.impl
                if (r0 != 0) goto L31
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L31:
                int r5 = r0.following(r5)
                if (r5 != r3) goto L1a
                return r1
            L38:
                java.text.BreakIterator r0 = r4.impl
                if (r0 != 0) goto L40
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L40:
                int r0 = r0.following(r5)
                if (r0 == r3) goto L52
                boolean r2 = r4.isEndBoundary(r0)
                if (r2 != 0) goto L4d
                goto L52
            L4d:
                int[] r5 = r4.getRange(r5, r0)
                return r5
            L52:
                return r1
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator
        public void initialize(java.lang.String r2) {
                r1 = this;
                super.initialize(r2)
                java.text.BreakIterator r0 = r1.impl
                if (r0 != 0) goto Ld
                java.lang.String r0 = "impl"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = 0
            Ld:
                r0.setText(r2)
                return
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public int[] preceding(int r5) {
                r4 = this;
                java.lang.String r0 = r4.getText()
                int r0 = r0.length()
                r1 = 0
                if (r0 > 0) goto Lc
                return r1
            Lc:
                if (r5 > 0) goto Lf
                return r1
            Lf:
                if (r5 <= r0) goto L12
                r5 = r0
            L12:
                java.lang.String r0 = "impl"
                r2 = -1
                if (r5 <= 0) goto L34
                int r3 = r5 + (-1)
                boolean r3 = r4.isLetterOrDigit(r3)
                if (r3 != 0) goto L34
                boolean r3 = r4.isEndBoundary(r5)
                if (r3 != 0) goto L34
                java.text.BreakIterator r3 = r4.impl
                if (r3 != 0) goto L2d
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r3 = r1
            L2d:
                int r5 = r3.preceding(r5)
                if (r5 != r2) goto L12
                return r1
            L34:
                java.text.BreakIterator r3 = r4.impl
                if (r3 != 0) goto L3c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r3 = r1
            L3c:
                int r0 = r3.preceding(r5)
                if (r0 == r2) goto L4e
                boolean r2 = r4.isStartBoundary(r0)
                if (r2 != 0) goto L49
                goto L4e
            L49:
                int[] r5 = r4.getRange(r0, r5)
                return r5
            L4e:
                return r1
        }
    }

    static {
            return
    }

    public AccessibilityIterators() {
            r0 = this;
            r0.<init>()
            return
    }
}
