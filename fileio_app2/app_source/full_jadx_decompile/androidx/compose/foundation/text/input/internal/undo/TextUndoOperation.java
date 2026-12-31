package androidx.compose.foundation.text.input.internal.undo;
/* compiled from: TextUndoOperation.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\t\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "", "index", "", "preText", "", "postText", "preSelection", "Landroidx/compose/ui/text/TextRange;", "postSelection", "timeInMillis", "", "canMerge", "", "(ILjava/lang/String;Ljava/lang/String;JJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCanMerge", "()Z", "deletionType", "Landroidx/compose/foundation/text/input/internal/undo/TextDeleteType;", "getDeletionType", "()Landroidx/compose/foundation/text/input/internal/undo/TextDeleteType;", "getIndex", "()I", "getPostSelection-d9O1mEE", "()J", "J", "getPostText", "()Ljava/lang/String;", "getPreSelection-d9O1mEE", "getPreText", "textEditType", "Landroidx/compose/foundation/text/input/internal/undo/TextEditType;", "getTextEditType", "()Landroidx/compose/foundation/text/input/internal/undo/TextEditType;", "getTimeInMillis", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextUndoOperation {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation, java.lang.Object> Saver = null;
    private final boolean canMerge;
    private final int index;
    private final long postSelection;
    private final java.lang.String postText;
    private final long preSelection;
    private final java.lang.String preText;
    private final androidx.compose.foundation.text.input.internal.undo.TextEditType textEditType;
    private final long timeInMillis;

    /* compiled from: TextUndoOperation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation, java.lang.Object> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion r0 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Companion = r0
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion$Saver$1 r0 = new androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion$Saver$1
            r0.<init>()
            androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Saver = r0
            return
    }

    private TextUndoOperation(int r1, java.lang.String r2, java.lang.String r3, long r4, long r6, long r8, boolean r10) {
            r0 = this;
            r0.<init>()
            r0.index = r1
            r0.preText = r2
            r0.postText = r3
            r0.preSelection = r4
            r0.postSelection = r6
            r0.timeInMillis = r8
            r0.canMerge = r10
            r1 = r2
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L2c
            r1 = r3
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 == 0) goto L24
            goto L2c
        L24:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Either pre or post text must not be empty"
            r1.<init>(r2)
            throw r1
        L2c:
            r1 = r2
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L41
            r1 = r3
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L41
            androidx.compose.foundation.text.input.internal.undo.TextEditType r1 = androidx.compose.foundation.text.input.internal.undo.TextEditType.Insert
            goto L56
        L41:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r1 = r2.length()
            if (r1 <= 0) goto L54
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r1 = r3.length()
            if (r1 != 0) goto L54
            androidx.compose.foundation.text.input.internal.undo.TextEditType r1 = androidx.compose.foundation.text.input.internal.undo.TextEditType.Delete
            goto L56
        L54:
            androidx.compose.foundation.text.input.internal.undo.TextEditType r1 = androidx.compose.foundation.text.input.internal.undo.TextEditType.Replace
        L56:
            r0.textEditType = r1
            return
    }

    public /* synthetic */ TextUndoOperation(int r15, java.lang.String r16, java.lang.String r17, long r18, long r20, long r22, boolean r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
            r14 = this;
            r0 = r25 & 32
            if (r0 == 0) goto La
            long r0 = androidx.compose.foundation.text.UndoManager_jvmKt.timeNowMillis()
            r10 = r0
            goto Lc
        La:
            r10 = r22
        Lc:
            r0 = r25 & 64
            if (r0 == 0) goto L13
            r0 = 1
            r12 = r0
            goto L15
        L13:
            r12 = r24
        L15:
            r13 = 0
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r8 = r20
            r2.<init>(r3, r4, r5, r6, r8, r10, r12, r13)
            return
    }

    public /* synthetic */ TextUndoOperation(int r1, java.lang.String r2, java.lang.String r3, long r4, long r6, long r8, boolean r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r6, r8, r10)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation, java.lang.Object> r0 = androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Saver
            return r0
    }

    public final boolean getCanMerge() {
            r1 = this;
            boolean r0 = r1.canMerge
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.undo.TextDeleteType getDeletionType() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.undo.TextEditType r0 = r3.textEditType
            androidx.compose.foundation.text.input.internal.undo.TextEditType r1 = androidx.compose.foundation.text.input.internal.undo.TextEditType.Delete
            if (r0 == r1) goto L9
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.NotByUser
            return r0
        L9:
            long r0 = r3.postSelection
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 != 0) goto L14
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.NotByUser
            return r0
        L14:
            long r0 = r3.preSelection
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L30
            long r0 = r3.preSelection
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            long r1 = r3.postSelection
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            if (r0 <= r1) goto L2d
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Start
            goto L2f
        L2d:
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.End
        L2f:
            return r0
        L30:
            long r0 = r3.preSelection
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            long r1 = r3.postSelection
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            if (r0 != r1) goto L4b
            long r0 = r3.preSelection
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            int r1 = r3.index
            if (r0 != r1) goto L4b
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Inner
            return r0
        L4b:
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.NotByUser
            return r0
    }

    public final int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    /* renamed from: getPostSelection-d9O1mEE  reason: not valid java name */
    public final long m1285getPostSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.postSelection
            return r0
    }

    public final java.lang.String getPostText() {
            r1 = this;
            java.lang.String r0 = r1.postText
            return r0
    }

    /* renamed from: getPreSelection-d9O1mEE  reason: not valid java name */
    public final long m1286getPreSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.preSelection
            return r0
    }

    public final java.lang.String getPreText() {
            r1 = this;
            java.lang.String r0 = r1.preText
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.undo.TextEditType getTextEditType() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.undo.TextEditType r0 = r1.textEditType
            return r0
    }

    public final long getTimeInMillis() {
            r2 = this;
            long r0 = r2.timeInMillis
            return r0
    }
}
