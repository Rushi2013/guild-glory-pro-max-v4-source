package androidx.compose.foundation.text.selection;
/* compiled from: SelectionAdjustment.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bà\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "", "adjust", "Landroidx/compose/foundation/text/selection/Selection;", "layout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface SelectionAdjustment {
    public static final androidx.compose.foundation.text.selection.SelectionAdjustment.Companion Companion = null;

    /* compiled from: SelectionAdjustment.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment$Companion;", "", "()V", "Character", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "getCharacter", "()Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "CharacterWithWordAccelerate", "getCharacterWithWordAccelerate", "None", "getNone", "Paragraph", "getParagraph", "Word", "getWord", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.text.selection.SelectionAdjustment.Companion $$INSTANCE = null;
        private static final androidx.compose.foundation.text.selection.SelectionAdjustment Character = null;
        private static final androidx.compose.foundation.text.selection.SelectionAdjustment CharacterWithWordAccelerate = null;
        private static final androidx.compose.foundation.text.selection.SelectionAdjustment None = null;
        private static final androidx.compose.foundation.text.selection.SelectionAdjustment Paragraph = null;
        private static final androidx.compose.foundation.text.selection.SelectionAdjustment Word = null;

        public static /* synthetic */ androidx.compose.foundation.text.selection.Selection $r8$lambda$AWpmyDzIev2eUSauuOHmkBKPUBk(androidx.compose.foundation.text.selection.SelectionLayout r0) {
                androidx.compose.foundation.text.selection.Selection r0 = Word$lambda$2(r0)
                return r0
        }

        public static /* synthetic */ androidx.compose.foundation.text.selection.Selection $r8$lambda$Ox7P1yEWql18OM6F5c46eijWYEM(androidx.compose.foundation.text.selection.SelectionLayout r0) {
                androidx.compose.foundation.text.selection.Selection r0 = Paragraph$lambda$3(r0)
                return r0
        }

        public static /* synthetic */ androidx.compose.foundation.text.selection.Selection $r8$lambda$Ufk7ob1nuileJckTRSHYkxGsAzo(androidx.compose.foundation.text.selection.SelectionLayout r0) {
                androidx.compose.foundation.text.selection.Selection r0 = CharacterWithWordAccelerate$lambda$4(r0)
                return r0
        }

        public static /* synthetic */ androidx.compose.foundation.text.selection.Selection $r8$lambda$kXhnWLiofEAGpWtFpHqUcdmpuMo(androidx.compose.foundation.text.selection.SelectionLayout r0) {
                androidx.compose.foundation.text.selection.Selection r0 = None$lambda$0(r0)
                return r0
        }

        /* renamed from: $r8$lambda$p-Wpw4B2bzF0kcpUeT99oOWwRiE  reason: not valid java name */
        public static /* synthetic */ androidx.compose.foundation.text.selection.Selection m1335$r8$lambda$pWpw4B2bzF0kcpUeT99oOWwRiE(androidx.compose.foundation.text.selection.SelectionLayout r0) {
                androidx.compose.foundation.text.selection.Selection r0 = Character$lambda$1(r0)
                return r0
        }

        static {
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r0 = new androidx.compose.foundation.text.selection.SelectionAdjustment$Companion
                r0.<init>()
                androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.$$INSTANCE = r0
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0 r0 = new androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0
                r0.<init>()
                androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.None = r0
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda1
                r0.<init>()
                androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Character = r0
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda2 r0 = new androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda2
                r0.<init>()
                androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Word = r0
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda3 r0 = new androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda3
                r0.<init>()
                androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Paragraph = r0
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda4 r0 = new androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda4
                r0.<init>()
                androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.CharacterWithWordAccelerate = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        private static final androidx.compose.foundation.text.selection.Selection Character$lambda$1(androidx.compose.foundation.text.selection.SelectionLayout r1) {
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.None
                androidx.compose.foundation.text.selection.Selection r0 = r0.adjust(r1)
                androidx.compose.foundation.text.selection.Selection r1 = androidx.compose.foundation.text.selection.SelectionAdjustmentKt.ensureAtLeastOneChar(r0, r1)
                return r1
        }

        private static final androidx.compose.foundation.text.selection.Selection CharacterWithWordAccelerate$lambda$4(androidx.compose.foundation.text.selection.SelectionLayout r5) {
                androidx.compose.foundation.text.selection.Selection r0 = r5.getPreviousSelection()
                if (r0 != 0) goto Ld
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Word
                androidx.compose.foundation.text.selection.Selection r5 = r0.adjust(r5)
                return r5
            Ld:
                boolean r1 = r5.isStartHandle()
                if (r1 == 0) goto L26
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r0.getStart()
                androidx.compose.foundation.text.selection.SelectableInfo r2 = r5.getStartInfo()
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = androidx.compose.foundation.text.selection.SelectionAdjustmentKt.access$updateSelectionBoundary(r5, r2, r1)
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r0.getEnd()
                r4 = r3
                r3 = r2
                goto L37
            L26:
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r0.getEnd()
                androidx.compose.foundation.text.selection.SelectableInfo r2 = r5.getEndInfo()
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = androidx.compose.foundation.text.selection.SelectionAdjustmentKt.access$updateSelectionBoundary(r5, r2, r1)
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r0.getStart()
                r4 = r2
            L37:
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
                if (r1 == 0) goto L3e
                goto L65
            L3e:
                androidx.compose.foundation.text.selection.CrossStatus r0 = r5.getCrossStatus()
                androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
                if (r0 == r1) goto L5b
                androidx.compose.foundation.text.selection.CrossStatus r0 = r5.getCrossStatus()
                androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.COLLAPSED
                if (r0 != r1) goto L59
                int r0 = r3.getOffset()
                int r1 = r4.getOffset()
                if (r0 <= r1) goto L59
                goto L5b
            L59:
                r0 = 0
                goto L5c
            L5b:
                r0 = 1
            L5c:
                androidx.compose.foundation.text.selection.Selection r1 = new androidx.compose.foundation.text.selection.Selection
                r1.<init>(r3, r4, r0)
                androidx.compose.foundation.text.selection.Selection r0 = androidx.compose.foundation.text.selection.SelectionAdjustmentKt.ensureAtLeastOneChar(r1, r5)
            L65:
                return r0
        }

        private static final androidx.compose.foundation.text.selection.Selection None$lambda$0(androidx.compose.foundation.text.selection.SelectionLayout r4) {
                androidx.compose.foundation.text.selection.Selection r0 = new androidx.compose.foundation.text.selection.Selection
                androidx.compose.foundation.text.selection.SelectableInfo r1 = r4.getStartInfo()
                androidx.compose.foundation.text.selection.SelectableInfo r2 = r4.getStartInfo()
                int r2 = r2.getRawStartHandleOffset()
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r1.anchorForOffset(r2)
                androidx.compose.foundation.text.selection.SelectableInfo r2 = r4.getEndInfo()
                androidx.compose.foundation.text.selection.SelectableInfo r3 = r4.getEndInfo()
                int r3 = r3.getRawEndHandleOffset()
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r2.anchorForOffset(r3)
                androidx.compose.foundation.text.selection.CrossStatus r4 = r4.getCrossStatus()
                androidx.compose.foundation.text.selection.CrossStatus r3 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
                if (r4 != r3) goto L2c
                r4 = 1
                goto L2d
            L2c:
                r4 = 0
            L2d:
                r0.<init>(r1, r2, r4)
                return r0
        }

        private static final androidx.compose.foundation.text.selection.Selection Paragraph$lambda$3(androidx.compose.foundation.text.selection.SelectionLayout r1) {
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Paragraph$1$1 r0 = androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Paragraph$1$1.INSTANCE
                androidx.compose.foundation.text.selection.BoundaryFunction r0 = (androidx.compose.foundation.text.selection.BoundaryFunction) r0
                androidx.compose.foundation.text.selection.Selection r1 = androidx.compose.foundation.text.selection.SelectionAdjustmentKt.access$adjustToBoundaries(r1, r0)
                return r1
        }

        private static final androidx.compose.foundation.text.selection.Selection Word$lambda$2(androidx.compose.foundation.text.selection.SelectionLayout r1) {
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Word$1$1 r0 = androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Word$1$1.INSTANCE
                androidx.compose.foundation.text.selection.BoundaryFunction r0 = (androidx.compose.foundation.text.selection.BoundaryFunction) r0
                androidx.compose.foundation.text.selection.Selection r1 = androidx.compose.foundation.text.selection.SelectionAdjustmentKt.access$adjustToBoundaries(r1, r0)
                return r1
        }

        public final androidx.compose.foundation.text.selection.SelectionAdjustment getCharacter() {
                r1 = this;
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Character
                return r0
        }

        public final androidx.compose.foundation.text.selection.SelectionAdjustment getCharacterWithWordAccelerate() {
                r1 = this;
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.CharacterWithWordAccelerate
                return r0
        }

        public final androidx.compose.foundation.text.selection.SelectionAdjustment getNone() {
                r1 = this;
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.None
                return r0
        }

        public final androidx.compose.foundation.text.selection.SelectionAdjustment getParagraph() {
                r1 = this;
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Paragraph
                return r0
        }

        public final androidx.compose.foundation.text.selection.SelectionAdjustment getWord() {
                r1 = this;
                androidx.compose.foundation.text.selection.SelectionAdjustment r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.Word
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion.$$INSTANCE
            androidx.compose.foundation.text.selection.SelectionAdjustment.Companion = r0
            return
    }

    androidx.compose.foundation.text.selection.Selection adjust(androidx.compose.foundation.text.selection.SelectionLayout r1);
}
