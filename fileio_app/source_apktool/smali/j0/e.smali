.class public final Lj0/e;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/p0;


# instance fields
.field public final q:Lp/c0;

.field public final r:LF0/n;

.field public final s:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lp/c0;LF0/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj0/e;->q:Lp/c0;

    .line 5
    .line 6
    iput-object p2, p0, Lj0/e;->r:LF0/n;

    .line 7
    .line 8
    const-string p1, "androidx.compose.ui.input.nestedscroll.NestedScrollNode"

    .line 9
    .line 10
    iput-object p1, p0, Lj0/e;->s:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final A0(JI)J
    .locals 4

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Lj0/e;

    .line 14
    .line 15
    :cond_0
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1, p1, p2, p3}, Lj0/e;->A0(JI)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-wide v0, v2

    .line 25
    :goto_0
    invoke-static {p1, p2, v0, v1}, LY/c;->g(JJ)J

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v1, v2, v3}, LY/c;->h(JJ)J

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    return-wide p1
.end method

.method public final o0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lj0/e;->r:LF0/n;

    .line 2
    .line 3
    iput-object p0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    new-instance v1, LA/K;

    .line 6
    .line 7
    const/16 v2, 0x10

    .line 8
    .line 9
    invoke-direct {v1, v2, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, LF0/n;->a:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, v0, LF0/n;->c:Ljava/lang/Object;

    .line 19
    .line 20
    return-void
.end method

.method public final p0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj0/e;->r:LF0/n;

    .line 2
    .line 3
    iget-object v1, v0, LF0/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lj0/e;

    .line 6
    .line 7
    if-ne v1, p0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, v0, LF0/n;->b:Ljava/lang/Object;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lj0/e;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w0()LM1/w;
    .locals 2

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lj0/e;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lj0/e;->w0()LM1/w;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget-object v0, p0, Lj0/e;->r:LF0/n;

    .line 21
    .line 22
    iget-object v0, v0, LF0/n;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LM1/w;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_1
    return-object v0

    .line 29
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v1, "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public final x0(JJLx1/c;)Ljava/lang/Object;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p5

    .line 3
    .line 4
    instance-of v2, v1, Lj0/c;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    move-object v2, v1

    .line 9
    check-cast v2, Lj0/c;

    .line 10
    .line 11
    iget v3, v2, Lj0/c;->l:I

    .line 12
    .line 13
    const/high16 v4, -0x80000000

    .line 14
    .line 15
    and-int v5, v3, v4

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    sub-int/2addr v3, v4

    .line 20
    iput v3, v2, Lj0/c;->l:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v2, Lj0/c;

    .line 24
    .line 25
    invoke-direct {v2, p0, v1}, Lj0/c;-><init>(Lj0/e;Lx1/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object v1, v2, Lj0/c;->j:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v9, Lw1/a;->d:Lw1/a;

    .line 31
    .line 32
    iget v3, v2, Lj0/c;->l:I

    .line 33
    .line 34
    const/4 v10, 0x2

    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    if-eq v3, v4, :cond_2

    .line 39
    .line 40
    if-ne v3, v10, :cond_1

    .line 41
    .line 42
    iget-wide v2, v2, Lj0/c;->h:J

    .line 43
    .line 44
    invoke-static {v1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v1

    .line 57
    :cond_2
    iget-wide v3, v2, Lj0/c;->i:J

    .line 58
    .line 59
    iget-wide v5, v2, Lj0/c;->h:J

    .line 60
    .line 61
    iget-object v7, v2, Lj0/c;->g:Lj0/e;

    .line 62
    .line 63
    invoke-static {v1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-wide v13, v3

    .line 67
    move-wide v11, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {v1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, v2, Lj0/c;->g:Lj0/e;

    .line 73
    .line 74
    move-wide/from16 v11, p1

    .line 75
    .line 76
    iput-wide v11, v2, Lj0/c;->h:J

    .line 77
    .line 78
    move-wide/from16 v13, p3

    .line 79
    .line 80
    iput-wide v13, v2, Lj0/c;->i:J

    .line 81
    .line 82
    iput v4, v2, Lj0/c;->l:I

    .line 83
    .line 84
    iget-object v3, v0, Lj0/e;->q:Lp/c0;

    .line 85
    .line 86
    move-wide/from16 v4, p1

    .line 87
    .line 88
    move-wide/from16 v6, p3

    .line 89
    .line 90
    move-object v8, v2

    .line 91
    invoke-virtual/range {v3 .. v8}, Lp/c0;->a(JJLx1/c;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-ne v1, v9, :cond_4

    .line 96
    .line 97
    return-object v9

    .line 98
    :cond_4
    move-object v7, v0

    .line 99
    :goto_1
    check-cast v1, LL0/o;

    .line 100
    .line 101
    iget-wide v4, v1, LL0/o;->a:J

    .line 102
    .line 103
    iget-boolean v1, v7, LS/p;->p:Z

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    if-eqz v1, :cond_5

    .line 107
    .line 108
    if-eqz v1, :cond_5

    .line 109
    .line 110
    invoke-static {v7}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lj0/e;

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_5
    move-object v1, v3

    .line 118
    :goto_2
    if-eqz v1, :cond_7

    .line 119
    .line 120
    invoke-static {v11, v12, v4, v5}, LL0/o;->e(JJ)J

    .line 121
    .line 122
    .line 123
    move-result-wide v6

    .line 124
    invoke-static {v13, v14, v4, v5}, LL0/o;->d(JJ)J

    .line 125
    .line 126
    .line 127
    move-result-wide v11

    .line 128
    iput-object v3, v2, Lj0/c;->g:Lj0/e;

    .line 129
    .line 130
    iput-wide v4, v2, Lj0/c;->h:J

    .line 131
    .line 132
    iput v10, v2, Lj0/c;->l:I

    .line 133
    .line 134
    move-object v3, v1

    .line 135
    move-wide v13, v4

    .line 136
    move-wide v4, v6

    .line 137
    move-wide v6, v11

    .line 138
    move-object v8, v2

    .line 139
    invoke-virtual/range {v3 .. v8}, Lj0/e;->x0(JJLx1/c;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    if-ne v1, v9, :cond_6

    .line 144
    .line 145
    return-object v9

    .line 146
    :cond_6
    move-wide v2, v13

    .line 147
    :goto_3
    check-cast v1, LL0/o;

    .line 148
    .line 149
    iget-wide v4, v1, LL0/o;->a:J

    .line 150
    .line 151
    move-wide v13, v2

    .line 152
    goto :goto_4

    .line 153
    :cond_7
    move-wide v13, v4

    .line 154
    const-wide/16 v4, 0x0

    .line 155
    .line 156
    :goto_4
    invoke-static {v13, v14, v4, v5}, LL0/o;->e(JJ)J

    .line 157
    .line 158
    .line 159
    move-result-wide v1

    .line 160
    new-instance v3, LL0/o;

    .line 161
    .line 162
    invoke-direct {v3, v1, v2}, LL0/o;-><init>(J)V

    .line 163
    .line 164
    .line 165
    return-object v3
.end method

.method public final y0(JJI)J
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-wide/from16 v1, p3

    .line 3
    .line 4
    iget-object v3, v0, Lj0/e;->q:Lp/c0;

    .line 5
    .line 6
    iget-boolean v4, v3, Lp/c0;->b:Z

    .line 7
    .line 8
    const-wide/16 v5, 0x0

    .line 9
    .line 10
    if-eqz v4, :cond_1

    .line 11
    .line 12
    iget-object v3, v3, Lp/c0;->a:Lp/u0;

    .line 13
    .line 14
    iget-object v4, v3, Lp/u0;->a:Lp/m0;

    .line 15
    .line 16
    invoke-interface {v4}, Lp/m0;->e()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v4, v3, Lp/u0;->a:Lp/m0;

    .line 24
    .line 25
    invoke-virtual {v3, v1, v2}, Lp/u0;->f(J)F

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    invoke-virtual {v3, v7}, Lp/u0;->c(F)F

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    invoke-interface {v4, v7}, Lp/m0;->c(F)F

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-virtual {v3, v4}, Lp/u0;->c(F)F

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v3, v4}, Lp/u0;->g(F)J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    move-wide v3, v5

    .line 47
    :goto_1
    iget-boolean v7, v0, LS/p;->p:Z

    .line 48
    .line 49
    const/4 v8, 0x0

    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    if-eqz v7, :cond_2

    .line 53
    .line 54
    invoke-static {p0}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    move-object v8, v7

    .line 59
    check-cast v8, Lj0/e;

    .line 60
    .line 61
    :cond_2
    move-object v9, v8

    .line 62
    if-eqz v9, :cond_3

    .line 63
    .line 64
    move-wide/from16 v7, p1

    .line 65
    .line 66
    invoke-static {v7, v8, v3, v4}, LY/c;->h(JJ)J

    .line 67
    .line 68
    .line 69
    move-result-wide v10

    .line 70
    invoke-static {v1, v2, v3, v4}, LY/c;->g(JJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide v12

    .line 74
    move/from16 v14, p5

    .line 75
    .line 76
    invoke-virtual/range {v9 .. v14}, Lj0/e;->y0(JJI)J

    .line 77
    .line 78
    .line 79
    move-result-wide v5

    .line 80
    :cond_3
    invoke-static {v3, v4, v5, v6}, LY/c;->h(JJ)J

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    return-wide v1
.end method

.method public final z0(JLv1/d;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, Lj0/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lj0/d;

    .line 7
    .line 8
    iget v1, v0, Lj0/d;->k:I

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
    iput v1, v0, Lj0/d;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj0/d;

    .line 21
    .line 22
    check-cast p3, Lx1/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p3}, Lj0/d;-><init>(Lj0/e;Lx1/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p3, v0, Lj0/d;->i:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 30
    .line 31
    iget v2, v0, Lj0/d;->k:I

    .line 32
    .line 33
    const-wide/16 v3, 0x0

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x2

    .line 37
    const/4 v7, 0x1

    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    if-eq v2, v7, :cond_2

    .line 41
    .line 42
    if-ne v2, v6, :cond_1

    .line 43
    .line 44
    iget-wide p1, v0, Lj0/d;->h:J

    .line 45
    .line 46
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    iget-wide p1, v0, Lj0/d;->h:J

    .line 59
    .line 60
    iget-object v2, v0, Lj0/d;->g:Lj0/e;

    .line 61
    .line 62
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-boolean p3, p0, LS/p;->p:Z

    .line 70
    .line 71
    if-eqz p3, :cond_4

    .line 72
    .line 73
    if-eqz p3, :cond_4

    .line 74
    .line 75
    invoke-static {p0}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    check-cast p3, Lj0/e;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    move-object p3, v5

    .line 83
    :goto_1
    if-eqz p3, :cond_6

    .line 84
    .line 85
    iput-object p0, v0, Lj0/d;->g:Lj0/e;

    .line 86
    .line 87
    iput-wide p1, v0, Lj0/d;->h:J

    .line 88
    .line 89
    iput v7, v0, Lj0/d;->k:I

    .line 90
    .line 91
    invoke-virtual {p3, p1, p2, v0}, Lj0/e;->z0(JLv1/d;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    if-ne p3, v1, :cond_5

    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_5
    move-object v2, p0

    .line 99
    :goto_2
    check-cast p3, LL0/o;

    .line 100
    .line 101
    iget-wide v7, p3, LL0/o;->a:J

    .line 102
    .line 103
    move-wide v9, p1

    .line 104
    move-wide p1, v7

    .line 105
    move-wide v7, v9

    .line 106
    goto :goto_3

    .line 107
    :cond_6
    move-object v2, p0

    .line 108
    move-wide v7, p1

    .line 109
    move-wide p1, v3

    .line 110
    :goto_3
    iget-object p3, v2, Lj0/e;->q:Lp/c0;

    .line 111
    .line 112
    invoke-static {v7, v8, p1, p2}, LL0/o;->d(JJ)J

    .line 113
    .line 114
    .line 115
    iput-object v5, v0, Lj0/d;->g:Lj0/e;

    .line 116
    .line 117
    iput-wide p1, v0, Lj0/d;->h:J

    .line 118
    .line 119
    iput v6, v0, Lj0/d;->k:I

    .line 120
    .line 121
    new-instance p3, LL0/o;

    .line 122
    .line 123
    invoke-direct {p3, v3, v4}, LL0/o;-><init>(J)V

    .line 124
    .line 125
    .line 126
    if-ne p3, v1, :cond_7

    .line 127
    .line 128
    return-object v1

    .line 129
    :cond_7
    :goto_4
    check-cast p3, LL0/o;

    .line 130
    .line 131
    iget-wide v0, p3, LL0/o;->a:J

    .line 132
    .line 133
    invoke-static {p1, p2, v0, v1}, LL0/o;->e(JJ)J

    .line 134
    .line 135
    .line 136
    move-result-wide p1

    .line 137
    new-instance p3, LL0/o;

    .line 138
    .line 139
    invoke-direct {p3, p1, p2}, LL0/o;-><init>(J)V

    .line 140
    .line 141
    .line 142
    return-object p3
.end method
