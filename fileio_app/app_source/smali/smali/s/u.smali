.class public final Ls/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp/m0;


# static fields
.field public static final w:Ly/s;


# instance fields
.field public final a:Ls/a;

.field public b:Z

.field public c:Ls/l;

.field public final d:LC/F;

.field public final e:LG/j0;

.field public final f:Lq/i;

.field public g:F

.field public final h:Lp/q;

.field public final i:Z

.field public j:Lq0/D;

.field public final k:Ls/p;

.field public final l:Lt/d;

.field public final m:Landroidx/compose/foundation/lazy/layout/a;

.field public final n:Lk0/h;

.field public final o:Lt/A;

.field public final p:Ls/o;

.field public final q:Lt/x;

.field public final r:LG/c0;

.field public final s:LG/j0;

.field public final t:LG/j0;

.field public final u:LG/c0;

.field public v:Lm/j;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Ls/n;->e:Ls/n;

    .line 2
    .line 3
    sget-object v1, Ls/k;->g:Ls/k;

    .line 4
    .line 5
    new-instance v2, LD/z;

    .line 6
    .line 7
    invoke-direct {v2, v0}, LD/z;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {v0, v1}, LD1/w;->d(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, LP/o;->a:Ly/s;

    .line 15
    .line 16
    new-instance v0, Ly/s;

    .line 17
    .line 18
    const/4 v3, 0x5

    .line 19
    invoke-direct {v0, v2, v3, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Ls/u;->w:Ly/s;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(II)V
    .locals 9

    .line 1
    new-instance v0, Ls/a;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ls/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ls/u;->a:Ls/a;

    .line 11
    .line 12
    new-instance v0, LC/F;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, LG/d;->I(I)LG/g0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, v0, LC/F;->b:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {p2}, LG/d;->I(I)LG/g0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iput-object p2, v0, LC/F;->c:Ljava/lang/Object;

    .line 28
    .line 29
    new-instance p2, Lt/v;

    .line 30
    .line 31
    invoke-direct {p2, p1}, Lt/v;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object p2, v0, LC/F;->e:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object v0, p0, Ls/u;->d:LC/F;

    .line 37
    .line 38
    sget-object p2, Ls/x;->b:Ls/l;

    .line 39
    .line 40
    sget-object v0, LG/W;->f:LG/W;

    .line 41
    .line 42
    invoke-static {p2, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iput-object p2, p0, Ls/u;->e:LG/j0;

    .line 47
    .line 48
    new-instance p2, Lq/i;

    .line 49
    .line 50
    invoke-direct {p2}, Lq/i;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p2, p0, Ls/u;->f:Lq/i;

    .line 54
    .line 55
    new-instance p2, Lr0/x0;

    .line 56
    .line 57
    const/4 v1, 0x2

    .line 58
    invoke-direct {p2, v1, p0}, Lr0/x0;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Lp/q;

    .line 62
    .line 63
    invoke-direct {v1, p2}, Lp/q;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    iput-object v1, p0, Ls/u;->h:Lp/q;

    .line 67
    .line 68
    const/4 p2, 0x1

    .line 69
    iput-boolean p2, p0, Ls/u;->i:Z

    .line 70
    .line 71
    new-instance p2, Ls/p;

    .line 72
    .line 73
    invoke-direct {p2, p0}, Ls/p;-><init>(Ls/u;)V

    .line 74
    .line 75
    .line 76
    iput-object p2, p0, Ls/u;->k:Ls/p;

    .line 77
    .line 78
    new-instance p2, Lt/d;

    .line 79
    .line 80
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object p2, p0, Ls/u;->l:Lt/d;

    .line 84
    .line 85
    new-instance p2, Landroidx/compose/foundation/lazy/layout/a;

    .line 86
    .line 87
    invoke-direct {p2}, Landroidx/compose/foundation/lazy/layout/a;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object p2, p0, Ls/u;->m:Landroidx/compose/foundation/lazy/layout/a;

    .line 91
    .line 92
    new-instance p2, Lk0/h;

    .line 93
    .line 94
    const/4 v1, 0x2

    .line 95
    invoke-direct {p2, v1}, Lk0/h;-><init>(I)V

    .line 96
    .line 97
    .line 98
    iput-object p2, p0, Ls/u;->n:Lk0/h;

    .line 99
    .line 100
    new-instance p2, Lt/A;

    .line 101
    .line 102
    new-instance v1, LD/f0;

    .line 103
    .line 104
    const/4 v2, 0x3

    .line 105
    invoke-direct {v1, p1, v2, p0}, LD/f0;-><init>(IILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-direct {p2, v1}, Lt/A;-><init>(LD/f0;)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, Ls/u;->o:Lt/A;

    .line 112
    .line 113
    new-instance p1, Ls/o;

    .line 114
    .line 115
    invoke-direct {p1, p0}, Ls/o;-><init>(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Ls/u;->p:Ls/o;

    .line 119
    .line 120
    new-instance p1, Lt/x;

    .line 121
    .line 122
    invoke-direct {p1}, Lt/x;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, Ls/u;->q:Lt/x;

    .line 126
    .line 127
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 128
    .line 129
    invoke-static {p1, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    iput-object p2, p0, Ls/u;->r:LG/c0;

    .line 134
    .line 135
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 136
    .line 137
    sget-object v1, LG/W;->i:LG/W;

    .line 138
    .line 139
    invoke-static {p2, v1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    iput-object v2, p0, Ls/u;->s:LG/j0;

    .line 144
    .line 145
    invoke-static {p2, v1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    iput-object p2, p0, Ls/u;->t:LG/j0;

    .line 150
    .line 151
    invoke-static {p1, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Ls/u;->u:LG/c0;

    .line 156
    .line 157
    sget-object v1, Lm/n0;->a:Ly/s;

    .line 158
    .line 159
    const/4 p1, 0x0

    .line 160
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    new-instance p2, Lm/j;

    .line 165
    .line 166
    new-instance v3, Lm/k;

    .line 167
    .line 168
    invoke-direct {v3, p1}, Lm/k;-><init>(F)V

    .line 169
    .line 170
    .line 171
    const/4 v8, 0x0

    .line 172
    const-wide/high16 v4, -0x8000000000000000L

    .line 173
    .line 174
    const-wide/high16 v6, -0x8000000000000000L

    .line 175
    .line 176
    move-object v0, p2

    .line 177
    invoke-direct/range {v0 .. v8}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;JJZ)V

    .line 178
    .line 179
    .line 180
    iput-object p2, p0, Ls/u;->v:Lm/j;

    .line 181
    .line 182
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls/u;->s:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final b(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p3, Ls/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Ls/q;

    .line 7
    .line 8
    iget v1, v0, Ls/q;->l:I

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
    iput v1, v0, Ls/q;->l:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ls/q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Ls/q;-><init>(Ls/u;Lx1/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Ls/q;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, Ls/q;->l:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    iget-object p2, v0, Ls/q;->i:Lkotlin/jvm/functions/Function2;

    .line 52
    .line 53
    iget-object p1, v0, Ls/q;->h:Ln/V;

    .line 54
    .line 55
    iget-object v2, v0, Ls/q;->g:Ls/u;

    .line 56
    .line 57
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iput-object p0, v0, Ls/q;->g:Ls/u;

    .line 65
    .line 66
    iput-object p1, v0, Ls/q;->h:Ln/V;

    .line 67
    .line 68
    iput-object p2, v0, Ls/q;->i:Lkotlin/jvm/functions/Function2;

    .line 69
    .line 70
    iput v4, v0, Ls/q;->l:I

    .line 71
    .line 72
    iget-object p3, p0, Ls/u;->l:Lt/d;

    .line 73
    .line 74
    invoke-virtual {p3, v0}, Lt/d;->k(Lx1/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    if-ne p3, v1, :cond_4

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_4
    move-object v2, p0

    .line 82
    :goto_1
    iget-object p3, v2, Ls/u;->h:Lp/q;

    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    iput-object v2, v0, Ls/q;->g:Ls/u;

    .line 86
    .line 87
    iput-object v2, v0, Ls/q;->h:Ln/V;

    .line 88
    .line 89
    iput-object v2, v0, Ls/q;->i:Lkotlin/jvm/functions/Function2;

    .line 90
    .line 91
    iput v3, v0, Ls/q;->l:I

    .line 92
    .line 93
    invoke-virtual {p3, p1, p2, v0}, Lp/q;->b(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_5

    .line 98
    .line 99
    return-object v1

    .line 100
    :cond_5
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 101
    .line 102
    return-object p1
.end method

.method public final c(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Ls/u;->h:Lp/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lp/q;->c(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls/u;->t:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls/u;->h:Lp/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp/q;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f(Ls/l;ZZ)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-boolean v2, v1, Ls/u;->b:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iput-object v0, v1, Ls/u;->c:Ls/l;

    .line 12
    .line 13
    goto/16 :goto_a

    .line 14
    .line 15
    :cond_0
    const/4 v2, 0x1

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    iput-boolean v2, v1, Ls/u;->b:Z

    .line 19
    .line 20
    :cond_1
    iget-object v4, v0, Ls/l;->a:Ls/m;

    .line 21
    .line 22
    if-eqz v4, :cond_2

    .line 23
    .line 24
    iget v5, v4, Ls/m;->a:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    const/4 v5, 0x0

    .line 28
    :goto_0
    if-nez v5, :cond_4

    .line 29
    .line 30
    iget v5, v0, Ls/l;->b:I

    .line 31
    .line 32
    if-eqz v5, :cond_3

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_3
    const/4 v5, 0x0

    .line 36
    goto :goto_2

    .line 37
    :cond_4
    :goto_1
    move v5, v2

    .line 38
    :goto_2
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    iget-object v6, v1, Ls/u;->t:LG/j0;

    .line 43
    .line 44
    invoke-virtual {v6, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-boolean v5, v0, Ls/l;->c:Z

    .line 48
    .line 49
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    iget-object v6, v1, Ls/u;->s:LG/j0;

    .line 54
    .line 55
    invoke-virtual {v6, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget v5, v1, Ls/u;->g:F

    .line 59
    .line 60
    iget v6, v0, Ls/l;->d:F

    .line 61
    .line 62
    sub-float/2addr v5, v6

    .line 63
    iput v5, v1, Ls/u;->g:F

    .line 64
    .line 65
    iget-object v5, v1, Ls/u;->e:LG/j0;

    .line 66
    .line 67
    invoke-virtual {v5, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    const/16 v6, 0x29

    .line 72
    .line 73
    const-string v7, "scrollOffset should be non-negative ("

    .line 74
    .line 75
    const/4 v8, 0x0

    .line 76
    iget-object v9, v1, Ls/u;->d:LC/F;

    .line 77
    .line 78
    if-eqz p3, :cond_6

    .line 79
    .line 80
    iget v2, v0, Ls/l;->b:I

    .line 81
    .line 82
    int-to-float v4, v2

    .line 83
    cmpl-float v4, v4, v8

    .line 84
    .line 85
    if-ltz v4, :cond_5

    .line 86
    .line 87
    iget-object v4, v9, LC/F;->c:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v4, LG/g0;

    .line 90
    .line 91
    invoke-virtual {v4, v2}, LG/g0;->h(I)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_6

    .line 95
    .line 96
    :cond_5
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    new-instance v0, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v2

    .line 124
    :cond_6
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    if-eqz v4, :cond_7

    .line 128
    .line 129
    iget-object v10, v4, Ls/m;->h:Ljava/lang/Object;

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_7
    move-object v10, v5

    .line 133
    :goto_3
    iput-object v10, v9, LC/F;->d:Ljava/lang/Object;

    .line 134
    .line 135
    iget-boolean v10, v9, LC/F;->a:Z

    .line 136
    .line 137
    if-nez v10, :cond_8

    .line 138
    .line 139
    iget v10, v0, Ls/l;->m:I

    .line 140
    .line 141
    if-lez v10, :cond_a

    .line 142
    .line 143
    :cond_8
    iput-boolean v2, v9, LC/F;->a:Z

    .line 144
    .line 145
    iget v10, v0, Ls/l;->b:I

    .line 146
    .line 147
    int-to-float v11, v10

    .line 148
    cmpl-float v8, v11, v8

    .line 149
    .line 150
    if-ltz v8, :cond_12

    .line 151
    .line 152
    if-eqz v4, :cond_9

    .line 153
    .line 154
    iget v4, v4, Ls/m;->a:I

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_9
    const/4 v4, 0x0

    .line 158
    :goto_4
    invoke-virtual {v9, v4, v10}, LC/F;->e(II)V

    .line 159
    .line 160
    .line 161
    :cond_a
    iget-boolean v4, v1, Ls/u;->i:Z

    .line 162
    .line 163
    if-eqz v4, :cond_d

    .line 164
    .line 165
    iget-object v4, v1, Ls/u;->a:Ls/a;

    .line 166
    .line 167
    iget v6, v4, Ls/a;->b:I

    .line 168
    .line 169
    const/4 v7, -0x1

    .line 170
    if-eq v6, v7, :cond_d

    .line 171
    .line 172
    iget-object v6, v0, Ls/l;->j:Ljava/lang/Object;

    .line 173
    .line 174
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    if-nez v8, :cond_d

    .line 179
    .line 180
    iget-boolean v8, v4, Ls/a;->d:Z

    .line 181
    .line 182
    if-eqz v8, :cond_b

    .line 183
    .line 184
    invoke-static {v6}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    check-cast v6, Ls/m;

    .line 189
    .line 190
    iget v6, v6, Ls/m;->a:I

    .line 191
    .line 192
    add-int/2addr v6, v2

    .line 193
    goto :goto_5

    .line 194
    :cond_b
    invoke-static {v6}, Ls1/l;->P(Ljava/util/List;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    check-cast v6, Ls/m;

    .line 199
    .line 200
    iget v6, v6, Ls/m;->a:I

    .line 201
    .line 202
    sub-int/2addr v6, v2

    .line 203
    :goto_5
    iget v2, v4, Ls/a;->b:I

    .line 204
    .line 205
    if-eq v2, v6, :cond_d

    .line 206
    .line 207
    iput v7, v4, Ls/a;->b:I

    .line 208
    .line 209
    iget-object v2, v4, Ls/a;->c:Lt/z;

    .line 210
    .line 211
    if-eqz v2, :cond_c

    .line 212
    .line 213
    invoke-interface {v2}, Lt/z;->cancel()V

    .line 214
    .line 215
    .line 216
    :cond_c
    iput-object v5, v4, Ls/a;->c:Lt/z;

    .line 217
    .line 218
    :cond_d
    :goto_6
    if-eqz p2, :cond_11

    .line 219
    .line 220
    sget v2, Ls/x;->a:F

    .line 221
    .line 222
    iget-object v4, v0, Ls/l;->h:LL0/b;

    .line 223
    .line 224
    invoke-interface {v4, v2}, LL0/b;->H(F)F

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    iget v4, v0, Ls/l;->e:F

    .line 229
    .line 230
    cmpg-float v2, v4, v2

    .line 231
    .line 232
    if-gtz v2, :cond_e

    .line 233
    .line 234
    goto/16 :goto_a

    .line 235
    .line 236
    :cond_e
    invoke-static {}, LQ/t;->c()LQ/i;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    if-eqz v2, :cond_f

    .line 241
    .line 242
    invoke-virtual {v2}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    goto :goto_7

    .line 247
    :cond_f
    move-object v6, v5

    .line 248
    :goto_7
    invoke-static {v2}, LQ/t;->d(LQ/i;)LQ/i;

    .line 249
    .line 250
    .line 251
    move-result-object v7

    .line 252
    :try_start_0
    iget-object v8, v1, Ls/u;->v:Lm/j;

    .line 253
    .line 254
    iget-object v8, v8, Lm/j;->e:LG/j0;

    .line 255
    .line 256
    invoke-virtual {v8}, LG/j0;->getValue()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    check-cast v8, Ljava/lang/Number;

    .line 261
    .line 262
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    iget-object v9, v1, Ls/u;->v:Lm/j;

    .line 267
    .line 268
    iget-boolean v14, v9, Lm/j;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 269
    .line 270
    iget-object v0, v0, Ls/l;->g:LR1/d;

    .line 271
    .line 272
    if-eqz v14, :cond_10

    .line 273
    .line 274
    sub-float/2addr v8, v4

    .line 275
    :try_start_1
    iget-object v4, v9, Lm/j;->f:Lm/o;

    .line 276
    .line 277
    check-cast v4, Lm/k;

    .line 278
    .line 279
    iget v4, v4, Lm/k;->a:F

    .line 280
    .line 281
    iget-wide v12, v9, Lm/j;->g:J

    .line 282
    .line 283
    iget-wide v10, v9, Lm/j;->h:J

    .line 284
    .line 285
    new-instance v3, Lm/j;

    .line 286
    .line 287
    iget-object v9, v9, Lm/j;->d:Ly/s;

    .line 288
    .line 289
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    new-instance v15, Lm/k;

    .line 294
    .line 295
    invoke-direct {v15, v4}, Lm/k;-><init>(F)V

    .line 296
    .line 297
    .line 298
    move-wide/from16 v16, v10

    .line 299
    .line 300
    move-object v10, v3

    .line 301
    move-object v11, v9

    .line 302
    move-wide/from16 v19, v12

    .line 303
    .line 304
    move-object v12, v8

    .line 305
    move-object v13, v15

    .line 306
    move v4, v14

    .line 307
    const/4 v8, 0x3

    .line 308
    move-wide/from16 v14, v19

    .line 309
    .line 310
    move/from16 v18, v4

    .line 311
    .line 312
    invoke-direct/range {v10 .. v18}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;JJZ)V

    .line 313
    .line 314
    .line 315
    iput-object v3, v1, Ls/u;->v:Lm/j;

    .line 316
    .line 317
    new-instance v3, Ls/s;

    .line 318
    .line 319
    invoke-direct {v3, v1, v5}, Ls/s;-><init>(Ls/u;Lv1/d;)V

    .line 320
    .line 321
    .line 322
    const/4 v4, 0x0

    .line 323
    invoke-static {v0, v5, v4, v3, v8}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 324
    .line 325
    .line 326
    goto :goto_8

    .line 327
    :catchall_0
    move-exception v0

    .line 328
    goto :goto_9

    .line 329
    :cond_10
    const/4 v8, 0x3

    .line 330
    new-instance v3, Lm/j;

    .line 331
    .line 332
    sget-object v9, Lm/n0;->a:Ly/s;

    .line 333
    .line 334
    neg-float v4, v4

    .line 335
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    const/16 v10, 0x3c

    .line 340
    .line 341
    invoke-direct {v3, v9, v4, v5, v10}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;I)V

    .line 342
    .line 343
    .line 344
    iput-object v3, v1, Ls/u;->v:Lm/j;

    .line 345
    .line 346
    new-instance v3, Ls/t;

    .line 347
    .line 348
    invoke-direct {v3, v1, v5}, Ls/t;-><init>(Ls/u;Lv1/d;)V

    .line 349
    .line 350
    .line 351
    const/4 v4, 0x0

    .line 352
    invoke-static {v0, v5, v4, v3, v8}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 353
    .line 354
    .line 355
    :goto_8
    invoke-static {v2, v7, v6}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 356
    .line 357
    .line 358
    goto :goto_a

    .line 359
    :goto_9
    invoke-static {v2, v7, v6}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 360
    .line 361
    .line 362
    throw v0

    .line 363
    :cond_11
    :goto_a
    return-void

    .line 364
    :cond_12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 365
    .line 366
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    throw v2
.end method

.method public final g()Ls/l;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/u;->e:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ls/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public final h(FLs/l;)V
    .locals 12

    .line 1
    iget-boolean v0, p0, Ls/u;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget-object v0, p0, Ls/u;->a:Ls/a;

    .line 6
    .line 7
    iget-object v1, p2, Ls/l;->j:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_7

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    cmpg-float v1, p1, v1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-gez v1, :cond_0

    .line 20
    .line 21
    move v1, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget-object v3, p2, Ls/l;->j:Ljava/lang/Object;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-static {v3}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Ls/m;

    .line 33
    .line 34
    iget v4, v4, Ls/m;->a:I

    .line 35
    .line 36
    add-int/2addr v4, v2

    .line 37
    :goto_1
    move v7, v4

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    invoke-static {v3}, Ls1/l;->P(Ljava/util/List;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Ls/m;

    .line 44
    .line 45
    iget v4, v4, Ls/m;->a:I

    .line 46
    .line 47
    sub-int/2addr v4, v2

    .line 48
    goto :goto_1

    .line 49
    :goto_2
    if-ltz v7, :cond_7

    .line 50
    .line 51
    iget v2, p2, Ls/l;->m:I

    .line 52
    .line 53
    if-ge v7, v2, :cond_7

    .line 54
    .line 55
    iget v2, v0, Ls/a;->b:I

    .line 56
    .line 57
    if-eq v7, v2, :cond_5

    .line 58
    .line 59
    iget-boolean v2, v0, Ls/a;->d:Z

    .line 60
    .line 61
    if-eq v2, v1, :cond_2

    .line 62
    .line 63
    iget-object v2, v0, Ls/a;->c:Lt/z;

    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    invoke-interface {v2}, Lt/z;->cancel()V

    .line 68
    .line 69
    .line 70
    :cond_2
    iput-boolean v1, v0, Ls/a;->d:Z

    .line 71
    .line 72
    iput v7, v0, Ls/a;->b:I

    .line 73
    .line 74
    iget-object v2, p0, Ls/u;->p:Ls/o;

    .line 75
    .line 76
    iget-object v2, v2, Ls/o;->a:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v2, Ls/u;

    .line 79
    .line 80
    invoke-static {}, LQ/t;->c()LQ/i;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    if-eqz v4, :cond_3

    .line 85
    .line 86
    invoke-virtual {v4}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    const/4 v5, 0x0

    .line 92
    :goto_3
    invoke-static {v4}, LQ/t;->d(LQ/i;)LQ/i;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    :try_start_0
    iget-object v8, v2, Ls/u;->e:LG/j0;

    .line 97
    .line 98
    invoke-virtual {v8}, LG/j0;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    check-cast v8, Ls/l;

    .line 103
    .line 104
    iget-wide v8, v8, Ls/l;->i:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    invoke-static {v4, v6, v5}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, v2, Ls/u;->o:Lt/A;

    .line 110
    .line 111
    iget-object v4, v2, Lt/A;->c:LF0/n;

    .line 112
    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    new-instance v11, Lt/J;

    .line 116
    .line 117
    iget-object v10, v2, Lt/A;->b:Lt/K;

    .line 118
    .line 119
    move-object v5, v11

    .line 120
    move-object v6, v4

    .line 121
    invoke-direct/range {v5 .. v10}, Lt/J;-><init>(LF0/n;IJLt/K;)V

    .line 122
    .line 123
    .line 124
    iget-object v2, v4, LF0/n;->c:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v2, Lt/L;

    .line 127
    .line 128
    invoke-interface {v2, v11}, Lt/L;->d(Lt/J;)V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_4
    sget-object v11, Lt/g;->d:Lt/g;

    .line 133
    .line 134
    :goto_4
    iput-object v11, v0, Ls/a;->c:Lt/z;

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :catchall_0
    move-exception p1

    .line 138
    invoke-static {v4, v6, v5}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 139
    .line 140
    .line 141
    throw p1

    .line 142
    :cond_5
    :goto_5
    if-eqz v1, :cond_6

    .line 143
    .line 144
    invoke-static {v3}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Ls/m;

    .line 149
    .line 150
    iget v2, v1, Ls/m;->k:I

    .line 151
    .line 152
    iget v1, v1, Ls/m;->l:I

    .line 153
    .line 154
    add-int/2addr v2, v1

    .line 155
    iget v1, p2, Ls/l;->p:I

    .line 156
    .line 157
    add-int/2addr v2, v1

    .line 158
    iget p2, p2, Ls/l;->l:I

    .line 159
    .line 160
    sub-int/2addr v2, p2

    .line 161
    int-to-float p2, v2

    .line 162
    neg-float p1, p1

    .line 163
    cmpg-float p1, p2, p1

    .line 164
    .line 165
    if-gez p1, :cond_7

    .line 166
    .line 167
    iget-object p1, v0, Ls/a;->c:Lt/z;

    .line 168
    .line 169
    if-eqz p1, :cond_7

    .line 170
    .line 171
    invoke-interface {p1}, Lt/z;->a()V

    .line 172
    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_6
    invoke-static {v3}, Ls1/l;->P(Ljava/util/List;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    check-cast v1, Ls/m;

    .line 180
    .line 181
    iget v1, v1, Ls/m;->k:I

    .line 182
    .line 183
    iget p2, p2, Ls/l;->k:I

    .line 184
    .line 185
    sub-int/2addr p2, v1

    .line 186
    int-to-float p2, p2

    .line 187
    cmpg-float p1, p2, p1

    .line 188
    .line 189
    if-gez p1, :cond_7

    .line 190
    .line 191
    iget-object p1, v0, Ls/a;->c:Lt/z;

    .line 192
    .line 193
    if-eqz p1, :cond_7

    .line 194
    .line 195
    invoke-interface {p1}, Lt/z;->a()V

    .line 196
    .line 197
    .line 198
    :cond_7
    :goto_6
    return-void
.end method
