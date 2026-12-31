package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005B\u001f\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u001f\u001a\u00020\u001aH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010\fJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u001e\u0010\"\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u0019\u0010\t\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0014\u0010\fR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R,\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@@X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEvent;", "", "changes", "", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "(Ljava/util/List;)V", "internalPointerEvent", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "(Ljava/util/List;Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "buttons", "Landroidx/compose/ui/input/pointer/PointerButtons;", "getButtons-ry648PA", "()I", "I", "getChanges", "()Ljava/util/List;", "getInternalPointerEvent$ui_release", "()Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "keyboardModifiers", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "getKeyboardModifiers-k7X9c1A", "motionEvent", "Landroid/view/MotionEvent;", "getMotionEvent$ui_release", "()Landroid/view/MotionEvent;", "<set-?>", "Landroidx/compose/ui/input/pointer/PointerEventType;", "type", "getType-7fucELk", "setType-EhbLWgg$ui_release", "(I)V", "calculatePointerEventType", "calculatePointerEventType-7fucELk", "component1", "copy", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerEvent {
    public static final int $stable = 8;
    private final int buttons;
    private final java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> changes;
    private final androidx.compose.ui.input.pointer.InternalPointerEvent internalPointerEvent;
    private final int keyboardModifiers;
    private int type;

    static {
            return
    }

    public PointerEvent(java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public PointerEvent(java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r1, androidx.compose.ui.input.pointer.InternalPointerEvent r2) {
            r0 = this;
            r0.<init>()
            r0.changes = r1
            r0.internalPointerEvent = r2
            android.view.MotionEvent r1 = r0.getMotionEvent$ui_release()
            r2 = 0
            if (r1 == 0) goto L13
            int r1 = r1.getButtonState()
            goto L14
        L13:
            r1 = r2
        L14:
            int r1 = androidx.compose.ui.input.pointer.PointerButtons.m4979constructorimpl(r1)
            r0.buttons = r1
            android.view.MotionEvent r1 = r0.getMotionEvent$ui_release()
            if (r1 == 0) goto L24
            int r2 = r1.getMetaState()
        L24:
            int r1 = androidx.compose.ui.input.pointer.PointerKeyboardModifiers.m5109constructorimpl(r2)
            r0.keyboardModifiers = r1
            int r1 = r0.m4985calculatePointerEventType7fucELk()
            r0.type = r1
            return
    }

    /* renamed from: calculatePointerEventType-7fucELk  reason: not valid java name */
    private final int m4985calculatePointerEventType7fucELk() {
            r5 = this;
            android.view.MotionEvent r0 = r5.getMotionEvent$ui_release()
            if (r0 == 0) goto L46
            int r0 = r0.getActionMasked()
            if (r0 == 0) goto L3f
            r1 = 1
            if (r0 == r1) goto L38
            r1 = 2
            if (r0 == r1) goto L31
            switch(r0) {
                case 5: goto L3f;
                case 6: goto L38;
                case 7: goto L31;
                case 8: goto L2a;
                case 9: goto L23;
                case 10: goto L1c;
                default: goto L15;
            }
        L15:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5005getUnknown7fucELk()
            goto L45
        L1c:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5000getExit7fucELk()
            goto L45
        L23:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m4999getEnter7fucELk()
            goto L45
        L2a:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5004getScroll7fucELk()
            goto L45
        L31:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5001getMove7fucELk()
            goto L45
        L38:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5003getRelease7fucELk()
            goto L45
        L3f:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5002getPress7fucELk()
        L45:
            return r0
        L46:
            java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r5.changes
            int r1 = r0.size()
            r2 = 0
        L4d:
            if (r2 >= r1) goto L72
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            boolean r4 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r3)
            if (r4 == 0) goto L62
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5003getRelease7fucELk()
            return r0
        L62:
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r3)
            if (r3 == 0) goto L6f
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5002getPress7fucELk()
            return r0
        L6f:
            int r2 = r2 + 1
            goto L4d
        L72:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5001getMove7fucELk()
            return r0
    }

    public final java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> component1() {
            r1 = this;
            java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r1.changes
            return r0
    }

    public final androidx.compose.ui.input.pointer.PointerEvent copy(java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r32, android.view.MotionEvent r33) {
            r31 = this;
            r0 = r31
            r1 = r32
            r2 = r33
            if (r2 != 0) goto L10
            androidx.compose.ui.input.pointer.PointerEvent r2 = new androidx.compose.ui.input.pointer.PointerEvent
            r3 = 0
            r2.<init>(r1, r3)
            goto Lb4
        L10:
            android.view.MotionEvent r3 = r31.getMotionEvent$ui_release()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L23
            androidx.compose.ui.input.pointer.PointerEvent r2 = new androidx.compose.ui.input.pointer.PointerEvent
            androidx.compose.ui.input.pointer.InternalPointerEvent r3 = r0.internalPointerEvent
            r2.<init>(r1, r3)
            goto Lb4
        L23:
            androidx.collection.LongSparseArray r3 = new androidx.collection.LongSparseArray
            int r4 = r32.size()
            r3.<init>(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r32.size()
            r4.<init>(r5)
            int r5 = r32.size()
            r7 = 0
        L3a:
            if (r7 >= r5) goto L9e
            java.lang.Object r8 = r1.get(r7)
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            long r9 = r8.m5044getIdJ3iCeTQ()
            r3.put(r9, r8)
            r9 = r4
            java.util.Collection r9 = (java.util.Collection) r9
            androidx.compose.ui.input.pointer.PointerInputEventData r15 = new androidx.compose.ui.input.pointer.PointerInputEventData
            long r11 = r8.m5044getIdJ3iCeTQ()
            long r13 = r8.getUptimeMillis()
            long r16 = r8.m5046getPositionF1C5BW0()
            long r18 = r8.m5046getPositionF1C5BW0()
            boolean r20 = r8.getPressed()
            float r21 = r8.getPressure()
            int r22 = r8.m5049getTypeT8wyACA()
            androidx.compose.ui.input.pointer.InternalPointerEvent r10 = r0.internalPointerEvent
            r30 = r7
            if (r10 == 0) goto L7c
            long r6 = r8.m5044getIdJ3iCeTQ()
            boolean r6 = r10.m4975activeHoverEvent0FcD4WY(r6)
            r7 = 1
            if (r6 != r7) goto L7c
            goto L7d
        L7c:
            r7 = 0
        L7d:
            r28 = 1792(0x700, float:2.511E-42)
            r29 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r10 = r15
            r6 = r15
            r15 = r16
            r17 = r18
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r7
            r10.<init>(r11, r13, r15, r17, r19, r20, r21, r22, r23, r24, r26, r28, r29)
            r9.add(r6)
            int r7 = r30 + 1
            goto L3a
        L9e:
            androidx.compose.ui.input.pointer.PointerInputEvent r5 = new androidx.compose.ui.input.pointer.PointerInputEvent
            long r6 = r33.getEventTime()
            java.util.List r4 = (java.util.List) r4
            r5.<init>(r6, r4, r2)
            androidx.compose.ui.input.pointer.InternalPointerEvent r2 = new androidx.compose.ui.input.pointer.InternalPointerEvent
            r2.<init>(r3, r5)
            androidx.compose.ui.input.pointer.PointerEvent r3 = new androidx.compose.ui.input.pointer.PointerEvent
            r3.<init>(r1, r2)
            r2 = r3
        Lb4:
            return r2
    }

    /* renamed from: getButtons-ry648PA  reason: not valid java name */
    public final int m4986getButtonsry648PA() {
            r1 = this;
            int r0 = r1.buttons
            return r0
    }

    public final java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> getChanges() {
            r1 = this;
            java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r1.changes
            return r0
    }

    public final androidx.compose.ui.input.pointer.InternalPointerEvent getInternalPointerEvent$ui_release() {
            r1 = this;
            androidx.compose.ui.input.pointer.InternalPointerEvent r0 = r1.internalPointerEvent
            return r0
    }

    /* renamed from: getKeyboardModifiers-k7X9c1A  reason: not valid java name */
    public final int m4987getKeyboardModifiersk7X9c1A() {
            r1 = this;
            int r0 = r1.keyboardModifiers
            return r0
    }

    public final android.view.MotionEvent getMotionEvent$ui_release() {
            r1 = this;
            androidx.compose.ui.input.pointer.InternalPointerEvent r0 = r1.internalPointerEvent
            if (r0 == 0) goto L9
            android.view.MotionEvent r0 = r0.getMotionEvent()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    /* renamed from: getType-7fucELk  reason: not valid java name */
    public final int m4988getType7fucELk() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    /* renamed from: setType-EhbLWgg$ui_release  reason: not valid java name */
    public final void m4989setTypeEhbLWgg$ui_release(int r1) {
            r0 = this;
            r0.type = r1
            return
    }
}
