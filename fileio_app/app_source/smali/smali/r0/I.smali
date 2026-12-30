.class public final Lr0/I;
.super LY0/b;
.source "SourceFile"


# static fields
.field public static final N:Lj/q;


# instance fields
.field public A:Lj/r;

.field public final B:Lj/s;

.field public final C:Lj/p;

.field public final D:Lj/p;

.field public final E:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:LF0/n;

.field public final H:Lj/r;

.field public I:Lr0/Q0;

.field public J:Z

.field public final K:LC/t;

.field public final L:Ljava/util/ArrayList;

.field public final M:Lr0/F;

.field public final d:Lr0/w;

.field public e:I

.field public final f:Lr0/F;

.field public final g:Landroid/view/accessibility/AccessibilityManager;

.field public h:J

.field public final i:Lr0/x;

.field public final j:Lr0/y;

.field public k:Ljava/util/List;

.field public final l:Landroid/os/Handler;

.field public final m:Ly/s;

.field public n:I

.field public o:LZ0/e;

.field public p:Z

.field public final q:Lj/r;

.field public final r:Lj/r;

.field public final s:Lj/I;

.field public final t:Lj/I;

.field public u:I

.field public v:Ljava/lang/Integer;

.field public final w:Lj/g;

.field public final x:LO1/b;

.field public y:Z

.field public z:Lr0/D;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sget v2, Lj/i;->a:I

    .line 9
    .line 10
    new-instance v2, Lj/q;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Lj/q;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iget v3, v2, Lj/q;->b:I

    .line 16
    .line 17
    if-ltz v3, :cond_1

    .line 18
    .line 19
    add-int/lit8 v4, v3, 0x20

    .line 20
    .line 21
    invoke-virtual {v2, v4}, Lj/q;->b(I)V

    .line 22
    .line 23
    .line 24
    iget-object v5, v2, Lj/q;->a:[I

    .line 25
    .line 26
    iget v6, v2, Lj/q;->b:I

    .line 27
    .line 28
    if-eq v3, v6, :cond_0

    .line 29
    .line 30
    invoke-static {v5, v5, v4, v3, v6}, Ls1/k;->s0([I[IIII)V

    .line 31
    .line 32
    .line 33
    :cond_0
    const/4 v4, 0x0

    .line 34
    const/16 v6, 0xc

    .line 35
    .line 36
    invoke-static {v1, v5, v3, v4, v6}, Ls1/k;->u0([I[IIII)V

    .line 37
    .line 38
    .line 39
    iget v1, v2, Lj/q;->b:I

    .line 40
    .line 41
    add-int/2addr v1, v0

    .line 42
    iput v1, v2, Lj/q;->b:I

    .line 43
    .line 44
    sput-object v2, Lr0/I;->N:Lj/q;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 48
    .line 49
    const-string v1, "Index "

    .line 50
    .line 51
    const-string v4, " must be in 0.."

    .line 52
    .line 53
    invoke-static {v1, v3, v4}, LA/m;->h(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget v2, v2, Lj/q;->b:I

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    nop

    .line 71
    :array_0
    .array-data 4
        0x7f050001
        0x7f050002
        0x7f05000d
        0x7f050018
        0x7f05001b
        0x7f05001c
        0x7f05001d
        0x7f05001e
        0x7f05001f
        0x7f050020
        0x7f050003
        0x7f050004
        0x7f050005
        0x7f050006
        0x7f050007
        0x7f050008
        0x7f050009
        0x7f05000a
        0x7f05000b
        0x7f05000c
        0x7f05000e
        0x7f05000f
        0x7f050010
        0x7f050011
        0x7f050012
        0x7f050013
        0x7f050014
        0x7f050015
        0x7f050016
        0x7f050017
        0x7f050019
        0x7f05001a
    .end array-data
.end method

.method public constructor <init>(Lr0/w;)V
    .locals 4

    .line 1
    invoke-direct {p0}, LY0/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/I;->d:Lr0/w;

    .line 5
    .line 6
    const/high16 v0, -0x80000000

    .line 7
    .line 8
    iput v0, p0, Lr0/I;->e:I

    .line 9
    .line 10
    new-instance v1, Lr0/F;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v2}, Lr0/F;-><init>(Lr0/I;I)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lr0/I;->f:Lr0/F;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "accessibility"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 29
    .line 30
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    .line 34
    .line 35
    iput-object v1, p0, Lr0/I;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 36
    .line 37
    const-wide/16 v2, 0x64

    .line 38
    .line 39
    iput-wide v2, p0, Lr0/I;->h:J

    .line 40
    .line 41
    new-instance v2, Lr0/x;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lr0/x;-><init>(Lr0/I;)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lr0/I;->i:Lr0/x;

    .line 47
    .line 48
    new-instance v2, Lr0/y;

    .line 49
    .line 50
    invoke-direct {v2, p0}, Lr0/y;-><init>(Lr0/I;)V

    .line 51
    .line 52
    .line 53
    iput-object v2, p0, Lr0/I;->j:Lr0/y;

    .line 54
    .line 55
    const/4 v2, -0x1

    .line 56
    invoke-virtual {v1, v2}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p0, Lr0/I;->k:Ljava/util/List;

    .line 61
    .line 62
    new-instance v1, Landroid/os/Handler;

    .line 63
    .line 64
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, Lr0/I;->l:Landroid/os/Handler;

    .line 72
    .line 73
    new-instance v1, Ly/s;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Ly/s;-><init>(Lr0/I;)V

    .line 76
    .line 77
    .line 78
    iput-object v1, p0, Lr0/I;->m:Ly/s;

    .line 79
    .line 80
    iput v0, p0, Lr0/I;->n:I

    .line 81
    .line 82
    new-instance v0, Lj/r;

    .line 83
    .line 84
    invoke-direct {v0}, Lj/r;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lr0/I;->q:Lj/r;

    .line 88
    .line 89
    new-instance v0, Lj/r;

    .line 90
    .line 91
    invoke-direct {v0}, Lj/r;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lr0/I;->r:Lj/r;

    .line 95
    .line 96
    new-instance v0, Lj/I;

    .line 97
    .line 98
    invoke-direct {v0}, Lj/I;-><init>()V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lr0/I;->s:Lj/I;

    .line 102
    .line 103
    new-instance v0, Lj/I;

    .line 104
    .line 105
    invoke-direct {v0}, Lj/I;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lr0/I;->t:Lj/I;

    .line 109
    .line 110
    iput v2, p0, Lr0/I;->u:I

    .line 111
    .line 112
    new-instance v0, Lj/g;

    .line 113
    .line 114
    const/4 v1, 0x0

    .line 115
    invoke-direct {v0, v1}, Lj/g;-><init>(I)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lr0/I;->w:Lj/g;

    .line 119
    .line 120
    const/4 v0, 0x6

    .line 121
    const/4 v2, 0x1

    .line 122
    invoke-static {v2, v1, v0}, LO1/i;->a(III)LO1/b;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iput-object v0, p0, Lr0/I;->x:LO1/b;

    .line 127
    .line 128
    iput-boolean v2, p0, Lr0/I;->y:Z

    .line 129
    .line 130
    sget-object v0, Lj/j;->a:Lj/r;

    .line 131
    .line 132
    const-string v1, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>"

    .line 133
    .line 134
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iput-object v0, p0, Lr0/I;->A:Lj/r;

    .line 138
    .line 139
    new-instance v2, Lj/s;

    .line 140
    .line 141
    invoke-direct {v2}, Lj/s;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object v2, p0, Lr0/I;->B:Lj/s;

    .line 145
    .line 146
    new-instance v2, Lj/p;

    .line 147
    .line 148
    invoke-direct {v2}, Lj/p;-><init>()V

    .line 149
    .line 150
    .line 151
    iput-object v2, p0, Lr0/I;->C:Lj/p;

    .line 152
    .line 153
    new-instance v2, Lj/p;

    .line 154
    .line 155
    invoke-direct {v2}, Lj/p;-><init>()V

    .line 156
    .line 157
    .line 158
    iput-object v2, p0, Lr0/I;->D:Lj/p;

    .line 159
    .line 160
    const-string v2, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"

    .line 161
    .line 162
    iput-object v2, p0, Lr0/I;->E:Ljava/lang/String;

    .line 163
    .line 164
    const-string v2, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"

    .line 165
    .line 166
    iput-object v2, p0, Lr0/I;->F:Ljava/lang/String;

    .line 167
    .line 168
    new-instance v2, LF0/n;

    .line 169
    .line 170
    const/4 v3, 0x4

    .line 171
    invoke-direct {v2, v3}, LF0/n;-><init>(I)V

    .line 172
    .line 173
    .line 174
    iput-object v2, p0, Lr0/I;->G:LF0/n;

    .line 175
    .line 176
    new-instance v2, Lj/r;

    .line 177
    .line 178
    invoke-direct {v2}, Lj/r;-><init>()V

    .line 179
    .line 180
    .line 181
    iput-object v2, p0, Lr0/I;->H:Lj/r;

    .line 182
    .line 183
    new-instance v2, Lr0/Q0;

    .line 184
    .line 185
    invoke-virtual {p1}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-virtual {v3}, Lx0/n;->a()Lx0/m;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-direct {v2, v3, v0}, Lr0/Q0;-><init>(Lx0/m;Lj/r;)V

    .line 197
    .line 198
    .line 199
    iput-object v2, p0, Lr0/I;->I:Lr0/Q0;

    .line 200
    .line 201
    new-instance v0, Lr0/z;

    .line 202
    .line 203
    const/4 v1, 0x0

    .line 204
    invoke-direct {v0, v1, p0}, Lr0/z;-><init>(ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 208
    .line 209
    .line 210
    new-instance p1, LC/t;

    .line 211
    .line 212
    const/16 v0, 0xa

    .line 213
    .line 214
    invoke-direct {p1, v0, p0}, LC/t;-><init>(ILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    iput-object p1, p0, Lr0/I;->K:LC/t;

    .line 218
    .line 219
    new-instance p1, Ljava/util/ArrayList;

    .line 220
    .line 221
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 222
    .line 223
    .line 224
    iput-object p1, p0, Lr0/I;->L:Ljava/util/ArrayList;

    .line 225
    .line 226
    new-instance p1, Lr0/F;

    .line 227
    .line 228
    const/4 v0, 0x1

    .line 229
    invoke-direct {p1, p0, v0}, Lr0/F;-><init>(Lr0/I;I)V

    .line 230
    .line 231
    .line 232
    iput-object p1, p0, Lr0/I;->M:Lr0/F;

    .line 233
    .line 234
    return-void
.end method

.method public static synthetic A(Lr0/I;IILjava/lang/Integer;I)V
    .locals 1

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3, v0}, Lr0/I;->z(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static I(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x186a0

    .line 13
    .line 14
    .line 15
    if-gt v0, v1, :cond_1

    .line 16
    .line 17
    :goto_0
    return-object p0

    .line 18
    :cond_1
    const v0, 0x1869f

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-static {v2}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    move v1, v0

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"

    .line 48
    .line 49
    invoke-static {p0, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object p0
.end method

.method public static m(Lx0/m;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/p;->B:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_0
    check-cast v0, Ly0/a;

    .line 16
    .line 17
    sget-object v2, Lx0/p;->s:Lx0/s;

    .line 18
    .line 19
    iget-object p0, p0, Lx0/m;->d:Lx0/i;

    .line 20
    .line 21
    iget-object p0, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    move-object v2, v1

    .line 30
    :cond_1
    check-cast v2, Lx0/f;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    move v0, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move v0, v4

    .line 39
    :goto_0
    sget-object v5, Lx0/p;->A:Lx0/s;

    .line 40
    .line 41
    invoke-virtual {p0, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-nez p0, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    move-object v1, p0

    .line 49
    :goto_1
    check-cast v1, Ljava/lang/Boolean;

    .line 50
    .line 51
    if-eqz v1, :cond_6

    .line 52
    .line 53
    if-nez v2, :cond_4

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    iget p0, v2, Lx0/f;->a:I

    .line 57
    .line 58
    const/4 v1, 0x4

    .line 59
    invoke-static {p0, v1}, Lx0/f;->a(II)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    :goto_2
    if-nez v4, :cond_5

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    move v3, v0

    .line 67
    :goto_3
    move v0, v3

    .line 68
    :cond_6
    return v0
.end method

.method public static o(Lx0/m;)Lz0/f;
    .locals 3

    .line 1
    iget-object v0, p0, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/p;->x:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_0
    check-cast v0, Lz0/f;

    .line 16
    .line 17
    sget-object v2, Lx0/p;->u:Lx0/s;

    .line 18
    .line 19
    iget-object p0, p0, Lx0/m;->d:Lx0/i;

    .line 20
    .line 21
    iget-object p0, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_1

    .line 28
    .line 29
    move-object p0, v1

    .line 30
    :cond_1
    check-cast p0, Ljava/util/List;

    .line 31
    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-static {p0}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    move-object v1, p0

    .line 39
    check-cast v1, Lz0/f;

    .line 40
    .line 41
    :cond_2
    if-nez v0, :cond_3

    .line 42
    .line 43
    move-object v0, v1

    .line 44
    :cond_3
    return-object v0
.end method

.method public static p(Lx0/m;)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    sget-object v1, Lx0/p;->a:Lx0/s;

    .line 6
    .line 7
    iget-object p0, p0, Lx0/m;->d:Lx0/i;

    .line 8
    .line 9
    iget-object v2, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/util/List;

    .line 22
    .line 23
    const-string v0, ","

    .line 24
    .line 25
    invoke-static {v0, p0}, Li0/c;->q(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_1
    sget-object p0, Lx0/p;->x:Lx0/s;

    .line 31
    .line 32
    invoke-interface {v2, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-nez p0, :cond_2

    .line 43
    .line 44
    move-object p0, v0

    .line 45
    :cond_2
    check-cast p0, Lz0/f;

    .line 46
    .line 47
    if-eqz p0, :cond_3

    .line 48
    .line 49
    iget-object v0, p0, Lz0/f;->a:Ljava/lang/String;

    .line 50
    .line 51
    :cond_3
    return-object v0

    .line 52
    :cond_4
    sget-object p0, Lx0/p;->u:Lx0/s;

    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-nez p0, :cond_5

    .line 59
    .line 60
    move-object p0, v0

    .line 61
    :cond_5
    check-cast p0, Ljava/util/List;

    .line 62
    .line 63
    if-eqz p0, :cond_6

    .line 64
    .line 65
    invoke-static {p0}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Lz0/f;

    .line 70
    .line 71
    if-eqz p0, :cond_6

    .line 72
    .line 73
    iget-object v0, p0, Lz0/f;->a:Ljava/lang/String;

    .line 74
    .line 75
    :cond_6
    return-object v0
.end method

.method public static final t(Lx0/g;F)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    iget-object v2, p0, Lx0/g;->a:LD1/j;

    .line 5
    .line 6
    if-gez v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    cmpl-float v1, v1, v0

    .line 19
    .line 20
    if-gtz v1, :cond_1

    .line 21
    .line 22
    :cond_0
    cmpl-float p1, p1, v0

    .line 23
    .line 24
    if-lez p1, :cond_2

    .line 25
    .line 26
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget-object p0, p0, Lx0/g;->b:LD1/j;

    .line 37
    .line 38
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    cmpg-float p0, p1, p0

    .line 49
    .line 50
    if-gez p0, :cond_2

    .line 51
    .line 52
    :cond_1
    const/4 p0, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const/4 p0, 0x0

    .line 55
    :goto_0
    return p0
.end method

.method public static final u(Lx0/g;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lx0/g;->a:LD1/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    cmpl-float v1, v1, v2

    .line 15
    .line 16
    iget-boolean v2, p0, Lx0/g;->c:Z

    .line 17
    .line 18
    if-lez v1, :cond_0

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    :cond_0
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object p0, p0, Lx0/g;->b:LD1/j;

    .line 33
    .line 34
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    cmpg-float p0, v0, p0

    .line 45
    .line 46
    if-gez p0, :cond_2

    .line 47
    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    :cond_1
    const/4 p0, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 p0, 0x0

    .line 53
    :goto_0
    return p0
.end method

.method public static final v(Lx0/g;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lx0/g;->a:LD1/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lx0/g;->b:LD1/j;

    .line 14
    .line 15
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    cmpg-float v1, v1, v2

    .line 26
    .line 27
    iget-boolean p0, p0, Lx0/g;->c:Z

    .line 28
    .line 29
    if-gez v1, :cond_0

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    :cond_0
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Number;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v1, 0x0

    .line 44
    cmpl-float v0, v0, v1

    .line 45
    .line 46
    if-lez v0, :cond_2

    .line 47
    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    :cond_1
    const/4 p0, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 p0, 0x0

    .line 53
    :goto_0
    return p0
.end method


# virtual methods
.method public final B(Ljava/lang/String;II)V
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lr0/I;->w(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    invoke-virtual {p0, p2, v0}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2, p3}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final C(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lr0/I;->z:Lr0/D;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Lr0/D;->a:Lx0/m;

    .line 6
    .line 7
    iget v2, v1, Lx0/m;->g:I

    .line 8
    .line 9
    if-eq p1, v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-wide v4, v0, Lr0/D;->f:J

    .line 17
    .line 18
    sub-long/2addr v2, v4

    .line 19
    const-wide/16 v4, 0x3e8

    .line 20
    .line 21
    cmp-long p1, v2, v4

    .line 22
    .line 23
    if-gtz p1, :cond_1

    .line 24
    .line 25
    iget p1, v1, Lx0/m;->g:I

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lr0/I;->w(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/high16 v2, 0x20000

    .line 32
    .line 33
    invoke-virtual {p0, p1, v2}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget v2, v0, Lr0/D;->d:I

    .line 38
    .line 39
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 40
    .line 41
    .line 42
    iget v2, v0, Lr0/D;->e:I

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 45
    .line 46
    .line 47
    iget v2, v0, Lr0/D;->b:I

    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityEvent;->setAction(I)V

    .line 50
    .line 51
    .line 52
    iget v0, v0, Lr0/D;->c:I

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityEvent;->setMovementGranularity(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v1}, Lr0/I;->p(Lx0/m;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 69
    .line 70
    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    iput-object p1, p0, Lr0/I;->z:Lr0/D;

    .line 73
    .line 74
    return-void
.end method

.method public final D(Lj/r;)V
    .locals 39

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    new-instance v8, Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object v9, v6, Lr0/I;->L:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v9}, Ljava/util/ArrayList;->clear()V

    .line 13
    .line 14
    .line 15
    iget-object v10, v7, Lj/r;->b:[I

    .line 16
    .line 17
    iget-object v11, v7, Lj/r;->a:[J

    .line 18
    .line 19
    array-length v0, v11

    .line 20
    const/4 v12, 0x2

    .line 21
    add-int/lit8 v13, v0, -0x2

    .line 22
    .line 23
    if-ltz v13, :cond_50

    .line 24
    .line 25
    const/4 v15, 0x0

    .line 26
    :goto_0
    aget-wide v0, v11, v15

    .line 27
    .line 28
    not-long v2, v0

    .line 29
    const/4 v4, 0x7

    .line 30
    shl-long/2addr v2, v4

    .line 31
    and-long/2addr v2, v0

    .line 32
    const-wide v4, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v2, v4

    .line 38
    cmp-long v2, v2, v4

    .line 39
    .line 40
    if-eqz v2, :cond_4f

    .line 41
    .line 42
    sub-int v2, v15, v13

    .line 43
    .line 44
    not-int v2, v2

    .line 45
    ushr-int/lit8 v2, v2, 0x1f

    .line 46
    .line 47
    const/16 v5, 0x8

    .line 48
    .line 49
    rsub-int/lit8 v4, v2, 0x8

    .line 50
    .line 51
    move-wide/from16 v16, v0

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    :goto_1
    if-ge v3, v4, :cond_4e

    .line 55
    .line 56
    const-wide/16 v0, 0xff

    .line 57
    .line 58
    and-long v0, v16, v0

    .line 59
    .line 60
    const-wide/16 v18, 0x80

    .line 61
    .line 62
    cmp-long v0, v0, v18

    .line 63
    .line 64
    if-gez v0, :cond_4d

    .line 65
    .line 66
    shl-int/lit8 v0, v15, 0x3

    .line 67
    .line 68
    add-int/2addr v0, v3

    .line 69
    aget v2, v10, v0

    .line 70
    .line 71
    iget-object v0, v6, Lr0/I;->H:Lj/r;

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Lj/r;->e(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    move-object v1, v0

    .line 78
    check-cast v1, Lr0/Q0;

    .line 79
    .line 80
    if-nez v1, :cond_0

    .line 81
    .line 82
    goto/16 :goto_26

    .line 83
    .line 84
    :cond_0
    invoke-virtual {v7, v2}, Lj/r;->e(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lr0/R0;

    .line 89
    .line 90
    const/16 v18, 0x0

    .line 91
    .line 92
    if-eqz v0, :cond_1

    .line 93
    .line 94
    iget-object v0, v0, Lr0/R0;->a:Lx0/m;

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_1
    move-object/from16 v0, v18

    .line 98
    .line 99
    :goto_2
    if-eqz v0, :cond_4c

    .line 100
    .line 101
    iget-object v12, v0, Lx0/m;->d:Lx0/i;

    .line 102
    .line 103
    invoke-virtual {v12}, Lx0/i;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v20

    .line 107
    const/16 v21, 0x0

    .line 108
    .line 109
    :goto_3
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v22

    .line 113
    iget-object v14, v1, Lr0/Q0;->a:Lx0/i;

    .line 114
    .line 115
    if-eqz v22, :cond_47

    .line 116
    .line 117
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v22

    .line 121
    check-cast v22, Ljava/util/Map$Entry;

    .line 122
    .line 123
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    move-object/from16 v27, v1

    .line 128
    .line 129
    sget-object v1, Lx0/p;->o:Lx0/s;

    .line 130
    .line 131
    invoke-static {v5, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-nez v5, :cond_3

    .line 136
    .line 137
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    move/from16 v28, v3

    .line 142
    .line 143
    sget-object v3, Lx0/p;->p:Lx0/s;

    .line 144
    .line 145
    invoke-static {v5, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_2

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_2
    const/4 v5, 0x0

    .line 153
    goto :goto_8

    .line 154
    :cond_3
    move/from16 v28, v3

    .line 155
    .line 156
    :goto_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    const/4 v5, 0x0

    .line 161
    :goto_5
    if-ge v5, v3, :cond_5

    .line 162
    .line 163
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v29

    .line 167
    move/from16 v30, v3

    .line 168
    .line 169
    move-object/from16 v3, v29

    .line 170
    .line 171
    check-cast v3, Lr0/P0;

    .line 172
    .line 173
    iget v3, v3, Lr0/P0;->d:I

    .line 174
    .line 175
    if-ne v3, v2, :cond_4

    .line 176
    .line 177
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    check-cast v3, Lr0/P0;

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 185
    .line 186
    move/from16 v3, v30

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_5
    move-object/from16 v3, v18

    .line 190
    .line 191
    :goto_6
    if-eqz v3, :cond_6

    .line 192
    .line 193
    const/4 v5, 0x0

    .line 194
    goto :goto_7

    .line 195
    :cond_6
    new-instance v3, Lr0/P0;

    .line 196
    .line 197
    invoke-direct {v3, v2, v9}, Lr0/P0;-><init>(ILjava/util/ArrayList;)V

    .line 198
    .line 199
    .line 200
    const/4 v5, 0x1

    .line 201
    :goto_7
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    :goto_8
    iget-object v3, v14, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 205
    .line 206
    if-nez v5, :cond_9

    .line 207
    .line 208
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v14

    .line 216
    check-cast v14, Lx0/s;

    .line 217
    .line 218
    invoke-virtual {v3, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v14

    .line 222
    if-nez v14, :cond_7

    .line 223
    .line 224
    move-object/from16 v14, v18

    .line 225
    .line 226
    :cond_7
    invoke-static {v5, v14}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-eqz v5, :cond_9

    .line 231
    .line 232
    :cond_8
    move v14, v2

    .line 233
    move-object/from16 v31, v8

    .line 234
    .line 235
    move-object/from16 v32, v10

    .line 236
    .line 237
    move-object/from16 v37, v11

    .line 238
    .line 239
    move/from16 v38, v13

    .line 240
    .line 241
    move-object/from16 v19, v27

    .line 242
    .line 243
    move/from16 v27, v28

    .line 244
    .line 245
    const/16 v13, 0x8

    .line 246
    .line 247
    move-object v10, v0

    .line 248
    :goto_9
    move v0, v4

    .line 249
    goto/16 :goto_22

    .line 250
    .line 251
    :cond_9
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    check-cast v5, Lx0/s;

    .line 256
    .line 257
    sget-object v14, Lx0/p;->d:Lx0/s;

    .line 258
    .line 259
    invoke-static {v5, v14}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v29

    .line 263
    if-eqz v29, :cond_a

    .line 264
    .line 265
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    const-string v5, "null cannot be cast to non-null type kotlin.String"

    .line 270
    .line 271
    invoke-static {v1, v5}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    check-cast v1, Ljava/lang/String;

    .line 275
    .line 276
    invoke-interface {v3, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-eqz v3, :cond_8

    .line 281
    .line 282
    const/16 v3, 0x8

    .line 283
    .line 284
    invoke-virtual {v6, v1, v2, v3}, Lr0/I;->B(Ljava/lang/String;II)V

    .line 285
    .line 286
    .line 287
    move v14, v2

    .line 288
    move-object/from16 v31, v8

    .line 289
    .line 290
    move-object/from16 v32, v10

    .line 291
    .line 292
    move-object/from16 v37, v11

    .line 293
    .line 294
    move/from16 v38, v13

    .line 295
    .line 296
    move-object/from16 v19, v27

    .line 297
    .line 298
    move/from16 v27, v28

    .line 299
    .line 300
    move-object v10, v0

    .line 301
    move v13, v3

    .line 302
    goto :goto_9

    .line 303
    :cond_a
    sget-object v14, Lx0/p;->b:Lx0/s;

    .line 304
    .line 305
    invoke-static {v5, v14}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v14

    .line 309
    if-eqz v14, :cond_b

    .line 310
    .line 311
    const/4 v14, 0x1

    .line 312
    goto :goto_a

    .line 313
    :cond_b
    sget-object v14, Lx0/p;->B:Lx0/s;

    .line 314
    .line 315
    invoke-static {v5, v14}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v14

    .line 319
    :goto_a
    const/16 v29, 0x40

    .line 320
    .line 321
    if-eqz v14, :cond_c

    .line 322
    .line 323
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    const/16 v5, 0x800

    .line 332
    .line 333
    const/16 v14, 0x8

    .line 334
    .line 335
    invoke-static {v6, v1, v5, v3, v14}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    const/16 v23, 0x0

    .line 343
    .line 344
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    invoke-static {v6, v1, v5, v3, v14}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v31, v8

    .line 352
    .line 353
    move-object/from16 v32, v10

    .line 354
    .line 355
    move-object/from16 v37, v11

    .line 356
    .line 357
    move/from16 v38, v13

    .line 358
    .line 359
    move v13, v14

    .line 360
    move-object/from16 v19, v27

    .line 361
    .line 362
    move/from16 v27, v28

    .line 363
    .line 364
    move-object v10, v0

    .line 365
    move v14, v2

    .line 366
    goto :goto_9

    .line 367
    :cond_c
    move/from16 v30, v4

    .line 368
    .line 369
    const/16 v14, 0x8

    .line 370
    .line 371
    const/16 v23, 0x0

    .line 372
    .line 373
    sget-object v4, Lx0/p;->c:Lx0/s;

    .line 374
    .line 375
    invoke-static {v5, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v4

    .line 379
    if-eqz v4, :cond_d

    .line 380
    .line 381
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    const/16 v4, 0x800

    .line 390
    .line 391
    invoke-static {v6, v1, v4, v3, v14}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    invoke-static {v6, v1, v4, v3, v14}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 403
    .line 404
    .line 405
    move-object/from16 v31, v8

    .line 406
    .line 407
    move-object/from16 v32, v10

    .line 408
    .line 409
    move-object/from16 v37, v11

    .line 410
    .line 411
    move/from16 v38, v13

    .line 412
    .line 413
    move v13, v14

    .line 414
    move-object/from16 v19, v27

    .line 415
    .line 416
    move/from16 v27, v28

    .line 417
    .line 418
    move-object v10, v0

    .line 419
    move v14, v2

    .line 420
    :goto_b
    move/from16 v0, v30

    .line 421
    .line 422
    goto/16 :goto_22

    .line 423
    .line 424
    :cond_d
    sget-object v4, Lx0/p;->A:Lx0/s;

    .line 425
    .line 426
    invoke-static {v5, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v14

    .line 430
    iget-object v7, v0, Lx0/m;->c:Lq0/D;

    .line 431
    .line 432
    move-object/from16 v31, v8

    .line 433
    .line 434
    iget-object v8, v12, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 435
    .line 436
    move-object/from16 v32, v10

    .line 437
    .line 438
    const/4 v10, 0x4

    .line 439
    if-eqz v14, :cond_19

    .line 440
    .line 441
    sget-object v1, Lx0/p;->s:Lx0/s;

    .line 442
    .line 443
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    if-nez v1, :cond_e

    .line 448
    .line 449
    move-object/from16 v1, v18

    .line 450
    .line 451
    :cond_e
    check-cast v1, Lx0/f;

    .line 452
    .line 453
    if-nez v1, :cond_f

    .line 454
    .line 455
    const/4 v1, 0x0

    .line 456
    goto :goto_c

    .line 457
    :cond_f
    iget v1, v1, Lx0/f;->a:I

    .line 458
    .line 459
    invoke-static {v1, v10}, Lx0/f;->a(II)Z

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    :goto_c
    if-eqz v1, :cond_18

    .line 464
    .line 465
    invoke-virtual {v8, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    if-nez v1, :cond_10

    .line 470
    .line 471
    move-object/from16 v1, v18

    .line 472
    .line 473
    :cond_10
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 474
    .line 475
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v1

    .line 479
    if-eqz v1, :cond_17

    .line 480
    .line 481
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    invoke-virtual {v6, v1, v10}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    new-instance v3, Lx0/m;

    .line 490
    .line 491
    iget-object v4, v0, Lx0/m;->a:LS/p;

    .line 492
    .line 493
    const/4 v14, 0x1

    .line 494
    invoke-direct {v3, v4, v14, v7, v12}, Lx0/m;-><init>(LS/p;ZLq0/D;Lx0/i;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v3}, Lx0/m;->i()Lx0/i;

    .line 498
    .line 499
    .line 500
    move-result-object v4

    .line 501
    sget-object v5, Lx0/p;->a:Lx0/s;

    .line 502
    .line 503
    iget-object v4, v4, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 504
    .line 505
    invoke-virtual {v4, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v4

    .line 509
    if-nez v4, :cond_11

    .line 510
    .line 511
    move-object/from16 v4, v18

    .line 512
    .line 513
    :cond_11
    check-cast v4, Ljava/util/List;

    .line 514
    .line 515
    const-string v5, ","

    .line 516
    .line 517
    if-eqz v4, :cond_12

    .line 518
    .line 519
    invoke-static {v5, v4}, Li0/c;->q(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    goto :goto_d

    .line 524
    :cond_12
    move-object/from16 v4, v18

    .line 525
    .line 526
    :goto_d
    invoke-virtual {v3}, Lx0/m;->i()Lx0/i;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    sget-object v7, Lx0/p;->u:Lx0/s;

    .line 531
    .line 532
    iget-object v3, v3, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 533
    .line 534
    invoke-virtual {v3, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    if-nez v3, :cond_13

    .line 539
    .line 540
    move-object/from16 v3, v18

    .line 541
    .line 542
    :cond_13
    check-cast v3, Ljava/util/List;

    .line 543
    .line 544
    if-eqz v3, :cond_14

    .line 545
    .line 546
    invoke-static {v5, v3}, Li0/c;->q(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    goto :goto_e

    .line 551
    :cond_14
    move-object/from16 v3, v18

    .line 552
    .line 553
    :goto_e
    if-eqz v4, :cond_15

    .line 554
    .line 555
    invoke-virtual {v1, v4}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 556
    .line 557
    .line 558
    :cond_15
    if-eqz v3, :cond_16

    .line 559
    .line 560
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    :cond_16
    invoke-virtual {v6, v1}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 568
    .line 569
    .line 570
    move-object v10, v0

    .line 571
    move v14, v2

    .line 572
    move-object/from16 v37, v11

    .line 573
    .line 574
    move/from16 v38, v13

    .line 575
    .line 576
    move-object/from16 v19, v27

    .line 577
    .line 578
    move/from16 v27, v28

    .line 579
    .line 580
    move/from16 v0, v30

    .line 581
    .line 582
    const/16 v13, 0x8

    .line 583
    .line 584
    goto/16 :goto_22

    .line 585
    .line 586
    :cond_17
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    const/4 v3, 0x0

    .line 591
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 592
    .line 593
    .line 594
    move-result-object v4

    .line 595
    const/16 v5, 0x8

    .line 596
    .line 597
    const/16 v7, 0x800

    .line 598
    .line 599
    invoke-static {v6, v1, v7, v4, v5}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 600
    .line 601
    .line 602
    :goto_f
    move-object v10, v0

    .line 603
    move v14, v2

    .line 604
    move-object/from16 v37, v11

    .line 605
    .line 606
    move/from16 v38, v13

    .line 607
    .line 608
    move-object/from16 v19, v27

    .line 609
    .line 610
    move/from16 v27, v28

    .line 611
    .line 612
    move/from16 v0, v30

    .line 613
    .line 614
    move v13, v5

    .line 615
    goto/16 :goto_22

    .line 616
    .line 617
    :cond_18
    const/4 v3, 0x0

    .line 618
    const/16 v5, 0x8

    .line 619
    .line 620
    const/16 v7, 0x800

    .line 621
    .line 622
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 627
    .line 628
    .line 629
    move-result-object v4

    .line 630
    invoke-static {v6, v1, v7, v4, v5}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 638
    .line 639
    .line 640
    move-result-object v4

    .line 641
    invoke-static {v6, v1, v7, v4, v5}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 642
    .line 643
    .line 644
    goto :goto_f

    .line 645
    :cond_19
    const/4 v14, 0x1

    .line 646
    const/16 v24, 0x8

    .line 647
    .line 648
    sget-object v4, Lx0/p;->a:Lx0/s;

    .line 649
    .line 650
    invoke-static {v5, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v4

    .line 654
    if-eqz v4, :cond_1a

    .line 655
    .line 656
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 657
    .line 658
    .line 659
    move-result v1

    .line 660
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 661
    .line 662
    .line 663
    move-result-object v3

    .line 664
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v4

    .line 668
    const-string v5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 669
    .line 670
    invoke-static {v4, v5}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 671
    .line 672
    .line 673
    check-cast v4, Ljava/util/List;

    .line 674
    .line 675
    const/16 v5, 0x800

    .line 676
    .line 677
    invoke-virtual {v6, v1, v5, v3, v4}, Lr0/I;->z(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 678
    .line 679
    .line 680
    move-object v10, v0

    .line 681
    move v14, v2

    .line 682
    move-object/from16 v37, v11

    .line 683
    .line 684
    move/from16 v38, v13

    .line 685
    .line 686
    move/from16 v13, v24

    .line 687
    .line 688
    move-object/from16 v19, v27

    .line 689
    .line 690
    move/from16 v27, v28

    .line 691
    .line 692
    goto/16 :goto_b

    .line 693
    .line 694
    :cond_1a
    sget-object v4, Lx0/p;->x:Lx0/s;

    .line 695
    .line 696
    invoke-static {v5, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 697
    .line 698
    .line 699
    move-result v10

    .line 700
    const-wide v33, 0xffffffffL

    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    const/16 v25, 0x20

    .line 706
    .line 707
    const-string v29, ""

    .line 708
    .line 709
    if-eqz v10, :cond_2b

    .line 710
    .line 711
    sget-object v1, Lx0/h;->i:Lx0/s;

    .line 712
    .line 713
    invoke-interface {v8, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    move-result v1

    .line 717
    if-eqz v1, :cond_2a

    .line 718
    .line 719
    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v1

    .line 723
    if-nez v1, :cond_1b

    .line 724
    .line 725
    move-object/from16 v1, v18

    .line 726
    .line 727
    :cond_1b
    check-cast v1, Lz0/f;

    .line 728
    .line 729
    if-eqz v1, :cond_1c

    .line 730
    .line 731
    goto :goto_10

    .line 732
    :cond_1c
    move-object/from16 v1, v29

    .line 733
    .line 734
    :goto_10
    invoke-virtual {v8, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v4

    .line 738
    if-nez v4, :cond_1d

    .line 739
    .line 740
    move-object/from16 v4, v18

    .line 741
    .line 742
    :cond_1d
    check-cast v4, Lz0/f;

    .line 743
    .line 744
    if-eqz v4, :cond_1e

    .line 745
    .line 746
    goto :goto_11

    .line 747
    :cond_1e
    move-object/from16 v4, v29

    .line 748
    .line 749
    :goto_11
    invoke-static {v4}, Lr0/I;->I(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 750
    .line 751
    .line 752
    move-result-object v5

    .line 753
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 754
    .line 755
    .line 756
    move-result v7

    .line 757
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 758
    .line 759
    .line 760
    move-result v10

    .line 761
    if-le v7, v10, :cond_1f

    .line 762
    .line 763
    move v14, v10

    .line 764
    goto :goto_12

    .line 765
    :cond_1f
    move v14, v7

    .line 766
    :goto_12
    move-object/from16 v36, v0

    .line 767
    .line 768
    const/4 v0, 0x0

    .line 769
    :goto_13
    move-object/from16 v37, v11

    .line 770
    .line 771
    if-ge v0, v14, :cond_21

    .line 772
    .line 773
    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 774
    .line 775
    .line 776
    move-result v11

    .line 777
    move/from16 v38, v13

    .line 778
    .line 779
    invoke-interface {v4, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 780
    .line 781
    .line 782
    move-result v13

    .line 783
    if-eq v11, v13, :cond_20

    .line 784
    .line 785
    goto :goto_14

    .line 786
    :cond_20
    add-int/lit8 v0, v0, 0x1

    .line 787
    .line 788
    move-object/from16 v11, v37

    .line 789
    .line 790
    move/from16 v13, v38

    .line 791
    .line 792
    goto :goto_13

    .line 793
    :cond_21
    move/from16 v38, v13

    .line 794
    .line 795
    :goto_14
    const/4 v11, 0x0

    .line 796
    :goto_15
    sub-int v13, v14, v0

    .line 797
    .line 798
    if-ge v11, v13, :cond_23

    .line 799
    .line 800
    add-int/lit8 v13, v7, -0x1

    .line 801
    .line 802
    sub-int/2addr v13, v11

    .line 803
    invoke-interface {v1, v13}, Ljava/lang/CharSequence;->charAt(I)C

    .line 804
    .line 805
    .line 806
    move-result v13

    .line 807
    add-int/lit8 v22, v10, -0x1

    .line 808
    .line 809
    move/from16 v26, v14

    .line 810
    .line 811
    sub-int v14, v22, v11

    .line 812
    .line 813
    invoke-interface {v4, v14}, Ljava/lang/CharSequence;->charAt(I)C

    .line 814
    .line 815
    .line 816
    move-result v14

    .line 817
    if-eq v13, v14, :cond_22

    .line 818
    .line 819
    goto :goto_16

    .line 820
    :cond_22
    add-int/lit8 v11, v11, 0x1

    .line 821
    .line 822
    move/from16 v14, v26

    .line 823
    .line 824
    goto :goto_15

    .line 825
    :cond_23
    :goto_16
    sub-int/2addr v7, v11

    .line 826
    sub-int/2addr v7, v0

    .line 827
    sub-int v4, v10, v11

    .line 828
    .line 829
    sub-int/2addr v4, v0

    .line 830
    sget-object v11, Lx0/p;->C:Lx0/s;

    .line 831
    .line 832
    invoke-interface {v3, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 833
    .line 834
    .line 835
    move-result v13

    .line 836
    invoke-interface {v8, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 837
    .line 838
    .line 839
    move-result v8

    .line 840
    sget-object v11, Lx0/p;->x:Lx0/s;

    .line 841
    .line 842
    invoke-interface {v3, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    move-result v3

    .line 846
    if-eqz v3, :cond_24

    .line 847
    .line 848
    if-nez v13, :cond_24

    .line 849
    .line 850
    if-eqz v8, :cond_24

    .line 851
    .line 852
    const/4 v11, 0x1

    .line 853
    goto :goto_17

    .line 854
    :cond_24
    const/4 v11, 0x0

    .line 855
    :goto_17
    if-eqz v3, :cond_25

    .line 856
    .line 857
    if-eqz v13, :cond_25

    .line 858
    .line 859
    if-nez v8, :cond_25

    .line 860
    .line 861
    const/16 v35, 0x1

    .line 862
    .line 863
    goto :goto_18

    .line 864
    :cond_25
    const/16 v35, 0x0

    .line 865
    .line 866
    :goto_18
    if-nez v11, :cond_27

    .line 867
    .line 868
    if-eqz v35, :cond_26

    .line 869
    .line 870
    goto :goto_19

    .line 871
    :cond_26
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 872
    .line 873
    .line 874
    move-result v3

    .line 875
    const/16 v8, 0x10

    .line 876
    .line 877
    invoke-virtual {v6, v3, v8}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 878
    .line 879
    .line 880
    move-result-object v3

    .line 881
    invoke-virtual {v3, v0}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 882
    .line 883
    .line 884
    invoke-virtual {v3, v7}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 885
    .line 886
    .line 887
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 888
    .line 889
    .line 890
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 891
    .line 892
    .line 893
    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 898
    .line 899
    .line 900
    move v14, v2

    .line 901
    move/from16 v7, v24

    .line 902
    .line 903
    move-object/from16 v13, v27

    .line 904
    .line 905
    move/from16 v27, v28

    .line 906
    .line 907
    move/from16 v8, v30

    .line 908
    .line 909
    move-object/from16 v10, v36

    .line 910
    .line 911
    goto :goto_1a

    .line 912
    :cond_27
    :goto_19
    invoke-virtual {v6, v2}, Lr0/I;->w(I)I

    .line 913
    .line 914
    .line 915
    move-result v1

    .line 916
    const/4 v0, 0x0

    .line 917
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 918
    .line 919
    .line 920
    move-result-object v3

    .line 921
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 922
    .line 923
    .line 924
    move-result-object v4

    .line 925
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 926
    .line 927
    .line 928
    move-result-object v7

    .line 929
    move-object/from16 v10, v36

    .line 930
    .line 931
    move-object/from16 v0, p0

    .line 932
    .line 933
    move-object/from16 v13, v27

    .line 934
    .line 935
    move v14, v2

    .line 936
    move-object v2, v3

    .line 937
    move/from16 v27, v28

    .line 938
    .line 939
    move-object v3, v4

    .line 940
    move/from16 v8, v30

    .line 941
    .line 942
    move-object v4, v7

    .line 943
    move/from16 v7, v24

    .line 944
    .line 945
    invoke-virtual/range {v0 .. v5}, Lr0/I;->h(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 946
    .line 947
    .line 948
    move-result-object v3

    .line 949
    :goto_1a
    const-string v0, "android.widget.EditText"

    .line 950
    .line 951
    invoke-virtual {v3, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v6, v3}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 955
    .line 956
    .line 957
    if-nez v11, :cond_29

    .line 958
    .line 959
    if-eqz v35, :cond_28

    .line 960
    .line 961
    goto :goto_1c

    .line 962
    :cond_28
    :goto_1b
    move v0, v8

    .line 963
    move-object/from16 v19, v13

    .line 964
    .line 965
    move v13, v7

    .line 966
    goto/16 :goto_22

    .line 967
    .line 968
    :cond_29
    :goto_1c
    sget-object v0, Lx0/p;->y:Lx0/s;

    .line 969
    .line 970
    invoke-virtual {v12, v0}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v0

    .line 974
    check-cast v0, Lz0/F;

    .line 975
    .line 976
    iget-wide v0, v0, Lz0/F;->a:J

    .line 977
    .line 978
    shr-long v4, v0, v25

    .line 979
    .line 980
    long-to-int v2, v4

    .line 981
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 982
    .line 983
    .line 984
    and-long v0, v0, v33

    .line 985
    .line 986
    long-to-int v0, v0

    .line 987
    invoke-virtual {v3, v0}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 988
    .line 989
    .line 990
    invoke-virtual {v6, v3}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 991
    .line 992
    .line 993
    goto :goto_1b

    .line 994
    :cond_2a
    move-object v10, v0

    .line 995
    move v14, v2

    .line 996
    move-object/from16 v37, v11

    .line 997
    .line 998
    move/from16 v38, v13

    .line 999
    .line 1000
    move/from16 v7, v24

    .line 1001
    .line 1002
    move-object/from16 v13, v27

    .line 1003
    .line 1004
    move/from16 v27, v28

    .line 1005
    .line 1006
    move/from16 v8, v30

    .line 1007
    .line 1008
    invoke-virtual {v6, v14}, Lr0/I;->w(I)I

    .line 1009
    .line 1010
    .line 1011
    move-result v0

    .line 1012
    const/4 v11, 0x2

    .line 1013
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v1

    .line 1017
    const/16 v2, 0x800

    .line 1018
    .line 1019
    invoke-static {v6, v0, v2, v1, v7}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 1020
    .line 1021
    .line 1022
    goto :goto_1b

    .line 1023
    :cond_2b
    move-object v10, v0

    .line 1024
    move v14, v2

    .line 1025
    move-object/from16 v37, v11

    .line 1026
    .line 1027
    move/from16 v38, v13

    .line 1028
    .line 1029
    move-object/from16 v13, v27

    .line 1030
    .line 1031
    move/from16 v27, v28

    .line 1032
    .line 1033
    move/from16 v0, v30

    .line 1034
    .line 1035
    const/4 v11, 0x2

    .line 1036
    sget-object v2, Lx0/p;->y:Lx0/s;

    .line 1037
    .line 1038
    invoke-static {v5, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1039
    .line 1040
    .line 1041
    move-result v19

    .line 1042
    iget v11, v10, Lx0/m;->g:I

    .line 1043
    .line 1044
    if-eqz v19, :cond_2f

    .line 1045
    .line 1046
    invoke-virtual {v8, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v1

    .line 1050
    if-nez v1, :cond_2c

    .line 1051
    .line 1052
    move-object/from16 v1, v18

    .line 1053
    .line 1054
    :cond_2c
    check-cast v1, Lz0/f;

    .line 1055
    .line 1056
    if-eqz v1, :cond_2e

    .line 1057
    .line 1058
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 1059
    .line 1060
    if-nez v1, :cond_2d

    .line 1061
    .line 1062
    goto :goto_1d

    .line 1063
    :cond_2d
    move-object/from16 v29, v1

    .line 1064
    .line 1065
    :cond_2e
    :goto_1d
    invoke-virtual {v12, v2}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v1

    .line 1069
    check-cast v1, Lz0/F;

    .line 1070
    .line 1071
    invoke-virtual {v6, v14}, Lr0/I;->w(I)I

    .line 1072
    .line 1073
    .line 1074
    move-result v2

    .line 1075
    iget-wide v3, v1, Lz0/F;->a:J

    .line 1076
    .line 1077
    shr-long v7, v3, v25

    .line 1078
    .line 1079
    long-to-int v1, v7

    .line 1080
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v5

    .line 1084
    and-long v3, v3, v33

    .line 1085
    .line 1086
    long-to-int v1, v3

    .line 1087
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v3

    .line 1091
    invoke-virtual/range {v29 .. v29}, Ljava/lang/String;->length()I

    .line 1092
    .line 1093
    .line 1094
    move-result v1

    .line 1095
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v4

    .line 1099
    invoke-static/range {v29 .. v29}, Lr0/I;->I(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v7

    .line 1103
    move v8, v0

    .line 1104
    move-object/from16 v0, p0

    .line 1105
    .line 1106
    move v1, v2

    .line 1107
    move-object/from16 v19, v13

    .line 1108
    .line 1109
    const/16 v13, 0x8

    .line 1110
    .line 1111
    move-object v2, v5

    .line 1112
    move-object v5, v7

    .line 1113
    invoke-virtual/range {v0 .. v5}, Lr0/I;->h(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v0

    .line 1117
    invoke-virtual {v6, v0}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1118
    .line 1119
    .line 1120
    invoke-virtual {v6, v11}, Lr0/I;->C(I)V

    .line 1121
    .line 1122
    .line 1123
    move v0, v8

    .line 1124
    goto/16 :goto_22

    .line 1125
    .line 1126
    :cond_2f
    move-object/from16 v19, v13

    .line 1127
    .line 1128
    const/16 v13, 0x8

    .line 1129
    .line 1130
    invoke-static {v5, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1131
    .line 1132
    .line 1133
    move-result v2

    .line 1134
    if-eqz v2, :cond_30

    .line 1135
    .line 1136
    const/4 v2, 0x1

    .line 1137
    goto :goto_1e

    .line 1138
    :cond_30
    sget-object v2, Lx0/p;->p:Lx0/s;

    .line 1139
    .line 1140
    invoke-static {v5, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1141
    .line 1142
    .line 1143
    move-result v2

    .line 1144
    :goto_1e
    if-eqz v2, :cond_36

    .line 1145
    .line 1146
    invoke-virtual {v6, v7}, Lr0/I;->s(Lq0/D;)V

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1150
    .line 1151
    .line 1152
    move-result v2

    .line 1153
    const/4 v3, 0x0

    .line 1154
    :goto_1f
    if-ge v3, v2, :cond_32

    .line 1155
    .line 1156
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v4

    .line 1160
    check-cast v4, Lr0/P0;

    .line 1161
    .line 1162
    iget v4, v4, Lr0/P0;->d:I

    .line 1163
    .line 1164
    if-ne v4, v14, :cond_31

    .line 1165
    .line 1166
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v2

    .line 1170
    check-cast v2, Lr0/P0;

    .line 1171
    .line 1172
    goto :goto_20

    .line 1173
    :cond_31
    add-int/lit8 v3, v3, 0x1

    .line 1174
    .line 1175
    goto :goto_1f

    .line 1176
    :cond_32
    move-object/from16 v2, v18

    .line 1177
    .line 1178
    :goto_20
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 1179
    .line 1180
    .line 1181
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v1

    .line 1185
    if-nez v1, :cond_33

    .line 1186
    .line 1187
    move-object/from16 v1, v18

    .line 1188
    .line 1189
    :cond_33
    check-cast v1, Lx0/g;

    .line 1190
    .line 1191
    iput-object v1, v2, Lr0/P0;->h:Lx0/g;

    .line 1192
    .line 1193
    sget-object v1, Lx0/p;->p:Lx0/s;

    .line 1194
    .line 1195
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v1

    .line 1199
    if-nez v1, :cond_34

    .line 1200
    .line 1201
    move-object/from16 v1, v18

    .line 1202
    .line 1203
    :cond_34
    check-cast v1, Lx0/g;

    .line 1204
    .line 1205
    iput-object v1, v2, Lr0/P0;->i:Lx0/g;

    .line 1206
    .line 1207
    iget-object v1, v2, Lr0/P0;->e:Ljava/util/ArrayList;

    .line 1208
    .line 1209
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 1210
    .line 1211
    .line 1212
    move-result v1

    .line 1213
    if-nez v1, :cond_35

    .line 1214
    .line 1215
    goto/16 :goto_22

    .line 1216
    .line 1217
    :cond_35
    iget-object v1, v6, Lr0/I;->d:Lr0/w;

    .line 1218
    .line 1219
    invoke-virtual {v1}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v1

    .line 1223
    new-instance v3, LA/g0;

    .line 1224
    .line 1225
    const/16 v4, 0x9

    .line 1226
    .line 1227
    invoke-direct {v3, v2, v4, v6}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1228
    .line 1229
    .line 1230
    iget-object v4, v6, Lr0/I;->M:Lr0/F;

    .line 1231
    .line 1232
    invoke-virtual {v1, v2, v4, v3}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 1233
    .line 1234
    .line 1235
    goto/16 :goto_22

    .line 1236
    .line 1237
    :cond_36
    sget-object v1, Lx0/p;->k:Lx0/s;

    .line 1238
    .line 1239
    invoke-static {v5, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1240
    .line 1241
    .line 1242
    move-result v1

    .line 1243
    if-eqz v1, :cond_38

    .line 1244
    .line 1245
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v1

    .line 1249
    const-string v2, "null cannot be cast to non-null type kotlin.Boolean"

    .line 1250
    .line 1251
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1252
    .line 1253
    .line 1254
    check-cast v1, Ljava/lang/Boolean;

    .line 1255
    .line 1256
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1257
    .line 1258
    .line 1259
    move-result v1

    .line 1260
    if-eqz v1, :cond_37

    .line 1261
    .line 1262
    invoke-virtual {v6, v11}, Lr0/I;->w(I)I

    .line 1263
    .line 1264
    .line 1265
    move-result v1

    .line 1266
    invoke-virtual {v6, v1, v13}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v1

    .line 1270
    invoke-virtual {v6, v1}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1271
    .line 1272
    .line 1273
    :cond_37
    invoke-virtual {v6, v11}, Lr0/I;->w(I)I

    .line 1274
    .line 1275
    .line 1276
    move-result v1

    .line 1277
    const/4 v2, 0x0

    .line 1278
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v3

    .line 1282
    const/16 v2, 0x800

    .line 1283
    .line 1284
    invoke-static {v6, v1, v2, v3, v13}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 1285
    .line 1286
    .line 1287
    goto :goto_22

    .line 1288
    :cond_38
    sget-object v1, Lx0/h;->v:Lx0/s;

    .line 1289
    .line 1290
    invoke-static {v5, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v2

    .line 1294
    if-eqz v2, :cond_40

    .line 1295
    .line 1296
    invoke-virtual {v12, v1}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v2

    .line 1300
    check-cast v2, Ljava/util/List;

    .line 1301
    .line 1302
    invoke-virtual {v3, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v1

    .line 1306
    if-nez v1, :cond_39

    .line 1307
    .line 1308
    move-object/from16 v1, v18

    .line 1309
    .line 1310
    :cond_39
    check-cast v1, Ljava/util/List;

    .line 1311
    .line 1312
    if-eqz v1, :cond_3f

    .line 1313
    .line 1314
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 1315
    .line 1316
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1317
    .line 1318
    .line 1319
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1320
    .line 1321
    .line 1322
    move-result v4

    .line 1323
    if-gtz v4, :cond_3e

    .line 1324
    .line 1325
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 1326
    .line 1327
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1328
    .line 1329
    .line 1330
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 1331
    .line 1332
    .line 1333
    move-result v4

    .line 1334
    if-gtz v4, :cond_3d

    .line 1335
    .line 1336
    invoke-interface {v3, v2}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 1337
    .line 1338
    .line 1339
    move-result v1

    .line 1340
    if-eqz v1, :cond_3b

    .line 1341
    .line 1342
    invoke-interface {v2, v3}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 1343
    .line 1344
    .line 1345
    move-result v1

    .line 1346
    if-nez v1, :cond_3a

    .line 1347
    .line 1348
    goto :goto_21

    .line 1349
    :cond_3a
    const/16 v21, 0x0

    .line 1350
    .line 1351
    goto :goto_22

    .line 1352
    :cond_3b
    :goto_21
    const/16 v21, 0x1

    .line 1353
    .line 1354
    :cond_3c
    :goto_22
    move-object/from16 v7, p1

    .line 1355
    .line 1356
    move v4, v0

    .line 1357
    move-object v0, v10

    .line 1358
    move v5, v13

    .line 1359
    move v2, v14

    .line 1360
    move-object/from16 v1, v19

    .line 1361
    .line 1362
    move/from16 v3, v27

    .line 1363
    .line 1364
    move-object/from16 v8, v31

    .line 1365
    .line 1366
    move-object/from16 v10, v32

    .line 1367
    .line 1368
    move-object/from16 v11, v37

    .line 1369
    .line 1370
    move/from16 v13, v38

    .line 1371
    .line 1372
    goto/16 :goto_3

    .line 1373
    .line 1374
    :cond_3d
    const/4 v3, 0x0

    .line 1375
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v0

    .line 1379
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1380
    .line 1381
    .line 1382
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1383
    .line 1384
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1385
    .line 1386
    .line 1387
    throw v0

    .line 1388
    :cond_3e
    const/4 v3, 0x0

    .line 1389
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v0

    .line 1393
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1394
    .line 1395
    .line 1396
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1397
    .line 1398
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1399
    .line 1400
    .line 1401
    throw v0

    .line 1402
    :cond_3f
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1403
    .line 1404
    .line 1405
    move-result v1

    .line 1406
    if-nez v1, :cond_3c

    .line 1407
    .line 1408
    move-object/from16 v7, p1

    .line 1409
    .line 1410
    move v4, v0

    .line 1411
    move-object v0, v10

    .line 1412
    move v5, v13

    .line 1413
    move v2, v14

    .line 1414
    move-object/from16 v1, v19

    .line 1415
    .line 1416
    move/from16 v3, v27

    .line 1417
    .line 1418
    move-object/from16 v8, v31

    .line 1419
    .line 1420
    move-object/from16 v10, v32

    .line 1421
    .line 1422
    move-object/from16 v11, v37

    .line 1423
    .line 1424
    move/from16 v13, v38

    .line 1425
    .line 1426
    const/16 v21, 0x1

    .line 1427
    .line 1428
    goto/16 :goto_3

    .line 1429
    .line 1430
    :cond_40
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v1

    .line 1434
    instance-of v1, v1, Lx0/a;

    .line 1435
    .line 1436
    if-eqz v1, :cond_3b

    .line 1437
    .line 1438
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v1

    .line 1442
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    .line 1443
    .line 1444
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1445
    .line 1446
    .line 1447
    check-cast v1, Lx0/a;

    .line 1448
    .line 1449
    invoke-interface/range {v22 .. v22}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1450
    .line 1451
    .line 1452
    move-result-object v2

    .line 1453
    check-cast v2, Lx0/s;

    .line 1454
    .line 1455
    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v2

    .line 1459
    if-nez v2, :cond_41

    .line 1460
    .line 1461
    move-object/from16 v2, v18

    .line 1462
    .line 1463
    :cond_41
    if-ne v1, v2, :cond_43

    .line 1464
    .line 1465
    :cond_42
    const/4 v1, 0x1

    .line 1466
    goto :goto_24

    .line 1467
    :cond_43
    instance-of v3, v2, Lx0/a;

    .line 1468
    .line 1469
    if-nez v3, :cond_44

    .line 1470
    .line 1471
    :goto_23
    const/4 v1, 0x0

    .line 1472
    goto :goto_24

    .line 1473
    :cond_44
    check-cast v2, Lx0/a;

    .line 1474
    .line 1475
    iget-object v3, v2, Lx0/a;->a:Ljava/lang/String;

    .line 1476
    .line 1477
    iget-object v4, v1, Lx0/a;->a:Ljava/lang/String;

    .line 1478
    .line 1479
    invoke-static {v4, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1480
    .line 1481
    .line 1482
    move-result v3

    .line 1483
    if-nez v3, :cond_45

    .line 1484
    .line 1485
    goto :goto_23

    .line 1486
    :cond_45
    iget-object v2, v2, Lx0/a;->b:Lr1/c;

    .line 1487
    .line 1488
    iget-object v1, v1, Lx0/a;->b:Lr1/c;

    .line 1489
    .line 1490
    if-nez v1, :cond_46

    .line 1491
    .line 1492
    if-eqz v2, :cond_46

    .line 1493
    .line 1494
    goto :goto_23

    .line 1495
    :cond_46
    if-eqz v1, :cond_42

    .line 1496
    .line 1497
    if-nez v2, :cond_42

    .line 1498
    .line 1499
    goto :goto_23

    .line 1500
    :goto_24
    if-nez v1, :cond_3a

    .line 1501
    .line 1502
    goto/16 :goto_21

    .line 1503
    .line 1504
    :cond_47
    move v1, v2

    .line 1505
    move/from16 v27, v3

    .line 1506
    .line 1507
    move-object/from16 v31, v8

    .line 1508
    .line 1509
    move-object/from16 v32, v10

    .line 1510
    .line 1511
    move-object/from16 v37, v11

    .line 1512
    .line 1513
    move/from16 v38, v13

    .line 1514
    .line 1515
    const/4 v2, 0x1

    .line 1516
    const/16 v13, 0x8

    .line 1517
    .line 1518
    move-object v10, v0

    .line 1519
    move v0, v4

    .line 1520
    if-nez v21, :cond_4a

    .line 1521
    .line 1522
    invoke-virtual {v14}, Lx0/i;->iterator()Ljava/util/Iterator;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v3

    .line 1526
    :cond_48
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1527
    .line 1528
    .line 1529
    move-result v4

    .line 1530
    if-eqz v4, :cond_49

    .line 1531
    .line 1532
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v4

    .line 1536
    check-cast v4, Ljava/util/Map$Entry;

    .line 1537
    .line 1538
    invoke-virtual {v10}, Lx0/m;->i()Lx0/i;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v5

    .line 1542
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v4

    .line 1546
    check-cast v4, Lx0/s;

    .line 1547
    .line 1548
    iget-object v5, v5, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 1549
    .line 1550
    invoke-interface {v5, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1551
    .line 1552
    .line 1553
    move-result v4

    .line 1554
    if-nez v4, :cond_48

    .line 1555
    .line 1556
    move/from16 v21, v2

    .line 1557
    .line 1558
    goto :goto_25

    .line 1559
    :cond_49
    const/16 v21, 0x0

    .line 1560
    .line 1561
    :cond_4a
    :goto_25
    if-eqz v21, :cond_4b

    .line 1562
    .line 1563
    invoke-virtual {v6, v1}, Lr0/I;->w(I)I

    .line 1564
    .line 1565
    .line 1566
    move-result v1

    .line 1567
    const/4 v2, 0x0

    .line 1568
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v3

    .line 1572
    const/16 v4, 0x800

    .line 1573
    .line 1574
    invoke-static {v6, v1, v4, v3, v13}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 1575
    .line 1576
    .line 1577
    goto :goto_27

    .line 1578
    :cond_4b
    const/4 v2, 0x0

    .line 1579
    goto :goto_27

    .line 1580
    :cond_4c
    const-string v0, "no value for specified key"

    .line 1581
    .line 1582
    invoke-static {v0}, LY/h;->J(Ljava/lang/String;)V

    .line 1583
    .line 1584
    .line 1585
    throw v18

    .line 1586
    :cond_4d
    :goto_26
    move/from16 v27, v3

    .line 1587
    .line 1588
    move v0, v4

    .line 1589
    move-object/from16 v31, v8

    .line 1590
    .line 1591
    move-object/from16 v32, v10

    .line 1592
    .line 1593
    move-object/from16 v37, v11

    .line 1594
    .line 1595
    move/from16 v38, v13

    .line 1596
    .line 1597
    const/4 v2, 0x0

    .line 1598
    move v13, v5

    .line 1599
    :goto_27
    shr-long v16, v16, v13

    .line 1600
    .line 1601
    add-int/lit8 v3, v27, 0x1

    .line 1602
    .line 1603
    move-object/from16 v7, p1

    .line 1604
    .line 1605
    move v4, v0

    .line 1606
    move v5, v13

    .line 1607
    move-object/from16 v8, v31

    .line 1608
    .line 1609
    move-object/from16 v10, v32

    .line 1610
    .line 1611
    move-object/from16 v11, v37

    .line 1612
    .line 1613
    move/from16 v13, v38

    .line 1614
    .line 1615
    const/4 v12, 0x2

    .line 1616
    goto/16 :goto_1

    .line 1617
    .line 1618
    :cond_4e
    move v0, v4

    .line 1619
    move-object/from16 v31, v8

    .line 1620
    .line 1621
    move-object/from16 v32, v10

    .line 1622
    .line 1623
    move-object/from16 v37, v11

    .line 1624
    .line 1625
    move/from16 v38, v13

    .line 1626
    .line 1627
    const/4 v2, 0x0

    .line 1628
    move v13, v5

    .line 1629
    if-ne v0, v13, :cond_50

    .line 1630
    .line 1631
    move/from16 v0, v38

    .line 1632
    .line 1633
    goto :goto_28

    .line 1634
    :cond_4f
    move-object/from16 v31, v8

    .line 1635
    .line 1636
    move-object/from16 v32, v10

    .line 1637
    .line 1638
    move-object/from16 v37, v11

    .line 1639
    .line 1640
    const/4 v2, 0x0

    .line 1641
    move v0, v13

    .line 1642
    :goto_28
    if-eq v15, v0, :cond_50

    .line 1643
    .line 1644
    add-int/lit8 v15, v15, 0x1

    .line 1645
    .line 1646
    move-object/from16 v7, p1

    .line 1647
    .line 1648
    move v13, v0

    .line 1649
    move-object/from16 v8, v31

    .line 1650
    .line 1651
    move-object/from16 v10, v32

    .line 1652
    .line 1653
    move-object/from16 v11, v37

    .line 1654
    .line 1655
    const/4 v12, 0x2

    .line 1656
    goto/16 :goto_0

    .line 1657
    .line 1658
    :cond_50
    return-void
.end method

.method public final E(Lq0/D;Lj/s;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lq0/D;->D()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lr0/I;->d:Lr0/w;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lr0/g0;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v0, p1, Lq0/D;->y:LG/t;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LG/t;->f(I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    if-eqz p1, :cond_4

    .line 42
    .line 43
    iget-object v0, p1, Lq0/D;->y:LG/t;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, LG/t;->f(I)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_0

    .line 57
    :cond_4
    move-object p1, v2

    .line 58
    :goto_1
    if-eqz p1, :cond_a

    .line 59
    .line 60
    invoke-virtual {p1}, Lq0/D;->o()Lx0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_5

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_5
    iget-boolean v0, v0, Lx0/i;->e:Z

    .line 68
    .line 69
    const/4 v3, 0x1

    .line 70
    if-nez v0, :cond_8

    .line 71
    .line 72
    invoke-virtual {p1}, Lq0/D;->s()Lq0/D;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    :goto_2
    if-eqz v0, :cond_7

    .line 77
    .line 78
    invoke-virtual {v0}, Lq0/D;->o()Lx0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-eqz v4, :cond_6

    .line 83
    .line 84
    iget-boolean v4, v4, Lx0/i;->e:Z

    .line 85
    .line 86
    if-ne v4, v3, :cond_6

    .line 87
    .line 88
    move-object v2, v0

    .line 89
    goto :goto_3

    .line 90
    :cond_6
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_2

    .line 95
    :cond_7
    :goto_3
    if-eqz v2, :cond_8

    .line 96
    .line 97
    move-object p1, v2

    .line 98
    :cond_8
    iget p1, p1, Lq0/D;->e:I

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Lj/s;->a(I)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_9

    .line 105
    .line 106
    return-void

    .line 107
    :cond_9
    invoke-virtual {p0, p1}, Lr0/I;->w(I)I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    const/16 v0, 0x800

    .line 116
    .line 117
    invoke-static {p0, p1, v0, p2, v1}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 118
    .line 119
    .line 120
    :cond_a
    :goto_4
    return-void
.end method

.method public final F(Lq0/D;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lq0/D;->D()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lr0/I;->d:Lr0/w;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr0/w;->getAndroidViewsHandler$ui_release()Lr0/g0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lr0/g0;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget p1, p1, Lq0/D;->e:I

    .line 26
    .line 27
    iget-object v0, p0, Lr0/I;->q:Lj/r;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lj/r;->e(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lx0/g;

    .line 34
    .line 35
    iget-object v1, p0, Lr0/I;->r:Lj/r;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Lj/r;->e(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lx0/g;

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    const/16 v2, 0x1000

    .line 49
    .line 50
    invoke-virtual {p0, p1, v2}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object v2, v0, Lx0/g;->a:LD1/j;

    .line 57
    .line 58
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/Number;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    float-to-int v2, v2

    .line 69
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v0, Lx0/g;->b:LD1/j;

    .line 73
    .line 74
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    float-to-int v0, v0

    .line 85
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 86
    .line 87
    .line 88
    :cond_3
    if-eqz v1, :cond_4

    .line 89
    .line 90
    iget-object v0, v1, Lx0/g;->a:LD1/j;

    .line 91
    .line 92
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Ljava/lang/Number;

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    float-to-int v0, v0

    .line 103
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v1, Lx0/g;->b:LD1/j;

    .line 107
    .line 108
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Ljava/lang/Number;

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    float-to-int v0, v0

    .line 119
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 120
    .line 121
    .line 122
    :cond_4
    invoke-virtual {p0, p1}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final G(Lx0/m;IIZ)Z
    .locals 9

    .line 1
    iget-object v0, p1, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/h;->h:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {p1}, Lr0/Q;->a(Lx0/m;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p1, Lx0/m;->d:Lx0/i;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lx0/a;

    .line 27
    .line 28
    iget-object p1, p1, Lx0/a;->b:Lr1/c;

    .line 29
    .line 30
    check-cast p1, Lkotlin/jvm/functions/Function3;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p4

    .line 46
    invoke-interface {p1, p2, p3, p4}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    :cond_0
    return v2

    .line 57
    :cond_1
    if-ne p2, p3, :cond_2

    .line 58
    .line 59
    iget p4, p0, Lr0/I;->u:I

    .line 60
    .line 61
    if-ne p3, p4, :cond_2

    .line 62
    .line 63
    return v2

    .line 64
    :cond_2
    invoke-static {p1}, Lr0/I;->p(Lx0/m;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    if-nez v8, :cond_3

    .line 69
    .line 70
    return v2

    .line 71
    :cond_3
    if-ltz p2, :cond_4

    .line 72
    .line 73
    if-ne p2, p3, :cond_4

    .line 74
    .line 75
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-gt p3, p4, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    const/4 p2, -0x1

    .line 83
    :goto_0
    iput p2, p0, Lr0/I;->u:I

    .line 84
    .line 85
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    const/4 p3, 0x1

    .line 90
    if-lez p2, :cond_5

    .line 91
    .line 92
    move v2, p3

    .line 93
    :cond_5
    iget p1, p1, Lx0/m;->g:I

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Lr0/I;->w(I)I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    const/4 p2, 0x0

    .line 100
    if-eqz v2, :cond_6

    .line 101
    .line 102
    iget p4, p0, Lr0/I;->u:I

    .line 103
    .line 104
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p4

    .line 108
    move-object v5, p4

    .line 109
    goto :goto_1

    .line 110
    :cond_6
    move-object v5, p2

    .line 111
    :goto_1
    if-eqz v2, :cond_7

    .line 112
    .line 113
    iget p4, p0, Lr0/I;->u:I

    .line 114
    .line 115
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    move-object v6, p4

    .line 120
    goto :goto_2

    .line 121
    :cond_7
    move-object v6, p2

    .line 122
    :goto_2
    if-eqz v2, :cond_8

    .line 123
    .line 124
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    :cond_8
    move-object v7, p2

    .line 133
    move-object v3, p0

    .line 134
    invoke-virtual/range {v3 .. v8}, Lr0/I;->h(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-virtual {p0, p2}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1}, Lr0/I;->C(I)V

    .line 142
    .line 143
    .line 144
    return p3
.end method

.method public final H(ZLjava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lj/j;->a:Lj/r;

    .line 5
    .line 6
    new-instance v2, Lj/r;

    .line 7
    .line 8
    invoke-direct {v2}, Lj/r;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v3, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const/4 v6, 0x0

    .line 21
    :goto_0
    if-ge v6, v4, :cond_0

    .line 22
    .line 23
    move-object/from16 v7, p2

    .line 24
    .line 25
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    check-cast v8, Lx0/m;

    .line 30
    .line 31
    invoke-virtual {v0, v8, v3, v2}, Lr0/I;->i(Lx0/m;Ljava/util/ArrayList;Lj/r;)V

    .line 32
    .line 33
    .line 34
    add-int/2addr v6, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-ltz v6, :cond_5

    .line 46
    .line 47
    const/4 v7, 0x0

    .line 48
    :goto_1
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    check-cast v8, Lx0/m;

    .line 53
    .line 54
    if-eqz v7, :cond_4

    .line 55
    .line 56
    invoke-virtual {v8}, Lx0/m;->f()LY/e;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-virtual {v8}, Lx0/m;->f()LY/e;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    iget v9, v9, LY/e;->b:F

    .line 65
    .line 66
    iget v10, v10, LY/e;->d:F

    .line 67
    .line 68
    cmpl-float v11, v9, v10

    .line 69
    .line 70
    if-ltz v11, :cond_1

    .line 71
    .line 72
    move v11, v1

    .line 73
    goto :goto_2

    .line 74
    :cond_1
    const/4 v11, 0x0

    .line 75
    :goto_2
    invoke-static {v4}, Ls1/m;->G(Ljava/util/List;)I

    .line 76
    .line 77
    .line 78
    move-result v12

    .line 79
    if-ltz v12, :cond_4

    .line 80
    .line 81
    const/4 v13, 0x0

    .line 82
    :goto_3
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v14

    .line 86
    check-cast v14, Lr1/g;

    .line 87
    .line 88
    iget-object v14, v14, Lr1/g;->d:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v14, LY/e;

    .line 91
    .line 92
    iget v15, v14, LY/e;->b:F

    .line 93
    .line 94
    iget v5, v14, LY/e;->d:F

    .line 95
    .line 96
    cmpl-float v16, v15, v5

    .line 97
    .line 98
    if-ltz v16, :cond_2

    .line 99
    .line 100
    move/from16 v16, v1

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_2
    const/16 v16, 0x0

    .line 104
    .line 105
    :goto_4
    if-nez v11, :cond_3

    .line 106
    .line 107
    if-nez v16, :cond_3

    .line 108
    .line 109
    invoke-static {v9, v15}, Ljava/lang/Math;->max(FF)F

    .line 110
    .line 111
    .line 112
    move-result v15

    .line 113
    invoke-static {v10, v5}, Ljava/lang/Math;->min(FF)F

    .line 114
    .line 115
    .line 116
    move-result v16

    .line 117
    cmpg-float v15, v15, v16

    .line 118
    .line 119
    if-gez v15, :cond_3

    .line 120
    .line 121
    new-instance v11, LY/e;

    .line 122
    .line 123
    iget v12, v14, LY/e;->a:F

    .line 124
    .line 125
    const/4 v15, 0x0

    .line 126
    invoke-static {v12, v15}, Ljava/lang/Math;->max(FF)F

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    iget v15, v14, LY/e;->b:F

    .line 131
    .line 132
    invoke-static {v15, v9}, Ljava/lang/Math;->max(FF)F

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    iget v14, v14, LY/e;->c:F

    .line 137
    .line 138
    const/high16 v15, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 139
    .line 140
    invoke-static {v14, v15}, Ljava/lang/Math;->min(FF)F

    .line 141
    .line 142
    .line 143
    move-result v14

    .line 144
    invoke-static {v5, v10}, Ljava/lang/Math;->min(FF)F

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    invoke-direct {v11, v12, v9, v14, v5}, LY/e;-><init>(FFFF)V

    .line 149
    .line 150
    .line 151
    new-instance v5, Lr1/g;

    .line 152
    .line 153
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    check-cast v9, Lr1/g;

    .line 158
    .line 159
    iget-object v9, v9, Lr1/g;->e:Ljava/lang/Object;

    .line 160
    .line 161
    invoke-direct {v5, v11, v9}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v4, v13, v5}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    check-cast v5, Lr1/g;

    .line 172
    .line 173
    iget-object v5, v5, Lr1/g;->e:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v5, Ljava/util/List;

    .line 176
    .line 177
    invoke-interface {v5, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_3
    if-eq v13, v12, :cond_4

    .line 182
    .line 183
    add-int/2addr v13, v1

    .line 184
    goto :goto_3

    .line 185
    :cond_4
    invoke-virtual {v8}, Lx0/m;->f()LY/e;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    new-instance v9, Lr1/g;

    .line 190
    .line 191
    filled-new-array {v8}, [Lx0/m;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-static {v8}, Ls1/m;->I([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    invoke-direct {v9, v5, v8}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    :goto_5
    if-eq v7, v6, :cond_5

    .line 206
    .line 207
    add-int/2addr v7, v1

    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :cond_5
    sget-object v3, Lr0/C;->d:Lr0/C;

    .line 211
    .line 212
    invoke-static {v4, v3}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 213
    .line 214
    .line 215
    new-instance v3, Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    const/4 v6, 0x0

    .line 225
    :goto_6
    if-ge v6, v5, :cond_7

    .line 226
    .line 227
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    check-cast v7, Lr1/g;

    .line 232
    .line 233
    iget-object v8, v7, Lr1/g;->e:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v8, Ljava/util/List;

    .line 236
    .line 237
    if-eqz p1, :cond_6

    .line 238
    .line 239
    sget-object v9, Lr0/C;->c:Lr0/C;

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_6
    sget-object v9, Lr0/C;->b:Lr0/C;

    .line 243
    .line 244
    :goto_7
    new-instance v10, Lr0/G;

    .line 245
    .line 246
    invoke-direct {v10, v9}, Lr0/G;-><init>(Ljava/util/Comparator;)V

    .line 247
    .line 248
    .line 249
    new-instance v9, Lr0/G;

    .line 250
    .line 251
    invoke-direct {v9, v10}, Lr0/G;-><init>(Lr0/G;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v8, v9}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 255
    .line 256
    .line 257
    iget-object v7, v7, Lr1/g;->e:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v7, Ljava/util/Collection;

    .line 260
    .line 261
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 262
    .line 263
    .line 264
    add-int/2addr v6, v1

    .line 265
    goto :goto_6

    .line 266
    :cond_7
    new-instance v4, LA0/v;

    .line 267
    .line 268
    const/4 v5, 0x4

    .line 269
    invoke-direct {v4, v5}, LA0/v;-><init>(I)V

    .line 270
    .line 271
    .line 272
    invoke-static {v3, v4}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 273
    .line 274
    .line 275
    const/4 v5, 0x0

    .line 276
    :goto_8
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    if-gt v5, v4, :cond_a

    .line 281
    .line 282
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    check-cast v4, Lx0/m;

    .line 287
    .line 288
    iget v4, v4, Lx0/m;->g:I

    .line 289
    .line 290
    invoke-virtual {v2, v4}, Lj/r;->e(I)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    check-cast v4, Ljava/util/List;

    .line 295
    .line 296
    if-eqz v4, :cond_9

    .line 297
    .line 298
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    check-cast v6, Lx0/m;

    .line 303
    .line 304
    invoke-virtual {v0, v6}, Lr0/I;->r(Lx0/m;)Z

    .line 305
    .line 306
    .line 307
    move-result v6

    .line 308
    if-nez v6, :cond_8

    .line 309
    .line 310
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    goto :goto_9

    .line 314
    :cond_8
    add-int/2addr v5, v1

    .line 315
    :goto_9
    invoke-virtual {v3, v5, v4}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 316
    .line 317
    .line 318
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    add-int/2addr v5, v4

    .line 323
    goto :goto_8

    .line 324
    :cond_9
    add-int/2addr v5, v1

    .line 325
    goto :goto_8

    .line 326
    :cond_a
    return-object v3
.end method

.method public final J()V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lj/s;

    .line 4
    .line 5
    invoke-direct {v1}, Lj/s;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Lr0/I;->B:Lj/s;

    .line 9
    .line 10
    iget-object v3, v2, Lj/s;->b:[I

    .line 11
    .line 12
    iget-object v4, v2, Lj/s;->a:[J

    .line 13
    .line 14
    array-length v5, v4

    .line 15
    add-int/lit8 v5, v5, -0x2

    .line 16
    .line 17
    iget-object v6, v0, Lr0/I;->H:Lj/r;

    .line 18
    .line 19
    const/4 v12, 0x7

    .line 20
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    const/16 v15, 0x8

    .line 26
    .line 27
    if-ltz v5, :cond_7

    .line 28
    .line 29
    const/4 v7, 0x0

    .line 30
    :goto_0
    aget-wide v8, v4, v7

    .line 31
    .line 32
    not-long v10, v8

    .line 33
    shl-long/2addr v10, v12

    .line 34
    and-long/2addr v10, v8

    .line 35
    and-long/2addr v10, v13

    .line 36
    cmp-long v10, v10, v13

    .line 37
    .line 38
    if-eqz v10, :cond_6

    .line 39
    .line 40
    sub-int v10, v7, v5

    .line 41
    .line 42
    not-int v10, v10

    .line 43
    ushr-int/lit8 v10, v10, 0x1f

    .line 44
    .line 45
    rsub-int/lit8 v10, v10, 0x8

    .line 46
    .line 47
    const/4 v11, 0x0

    .line 48
    :goto_1
    if-ge v11, v10, :cond_5

    .line 49
    .line 50
    const-wide/16 v18, 0xff

    .line 51
    .line 52
    and-long v20, v8, v18

    .line 53
    .line 54
    const-wide/16 v16, 0x80

    .line 55
    .line 56
    cmp-long v20, v20, v16

    .line 57
    .line 58
    if-gez v20, :cond_4

    .line 59
    .line 60
    shl-int/lit8 v20, v7, 0x3

    .line 61
    .line 62
    add-int v20, v20, v11

    .line 63
    .line 64
    aget v13, v3, v20

    .line 65
    .line 66
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    invoke-virtual {v14, v13}, Lj/r;->e(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v14

    .line 74
    check-cast v14, Lr0/R0;

    .line 75
    .line 76
    const/16 v20, 0x0

    .line 77
    .line 78
    if-eqz v14, :cond_0

    .line 79
    .line 80
    iget-object v14, v14, Lr0/R0;->a:Lx0/m;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_0
    move-object/from16 v14, v20

    .line 84
    .line 85
    :goto_2
    if-eqz v14, :cond_1

    .line 86
    .line 87
    sget-object v12, Lx0/p;->d:Lx0/s;

    .line 88
    .line 89
    iget-object v14, v14, Lx0/m;->d:Lx0/i;

    .line 90
    .line 91
    iget-object v14, v14, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 92
    .line 93
    invoke-interface {v14, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    if-nez v12, :cond_4

    .line 98
    .line 99
    :cond_1
    invoke-virtual {v1, v13}, Lj/s;->a(I)Z

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v13}, Lj/r;->e(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    check-cast v12, Lr0/Q0;

    .line 107
    .line 108
    if-eqz v12, :cond_3

    .line 109
    .line 110
    iget-object v12, v12, Lr0/Q0;->a:Lx0/i;

    .line 111
    .line 112
    sget-object v14, Lx0/p;->d:Lx0/s;

    .line 113
    .line 114
    iget-object v12, v12, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 115
    .line 116
    invoke-virtual {v12, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v12

    .line 120
    if-nez v12, :cond_2

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_2
    move-object/from16 v20, v12

    .line 124
    .line 125
    :goto_3
    check-cast v20, Ljava/lang/String;

    .line 126
    .line 127
    :cond_3
    move-object/from16 v12, v20

    .line 128
    .line 129
    const/16 v14, 0x20

    .line 130
    .line 131
    invoke-virtual {v0, v12, v13, v14}, Lr0/I;->B(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    :cond_4
    shr-long/2addr v8, v15

    .line 135
    add-int/lit8 v11, v11, 0x1

    .line 136
    .line 137
    const/4 v12, 0x7

    .line 138
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_5
    if-ne v10, v15, :cond_7

    .line 145
    .line 146
    :cond_6
    if-eq v7, v5, :cond_7

    .line 147
    .line 148
    add-int/lit8 v7, v7, 0x1

    .line 149
    .line 150
    const/4 v12, 0x7

    .line 151
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_7
    iget-object v3, v1, Lj/s;->b:[I

    .line 158
    .line 159
    iget-object v1, v1, Lj/s;->a:[J

    .line 160
    .line 161
    array-length v4, v1

    .line 162
    add-int/lit8 v4, v4, -0x2

    .line 163
    .line 164
    if-ltz v4, :cond_f

    .line 165
    .line 166
    const/4 v5, 0x0

    .line 167
    :goto_4
    aget-wide v7, v1, v5

    .line 168
    .line 169
    not-long v9, v7

    .line 170
    const/4 v11, 0x7

    .line 171
    shl-long/2addr v9, v11

    .line 172
    and-long/2addr v9, v7

    .line 173
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    and-long/2addr v9, v11

    .line 179
    cmp-long v9, v9, v11

    .line 180
    .line 181
    if-eqz v9, :cond_e

    .line 182
    .line 183
    sub-int v9, v5, v4

    .line 184
    .line 185
    not-int v9, v9

    .line 186
    ushr-int/lit8 v9, v9, 0x1f

    .line 187
    .line 188
    rsub-int/lit8 v9, v9, 0x8

    .line 189
    .line 190
    const/4 v10, 0x0

    .line 191
    :goto_5
    if-ge v10, v9, :cond_d

    .line 192
    .line 193
    const-wide/16 v11, 0xff

    .line 194
    .line 195
    and-long v13, v7, v11

    .line 196
    .line 197
    const-wide/16 v11, 0x80

    .line 198
    .line 199
    cmp-long v13, v13, v11

    .line 200
    .line 201
    if-gez v13, :cond_c

    .line 202
    .line 203
    shl-int/lit8 v11, v5, 0x3

    .line 204
    .line 205
    add-int/2addr v11, v10

    .line 206
    aget v11, v3, v11

    .line 207
    .line 208
    invoke-static {v11}, Ljava/lang/Integer;->hashCode(I)I

    .line 209
    .line 210
    .line 211
    move-result v12

    .line 212
    const v13, -0x3361d2af    # -8.293031E7f

    .line 213
    .line 214
    .line 215
    mul-int/2addr v12, v13

    .line 216
    shl-int/lit8 v13, v12, 0x10

    .line 217
    .line 218
    xor-int/2addr v12, v13

    .line 219
    and-int/lit8 v13, v12, 0x7f

    .line 220
    .line 221
    iget v14, v2, Lj/s;->c:I

    .line 222
    .line 223
    const/16 v20, 0x7

    .line 224
    .line 225
    ushr-int/lit8 v12, v12, 0x7

    .line 226
    .line 227
    and-int/2addr v12, v14

    .line 228
    const/16 v20, 0x0

    .line 229
    .line 230
    :goto_6
    iget-object v15, v2, Lj/s;->a:[J

    .line 231
    .line 232
    shr-int/lit8 v23, v12, 0x3

    .line 233
    .line 234
    and-int/lit8 v24, v12, 0x7

    .line 235
    .line 236
    move-object/from16 v25, v1

    .line 237
    .line 238
    shl-int/lit8 v1, v24, 0x3

    .line 239
    .line 240
    aget-wide v26, v15, v23

    .line 241
    .line 242
    ushr-long v26, v26, v1

    .line 243
    .line 244
    add-int/lit8 v23, v23, 0x1

    .line 245
    .line 246
    aget-wide v23, v15, v23

    .line 247
    .line 248
    rsub-int/lit8 v15, v1, 0x40

    .line 249
    .line 250
    shl-long v23, v23, v15

    .line 251
    .line 252
    int-to-long v0, v1

    .line 253
    neg-long v0, v0

    .line 254
    const/16 v15, 0x3f

    .line 255
    .line 256
    shr-long/2addr v0, v15

    .line 257
    and-long v0, v23, v0

    .line 258
    .line 259
    or-long v0, v26, v0

    .line 260
    .line 261
    move-object v15, v3

    .line 262
    move/from16 v23, v4

    .line 263
    .line 264
    int-to-long v3, v13

    .line 265
    const-wide v26, 0x101010101010101L

    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    mul-long v3, v3, v26

    .line 271
    .line 272
    xor-long/2addr v3, v0

    .line 273
    sub-long v26, v3, v26

    .line 274
    .line 275
    not-long v3, v3

    .line 276
    and-long v3, v26, v3

    .line 277
    .line 278
    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    and-long v3, v3, v21

    .line 284
    .line 285
    :goto_7
    const-wide/16 v26, 0x0

    .line 286
    .line 287
    cmp-long v24, v3, v26

    .line 288
    .line 289
    if-eqz v24, :cond_9

    .line 290
    .line 291
    invoke-static {v3, v4}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 292
    .line 293
    .line 294
    move-result v24

    .line 295
    shr-int/lit8 v24, v24, 0x3

    .line 296
    .line 297
    add-int v24, v12, v24

    .line 298
    .line 299
    and-int v24, v24, v14

    .line 300
    .line 301
    move/from16 v28, v13

    .line 302
    .line 303
    iget-object v13, v2, Lj/s;->b:[I

    .line 304
    .line 305
    aget v13, v13, v24

    .line 306
    .line 307
    if-ne v13, v11, :cond_8

    .line 308
    .line 309
    :goto_8
    move/from16 v0, v24

    .line 310
    .line 311
    goto :goto_9

    .line 312
    :cond_8
    const-wide/16 v26, 0x1

    .line 313
    .line 314
    sub-long v26, v3, v26

    .line 315
    .line 316
    and-long v3, v3, v26

    .line 317
    .line 318
    move/from16 v13, v28

    .line 319
    .line 320
    goto :goto_7

    .line 321
    :cond_9
    move/from16 v28, v13

    .line 322
    .line 323
    not-long v3, v0

    .line 324
    const/4 v13, 0x6

    .line 325
    shl-long/2addr v3, v13

    .line 326
    and-long/2addr v0, v3

    .line 327
    const-wide v3, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    and-long/2addr v0, v3

    .line 333
    cmp-long v0, v0, v26

    .line 334
    .line 335
    if-eqz v0, :cond_b

    .line 336
    .line 337
    const/16 v24, -0x1

    .line 338
    .line 339
    goto :goto_8

    .line 340
    :goto_9
    if-ltz v0, :cond_a

    .line 341
    .line 342
    invoke-virtual {v2, v0}, Lj/s;->f(I)V

    .line 343
    .line 344
    .line 345
    :cond_a
    const/16 v0, 0x8

    .line 346
    .line 347
    goto :goto_a

    .line 348
    :cond_b
    const/16 v0, 0x8

    .line 349
    .line 350
    add-int/lit8 v20, v20, 0x8

    .line 351
    .line 352
    add-int v12, v12, v20

    .line 353
    .line 354
    and-int/2addr v12, v14

    .line 355
    move-object/from16 v0, p0

    .line 356
    .line 357
    move-object v3, v15

    .line 358
    move/from16 v4, v23

    .line 359
    .line 360
    move-object/from16 v1, v25

    .line 361
    .line 362
    move/from16 v13, v28

    .line 363
    .line 364
    goto/16 :goto_6

    .line 365
    .line 366
    :cond_c
    move-object/from16 v25, v1

    .line 367
    .line 368
    move/from16 v23, v4

    .line 369
    .line 370
    move v0, v15

    .line 371
    move-object v15, v3

    .line 372
    :goto_a
    shr-long/2addr v7, v0

    .line 373
    add-int/lit8 v10, v10, 0x1

    .line 374
    .line 375
    move-object v3, v15

    .line 376
    move/from16 v4, v23

    .line 377
    .line 378
    move-object/from16 v1, v25

    .line 379
    .line 380
    move v15, v0

    .line 381
    move-object/from16 v0, p0

    .line 382
    .line 383
    goto/16 :goto_5

    .line 384
    .line 385
    :cond_d
    move-object/from16 v25, v1

    .line 386
    .line 387
    move/from16 v23, v4

    .line 388
    .line 389
    move v0, v15

    .line 390
    move-object v15, v3

    .line 391
    if-ne v9, v0, :cond_f

    .line 392
    .line 393
    move/from16 v4, v23

    .line 394
    .line 395
    goto :goto_b

    .line 396
    :cond_e
    move-object/from16 v25, v1

    .line 397
    .line 398
    move-object v15, v3

    .line 399
    :goto_b
    if-eq v5, v4, :cond_f

    .line 400
    .line 401
    add-int/lit8 v5, v5, 0x1

    .line 402
    .line 403
    move-object/from16 v0, p0

    .line 404
    .line 405
    move-object v3, v15

    .line 406
    move-object/from16 v1, v25

    .line 407
    .line 408
    const/16 v15, 0x8

    .line 409
    .line 410
    goto/16 :goto_4

    .line 411
    .line 412
    :cond_f
    invoke-virtual {v6}, Lj/r;->a()V

    .line 413
    .line 414
    .line 415
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    iget-object v1, v0, Lj/r;->b:[I

    .line 420
    .line 421
    iget-object v3, v0, Lj/r;->c:[Ljava/lang/Object;

    .line 422
    .line 423
    iget-object v0, v0, Lj/r;->a:[J

    .line 424
    .line 425
    array-length v4, v0

    .line 426
    add-int/lit8 v4, v4, -0x2

    .line 427
    .line 428
    if-ltz v4, :cond_14

    .line 429
    .line 430
    const/4 v5, 0x0

    .line 431
    :goto_c
    aget-wide v7, v0, v5

    .line 432
    .line 433
    not-long v9, v7

    .line 434
    const/4 v11, 0x7

    .line 435
    shl-long/2addr v9, v11

    .line 436
    and-long/2addr v9, v7

    .line 437
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    and-long/2addr v9, v12

    .line 443
    cmp-long v9, v9, v12

    .line 444
    .line 445
    if-eqz v9, :cond_13

    .line 446
    .line 447
    sub-int v9, v5, v4

    .line 448
    .line 449
    not-int v9, v9

    .line 450
    ushr-int/lit8 v9, v9, 0x1f

    .line 451
    .line 452
    const/16 v10, 0x8

    .line 453
    .line 454
    rsub-int/lit8 v15, v9, 0x8

    .line 455
    .line 456
    const/4 v9, 0x0

    .line 457
    :goto_d
    if-ge v9, v15, :cond_12

    .line 458
    .line 459
    const-wide/16 v18, 0xff

    .line 460
    .line 461
    and-long v20, v7, v18

    .line 462
    .line 463
    const-wide/16 v16, 0x80

    .line 464
    .line 465
    cmp-long v10, v20, v16

    .line 466
    .line 467
    if-gez v10, :cond_11

    .line 468
    .line 469
    shl-int/lit8 v10, v5, 0x3

    .line 470
    .line 471
    add-int/2addr v10, v9

    .line 472
    aget v14, v1, v10

    .line 473
    .line 474
    aget-object v10, v3, v10

    .line 475
    .line 476
    check-cast v10, Lr0/R0;

    .line 477
    .line 478
    iget-object v11, v10, Lr0/R0;->a:Lx0/m;

    .line 479
    .line 480
    iget-object v11, v11, Lx0/m;->d:Lx0/i;

    .line 481
    .line 482
    sget-object v12, Lx0/p;->d:Lx0/s;

    .line 483
    .line 484
    iget-object v11, v11, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 485
    .line 486
    invoke-interface {v11, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v11

    .line 490
    iget-object v10, v10, Lr0/R0;->a:Lx0/m;

    .line 491
    .line 492
    if-eqz v11, :cond_10

    .line 493
    .line 494
    invoke-virtual {v2, v14}, Lj/s;->a(I)Z

    .line 495
    .line 496
    .line 497
    move-result v11

    .line 498
    if-eqz v11, :cond_10

    .line 499
    .line 500
    iget-object v11, v10, Lx0/m;->d:Lx0/i;

    .line 501
    .line 502
    invoke-virtual {v11, v12}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v11

    .line 506
    check-cast v11, Ljava/lang/String;

    .line 507
    .line 508
    const/16 v12, 0x10

    .line 509
    .line 510
    move-object/from16 v13, p0

    .line 511
    .line 512
    invoke-virtual {v13, v11, v14, v12}, Lr0/I;->B(Ljava/lang/String;II)V

    .line 513
    .line 514
    .line 515
    goto :goto_e

    .line 516
    :cond_10
    move-object/from16 v13, p0

    .line 517
    .line 518
    :goto_e
    new-instance v11, Lr0/Q0;

    .line 519
    .line 520
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 521
    .line 522
    .line 523
    move-result-object v12

    .line 524
    invoke-direct {v11, v10, v12}, Lr0/Q0;-><init>(Lx0/m;Lj/r;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v6, v14, v11}, Lj/r;->h(ILjava/lang/Object;)V

    .line 528
    .line 529
    .line 530
    :goto_f
    const/16 v10, 0x8

    .line 531
    .line 532
    goto :goto_10

    .line 533
    :cond_11
    move-object/from16 v13, p0

    .line 534
    .line 535
    goto :goto_f

    .line 536
    :goto_10
    shr-long/2addr v7, v10

    .line 537
    add-int/lit8 v9, v9, 0x1

    .line 538
    .line 539
    const/4 v11, 0x7

    .line 540
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    goto :goto_d

    .line 546
    :cond_12
    const/16 v10, 0x8

    .line 547
    .line 548
    const-wide/16 v16, 0x80

    .line 549
    .line 550
    const-wide/16 v18, 0xff

    .line 551
    .line 552
    move-object/from16 v13, p0

    .line 553
    .line 554
    if-ne v15, v10, :cond_15

    .line 555
    .line 556
    goto :goto_11

    .line 557
    :cond_13
    const/16 v10, 0x8

    .line 558
    .line 559
    const-wide/16 v16, 0x80

    .line 560
    .line 561
    const-wide/16 v18, 0xff

    .line 562
    .line 563
    move-object/from16 v13, p0

    .line 564
    .line 565
    :goto_11
    if-eq v5, v4, :cond_15

    .line 566
    .line 567
    add-int/lit8 v5, v5, 0x1

    .line 568
    .line 569
    goto/16 :goto_c

    .line 570
    .line 571
    :cond_14
    move-object/from16 v13, p0

    .line 572
    .line 573
    :cond_15
    new-instance v0, Lr0/Q0;

    .line 574
    .line 575
    iget-object v1, v13, Lr0/I;->d:Lr0/w;

    .line 576
    .line 577
    invoke-virtual {v1}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 578
    .line 579
    .line 580
    move-result-object v1

    .line 581
    invoke-virtual {v1}, Lx0/n;->a()Lx0/m;

    .line 582
    .line 583
    .line 584
    move-result-object v1

    .line 585
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    invoke-direct {v0, v1, v2}, Lr0/Q0;-><init>(Lx0/m;Lj/r;)V

    .line 590
    .line 591
    .line 592
    iput-object v0, v13, Lr0/I;->I:Lr0/Q0;

    .line 593
    .line 594
    return-void
.end method

.method public final a(Landroid/view/View;)Ly/s;
    .locals 0

    .line 1
    iget-object p1, p0, Lr0/I;->m:Ly/s;

    .line 2
    .line 3
    return-object p1
.end method

.method public final b(ILZ0/e;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4, v1}, Lj/r;->e(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Lr0/R0;

    .line 18
    .line 19
    if-eqz v4, :cond_12

    .line 20
    .line 21
    iget-object v4, v4, Lr0/R0;->a:Lx0/m;

    .line 22
    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto/16 :goto_a

    .line 26
    .line 27
    :cond_0
    invoke-static {v4}, Lr0/I;->p(Lx0/m;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    iget-object v6, v0, Lr0/I;->E:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v2, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/4 v7, -0x1

    .line 38
    move-object/from16 v8, p2

    .line 39
    .line 40
    iget-object v8, v8, LZ0/e;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 41
    .line 42
    if-eqz v6, :cond_2

    .line 43
    .line 44
    iget-object v3, v0, Lr0/I;->C:Lj/p;

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Lj/p;->c(I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-ltz v1, :cond_1

    .line 51
    .line 52
    iget-object v3, v3, Lj/p;->c:[I

    .line 53
    .line 54
    aget v1, v3, v1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move v1, v7

    .line 58
    :goto_0
    if-eq v1, v7, :cond_12

    .line 59
    .line 60
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_a

    .line 68
    .line 69
    :cond_2
    iget-object v6, v0, Lr0/I;->F:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v2, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-eqz v6, :cond_4

    .line 76
    .line 77
    iget-object v3, v0, Lr0/I;->D:Lj/p;

    .line 78
    .line 79
    invoke-virtual {v3, v1}, Lj/p;->c(I)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-ltz v1, :cond_3

    .line 84
    .line 85
    iget-object v3, v3, Lj/p;->c:[I

    .line 86
    .line 87
    aget v1, v3, v1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    move v1, v7

    .line 91
    :goto_1
    if-eq v1, v7, :cond_12

    .line 92
    .line 93
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_a

    .line 101
    .line 102
    :cond_4
    sget-object v1, Lx0/h;->a:Lx0/s;

    .line 103
    .line 104
    iget-object v6, v4, Lx0/m;->d:Lx0/i;

    .line 105
    .line 106
    iget-object v9, v6, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 107
    .line 108
    invoke-interface {v9, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    const/4 v10, 0x0

    .line 113
    if-eqz v1, :cond_f

    .line 114
    .line 115
    if-eqz v3, :cond_f

    .line 116
    .line 117
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    .line 118
    .line 119
    invoke-static {v2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_f

    .line 124
    .line 125
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"

    .line 126
    .line 127
    invoke-virtual {v3, v1, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    const-string v9, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"

    .line 132
    .line 133
    invoke-virtual {v3, v9, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-lez v3, :cond_e

    .line 138
    .line 139
    if-ltz v1, :cond_e

    .line 140
    .line 141
    if-eqz v5, :cond_5

    .line 142
    .line 143
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    goto :goto_2

    .line 148
    :cond_5
    const v5, 0x7fffffff

    .line 149
    .line 150
    .line 151
    :goto_2
    if-lt v1, v5, :cond_6

    .line 152
    .line 153
    goto/16 :goto_8

    .line 154
    .line 155
    :cond_6
    invoke-static {v6}, Lr0/Q;->g(Lx0/i;)Lz0/D;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    if-nez v5, :cond_7

    .line 160
    .line 161
    return-void

    .line 162
    :cond_7
    new-instance v6, Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 165
    .line 166
    .line 167
    const/4 v7, 0x0

    .line 168
    move v9, v7

    .line 169
    :goto_3
    if-ge v9, v3, :cond_d

    .line 170
    .line 171
    add-int v11, v1, v9

    .line 172
    .line 173
    iget-object v12, v5, Lz0/D;->a:Lz0/C;

    .line 174
    .line 175
    iget-object v12, v12, Lz0/C;->a:Lz0/f;

    .line 176
    .line 177
    iget-object v12, v12, Lz0/f;->a:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    if-lt v11, v12, :cond_8

    .line 184
    .line 185
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    goto :goto_7

    .line 189
    :cond_8
    invoke-virtual {v5, v11}, Lz0/D;->b(I)LY/e;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    invoke-virtual {v4}, Lx0/m;->c()Lq0/Z;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    const-wide/16 v13, 0x0

    .line 198
    .line 199
    if-eqz v12, :cond_a

    .line 200
    .line 201
    invoke-virtual {v12}, Lq0/Z;->I0()LS/p;

    .line 202
    .line 203
    .line 204
    move-result-object v15

    .line 205
    iget-boolean v15, v15, LS/p;->p:Z

    .line 206
    .line 207
    if-eqz v15, :cond_9

    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_9
    move-object v12, v10

    .line 211
    :goto_4
    if-eqz v12, :cond_a

    .line 212
    .line 213
    invoke-virtual {v12, v13, v14}, Lq0/Z;->M(J)J

    .line 214
    .line 215
    .line 216
    move-result-wide v13

    .line 217
    :cond_a
    invoke-virtual {v11, v13, v14}, LY/e;->h(J)LY/e;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    invoke-virtual {v4}, Lx0/m;->e()LY/e;

    .line 222
    .line 223
    .line 224
    move-result-object v12

    .line 225
    invoke-virtual {v11, v12}, LY/e;->f(LY/e;)Z

    .line 226
    .line 227
    .line 228
    move-result v13

    .line 229
    if-eqz v13, :cond_b

    .line 230
    .line 231
    invoke-virtual {v11, v12}, LY/e;->d(LY/e;)LY/e;

    .line 232
    .line 233
    .line 234
    move-result-object v11

    .line 235
    goto :goto_5

    .line 236
    :cond_b
    move-object v11, v10

    .line 237
    :goto_5
    if-eqz v11, :cond_c

    .line 238
    .line 239
    iget v12, v11, LY/e;->a:F

    .line 240
    .line 241
    iget v13, v11, LY/e;->b:F

    .line 242
    .line 243
    invoke-static {v12, v13}, LY/d;->z(FF)J

    .line 244
    .line 245
    .line 246
    move-result-wide v12

    .line 247
    iget-object v14, v0, Lr0/I;->d:Lr0/w;

    .line 248
    .line 249
    invoke-virtual {v14, v12, v13}, Lr0/w;->s(J)J

    .line 250
    .line 251
    .line 252
    move-result-wide v12

    .line 253
    iget v15, v11, LY/e;->c:F

    .line 254
    .line 255
    iget v11, v11, LY/e;->d:F

    .line 256
    .line 257
    invoke-static {v15, v11}, LY/d;->z(FF)J

    .line 258
    .line 259
    .line 260
    move-result-wide v10

    .line 261
    invoke-virtual {v14, v10, v11}, Lr0/w;->s(J)J

    .line 262
    .line 263
    .line 264
    move-result-wide v10

    .line 265
    new-instance v14, Landroid/graphics/RectF;

    .line 266
    .line 267
    invoke-static {v12, v13}, LY/c;->d(J)F

    .line 268
    .line 269
    .line 270
    move-result v15

    .line 271
    invoke-static {v12, v13}, LY/c;->e(J)F

    .line 272
    .line 273
    .line 274
    move-result v12

    .line 275
    invoke-static {v10, v11}, LY/c;->d(J)F

    .line 276
    .line 277
    .line 278
    move-result v13

    .line 279
    invoke-static {v10, v11}, LY/c;->e(J)F

    .line 280
    .line 281
    .line 282
    move-result v10

    .line 283
    invoke-direct {v14, v15, v12, v13, v10}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 284
    .line 285
    .line 286
    goto :goto_6

    .line 287
    :cond_c
    const/4 v14, 0x0

    .line 288
    :goto_6
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    :goto_7
    add-int/lit8 v9, v9, 0x1

    .line 292
    .line 293
    const/4 v10, 0x0

    .line 294
    goto :goto_3

    .line 295
    :cond_d
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    new-array v3, v7, [Landroid/graphics/RectF;

    .line 300
    .line 301
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    check-cast v3, [Landroid/os/Parcelable;

    .line 306
    .line 307
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 308
    .line 309
    .line 310
    goto :goto_a

    .line 311
    :cond_e
    :goto_8
    const-string v1, "AccessibilityDelegate"

    .line 312
    .line 313
    const-string v2, "Invalid arguments for accessibility character locations"

    .line 314
    .line 315
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_f
    sget-object v1, Lx0/p;->t:Lx0/s;

    .line 320
    .line 321
    invoke-interface {v9, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v5

    .line 325
    if-eqz v5, :cond_11

    .line 326
    .line 327
    if-eqz v3, :cond_11

    .line 328
    .line 329
    const-string v3, "androidx.compose.ui.semantics.testTag"

    .line 330
    .line 331
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    if-eqz v3, :cond_11

    .line 336
    .line 337
    invoke-virtual {v9, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    if-nez v1, :cond_10

    .line 342
    .line 343
    const/4 v10, 0x0

    .line 344
    goto :goto_9

    .line 345
    :cond_10
    move-object v10, v1

    .line 346
    :goto_9
    check-cast v10, Ljava/lang/String;

    .line 347
    .line 348
    if-eqz v10, :cond_12

    .line 349
    .line 350
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-virtual {v1, v2, v10}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    goto :goto_a

    .line 358
    :cond_11
    const-string v1, "androidx.compose.ui.semantics.id"

    .line 359
    .line 360
    invoke-static {v2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-eqz v1, :cond_12

    .line 365
    .line 366
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    iget v3, v4, Lx0/m;->g:I

    .line 371
    .line 372
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 373
    .line 374
    .line 375
    :cond_12
    :goto_a
    return-void
.end method

.method public final c(Lr0/R0;)Landroid/graphics/Rect;
    .locals 7

    .line 1
    iget-object p1, p1, Lr0/R0;->b:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    invoke-static {v0, v1}, LY/d;->z(FF)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iget-object v2, p0, Lr0/I;->d:Lr0/w;

    .line 14
    .line 15
    invoke-virtual {v2, v0, v1}, Lr0/w;->s(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iget v3, p1, Landroid/graphics/Rect;->right:I

    .line 20
    .line 21
    int-to-float v3, v3

    .line 22
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 23
    .line 24
    int-to-float p1, p1

    .line 25
    invoke-static {v3, p1}, LY/d;->z(FF)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    invoke-virtual {v2, v3, v4}, Lr0/w;->s(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    new-instance p1, Landroid/graphics/Rect;

    .line 34
    .line 35
    invoke-static {v0, v1}, LY/c;->d(J)F

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    float-to-double v4, v4

    .line 40
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    double-to-float v4, v4

    .line 45
    float-to-int v4, v4

    .line 46
    invoke-static {v0, v1}, LY/c;->e(J)F

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    float-to-double v0, v0

    .line 51
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    double-to-float v0, v0

    .line 56
    float-to-int v0, v0

    .line 57
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    float-to-double v5, v1

    .line 62
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 63
    .line 64
    .line 65
    move-result-wide v5

    .line 66
    double-to-float v1, v5

    .line 67
    float-to-int v1, v1

    .line 68
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    float-to-double v2, v2

    .line 73
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    double-to-float v2, v2

    .line 78
    float-to-int v2, v2

    .line 79
    invoke-direct {p1, v4, v0, v1, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 80
    .line 81
    .line 82
    return-object p1
.end method

.method public final d(Lx1/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p1, Lr0/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lr0/E;

    .line 7
    .line 8
    iget v1, v0, Lr0/E;->l:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lr0/E;->l:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lr0/E;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lr0/E;-><init>(Lr0/I;Lx1/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lr0/E;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, Lr0/E;->l:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object v2, v0, Lr0/E;->i:LO1/a;

    .line 40
    .line 41
    iget-object v5, v0, Lr0/E;->h:Lj/s;

    .line 42
    .line 43
    iget-object v6, v0, Lr0/E;->g:Lr0/I;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1

    .line 61
    :cond_2
    iget-object v2, v0, Lr0/E;->i:LO1/a;

    .line 62
    .line 63
    iget-object v5, v0, Lr0/E;->h:Lj/s;

    .line 64
    .line 65
    iget-object v6, v0, Lr0/E;->g:Lr0/I;

    .line 66
    .line 67
    :try_start_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :try_start_2
    new-instance p1, Lj/s;

    .line 75
    .line 76
    invoke-direct {p1}, Lj/s;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object v2, p0, Lr0/I;->x:LO1/b;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    new-instance v5, LO1/a;

    .line 85
    .line 86
    invoke-direct {v5, v2}, LO1/a;-><init>(LO1/b;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 87
    .line 88
    .line 89
    move-object v6, p0

    .line 90
    :goto_1
    :try_start_3
    iput-object v6, v0, Lr0/E;->g:Lr0/I;

    .line 91
    .line 92
    iput-object p1, v0, Lr0/E;->h:Lj/s;

    .line 93
    .line 94
    iput-object v5, v0, Lr0/E;->i:LO1/a;

    .line 95
    .line 96
    iput v3, v0, Lr0/E;->l:I

    .line 97
    .line 98
    invoke-virtual {v5, v0}, LO1/a;->b(Lx1/c;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-ne v2, v1, :cond_4

    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_4
    move-object v10, v5

    .line 106
    move-object v5, p1

    .line 107
    move-object p1, v2

    .line 108
    move-object v2, v10

    .line 109
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_8

    .line 116
    .line 117
    invoke-virtual {v2}, LO1/a;->c()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v6}, Lr0/I;->q()Z

    .line 121
    .line 122
    .line 123
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 124
    iget-object v7, v6, Lr0/I;->w:Lj/g;

    .line 125
    .line 126
    if-eqz p1, :cond_7

    .line 127
    .line 128
    :try_start_4
    iget p1, v7, Lj/g;->f:I

    .line 129
    .line 130
    const/4 v8, 0x0

    .line 131
    :goto_3
    if-ge v8, p1, :cond_5

    .line 132
    .line 133
    iget-object v9, v7, Lj/g;->e:[Ljava/lang/Object;

    .line 134
    .line 135
    aget-object v9, v9, v8

    .line 136
    .line 137
    check-cast v9, Lq0/D;

    .line 138
    .line 139
    invoke-virtual {v6, v9, v5}, Lr0/I;->E(Lq0/D;Lj/s;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v6, v9}, Lr0/I;->F(Lq0/D;)V

    .line 143
    .line 144
    .line 145
    add-int/lit8 v8, v8, 0x1

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_5
    invoke-virtual {v5}, Lj/s;->b()V

    .line 149
    .line 150
    .line 151
    iget-boolean p1, v6, Lr0/I;->J:Z

    .line 152
    .line 153
    if-nez p1, :cond_6

    .line 154
    .line 155
    iput-boolean v3, v6, Lr0/I;->J:Z

    .line 156
    .line 157
    iget-object p1, v6, Lr0/I;->l:Landroid/os/Handler;

    .line 158
    .line 159
    iget-object v8, v6, Lr0/I;->K:LC/t;

    .line 160
    .line 161
    invoke-virtual {p1, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 162
    .line 163
    .line 164
    :cond_6
    invoke-virtual {v7}, Lj/g;->clear()V

    .line 165
    .line 166
    .line 167
    iget-object p1, v6, Lr0/I;->q:Lj/r;

    .line 168
    .line 169
    invoke-virtual {p1}, Lj/r;->a()V

    .line 170
    .line 171
    .line 172
    iget-object p1, v6, Lr0/I;->r:Lj/r;

    .line 173
    .line 174
    invoke-virtual {p1}, Lj/r;->a()V

    .line 175
    .line 176
    .line 177
    iget-wide v7, v6, Lr0/I;->h:J

    .line 178
    .line 179
    iput-object v6, v0, Lr0/E;->g:Lr0/I;

    .line 180
    .line 181
    iput-object v5, v0, Lr0/E;->h:Lj/s;

    .line 182
    .line 183
    iput-object v2, v0, Lr0/E;->i:LO1/a;

    .line 184
    .line 185
    iput v4, v0, Lr0/E;->l:I

    .line 186
    .line 187
    invoke-static {v7, v8, v0}, LM1/x;->e(JLx1/c;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 191
    if-ne p1, v1, :cond_7

    .line 192
    .line 193
    return-object v1

    .line 194
    :cond_7
    :goto_4
    move-object p1, v5

    .line 195
    move-object v5, v2

    .line 196
    goto :goto_1

    .line 197
    :cond_8
    iget-object p1, v6, Lr0/I;->w:Lj/g;

    .line 198
    .line 199
    invoke-virtual {p1}, Lj/g;->clear()V

    .line 200
    .line 201
    .line 202
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 203
    .line 204
    return-object p1

    .line 205
    :goto_5
    move-object v6, p0

    .line 206
    goto :goto_6

    .line 207
    :catchall_1
    move-exception p1

    .line 208
    goto :goto_5

    .line 209
    :goto_6
    iget-object v0, v6, Lr0/I;->w:Lj/g;

    .line 210
    .line 211
    invoke-virtual {v0}, Lj/g;->clear()V

    .line 212
    .line 213
    .line 214
    throw p1
.end method

.method public final e(ZIJ)Z
    .locals 21

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    return v3

    .line 25
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    move-wide/from16 v6, p3

    .line 35
    .line 36
    invoke-static {v6, v7, v4, v5}, LY/c;->b(JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_10

    .line 41
    .line 42
    invoke-static/range {p3 .. p4}, LY/c;->f(J)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    goto/16 :goto_9

    .line 49
    .line 50
    :cond_1
    const/4 v4, 0x1

    .line 51
    if-ne v0, v4, :cond_2

    .line 52
    .line 53
    sget-object v0, Lx0/p;->p:Lx0/s;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    if-nez v0, :cond_f

    .line 57
    .line 58
    sget-object v0, Lx0/p;->o:Lx0/s;

    .line 59
    .line 60
    :goto_0
    iget-object v5, v2, Lj/r;->c:[Ljava/lang/Object;

    .line 61
    .line 62
    iget-object v2, v2, Lj/r;->a:[J

    .line 63
    .line 64
    array-length v8, v2

    .line 65
    add-int/lit8 v8, v8, -0x2

    .line 66
    .line 67
    if-ltz v8, :cond_10

    .line 68
    .line 69
    move v9, v3

    .line 70
    move v10, v9

    .line 71
    :goto_1
    aget-wide v11, v2, v9

    .line 72
    .line 73
    not-long v13, v11

    .line 74
    const/4 v15, 0x7

    .line 75
    shl-long/2addr v13, v15

    .line 76
    and-long/2addr v13, v11

    .line 77
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    and-long/2addr v13, v15

    .line 83
    cmp-long v13, v13, v15

    .line 84
    .line 85
    if-eqz v13, :cond_d

    .line 86
    .line 87
    sub-int v13, v9, v8

    .line 88
    .line 89
    not-int v13, v13

    .line 90
    ushr-int/lit8 v13, v13, 0x1f

    .line 91
    .line 92
    const/16 v14, 0x8

    .line 93
    .line 94
    rsub-int/lit8 v13, v13, 0x8

    .line 95
    .line 96
    move v15, v3

    .line 97
    :goto_2
    if-ge v15, v13, :cond_c

    .line 98
    .line 99
    const-wide/16 v16, 0xff

    .line 100
    .line 101
    and-long v16, v11, v16

    .line 102
    .line 103
    const-wide/16 v18, 0x80

    .line 104
    .line 105
    cmp-long v16, v16, v18

    .line 106
    .line 107
    if-gez v16, :cond_b

    .line 108
    .line 109
    shl-int/lit8 v16, v9, 0x3

    .line 110
    .line 111
    add-int v16, v16, v15

    .line 112
    .line 113
    aget-object v16, v5, v16

    .line 114
    .line 115
    move-object/from16 v3, v16

    .line 116
    .line 117
    check-cast v3, Lr0/R0;

    .line 118
    .line 119
    iget-object v4, v3, Lr0/R0;->b:Landroid/graphics/Rect;

    .line 120
    .line 121
    iget v14, v4, Landroid/graphics/Rect;->left:I

    .line 122
    .line 123
    int-to-float v14, v14

    .line 124
    move-object/from16 v18, v2

    .line 125
    .line 126
    iget v2, v4, Landroid/graphics/Rect;->top:I

    .line 127
    .line 128
    int-to-float v2, v2

    .line 129
    move-object/from16 v19, v5

    .line 130
    .line 131
    iget v5, v4, Landroid/graphics/Rect;->right:I

    .line 132
    .line 133
    int-to-float v5, v5

    .line 134
    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    .line 135
    .line 136
    int-to-float v4, v4

    .line 137
    invoke-static/range {p3 .. p4}, LY/c;->d(J)F

    .line 138
    .line 139
    .line 140
    move-result v20

    .line 141
    cmpl-float v14, v20, v14

    .line 142
    .line 143
    if-ltz v14, :cond_3

    .line 144
    .line 145
    invoke-static/range {p3 .. p4}, LY/c;->d(J)F

    .line 146
    .line 147
    .line 148
    move-result v14

    .line 149
    cmpg-float v5, v14, v5

    .line 150
    .line 151
    if-gez v5, :cond_3

    .line 152
    .line 153
    invoke-static/range {p3 .. p4}, LY/c;->e(J)F

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    cmpl-float v2, v5, v2

    .line 158
    .line 159
    if-ltz v2, :cond_3

    .line 160
    .line 161
    invoke-static/range {p3 .. p4}, LY/c;->e(J)F

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    cmpg-float v2, v2, v4

    .line 166
    .line 167
    if-gez v2, :cond_3

    .line 168
    .line 169
    const/4 v2, 0x1

    .line 170
    goto :goto_3

    .line 171
    :cond_3
    const/4 v2, 0x0

    .line 172
    :goto_3
    if-nez v2, :cond_4

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_4
    iget-object v2, v3, Lr0/R0;->a:Lx0/m;

    .line 176
    .line 177
    iget-object v2, v2, Lx0/m;->d:Lx0/i;

    .line 178
    .line 179
    iget-object v2, v2, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 180
    .line 181
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    if-nez v2, :cond_5

    .line 186
    .line 187
    const/4 v2, 0x0

    .line 188
    :cond_5
    check-cast v2, Lx0/g;

    .line 189
    .line 190
    if-nez v2, :cond_6

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_6
    iget-boolean v3, v2, Lx0/g;->c:Z

    .line 194
    .line 195
    if-eqz v3, :cond_7

    .line 196
    .line 197
    neg-int v4, v1

    .line 198
    goto :goto_4

    .line 199
    :cond_7
    move v4, v1

    .line 200
    :goto_4
    if-nez v1, :cond_8

    .line 201
    .line 202
    if-eqz v3, :cond_8

    .line 203
    .line 204
    const/4 v4, -0x1

    .line 205
    :cond_8
    iget-object v3, v2, Lx0/g;->a:LD1/j;

    .line 206
    .line 207
    if-gez v4, :cond_9

    .line 208
    .line 209
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    check-cast v2, Ljava/lang/Number;

    .line 214
    .line 215
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    const/4 v3, 0x0

    .line 220
    cmpl-float v2, v2, v3

    .line 221
    .line 222
    if-lez v2, :cond_a

    .line 223
    .line 224
    :goto_5
    const/4 v10, 0x1

    .line 225
    goto :goto_6

    .line 226
    :cond_9
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    check-cast v3, Ljava/lang/Number;

    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    iget-object v2, v2, Lx0/g;->b:LD1/j;

    .line 237
    .line 238
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    check-cast v2, Ljava/lang/Number;

    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    cmpg-float v2, v3, v2

    .line 249
    .line 250
    if-gez v2, :cond_a

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_a
    :goto_6
    const/16 v2, 0x8

    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_b
    move-object/from16 v18, v2

    .line 257
    .line 258
    move-object/from16 v19, v5

    .line 259
    .line 260
    move v2, v14

    .line 261
    :goto_7
    shr-long/2addr v11, v2

    .line 262
    add-int/lit8 v15, v15, 0x1

    .line 263
    .line 264
    move v14, v2

    .line 265
    move-object/from16 v2, v18

    .line 266
    .line 267
    move-object/from16 v5, v19

    .line 268
    .line 269
    const/4 v3, 0x0

    .line 270
    const/4 v4, 0x1

    .line 271
    goto/16 :goto_2

    .line 272
    .line 273
    :cond_c
    move-object/from16 v18, v2

    .line 274
    .line 275
    move-object/from16 v19, v5

    .line 276
    .line 277
    move v2, v14

    .line 278
    if-ne v13, v2, :cond_e

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_d
    move-object/from16 v18, v2

    .line 282
    .line 283
    move-object/from16 v19, v5

    .line 284
    .line 285
    :goto_8
    if-eq v9, v8, :cond_e

    .line 286
    .line 287
    add-int/lit8 v9, v9, 0x1

    .line 288
    .line 289
    move-object/from16 v2, v18

    .line 290
    .line 291
    move-object/from16 v5, v19

    .line 292
    .line 293
    const/4 v3, 0x0

    .line 294
    const/4 v4, 0x1

    .line 295
    goto/16 :goto_1

    .line 296
    .line 297
    :cond_e
    move v3, v10

    .line 298
    goto :goto_a

    .line 299
    :cond_f
    new-instance v0, LM1/o;

    .line 300
    .line 301
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 302
    .line 303
    .line 304
    throw v0

    .line 305
    :cond_10
    :goto_9
    const/4 v3, 0x0

    .line 306
    :goto_a
    return v3
.end method

.method public final f()V
    .locals 2

    .line 1
    const-string v0, "sendAccessibilitySemanticsStructureChangeEvents"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lr0/I;->q()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lr0/I;->d:Lr0/w;

    .line 13
    .line 14
    invoke-virtual {v0}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lx0/n;->a()Lx0/m;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lr0/I;->I:Lr0/Q0;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lr0/I;->x(Lx0/m;Lr0/Q0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 31
    .line 32
    .line 33
    const-string v0, "sendSemanticsPropertyChangeEvents"

    .line 34
    .line 35
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :try_start_1
    invoke-virtual {p0}, Lr0/I;->l()Lj/r;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0, v0}, Lr0/I;->D(Lj/r;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    const-string v0, "updateSemanticsNodesCopyAndPanes"

    .line 49
    .line 50
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :try_start_2
    invoke-virtual {p0}, Lr0/I;->J()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    .line 55
    .line 56
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :catchall_2
    move-exception v0

    .line 66
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public final g(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    const-string v0, "android.view.View"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lr0/I;->d:Lr0/w;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lr0/I;->q()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Lr0/I;->l()Lj/r;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p1}, Lj/r;->e(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lr0/R0;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    iget-object p1, p1, Lr0/R0;->a:Lx0/m;

    .line 49
    .line 50
    iget-object p1, p1, Lx0/m;->d:Lx0/i;

    .line 51
    .line 52
    sget-object v0, Lx0/p;->C:Lx0/s;

    .line 53
    .line 54
    iget-object p1, p1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 55
    .line 56
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setPassword(Z)V

    .line 61
    .line 62
    .line 63
    :cond_0
    return-object p2
.end method

.method public final h(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;
    .locals 1

    .line 1
    const/16 v0, 0x2000

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 26
    .line 27
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 32
    .line 33
    .line 34
    :cond_2
    if-eqz p5, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p2, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_3
    return-object p1
.end method

.method public final i(Lx0/m;Ljava/util/ArrayList;Lj/r;)V
    .locals 5

    .line 1
    invoke-static {p1}, Lr0/Q;->b(Lx0/m;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lx0/p;->l:Lx0/s;

    .line 6
    .line 7
    iget-object v2, p1, Lx0/m;->d:Lx0/i;

    .line 8
    .line 9
    iget-object v2, v2, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    :cond_0
    check-cast v1, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget v2, p1, Lx0/m;->g:I

    .line 26
    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lr0/I;->r(Lx0/m;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Lr0/I;->l()Lj/r;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3, v2}, Lj/r;->c(I)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    const/4 v3, 0x7

    .line 49
    const/4 v4, 0x0

    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    invoke-static {p1, v4, v3}, Lx0/m;->h(Lx0/m;ZI)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {p1}, Ls1/l;->e0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0, v0, p1}, Lr0/I;->H(ZLjava/util/ArrayList;)Ljava/util/ArrayList;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p3, v2, p1}, Lj/r;->h(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p1, v4, v3}, Lx0/m;->h(Lx0/m;ZI)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    :goto_0
    if-ge v4, v0, :cond_4

    .line 77
    .line 78
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lx0/m;

    .line 83
    .line 84
    invoke-virtual {p0, v1, p2, p3}, Lr0/I;->i(Lx0/m;Ljava/util/ArrayList;Lj/r;)V

    .line 85
    .line 86
    .line 87
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    :goto_1
    return-void
.end method

.method public final j(Lx0/m;)I
    .locals 4

    .line 1
    iget-object v0, p1, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/p;->a:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lx0/p;->y:Lx0/s;

    .line 14
    .line 15
    iget-object p1, p1, Lx0/m;->d:Lx0/i;

    .line 16
    .line 17
    iget-object v1, p1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lz0/F;

    .line 30
    .line 31
    const-wide v0, 0xffffffffL

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    iget-wide v2, p1, Lz0/F;->a:J

    .line 37
    .line 38
    and-long/2addr v0, v2

    .line 39
    long-to-int p1, v0

    .line 40
    return p1

    .line 41
    :cond_0
    iget p1, p0, Lr0/I;->u:I

    .line 42
    .line 43
    return p1
.end method

.method public final k(Lx0/m;)I
    .locals 3

    .line 1
    iget-object v0, p1, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/p;->a:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lx0/p;->y:Lx0/s;

    .line 14
    .line 15
    iget-object p1, p1, Lx0/m;->d:Lx0/i;

    .line 16
    .line 17
    iget-object v1, p1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lx0/i;->b(Lx0/s;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lz0/F;

    .line 30
    .line 31
    const/16 v0, 0x20

    .line 32
    .line 33
    iget-wide v1, p1, Lz0/F;->a:J

    .line 34
    .line 35
    shr-long v0, v1, v0

    .line 36
    .line 37
    long-to-int p1, v0

    .line 38
    return p1

    .line 39
    :cond_0
    iget p1, p0, Lr0/I;->u:I

    .line 40
    .line 41
    return p1
.end method

.method public final l()Lj/r;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lr0/I;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lr0/I;->y:Z

    .line 7
    .line 8
    iget-object v0, p0, Lr0/I;->d:Lr0/w;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lr0/Q;->e(Lx0/n;)Lj/r;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lr0/I;->A:Lj/r;

    .line 19
    .line 20
    invoke-virtual {p0}, Lr0/I;->q()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lr0/I;->C:Lj/p;

    .line 27
    .line 28
    invoke-virtual {v0}, Lj/p;->a()V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lr0/I;->D:Lj/p;

    .line 32
    .line 33
    invoke-virtual {v1}, Lj/p;->a()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lr0/I;->l()Lj/r;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v3, -0x1

    .line 41
    invoke-virtual {v2, v3}, Lj/r;->e(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lr0/R0;

    .line 46
    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    iget-object v2, v2, Lr0/R0;->a:Lx0/m;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v2, 0x0

    .line 53
    :goto_0
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v2}, Lr0/Q;->b(Lx0/m;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    filled-new-array {v2}, [Lx0/m;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v2}, Ls1/m;->I([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {p0, v3, v2}, Lr0/I;->H(ZLjava/util/ArrayList;)Ljava/util/ArrayList;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-static {v2}, Ls1/m;->G(Ljava/util/List;)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    const/4 v4, 0x1

    .line 77
    if-gt v4, v3, :cond_1

    .line 78
    .line 79
    :goto_1
    add-int/lit8 v5, v4, -0x1

    .line 80
    .line 81
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    check-cast v5, Lx0/m;

    .line 86
    .line 87
    iget v5, v5, Lx0/m;->g:I

    .line 88
    .line 89
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lx0/m;

    .line 94
    .line 95
    iget v6, v6, Lx0/m;->g:I

    .line 96
    .line 97
    invoke-virtual {v0, v5, v6}, Lj/p;->f(II)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v6, v5}, Lj/p;->f(II)V

    .line 101
    .line 102
    .line 103
    if-eq v4, v3, :cond_1

    .line 104
    .line 105
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    iget-object v0, p0, Lr0/I;->A:Lj/r;

    .line 109
    .line 110
    return-object v0
.end method

.method public final n(Lx0/m;)Ljava/lang/String;
    .locals 10

    .line 1
    iget-object v0, p1, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/p;->b:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_0
    sget-object v2, Lx0/p;->B:Lx0/s;

    .line 16
    .line 17
    iget-object v3, p1, Lx0/m;->d:Lx0/i;

    .line 18
    .line 19
    iget-object v4, v3, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 20
    .line 21
    invoke-virtual {v4, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    move-object v2, v1

    .line 28
    :cond_1
    check-cast v2, Ly0/a;

    .line 29
    .line 30
    sget-object v5, Lx0/p;->s:Lx0/s;

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    if-nez v5, :cond_2

    .line 37
    .line 38
    move-object v5, v1

    .line 39
    :cond_2
    check-cast v5, Lx0/f;

    .line 40
    .line 41
    const/4 v6, 0x1

    .line 42
    const/4 v7, 0x0

    .line 43
    iget-object v8, p0, Lr0/I;->d:Lr0/w;

    .line 44
    .line 45
    if-eqz v2, :cond_8

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v9, 0x2

    .line 52
    if-eqz v2, :cond_6

    .line 53
    .line 54
    if-eq v2, v6, :cond_4

    .line 55
    .line 56
    if-eq v2, v9, :cond_3

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    if-nez v0, :cond_8

    .line 60
    .line 61
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const v2, 0x7f0a000f

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    if-nez v5, :cond_5

    .line 78
    .line 79
    move v2, v7

    .line 80
    goto :goto_0

    .line 81
    :cond_5
    iget v2, v5, Lx0/f;->a:I

    .line 82
    .line 83
    invoke-static {v2, v9}, Lx0/f;->a(II)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    :goto_0
    if-eqz v2, :cond_8

    .line 88
    .line 89
    if-nez v0, :cond_8

    .line 90
    .line 91
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const v2, 0x7f0a004f

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_2

    .line 107
    :cond_6
    if-nez v5, :cond_7

    .line 108
    .line 109
    move v2, v7

    .line 110
    goto :goto_1

    .line 111
    :cond_7
    iget v2, v5, Lx0/f;->a:I

    .line 112
    .line 113
    invoke-static {v2, v9}, Lx0/f;->a(II)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    :goto_1
    if-eqz v2, :cond_8

    .line 118
    .line 119
    if-nez v0, :cond_8

    .line 120
    .line 121
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const v2, 0x7f0a0050

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    :cond_8
    :goto_2
    sget-object v2, Lx0/p;->A:Lx0/s;

    .line 137
    .line 138
    invoke-virtual {v4, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    if-nez v2, :cond_9

    .line 143
    .line 144
    move-object v2, v1

    .line 145
    :cond_9
    check-cast v2, Ljava/lang/Boolean;

    .line 146
    .line 147
    if-eqz v2, :cond_c

    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-nez v5, :cond_a

    .line 154
    .line 155
    move v5, v7

    .line 156
    goto :goto_3

    .line 157
    :cond_a
    iget v5, v5, Lx0/f;->a:I

    .line 158
    .line 159
    const/4 v9, 0x4

    .line 160
    invoke-static {v5, v9}, Lx0/f;->a(II)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    :goto_3
    if-nez v5, :cond_c

    .line 165
    .line 166
    if-nez v0, :cond_c

    .line 167
    .line 168
    if-eqz v2, :cond_b

    .line 169
    .line 170
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const v2, 0x7f0a004d

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    goto :goto_4

    .line 186
    :cond_b
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const v2, 0x7f0a004a

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    :cond_c
    :goto_4
    sget-object v2, Lx0/p;->c:Lx0/s;

    .line 202
    .line 203
    invoke-virtual {v4, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    if-nez v2, :cond_d

    .line 208
    .line 209
    move-object v2, v1

    .line 210
    :cond_d
    check-cast v2, Lx0/e;

    .line 211
    .line 212
    if-eqz v2, :cond_17

    .line 213
    .line 214
    sget-object v5, Lx0/e;->c:Lx0/e;

    .line 215
    .line 216
    if-eq v2, v5, :cond_16

    .line 217
    .line 218
    if-nez v0, :cond_17

    .line 219
    .line 220
    iget-object v0, v2, Lx0/e;->a:LI1/a;

    .line 221
    .line 222
    iget v2, v0, LI1/a;->b:F

    .line 223
    .line 224
    iget v0, v0, LI1/a;->a:F

    .line 225
    .line 226
    sub-float v5, v2, v0

    .line 227
    .line 228
    const/4 v9, 0x0

    .line 229
    cmpg-float v5, v5, v9

    .line 230
    .line 231
    if-nez v5, :cond_e

    .line 232
    .line 233
    move v5, v6

    .line 234
    goto :goto_5

    .line 235
    :cond_e
    move v5, v7

    .line 236
    :goto_5
    if-eqz v5, :cond_f

    .line 237
    .line 238
    move v5, v9

    .line 239
    goto :goto_6

    .line 240
    :cond_f
    sub-float v5, v9, v0

    .line 241
    .line 242
    sub-float/2addr v2, v0

    .line 243
    div-float/2addr v5, v2

    .line 244
    :goto_6
    cmpg-float v0, v5, v9

    .line 245
    .line 246
    if-gez v0, :cond_10

    .line 247
    .line 248
    move v5, v9

    .line 249
    :cond_10
    const/high16 v0, 0x3f800000    # 1.0f

    .line 250
    .line 251
    cmpl-float v2, v5, v0

    .line 252
    .line 253
    if-lez v2, :cond_11

    .line 254
    .line 255
    move v5, v0

    .line 256
    :cond_11
    cmpg-float v2, v5, v9

    .line 257
    .line 258
    if-nez v2, :cond_12

    .line 259
    .line 260
    move v2, v6

    .line 261
    goto :goto_7

    .line 262
    :cond_12
    move v2, v7

    .line 263
    :goto_7
    if-eqz v2, :cond_13

    .line 264
    .line 265
    goto :goto_8

    .line 266
    :cond_13
    cmpg-float v0, v5, v0

    .line 267
    .line 268
    if-nez v0, :cond_14

    .line 269
    .line 270
    move v7, v6

    .line 271
    :cond_14
    const/16 v0, 0x64

    .line 272
    .line 273
    if-eqz v7, :cond_15

    .line 274
    .line 275
    move v7, v0

    .line 276
    goto :goto_8

    .line 277
    :cond_15
    int-to-float v0, v0

    .line 278
    mul-float/2addr v5, v0

    .line 279
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    const/16 v2, 0x63

    .line 284
    .line 285
    invoke-static {v0, v6, v2}, La/a;->u(III)I

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    :goto_8
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    const v5, 0x7f0a0054

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v5, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    goto :goto_9

    .line 313
    :cond_16
    if-nez v0, :cond_17

    .line 314
    .line 315
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    const v2, 0x7f0a000e

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    :cond_17
    :goto_9
    sget-object v2, Lx0/p;->x:Lx0/s;

    .line 331
    .line 332
    invoke-interface {v4, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v4

    .line 336
    if-eqz v4, :cond_1f

    .line 337
    .line 338
    new-instance v0, Lx0/m;

    .line 339
    .line 340
    iget-object v4, p1, Lx0/m;->a:LS/p;

    .line 341
    .line 342
    iget-object p1, p1, Lx0/m;->c:Lq0/D;

    .line 343
    .line 344
    invoke-direct {v0, v4, v6, p1, v3}, Lx0/m;-><init>(LS/p;ZLq0/D;Lx0/i;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0}, Lx0/m;->i()Lx0/i;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    sget-object v0, Lx0/p;->a:Lx0/s;

    .line 352
    .line 353
    iget-object p1, p1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 354
    .line 355
    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    if-nez v0, :cond_18

    .line 360
    .line 361
    move-object v0, v1

    .line 362
    :cond_18
    check-cast v0, Ljava/util/Collection;

    .line 363
    .line 364
    if-eqz v0, :cond_19

    .line 365
    .line 366
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-eqz v0, :cond_1e

    .line 371
    .line 372
    :cond_19
    sget-object v0, Lx0/p;->u:Lx0/s;

    .line 373
    .line 374
    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    if-nez v0, :cond_1a

    .line 379
    .line 380
    move-object v0, v1

    .line 381
    :cond_1a
    check-cast v0, Ljava/util/Collection;

    .line 382
    .line 383
    if-eqz v0, :cond_1b

    .line 384
    .line 385
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-eqz v0, :cond_1e

    .line 390
    .line 391
    :cond_1b
    invoke-virtual {p1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    if-nez p1, :cond_1c

    .line 396
    .line 397
    move-object p1, v1

    .line 398
    :cond_1c
    check-cast p1, Ljava/lang/CharSequence;

    .line 399
    .line 400
    if-eqz p1, :cond_1d

    .line 401
    .line 402
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 403
    .line 404
    .line 405
    move-result p1

    .line 406
    if-nez p1, :cond_1e

    .line 407
    .line 408
    :cond_1d
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    const v0, 0x7f0a004e

    .line 417
    .line 418
    .line 419
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    :cond_1e
    move-object v0, v1

    .line 424
    :cond_1f
    check-cast v0, Ljava/lang/String;

    .line 425
    .line 426
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lr0/I;->k:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public final r(Lx0/m;)Z
    .locals 4

    .line 1
    iget-object v0, p1, Lx0/m;->d:Lx0/i;

    .line 2
    .line 3
    sget-object v1, Lx0/p;->a:Lx0/s;

    .line 4
    .line 5
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_0
    check-cast v0, Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {v0}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    move-object v1, v0

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    invoke-static {p1}, Lr0/I;->o(Lx0/m;)Lz0/f;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lr0/I;->n(Lx0/m;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    invoke-static {p1}, Lr0/I;->m(Lx0/m;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    move v1, v2

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    :goto_0
    move v1, v0

    .line 52
    :goto_1
    invoke-static {p1}, Lr0/Q;->l(Lx0/m;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_4

    .line 57
    .line 58
    iget-object v3, p1, Lx0/m;->d:Lx0/i;

    .line 59
    .line 60
    iget-boolean v3, v3, Lx0/i;->e:Z

    .line 61
    .line 62
    if-nez v3, :cond_5

    .line 63
    .line 64
    invoke-virtual {p1}, Lx0/m;->m()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    move v0, v2

    .line 74
    :cond_5
    :goto_2
    return v0
.end method

.method public final s(Lq0/D;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->w:Lj/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lj/g;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 10
    .line 11
    iget-object v0, p0, Lr0/I;->x:LO1/b;

    .line 12
    .line 13
    invoke-interface {v0, p1}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final w(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/I;->d:Lr0/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lx0/n;->a()Lx0/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Lx0/m;->g:I

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    :cond_0
    return p1
.end method

.method public final x(Lx0/m;Lr0/Q0;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    sget-object v4, Lj/k;->a:[I

    .line 9
    .line 10
    new-instance v4, Lj/s;

    .line 11
    .line 12
    invoke-direct {v4}, Lj/s;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v5, 0x4

    .line 16
    invoke-static {v1, v3, v5}, Lx0/m;->h(Lx0/m;ZI)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    const/4 v9, 0x0

    .line 25
    :goto_0
    iget-object v10, v1, Lx0/m;->c:Lq0/D;

    .line 26
    .line 27
    if-ge v9, v7, :cond_2

    .line 28
    .line 29
    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v11

    .line 33
    check-cast v11, Lx0/m;

    .line 34
    .line 35
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 36
    .line 37
    .line 38
    move-result-object v12

    .line 39
    iget v13, v11, Lx0/m;->g:I

    .line 40
    .line 41
    invoke-virtual {v12, v13}, Lj/r;->b(I)Z

    .line 42
    .line 43
    .line 44
    move-result v12

    .line 45
    if-eqz v12, :cond_1

    .line 46
    .line 47
    iget-object v12, v2, Lr0/Q0;->b:Lj/s;

    .line 48
    .line 49
    iget v11, v11, Lx0/m;->g:I

    .line 50
    .line 51
    invoke-virtual {v12, v11}, Lj/s;->c(I)Z

    .line 52
    .line 53
    .line 54
    move-result v12

    .line 55
    if-nez v12, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0, v10}, Lr0/I;->s(Lq0/D;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {v4, v11}, Lj/s;->a(I)Z

    .line 62
    .line 63
    .line 64
    :cond_1
    add-int/2addr v9, v3

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v2, v2, Lr0/Q0;->b:Lj/s;

    .line 67
    .line 68
    iget-object v6, v2, Lj/s;->b:[I

    .line 69
    .line 70
    iget-object v2, v2, Lj/s;->a:[J

    .line 71
    .line 72
    array-length v7, v2

    .line 73
    add-int/lit8 v7, v7, -0x2

    .line 74
    .line 75
    if-ltz v7, :cond_6

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    :goto_1
    aget-wide v11, v2, v9

    .line 79
    .line 80
    not-long v13, v11

    .line 81
    const/4 v15, 0x7

    .line 82
    shl-long/2addr v13, v15

    .line 83
    and-long/2addr v13, v11

    .line 84
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    and-long/2addr v13, v15

    .line 90
    cmp-long v13, v13, v15

    .line 91
    .line 92
    if-eqz v13, :cond_5

    .line 93
    .line 94
    sub-int v13, v9, v7

    .line 95
    .line 96
    not-int v13, v13

    .line 97
    ushr-int/lit8 v13, v13, 0x1f

    .line 98
    .line 99
    const/16 v14, 0x8

    .line 100
    .line 101
    rsub-int/lit8 v13, v13, 0x8

    .line 102
    .line 103
    const/4 v15, 0x0

    .line 104
    :goto_2
    if-ge v15, v13, :cond_4

    .line 105
    .line 106
    const-wide/16 v16, 0xff

    .line 107
    .line 108
    and-long v16, v11, v16

    .line 109
    .line 110
    const-wide/16 v18, 0x80

    .line 111
    .line 112
    cmp-long v16, v16, v18

    .line 113
    .line 114
    if-gez v16, :cond_3

    .line 115
    .line 116
    shl-int/lit8 v16, v9, 0x3

    .line 117
    .line 118
    add-int v16, v16, v15

    .line 119
    .line 120
    aget v8, v6, v16

    .line 121
    .line 122
    invoke-virtual {v4, v8}, Lj/s;->c(I)Z

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-nez v8, :cond_3

    .line 127
    .line 128
    invoke-virtual {v0, v10}, Lr0/I;->s(Lq0/D;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_3
    shr-long/2addr v11, v14

    .line 133
    add-int/2addr v15, v3

    .line 134
    goto :goto_2

    .line 135
    :cond_4
    if-ne v13, v14, :cond_6

    .line 136
    .line 137
    :cond_5
    if-eq v9, v7, :cond_6

    .line 138
    .line 139
    add-int/2addr v9, v3

    .line 140
    goto :goto_1

    .line 141
    :cond_6
    invoke-static {v1, v3, v5}, Lx0/m;->h(Lx0/m;ZI)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    const/4 v8, 0x0

    .line 150
    :goto_3
    if-ge v8, v2, :cond_8

    .line 151
    .line 152
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Lx0/m;

    .line 157
    .line 158
    invoke-virtual/range {p0 .. p0}, Lr0/I;->l()Lj/r;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    iget v6, v4, Lx0/m;->g:I

    .line 163
    .line 164
    invoke-virtual {v5, v6}, Lj/r;->b(I)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-eqz v5, :cond_7

    .line 169
    .line 170
    iget-object v5, v0, Lr0/I;->H:Lj/r;

    .line 171
    .line 172
    iget v6, v4, Lx0/m;->g:I

    .line 173
    .line 174
    invoke-virtual {v5, v6}, Lj/r;->e(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    check-cast v5, Lr0/Q0;

    .line 182
    .line 183
    invoke-virtual {v0, v4, v5}, Lr0/I;->x(Lx0/m;Lr0/Q0;)V

    .line 184
    .line 185
    .line 186
    :cond_7
    add-int/2addr v8, v3

    .line 187
    goto :goto_3

    .line 188
    :cond_8
    return-void
.end method

.method public final y(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr0/I;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v2, 0x800

    .line 14
    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v2, 0x8000

    .line 22
    .line 23
    .line 24
    if-ne v0, v2, :cond_2

    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lr0/I;->p:Z

    .line 28
    .line 29
    :cond_2
    :try_start_0
    iget-object v0, p0, Lr0/I;->f:Lr0/F;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lr0/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    iput-boolean v1, p0, Lr0/I;->p:Z

    .line 42
    .line 43
    return p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    iput-boolean v1, p0, Lr0/I;->p:Z

    .line 46
    .line 47
    throw p1
.end method

.method public final z(IILjava/lang/Integer;Ljava/util/List;)Z
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Lr0/I;->q()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2}, Lr0/I;->g(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 26
    .line 27
    const-string p2, ","

    .line 28
    .line 29
    invoke-static {p2, p4}, Li0/c;->q(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    const-string p2, "sendEvent"

    .line 37
    .line 38
    invoke-static {p2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    invoke-virtual {p0, p1}, Lr0/I;->y(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 42
    .line 43
    .line 44
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    return p1

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 55
    return p1
.end method
