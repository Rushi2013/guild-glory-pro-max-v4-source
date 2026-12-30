package y;
/* renamed from: y.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class inputmethod.InputConnectionC0973A implements android.view.inputmethod.InputConnection {

    /* renamed from: a  reason: collision with root package name */
    public final s.C0887o f7902a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f7903b;

    /* renamed from: c  reason: collision with root package name */
    public final w.Q f7904c;

    /* renamed from: d  reason: collision with root package name */
    public final A.b0 f7905d;

    /* renamed from: e  reason: collision with root package name */
    public final r0.W0 f7906e;

    /* renamed from: f  reason: collision with root package name */
    public int f7907f;

    /* renamed from: g  reason: collision with root package name */
    public F0.y f7908g;

    /* renamed from: h  reason: collision with root package name */
    public int f7909h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7910i;

    /* renamed from: j  reason: collision with root package name */
    public final java.util.ArrayList f7911j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f7912k;

    public inputmethod.InputConnectionC0973A(F0.y r1, s.C0887o r2, boolean r3, w.Q r4, A.b0 r5, r0.W0 r6) {
            r0 = this;
            r0.<init>()
            r0.f7902a = r2
            r0.f7903b = r3
            r0.f7904c = r4
            r0.f7905d = r5
            r0.f7906e = r6
            r0.f7908g = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f7911j = r1
            r1 = 1
            r0.f7912k = r1
            return
    }

    public final void a(F0.i r2) {
            r1 = this;
            int r0 = r1.f7907f
            int r0 = r0 + 1
            r1.f7907f = r0
            java.util.ArrayList r0 = r1.f7911j     // Catch: java.lang.Throwable -> Lf
            r0.add(r2)     // Catch: java.lang.Throwable -> Lf
            r1.b()
            return
        Lf:
            r2 = move-exception
            r1.b()
            throw r2
    }

    public final boolean b() {
            r3 = this;
            int r0 = r3.f7907f
            int r0 = r0 + (-1)
            r3.f7907f = r0
            if (r0 != 0) goto L22
            java.util.ArrayList r0 = r3.f7911j
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L22
            java.util.ArrayList r1 = s1.l.e0(r0)
            s.o r2 = r3.f7902a
            java.lang.Object r2 = r2.f7114a
            y.y r2 = (y.y) r2
            D1.j r2 = r2.f7979c
            r2.invoke(r1)
            r0.clear()
        L22:
            int r0 = r3.f7907f
            if (r0 <= 0) goto L28
            r0 = 1
            goto L29
        L28:
            r0 = 0
        L29:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
            r2 = this;
            boolean r0 = r2.f7912k
            if (r0 == 0) goto Lb
            int r0 = r2.f7907f
            r1 = 1
            int r0 = r0 + r1
            r2.f7907f = r0
            return r1
        Lb:
            return r0
    }

    public final void c(int r3) {
            r2 = this;
            android.view.KeyEvent r0 = new android.view.KeyEvent
            r1 = 0
            r0.<init>(r1, r3)
            r2.sendKeyEvent(r0)
            android.view.KeyEvent r0 = new android.view.KeyEvent
            r1 = 1
            r0.<init>(r1, r3)
            r2.sendKeyEvent(r0)
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r1) {
            r0 = this;
            boolean r1 = r0.f7912k
            if (r1 == 0) goto L5
            r1 = 0
        L5:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
            r5 = this;
            java.util.ArrayList r0 = r5.f7911j
            r0.clear()
            r0 = 0
            r5.f7907f = r0
            r5.f7912k = r0
            s.o r1 = r5.f7902a
            java.lang.Object r1 = r1.f7114a
            y.y r1 = (y.y) r1
            java.util.ArrayList r2 = r1.f7986j
            int r2 = r2.size()
        L16:
            if (r0 >= r2) goto L31
            java.util.ArrayList r3 = r1.f7986j
            java.lang.Object r4 = r3.get(r0)
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            boolean r4 = D1.i.a(r4, r5)
            if (r4 == 0) goto L2e
            r3.remove(r0)
            goto L31
        L2e:
            int r0 = r0 + 1
            goto L16
        L31:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(android.view.inputmethod.CompletionInfo r1) {
            r0 = this;
            boolean r1 = r0.f7912k
            if (r1 == 0) goto L5
            r1 = 0
        L5:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            boolean r1 = r0.f7912k
            if (r1 == 0) goto L5
            r1 = 0
        L5:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            boolean r1 = r0.f7912k
            if (r1 == 0) goto L6
            boolean r1 = r0.f7903b
        L6:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.f7912k
            if (r0 == 0) goto L10
            F0.a r1 = new F0.a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.<init>(r3, r4)
            r2.a(r1)
        L10:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f7912k
            if (r0 == 0) goto Le
            F0.g r0 = new F0.g
            r0.<init>(r2, r3)
            r1.a(r0)
            r2 = 1
            return r2
        Le:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f7912k
            if (r0 == 0) goto Le
            F0.h r0 = new F0.h
            r0.<init>(r2, r3)
            r1.a(r0)
            r2 = 1
            return r2
        Le:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
            r1 = this;
            boolean r0 = r1.b()
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
            r1 = this;
            boolean r0 = r1.f7912k
            if (r0 == 0) goto Ld
            F0.k r0 = new F0.k
            r0.<init>()
            r1.a(r0)
            r0 = 1
        Ld:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r5) {
            r4 = this;
            F0.y r0 = r4.f7908g
            z0.f r1 = r0.f1289a
            java.lang.String r1 = r1.f8132a
            long r2 = r0.f1290b
            int r0 = z0.C1002F.e(r2)
            int r5 = android.text.TextUtils.getCapsMode(r1, r0, r5)
            return r5
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r3, int r4) {
            r2 = this;
            r0 = 1
            r4 = r4 & r0
            r1 = 0
            if (r4 == 0) goto L6
            goto L7
        L6:
            r0 = r1
        L7:
            r2.f7910i = r0
            if (r0 == 0) goto L11
            if (r3 == 0) goto Lf
            int r1 = r3.token
        Lf:
            r2.f7909h = r1
        L11:
            F0.y r3 = r2.f7908g
            android.view.inputmethod.ExtractedText r3 = Y.h.f(r3)
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.os.Handler getHandler() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getSelectedText(int r3) {
            r2 = this;
            F0.y r3 = r2.f7908g
            long r0 = r3.f1290b
            boolean r3 = z0.C1002F.b(r0)
            if (r3 == 0) goto Lc
            r3 = 0
            goto L14
        Lc:
            F0.y r3 = r2.f7908g
            z0.f r3 = i0.c.x(r3)
            java.lang.String r3 = r3.f8132a
        L14:
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextAfterCursor(int r1, int r2) {
            r0 = this;
            F0.y r2 = r0.f7908g
            z0.f r1 = i0.c.y(r2, r1)
            java.lang.String r1 = r1.f8132a
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextBeforeCursor(int r1, int r2) {
            r0 = this;
            F0.y r2 = r0.f7908g
            z0.f r1 = i0.c.z(r2, r1)
            java.lang.String r1 = r1.f8132a
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r3) {
            r2 = this;
            boolean r0 = r2.f7912k
            if (r0 == 0) goto L2d
            r0 = 0
            switch(r3) {
                case 16908319: goto L1b;
                case 16908320: goto L15;
                case 16908321: goto Lf;
                case 16908322: goto L9;
                default: goto L8;
            }
        L8:
            goto L2d
        L9:
            r3 = 279(0x117, float:3.91E-43)
            r2.c(r3)
            goto L2d
        Lf:
            r3 = 278(0x116, float:3.9E-43)
            r2.c(r3)
            goto L2d
        L15:
            r3 = 277(0x115, float:3.88E-43)
            r2.c(r3)
            goto L2d
        L1b:
            F0.x r3 = new F0.x
            F0.y r1 = r2.f7908g
            z0.f r1 = r1.f1289a
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            r3.<init>(r0, r1)
            r2.a(r3)
        L2d:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r4) {
            r3 = this;
            boolean r0 = r3.f7912k
            if (r0 == 0) goto L3a
            r0 = 1
            if (r4 == 0) goto L1d
            switch(r4) {
                case 2: goto L29;
                case 3: goto L27;
                case 4: goto L25;
                case 5: goto L23;
                case 6: goto L21;
                case 7: goto L1f;
                default: goto La;
            }
        La:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "IME sends unsupported Editor Action: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "RecordingIC"
            android.util.Log.w(r1, r4)
        L1d:
            r4 = r0
            goto L2a
        L1f:
            r4 = 5
            goto L2a
        L21:
            r4 = 7
            goto L2a
        L23:
            r4 = 6
            goto L2a
        L25:
            r4 = 4
            goto L2a
        L27:
            r4 = 3
            goto L2a
        L29:
            r4 = 2
        L2a:
            s.o r1 = r3.f7902a
            java.lang.Object r1 = r1.f7114a
            y.y r1 = (y.y) r1
            D1.j r1 = r1.f7980d
            F0.l r2 = new F0.l
            r2.<init>(r4)
            r1.invoke(r2)
        L3a:
            return r0
    }

    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r11, java.util.concurrent.Executor r12, java.util.function.IntConsumer r13) {
            r10 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L1b
            y.g r2 = y.C0982g.f7936a
            r0.x0 r9 = new r0.x0
            r0 = 13
            r9.<init>(r0, r10)
            A.b0 r4 = r10.f7905d
            r0.W0 r6 = r10.f7906e
            w.Q r3 = r10.f7904c
            r5 = r11
            r7 = r12
            r8 = r13
            r2.a(r3, r4, r5, r6, r7, r8, r9)
        L1b:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            boolean r1 = r0.f7912k
            if (r1 == 0) goto L5
            r1 = 1
        L5:
            return r1
    }

    public final boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r4, android.os.CancellationSignal r5) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L11
            y.g r0 = y.C0982g.f7936a
            w.Q r1 = r3.f7904c
            A.b0 r2 = r3.f7905d
            boolean r4 = r0.b(r1, r2, r4, r5)
            return r4
        L11:
            r4 = 0
            return r4
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int r10) {
            r9 = this;
            boolean r0 = r9.f7912k
            if (r0 == 0) goto L79
            r0 = r10 & 1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lc
            r0 = r1
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r2
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4f
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r1
            goto L21
        L20:
            r5 = r2
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r1
            goto L28
        L27:
            r6 = r2
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r1
            goto L2f
        L2e:
            r7 = r2
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r2 = r1
        L38:
            if (r5 != 0) goto L4c
            if (r6 != 0) goto L4c
            if (r7 != 0) goto L4c
            if (r2 != 0) goto L4c
            if (r4 < r8) goto L47
            r10 = r1
            r2 = r10
            r5 = r2
            r6 = r5
            goto L52
        L47:
            r5 = r1
            r6 = r5
            r10 = r2
            r2 = r6
            goto L52
        L4c:
            r10 = r2
            r2 = r7
            goto L52
        L4f:
            r5 = r1
            r6 = r5
            r10 = r2
        L52:
            s.o r4 = r9.f7902a
            java.lang.Object r4 = r4.f7114a
            y.y r4 = (y.y) r4
            y.v r4 = r4.f7989m
            java.lang.Object r7 = r4.f7960c
            monitor-enter(r7)
            r4.f7963f = r5     // Catch: java.lang.Throwable -> L71
            r4.f7964g = r6     // Catch: java.lang.Throwable -> L71
            r4.f7965h = r2     // Catch: java.lang.Throwable -> L71
            r4.f7966i = r10     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L73
            r4.f7962e = r1     // Catch: java.lang.Throwable -> L71
            F0.y r10 = r4.f7967j     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L73
            r4.a()     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r10 = move-exception
            goto L77
        L73:
            r4.f7961d = r3     // Catch: java.lang.Throwable -> L71
            monitor-exit(r7)
            return r1
        L77:
            monitor-exit(r7)
            throw r10
        L79:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            boolean r0 = r1.f7912k
            if (r0 == 0) goto L17
            s.o r0 = r1.f7902a
            java.lang.Object r0 = r0.f7114a
            y.y r0 = (y.y) r0
            java.lang.Object r0 = r0.f7987k
            java.lang.Object r0 = r0.getValue()
            android.view.inputmethod.BaseInputConnection r0 = (android.view.inputmethod.BaseInputConnection) r0
            r0.sendKeyEvent(r2)
            r2 = 1
            return r2
        L17:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r3, int r4) {
            r2 = this;
            boolean r0 = r2.f7912k
            if (r0 == 0) goto Lc
            F0.v r1 = new F0.v
            r1.<init>(r3, r4)
            r2.a(r1)
        Lc:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.f7912k
            if (r0 == 0) goto L10
            F0.w r1 = new F0.w
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.<init>(r3, r4)
            r2.a(r1)
        L10:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f7912k
            if (r0 == 0) goto Le
            F0.x r0 = new F0.x
            r0.<init>(r2, r3)
            r1.a(r0)
            r2 = 1
            return r2
        Le:
            return r0
    }
}
