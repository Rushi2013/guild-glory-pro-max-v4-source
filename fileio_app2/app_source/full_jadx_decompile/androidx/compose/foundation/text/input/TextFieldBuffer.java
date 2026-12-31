package androidx.compose.foundation.text.input;
/* compiled from: TextFieldBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001TB1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0014\u0010/\u001a\u00060\u0001j\u0002`\u00022\u0006\u00100\u001a\u000201H\u0016J\u0016\u0010/\u001a\u00060\u0001j\u0002`\u00022\b\u00102\u001a\u0004\u0018\u00010#H\u0016J&\u0010/\u001a\u00060\u0001j\u0002`\u00022\b\u00102\u001a\u0004\u0018\u00010#2\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001bH\u0016J\u0006\u00105\u001a\u00020#J\u000e\u00106\u001a\u0002012\u0006\u00107\u001a\u00020\u001bJ\b\u00108\u001a\u000209H\u0002J \u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001bH\u0002J\u000e\u0010>\u001a\u0002092\u0006\u00107\u001a\u00020\u001bJ\u000e\u0010?\u001a\u0002092\u0006\u00107\u001a\u00020\u001bJ\u001e\u0010@\u001a\u0002092\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b2\u0006\u00102\u001a\u00020#J9\u0010@\u001a\u0002092\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b2\u0006\u00102\u001a\u00020#2\b\b\u0002\u0010A\u001a\u00020\u001b2\b\b\u0002\u0010B\u001a\u00020\u001bH\u0000¢\u0006\u0002\bCJ \u0010D\u001a\u0002092\u0006\u00107\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020\u00182\u0006\u0010F\u001a\u00020\u0018H\u0002J\u001a\u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\bI\u0010,J\u0006\u0010J\u001a\u000209J\u0015\u0010K\u001a\u0002092\u0006\u0010L\u001a\u00020#H\u0000¢\u0006\u0002\bMJ\b\u0010N\u001a\u00020OH\u0016J(\u0010P\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u001f2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u001fH\u0000ø\u0001\u0000¢\u0006\u0004\bR\u0010SR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\u00020\u001f8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R*\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001f8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u001fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldBuffer;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "initialValue", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "initialChanges", "Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "originalValue", "offsetMappingCalculator", "Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/ChangeTracker;Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;)V", "backingChangeTracker", "buffer", "Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "changeTracker", "getChangeTracker", "()Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "changes", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "getChanges$annotations", "()V", "getChanges", "()Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "hasSelection", "", "()Z", "length", "", "getLength", "()I", "originalSelection", "Landroidx/compose/ui/text/TextRange;", "getOriginalSelection-d9O1mEE", "()J", "originalText", "", "getOriginalText", "()Ljava/lang/CharSequence;", "getOriginalValue$foundation_release", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "value", "selection", "getSelection-d9O1mEE", "setSelection-5zc-tL8", "(J)V", "selectionInChars", "J", "append", "char", "", "text", "start", "end", "asCharSequence", "charAt", "index", "clearChangeList", "", "onTextWillChange", "replaceStart", "replaceEnd", "newLength", "placeCursorAfterCharAt", "placeCursorBeforeCharAt", "replace", "textStart", "textEnd", "replace$foundation_release", "requireValidIndex", "startExclusive", "endExclusive", "requireValidRange", "range", "requireValidRange-5zc-tL8", "revertAllChanges", "setTextIfChanged", "newText", "setTextIfChanged$foundation_release", "toString", "", "toTextFieldCharSequence", "composition", "toTextFieldCharSequence-udt6zUU$foundation_release", "(JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "ChangeList", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldBuffer implements java.lang.Appendable {
    public static final int $stable = 8;
    private androidx.compose.foundation.text.input.internal.ChangeTracker backingChangeTracker;
    private final androidx.compose.foundation.text.input.internal.PartialGapBuffer buffer;
    private final androidx.compose.foundation.text.input.internal.OffsetMappingCalculator offsetMappingCalculator;
    private final androidx.compose.foundation.text.input.TextFieldCharSequence originalValue;
    private long selectionInChars;

    /* compiled from: TextFieldBuffer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "", "changeCount", "", "getChangeCount", "()I", "getOriginalRange", "Landroidx/compose/ui/text/TextRange;", "changeIndex", "getOriginalRange--jx7JFs", "(I)J", "getRange", "getRange--jx7JFs", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface ChangeList {
        int getChangeCount();

        /* renamed from: getOriginalRange--jx7JFs  reason: not valid java name */
        long mo1105getOriginalRangejx7JFs(int r1);

        /* renamed from: getRange--jx7JFs  reason: not valid java name */
        long mo1106getRangejx7JFs(int r1);
    }

    static {
            return
    }

    public TextFieldBuffer(androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.internal.ChangeTracker r2, androidx.compose.foundation.text.input.TextFieldCharSequence r3, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r4) {
            r0 = this;
            r0.<init>()
            r0.originalValue = r3
            r0.offsetMappingCalculator = r4
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r3 = new androidx.compose.foundation.text.input.internal.PartialGapBuffer
            r4 = r1
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r3.<init>(r4)
            r0.buffer = r3
            if (r2 == 0) goto L19
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = new androidx.compose.foundation.text.input.internal.ChangeTracker
            r3.<init>(r2)
            goto L1a
        L19:
            r3 = 0
        L1a:
            r0.backingChangeTracker = r3
            long r1 = r1.m1108getSelectiond9O1mEE()
            r0.selectionInChars = r1
            return
    }

    public /* synthetic */ TextFieldBuffer(androidx.compose.foundation.text.input.TextFieldCharSequence r2, androidx.compose.foundation.text.input.internal.ChangeTracker r3, androidx.compose.foundation.text.input.TextFieldCharSequence r4, androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            r4 = r2
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L10
            r5 = r0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    private final void clearChangeList() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r1.getChangeTracker()
            r0.clearChanges()
            return
    }

    private final androidx.compose.foundation.text.input.internal.ChangeTracker getChangeTracker() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r3.backingChangeTracker
            if (r0 != 0) goto Ld
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = new androidx.compose.foundation.text.input.internal.ChangeTracker
            r1 = 1
            r2 = 0
            r0.<init>(r2, r1, r2)
            r3.backingChangeTracker = r0
        Ld:
            return r0
    }

    public static /* synthetic */ void getChanges$annotations() {
            return
    }

    private final void onTextWillChange(int r4, int r5, int r6) {
            r3 = this;
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r3.getChangeTracker()
            r0.trackChange(r4, r5, r6)
            androidx.compose.foundation.text.input.internal.OffsetMappingCalculator r0 = r3.offsetMappingCalculator
            if (r0 == 0) goto Le
            r0.recordEditOperation(r4, r5, r6)
        Le:
            int r0 = java.lang.Math.min(r4, r5)
            int r4 = java.lang.Math.max(r4, r5)
            long r1 = r3.m1102getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            long r1 = r3.m1102getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            if (r1 >= r0) goto L29
            return
        L29:
            if (r5 > r0) goto L32
            if (r4 > r1) goto L32
            int r4 = r4 - r0
            int r6 = r6 - r4
            if (r5 != r1) goto L3e
            goto L3d
        L32:
            if (r5 <= r0) goto L39
            if (r1 >= r4) goto L39
            int r0 = r0 + r6
            r5 = r0
            goto L48
        L39:
            if (r5 < r4) goto L41
            int r4 = r4 - r0
            int r6 = r6 - r4
        L3d:
            int r5 = r5 + r6
        L3e:
            int r0 = r1 + r6
            goto L48
        L41:
            if (r0 >= r5) goto L48
            int r5 = r0 + r6
            int r4 = r4 - r0
            int r6 = r6 - r4
            goto L3e
        L48:
            long r4 = androidx.compose.ui.text.TextRangeKt.TextRange(r5, r0)
            r3.selectionInChars = r4
            return
    }

    public static /* synthetic */ void replace$foundation_release$default(androidx.compose.foundation.text.input.TextFieldBuffer r6, int r7, int r8, java.lang.CharSequence r9, int r10, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 8
            if (r13 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r10 = r12 & 16
            if (r10 == 0) goto Le
            int r11 = r9.length()
        Le:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.replace$foundation_release(r1, r2, r3, r4, r5)
            return
    }

    private final void requireValidIndex(int r3, boolean r4, boolean r5) {
            r2 = this;
            if (r4 == 0) goto L4
            r4 = 0
            goto L5
        L4:
            r4 = -1
        L5:
            if (r5 == 0) goto Lc
            int r5 = r2.getLength()
            goto L12
        Lc:
            int r5 = r2.getLength()
            int r5 = r5 + 1
        L12:
            if (r4 > r3) goto L17
            if (r3 >= r5) goto L17
            return
        L17:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " to be in ["
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = ", "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r5)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    /* renamed from: requireValidRange-5zc-tL8  reason: not valid java name */
    private final void m1099requireValidRange5zctL8(long r5) {
            r4 = this;
            r0 = 0
            int r1 = r4.getLength()
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            boolean r2 = androidx.compose.ui.text.TextRange.m5774contains5zctL8(r0, r5)
            if (r2 == 0) goto L10
            return
        L10:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected "
            r2.<init>(r3)
            java.lang.String r5 = androidx.compose.ui.text.TextRange.m5787toStringimpl(r5)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r6 = " to be in "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = androidx.compose.ui.text.TextRange.m5787toStringimpl(r0)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    /* renamed from: toTextFieldCharSequence-udt6zUU$foundation_release$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.input.TextFieldCharSequence m1100toTextFieldCharSequenceudt6zUU$foundation_release$default(androidx.compose.foundation.text.input.TextFieldBuffer r0, long r1, androidx.compose.ui.text.TextRange r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            long r1 = r0.m1102getSelectiond9O1mEE()
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto Ld
            r3 = 0
        Ld:
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.m1104toTextFieldCharSequenceudt6zUU$foundation_release(r1, r3)
            return r0
    }

    @Override // java.lang.Appendable
    public java.lang.Appendable append(char r12) {
            r11 = this;
            r0 = r11
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = (androidx.compose.foundation.text.input.TextFieldBuffer) r0
            int r0 = r11.getLength()
            int r1 = r11.getLength()
            r2 = 1
            r11.onTextWillChange(r0, r1, r2)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r3 = r11.buffer
            int r4 = r3.length()
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r11.buffer
            int r5 = r0.length()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r6 = r12
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.replace$default(r3, r4, r5, r6, r7, r8, r9, r10)
            r12 = r11
            java.lang.Appendable r12 = (java.lang.Appendable) r12
            return r12
    }

    @Override // java.lang.Appendable
    public java.lang.Appendable append(java.lang.CharSequence r12) {
            r11 = this;
            r0 = r11
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = (androidx.compose.foundation.text.input.TextFieldBuffer) r0
            if (r12 == 0) goto L29
            int r0 = r11.getLength()
            int r1 = r11.getLength()
            int r2 = r12.length()
            r11.onTextWillChange(r0, r1, r2)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r3 = r11.buffer
            int r4 = r3.length()
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r11.buffer
            int r5 = r0.length()
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            r6 = r12
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.replace$default(r3, r4, r5, r6, r7, r8, r9, r10)
        L29:
            r12 = r11
            java.lang.Appendable r12 = (java.lang.Appendable) r12
            return r12
    }

    @Override // java.lang.Appendable
    public java.lang.Appendable append(java.lang.CharSequence r12, int r13, int r14) {
            r11 = this;
            r0 = r11
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = (androidx.compose.foundation.text.input.TextFieldBuffer) r0
            if (r12 == 0) goto L2a
            int r0 = r11.getLength()
            int r1 = r11.getLength()
            int r2 = r14 - r13
            r11.onTextWillChange(r0, r1, r2)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r3 = r11.buffer
            int r4 = r3.length()
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r11.buffer
            int r5 = r0.length()
            java.lang.CharSequence r6 = r12.subSequence(r13, r14)
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.replace$default(r3, r4, r5, r6, r7, r8, r9, r10)
        L2a:
            r12 = r11
            java.lang.Appendable r12 = (java.lang.Appendable) r12
            return r12
    }

    public final java.lang.CharSequence asCharSequence() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.buffer
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            return r0
    }

    public final char charAt(int r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.buffer
            char r2 = r0.charAt(r2)
            return r2
    }

    public final androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList getChanges() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r1.getChangeTracker()
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r0 = (androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList) r0
            return r0
    }

    public final int getLength() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.buffer
            int r0 = r0.length()
            return r0
    }

    /* renamed from: getOriginalSelection-d9O1mEE  reason: not valid java name */
    public final long m1101getOriginalSelectiond9O1mEE() {
            r2 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r2.originalValue
            long r0 = r0.m1108getSelectiond9O1mEE()
            return r0
    }

    public final java.lang.CharSequence getOriginalText() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.originalValue
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    public final androidx.compose.foundation.text.input.TextFieldCharSequence getOriginalValue$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.originalValue
            return r0
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m1102getSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.selectionInChars
            return r0
    }

    public final boolean hasSelection() {
            r2 = this;
            long r0 = r2.m1102getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            r0 = r0 ^ 1
            return r0
    }

    public final void placeCursorAfterCharAt(int r3) {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.requireValidIndex(r3, r0, r1)
            int r3 = r3 + r1
            int r0 = r2.getLength()
            int r3 = kotlin.ranges.RangesKt.coerceAtMost(r3, r0)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r3)
            r2.selectionInChars = r0
            return
    }

    public final void placeCursorBeforeCharAt(int r3) {
            r2 = this;
            r0 = 1
            r1 = 0
            r2.requireValidIndex(r3, r0, r1)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r3)
            r2.selectionInChars = r0
            return
    }

    public final void replace(int r7, int r8, java.lang.CharSequence r9) {
            r6 = this;
            r4 = 0
            int r5 = r9.length()
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.replace$foundation_release(r1, r2, r3, r4, r5)
            return
    }

    public final void replace$foundation_release(int r8, int r9, java.lang.CharSequence r10, int r11, int r12) {
            r7 = this;
            if (r8 > r9) goto L37
            if (r11 > r12) goto L14
            int r0 = r12 - r11
            r7.onTextWillChange(r8, r9, r0)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r1 = r7.buffer
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.replace(r2, r3, r4, r5, r6)
            return
        L14:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Expected textStart="
            r8.<init>(r9)
            java.lang.StringBuilder r8 = r8.append(r11)
            java.lang.String r9 = " <= textEnd="
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r12)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L37:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Expected start="
            r10.<init>(r11)
            java.lang.StringBuilder r8 = r10.append(r8)
            java.lang.String r10 = " <= end="
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    public final void revertAllChanges() {
            r3 = this;
            int r0 = r3.getLength()
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r3.originalValue
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r3.replace(r2, r0, r1)
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.originalValue
            long r0 = r0.m1108getSelectiond9O1mEE()
            r3.m1103setSelection5zctL8(r0)
            r3.clearChangeList()
            return
    }

    /* renamed from: setSelection-5zc-tL8  reason: not valid java name */
    public final void m1103setSelection5zctL8(long r1) {
            r0 = this;
            r0.m1099requireValidRange5zctL8(r1)
            r0.selectionInChars = r1
            return
    }

    public final void setTextIfChanged$foundation_release(java.lang.CharSequence r14) {
            r13 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r13.buffer
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r1 = r0.length()
            int r2 = r14.length()
            int r3 = r0.length()
            r4 = 0
            if (r3 <= 0) goto L52
            int r3 = r14.length()
            if (r3 <= 0) goto L52
            r3 = r4
            r5 = r3
            r6 = r5
        L1c:
            r7 = 1
            if (r4 != 0) goto L2f
            char r8 = r0.charAt(r3)
            char r9 = r14.charAt(r5)
            if (r8 != r9) goto L2e
            int r3 = r3 + 1
            int r5 = r5 + 1
            goto L2f
        L2e:
            r4 = r7
        L2f:
            if (r6 != 0) goto L45
            int r8 = r1 + (-1)
            char r8 = r0.charAt(r8)
            int r9 = r2 + (-1)
            char r9 = r14.charAt(r9)
            if (r8 != r9) goto L44
            int r1 = r1 + (-1)
            int r2 = r2 + (-1)
            goto L45
        L44:
            r6 = r7
        L45:
            if (r3 >= r1) goto L4d
            if (r5 >= r2) goto L4d
            if (r4 == 0) goto L1c
            if (r6 == 0) goto L1c
        L4d:
            r9 = r1
            r12 = r2
            r8 = r3
            r11 = r5
            goto L56
        L52:
            r9 = r1
            r12 = r2
            r8 = r4
            r11 = r8
        L56:
            if (r8 < r9) goto L5b
            if (r11 < r12) goto L5b
            goto L60
        L5b:
            r7 = r13
            r10 = r14
            r7.replace$foundation_release(r8, r9, r10, r11, r12)
        L60:
            return
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.buffer
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: toTextFieldCharSequence-udt6zUU$foundation_release  reason: not valid java name */
    public final androidx.compose.foundation.text.input.TextFieldCharSequence m1104toTextFieldCharSequenceudt6zUU$foundation_release(long r10, androidx.compose.ui.text.TextRange r12) {
            r9 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r8 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r9.buffer
            java.lang.String r0 = r0.toString()
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r6 = 8
            r7 = 0
            r5 = 0
            r0 = r8
            r2 = r10
            r4 = r12
            r0.<init>(r1, r2, r4, r5, r6, r7)
            return r8
    }
}
