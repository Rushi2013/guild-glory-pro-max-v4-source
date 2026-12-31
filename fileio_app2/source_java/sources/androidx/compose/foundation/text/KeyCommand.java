package androidx.compose.foundation.text;
/* compiled from: KeyCommand.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b4\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6¨\u00067"}, d2 = {"Landroidx/compose/foundation/text/KeyCommand;", "", "editsText", "", "(Ljava/lang/String;IZ)V", "getEditsText", "()Z", "LEFT_CHAR", "RIGHT_CHAR", "RIGHT_WORD", "LEFT_WORD", "NEXT_PARAGRAPH", "PREV_PARAGRAPH", "LINE_START", "LINE_END", "LINE_LEFT", "LINE_RIGHT", "UP", "DOWN", "PAGE_UP", "PAGE_DOWN", "HOME", "END", "COPY", "PASTE", "CUT", "DELETE_PREV_CHAR", "DELETE_NEXT_CHAR", "DELETE_PREV_WORD", "DELETE_NEXT_WORD", "DELETE_FROM_LINE_START", "DELETE_TO_LINE_END", "SELECT_ALL", "SELECT_LEFT_CHAR", "SELECT_RIGHT_CHAR", "SELECT_UP", "SELECT_DOWN", "SELECT_PAGE_UP", "SELECT_PAGE_DOWN", "SELECT_HOME", "SELECT_END", "SELECT_LEFT_WORD", "SELECT_RIGHT_WORD", "SELECT_NEXT_PARAGRAPH", "SELECT_PREV_PARAGRAPH", "SELECT_LINE_START", "SELECT_LINE_END", "SELECT_LINE_LEFT", "SELECT_LINE_RIGHT", "DESELECT", "NEW_LINE", "TAB", "UNDO", "REDO", "CHARACTER_PALETTE", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum KeyCommand extends java.lang.Enum<androidx.compose.foundation.text.KeyCommand> {
    private static final /* synthetic */ androidx.compose.foundation.text.KeyCommand[] $VALUES = null;
    public static final androidx.compose.foundation.text.KeyCommand CHARACTER_PALETTE = null;
    public static final androidx.compose.foundation.text.KeyCommand COPY = null;
    public static final androidx.compose.foundation.text.KeyCommand CUT = null;
    public static final androidx.compose.foundation.text.KeyCommand DELETE_FROM_LINE_START = null;
    public static final androidx.compose.foundation.text.KeyCommand DELETE_NEXT_CHAR = null;
    public static final androidx.compose.foundation.text.KeyCommand DELETE_NEXT_WORD = null;
    public static final androidx.compose.foundation.text.KeyCommand DELETE_PREV_CHAR = null;
    public static final androidx.compose.foundation.text.KeyCommand DELETE_PREV_WORD = null;
    public static final androidx.compose.foundation.text.KeyCommand DELETE_TO_LINE_END = null;
    public static final androidx.compose.foundation.text.KeyCommand DESELECT = null;
    public static final androidx.compose.foundation.text.KeyCommand DOWN = null;
    public static final androidx.compose.foundation.text.KeyCommand END = null;
    public static final androidx.compose.foundation.text.KeyCommand HOME = null;
    public static final androidx.compose.foundation.text.KeyCommand LEFT_CHAR = null;
    public static final androidx.compose.foundation.text.KeyCommand LEFT_WORD = null;
    public static final androidx.compose.foundation.text.KeyCommand LINE_END = null;
    public static final androidx.compose.foundation.text.KeyCommand LINE_LEFT = null;
    public static final androidx.compose.foundation.text.KeyCommand LINE_RIGHT = null;
    public static final androidx.compose.foundation.text.KeyCommand LINE_START = null;
    public static final androidx.compose.foundation.text.KeyCommand NEW_LINE = null;
    public static final androidx.compose.foundation.text.KeyCommand NEXT_PARAGRAPH = null;
    public static final androidx.compose.foundation.text.KeyCommand PAGE_DOWN = null;
    public static final androidx.compose.foundation.text.KeyCommand PAGE_UP = null;
    public static final androidx.compose.foundation.text.KeyCommand PASTE = null;
    public static final androidx.compose.foundation.text.KeyCommand PREV_PARAGRAPH = null;
    public static final androidx.compose.foundation.text.KeyCommand REDO = null;
    public static final androidx.compose.foundation.text.KeyCommand RIGHT_CHAR = null;
    public static final androidx.compose.foundation.text.KeyCommand RIGHT_WORD = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_ALL = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_DOWN = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_END = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_HOME = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_LEFT_CHAR = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_LEFT_WORD = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_LINE_END = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_LINE_LEFT = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_LINE_RIGHT = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_LINE_START = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_NEXT_PARAGRAPH = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_PAGE_DOWN = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_PAGE_UP = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_PREV_PARAGRAPH = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_RIGHT_CHAR = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_RIGHT_WORD = null;
    public static final androidx.compose.foundation.text.KeyCommand SELECT_UP = null;
    public static final androidx.compose.foundation.text.KeyCommand TAB = null;
    public static final androidx.compose.foundation.text.KeyCommand UNDO = null;
    public static final androidx.compose.foundation.text.KeyCommand UP = null;
    private final boolean editsText;

    private static final /* synthetic */ androidx.compose.foundation.text.KeyCommand[] $values() {
            androidx.compose.foundation.text.KeyCommand r0 = androidx.compose.foundation.text.KeyCommand.LEFT_CHAR
            androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.RIGHT_CHAR
            androidx.compose.foundation.text.KeyCommand r2 = androidx.compose.foundation.text.KeyCommand.RIGHT_WORD
            androidx.compose.foundation.text.KeyCommand r3 = androidx.compose.foundation.text.KeyCommand.LEFT_WORD
            androidx.compose.foundation.text.KeyCommand r4 = androidx.compose.foundation.text.KeyCommand.NEXT_PARAGRAPH
            androidx.compose.foundation.text.KeyCommand r5 = androidx.compose.foundation.text.KeyCommand.PREV_PARAGRAPH
            androidx.compose.foundation.text.KeyCommand r6 = androidx.compose.foundation.text.KeyCommand.LINE_START
            androidx.compose.foundation.text.KeyCommand r7 = androidx.compose.foundation.text.KeyCommand.LINE_END
            androidx.compose.foundation.text.KeyCommand r8 = androidx.compose.foundation.text.KeyCommand.LINE_LEFT
            androidx.compose.foundation.text.KeyCommand r9 = androidx.compose.foundation.text.KeyCommand.LINE_RIGHT
            androidx.compose.foundation.text.KeyCommand r10 = androidx.compose.foundation.text.KeyCommand.UP
            androidx.compose.foundation.text.KeyCommand r11 = androidx.compose.foundation.text.KeyCommand.DOWN
            androidx.compose.foundation.text.KeyCommand r12 = androidx.compose.foundation.text.KeyCommand.PAGE_UP
            androidx.compose.foundation.text.KeyCommand r13 = androidx.compose.foundation.text.KeyCommand.PAGE_DOWN
            androidx.compose.foundation.text.KeyCommand r14 = androidx.compose.foundation.text.KeyCommand.HOME
            androidx.compose.foundation.text.KeyCommand r15 = androidx.compose.foundation.text.KeyCommand.END
            androidx.compose.foundation.text.KeyCommand r16 = androidx.compose.foundation.text.KeyCommand.COPY
            androidx.compose.foundation.text.KeyCommand r17 = androidx.compose.foundation.text.KeyCommand.PASTE
            androidx.compose.foundation.text.KeyCommand r18 = androidx.compose.foundation.text.KeyCommand.CUT
            androidx.compose.foundation.text.KeyCommand r19 = androidx.compose.foundation.text.KeyCommand.DELETE_PREV_CHAR
            androidx.compose.foundation.text.KeyCommand r20 = androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_CHAR
            androidx.compose.foundation.text.KeyCommand r21 = androidx.compose.foundation.text.KeyCommand.DELETE_PREV_WORD
            androidx.compose.foundation.text.KeyCommand r22 = androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_WORD
            androidx.compose.foundation.text.KeyCommand r23 = androidx.compose.foundation.text.KeyCommand.DELETE_FROM_LINE_START
            androidx.compose.foundation.text.KeyCommand r24 = androidx.compose.foundation.text.KeyCommand.DELETE_TO_LINE_END
            androidx.compose.foundation.text.KeyCommand r25 = androidx.compose.foundation.text.KeyCommand.SELECT_ALL
            androidx.compose.foundation.text.KeyCommand r26 = androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_CHAR
            androidx.compose.foundation.text.KeyCommand r27 = androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_CHAR
            androidx.compose.foundation.text.KeyCommand r28 = androidx.compose.foundation.text.KeyCommand.SELECT_UP
            androidx.compose.foundation.text.KeyCommand r29 = androidx.compose.foundation.text.KeyCommand.SELECT_DOWN
            androidx.compose.foundation.text.KeyCommand r30 = androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_UP
            androidx.compose.foundation.text.KeyCommand r31 = androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_DOWN
            androidx.compose.foundation.text.KeyCommand r32 = androidx.compose.foundation.text.KeyCommand.SELECT_HOME
            androidx.compose.foundation.text.KeyCommand r33 = androidx.compose.foundation.text.KeyCommand.SELECT_END
            androidx.compose.foundation.text.KeyCommand r34 = androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_WORD
            androidx.compose.foundation.text.KeyCommand r35 = androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_WORD
            androidx.compose.foundation.text.KeyCommand r36 = androidx.compose.foundation.text.KeyCommand.SELECT_NEXT_PARAGRAPH
            androidx.compose.foundation.text.KeyCommand r37 = androidx.compose.foundation.text.KeyCommand.SELECT_PREV_PARAGRAPH
            androidx.compose.foundation.text.KeyCommand r38 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_START
            androidx.compose.foundation.text.KeyCommand r39 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_END
            androidx.compose.foundation.text.KeyCommand r40 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_LEFT
            androidx.compose.foundation.text.KeyCommand r41 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_RIGHT
            androidx.compose.foundation.text.KeyCommand r42 = androidx.compose.foundation.text.KeyCommand.DESELECT
            androidx.compose.foundation.text.KeyCommand r43 = androidx.compose.foundation.text.KeyCommand.NEW_LINE
            androidx.compose.foundation.text.KeyCommand r44 = androidx.compose.foundation.text.KeyCommand.TAB
            androidx.compose.foundation.text.KeyCommand r45 = androidx.compose.foundation.text.KeyCommand.UNDO
            androidx.compose.foundation.text.KeyCommand r46 = androidx.compose.foundation.text.KeyCommand.REDO
            androidx.compose.foundation.text.KeyCommand r47 = androidx.compose.foundation.text.KeyCommand.CHARACTER_PALETTE
            androidx.compose.foundation.text.KeyCommand[] r0 = new androidx.compose.foundation.text.KeyCommand[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47}
            return r0
    }

    static {
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "LEFT_CHAR"
            r2 = 0
            r0.<init>(r1, r2, r2)
            androidx.compose.foundation.text.KeyCommand.LEFT_CHAR = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "RIGHT_CHAR"
            r3 = 1
            r0.<init>(r1, r3, r2)
            androidx.compose.foundation.text.KeyCommand.RIGHT_CHAR = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "RIGHT_WORD"
            r4 = 2
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.RIGHT_WORD = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "LEFT_WORD"
            r4 = 3
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.LEFT_WORD = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "NEXT_PARAGRAPH"
            r4 = 4
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.NEXT_PARAGRAPH = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "PREV_PARAGRAPH"
            r4 = 5
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.PREV_PARAGRAPH = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "LINE_START"
            r4 = 6
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.LINE_START = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "LINE_END"
            r4 = 7
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.LINE_END = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "LINE_LEFT"
            r4 = 8
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.LINE_LEFT = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "LINE_RIGHT"
            r4 = 9
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.LINE_RIGHT = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "UP"
            r4 = 10
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.UP = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DOWN"
            r4 = 11
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.DOWN = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "PAGE_UP"
            r4 = 12
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.PAGE_UP = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "PAGE_DOWN"
            r4 = 13
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.PAGE_DOWN = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "HOME"
            r4 = 14
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.HOME = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "END"
            r4 = 15
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.END = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "COPY"
            r4 = 16
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.COPY = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "PASTE"
            r4 = 17
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.PASTE = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "CUT"
            r4 = 18
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.CUT = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DELETE_PREV_CHAR"
            r4 = 19
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.DELETE_PREV_CHAR = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DELETE_NEXT_CHAR"
            r4 = 20
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_CHAR = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DELETE_PREV_WORD"
            r4 = 21
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.DELETE_PREV_WORD = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DELETE_NEXT_WORD"
            r4 = 22
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_WORD = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DELETE_FROM_LINE_START"
            r4 = 23
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.DELETE_FROM_LINE_START = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DELETE_TO_LINE_END"
            r4 = 24
            r0.<init>(r1, r4, r3)
            androidx.compose.foundation.text.KeyCommand.DELETE_TO_LINE_END = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_ALL"
            r4 = 25
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_ALL = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_LEFT_CHAR"
            r4 = 26
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_CHAR = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_RIGHT_CHAR"
            r4 = 27
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_CHAR = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_UP"
            r4 = 28
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_UP = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_DOWN"
            r4 = 29
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_DOWN = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_PAGE_UP"
            r4 = 30
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_UP = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_PAGE_DOWN"
            r4 = 31
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_DOWN = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_HOME"
            r4 = 32
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_HOME = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_END"
            r4 = 33
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_END = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_LEFT_WORD"
            r4 = 34
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_WORD = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_RIGHT_WORD"
            r4 = 35
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_WORD = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_NEXT_PARAGRAPH"
            r4 = 36
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_NEXT_PARAGRAPH = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_PREV_PARAGRAPH"
            r4 = 37
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_PREV_PARAGRAPH = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_LINE_START"
            r4 = 38
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_LINE_START = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_LINE_END"
            r4 = 39
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_LINE_END = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_LINE_LEFT"
            r4 = 40
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_LINE_LEFT = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "SELECT_LINE_RIGHT"
            r4 = 41
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.SELECT_LINE_RIGHT = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "DESELECT"
            r4 = 42
            r0.<init>(r1, r4, r2)
            androidx.compose.foundation.text.KeyCommand.DESELECT = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "NEW_LINE"
            r2 = 43
            r0.<init>(r1, r2, r3)
            androidx.compose.foundation.text.KeyCommand.NEW_LINE = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "TAB"
            r2 = 44
            r0.<init>(r1, r2, r3)
            androidx.compose.foundation.text.KeyCommand.TAB = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "UNDO"
            r2 = 45
            r0.<init>(r1, r2, r3)
            androidx.compose.foundation.text.KeyCommand.UNDO = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "REDO"
            r2 = 46
            r0.<init>(r1, r2, r3)
            androidx.compose.foundation.text.KeyCommand.REDO = r0
            androidx.compose.foundation.text.KeyCommand r0 = new androidx.compose.foundation.text.KeyCommand
            java.lang.String r1 = "CHARACTER_PALETTE"
            r2 = 47
            r0.<init>(r1, r2, r3)
            androidx.compose.foundation.text.KeyCommand.CHARACTER_PALETTE = r0
            androidx.compose.foundation.text.KeyCommand[] r0 = $values()
            androidx.compose.foundation.text.KeyCommand.$VALUES = r0
            return
    }

    KeyCommand(java.lang.String r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.editsText = r3
            return
    }

    public static androidx.compose.foundation.text.KeyCommand valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.KeyCommand> r0 = androidx.compose.foundation.text.KeyCommand.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.KeyCommand r1 = (androidx.compose.foundation.text.KeyCommand) r1
            return r1
    }

    public static androidx.compose.foundation.text.KeyCommand[] values() {
            androidx.compose.foundation.text.KeyCommand[] r0 = androidx.compose.foundation.text.KeyCommand.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.KeyCommand[] r0 = (androidx.compose.foundation.text.KeyCommand[]) r0
            return r0
    }

    public final boolean getEditsText() {
            r1 = this;
            boolean r0 = r1.editsText
            return r0
    }
}
