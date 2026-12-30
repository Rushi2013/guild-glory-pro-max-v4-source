.class public final Lp/l0;
.super Lq0/m;
.source "SourceFile"

# interfaces
.implements Lq0/b0;
.implements LX/n;
.implements Li0/d;
.implements Lq0/m0;
.implements Lq0/k0;
.implements Lq0/k;


# instance fields
.field public A:Ln/c0;

.field public B:Lp/m;

.field public final C:LF0/n;

.field public final D:Lp/V;

.field public final E:Lp/m;

.field public final F:Lp/u0;

.field public final G:Lp/c0;

.field public final H:Lp/k;

.field public I:Lp/a;

.field public J:LD/z;

.field public K:Lp/k0;

.field public s:Lp/N;

.field public t:Lp/e;

.field public u:Z

.field public v:Lq/i;

.field public w:LO1/b;

.field public x:Lq/b;

.field public y:Z

.field public z:Lk0/C;


# direct methods
.method public constructor <init>(Ln/c0;Lp/d;Lp/m;Lp/N;Lp/m0;Lq/i;ZZ)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v8, p4

    .line 3
    .line 4
    move/from16 v9, p7

    .line 5
    .line 6
    sget-object v1, Lp/e;->g:Lp/e;

    .line 7
    .line 8
    invoke-direct {p0}, Lq0/m;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v8, v0, Lp/l0;->s:Lp/N;

    .line 12
    .line 13
    iput-object v1, v0, Lp/l0;->t:Lp/e;

    .line 14
    .line 15
    iput-boolean v9, v0, Lp/l0;->u:Z

    .line 16
    .line 17
    move-object/from16 v1, p6

    .line 18
    .line 19
    iput-object v1, v0, Lp/l0;->v:Lq/i;

    .line 20
    .line 21
    move-object v1, p1

    .line 22
    iput-object v1, v0, Lp/l0;->A:Ln/c0;

    .line 23
    .line 24
    move-object v1, p3

    .line 25
    iput-object v1, v0, Lp/l0;->B:Lp/m;

    .line 26
    .line 27
    new-instance v10, LF0/n;

    .line 28
    .line 29
    const/16 v1, 0xb

    .line 30
    .line 31
    invoke-direct {v10, v1}, LF0/n;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object v10, v0, Lp/l0;->C:LF0/n;

    .line 35
    .line 36
    new-instance v1, Lp/V;

    .line 37
    .line 38
    invoke-direct {v1}, LS/p;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-boolean v9, v1, Lp/V;->q:Z

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 44
    .line 45
    .line 46
    iput-object v1, v0, Lp/l0;->D:Lp/V;

    .line 47
    .line 48
    new-instance v1, Lp/m;

    .line 49
    .line 50
    new-instance v2, LA/Z;

    .line 51
    .line 52
    sget-object v3, Landroidx/compose/foundation/gestures/a;->c:Lp/Y;

    .line 53
    .line 54
    invoke-direct {v2, v3}, LA/Z;-><init>(LL0/b;)V

    .line 55
    .line 56
    .line 57
    new-instance v3, Lm/u;

    .line 58
    .line 59
    invoke-direct {v3, v2}, Lm/u;-><init>(LA/Z;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {v1, v3}, Lp/m;-><init>(Lm/u;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, v0, Lp/l0;->E:Lp/m;

    .line 66
    .line 67
    iget-object v3, v0, Lp/l0;->A:Ln/c0;

    .line 68
    .line 69
    iget-object v2, v0, Lp/l0;->B:Lp/m;

    .line 70
    .line 71
    if-nez v2, :cond_0

    .line 72
    .line 73
    move-object v4, v1

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move-object v4, v2

    .line 76
    :goto_0
    new-instance v11, Lp/u0;

    .line 77
    .line 78
    move-object v1, v11

    .line 79
    move-object/from16 v2, p5

    .line 80
    .line 81
    move-object/from16 v5, p4

    .line 82
    .line 83
    move/from16 v6, p8

    .line 84
    .line 85
    move-object v7, v10

    .line 86
    invoke-direct/range {v1 .. v7}, Lp/u0;-><init>(Lp/m0;Ln/c0;Lp/m;Lp/N;ZLF0/n;)V

    .line 87
    .line 88
    .line 89
    iput-object v11, v0, Lp/l0;->F:Lp/u0;

    .line 90
    .line 91
    new-instance v1, Lp/c0;

    .line 92
    .line 93
    invoke-direct {v1, v11, v9}, Lp/c0;-><init>(Lp/u0;Z)V

    .line 94
    .line 95
    .line 96
    iput-object v1, v0, Lp/l0;->G:Lp/c0;

    .line 97
    .line 98
    new-instance v2, Lp/k;

    .line 99
    .line 100
    move-object v3, p2

    .line 101
    move/from16 v4, p8

    .line 102
    .line 103
    invoke-direct {v2, v8, v11, v4, p2}, Lp/k;-><init>(Lp/N;Lp/u0;ZLp/d;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v2}, Lq0/m;->w0(Lq0/l;)V

    .line 107
    .line 108
    .line 109
    iput-object v2, v0, Lp/l0;->H:Lp/k;

    .line 110
    .line 111
    new-instance v3, Lj0/e;

    .line 112
    .line 113
    invoke-direct {v3, v1, v10}, Lj0/e;-><init>(Lp/c0;LF0/n;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v3}, Lq0/m;->w0(Lq0/l;)V

    .line 117
    .line 118
    .line 119
    new-instance v1, LX/t;

    .line 120
    .line 121
    invoke-direct {v1}, LS/p;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 125
    .line 126
    .line 127
    new-instance v1, Lu/i;

    .line 128
    .line 129
    invoke-direct {v1}, LS/p;-><init>()V

    .line 130
    .line 131
    .line 132
    iput-object v2, v1, Lu/i;->q:Lp/k;

    .line 133
    .line 134
    invoke-virtual {p0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 135
    .line 136
    .line 137
    new-instance v1, Ln/H;

    .line 138
    .line 139
    new-instance v2, LA/h0;

    .line 140
    .line 141
    const/16 v3, 0x17

    .line 142
    .line 143
    invoke-direct {v2, v3, p0}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-direct {v1}, LS/p;-><init>()V

    .line 147
    .line 148
    .line 149
    iput-object v2, v1, Ln/H;->q:LA/h0;

    .line 150
    .line 151
    invoke-virtual {p0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public static final A0(Lp/l0;Lp/t;Lx1/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lp/H;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, Lp/H;

    .line 10
    .line 11
    iget v1, v0, Lp/H;->l:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lp/H;->l:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lp/H;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, Lp/H;-><init>(Lp/l0;Lx1/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, Lp/H;->j:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 31
    .line 32
    iget v2, v0, Lp/H;->l:I

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, Lp/H;->i:Lq/b;

    .line 43
    .line 44
    iget-object p1, v0, Lp/H;->h:Lp/t;

    .line 45
    .line 46
    iget-object v0, v0, Lp/H;->g:Lp/l0;

    .line 47
    .line 48
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p1, v0, Lp/H;->h:Lp/t;

    .line 61
    .line 62
    iget-object p0, v0, Lp/H;->g:Lp/l0;

    .line 63
    .line 64
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, Lp/l0;->x:Lq/b;

    .line 72
    .line 73
    if-eqz p2, :cond_4

    .line 74
    .line 75
    iget-object v2, p0, Lp/l0;->v:Lq/i;

    .line 76
    .line 77
    if-eqz v2, :cond_4

    .line 78
    .line 79
    new-instance v5, Lq/a;

    .line 80
    .line 81
    invoke-direct {v5, p2}, Lq/a;-><init>(Lq/b;)V

    .line 82
    .line 83
    .line 84
    iput-object p0, v0, Lp/H;->g:Lp/l0;

    .line 85
    .line 86
    iput-object p1, v0, Lp/H;->h:Lp/t;

    .line 87
    .line 88
    iput v4, v0, Lp/H;->l:I

    .line 89
    .line 90
    invoke-virtual {v2, v5, v0}, Lq/i;->a(Lq/h;Lx1/c;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    if-ne p2, v1, :cond_4

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    :goto_1
    new-instance p2, Lq/b;

    .line 98
    .line 99
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    iget-object v2, p0, Lp/l0;->v:Lq/i;

    .line 103
    .line 104
    if-eqz v2, :cond_6

    .line 105
    .line 106
    iput-object p0, v0, Lp/H;->g:Lp/l0;

    .line 107
    .line 108
    iput-object p1, v0, Lp/H;->h:Lp/t;

    .line 109
    .line 110
    iput-object p2, v0, Lp/H;->i:Lq/b;

    .line 111
    .line 112
    iput v3, v0, Lp/H;->l:I

    .line 113
    .line 114
    invoke-virtual {v2, p2, v0}, Lq/i;->a(Lq/h;Lx1/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-ne v0, v1, :cond_5

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    move-object v0, p0

    .line 122
    move-object p0, p2

    .line 123
    :goto_2
    move-object p2, p0

    .line 124
    move-object p0, v0

    .line 125
    :cond_6
    iput-object p2, p0, Lp/l0;->x:Lq/b;

    .line 126
    .line 127
    iget-wide p0, p1, Lp/t;->a:J

    .line 128
    .line 129
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 130
    .line 131
    :goto_3
    return-object v1
.end method

.method public static final B0(Lp/l0;Lp/u;Lx1/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lp/I;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, Lp/I;

    .line 10
    .line 11
    iget v1, v0, Lp/I;->k:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lp/I;->k:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lp/I;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, Lp/I;-><init>(Lp/l0;Lx1/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, Lp/I;->i:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 31
    .line 32
    iget v2, v0, Lp/I;->k:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, Lp/I;->h:Lp/u;

    .line 40
    .line 41
    iget-object p0, v0, Lp/I;->g:Lp/l0;

    .line 42
    .line 43
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, Lp/l0;->x:Lq/b;

    .line 59
    .line 60
    if-eqz p2, :cond_4

    .line 61
    .line 62
    iget-object v2, p0, Lp/l0;->v:Lq/i;

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    new-instance v4, Lq/c;

    .line 67
    .line 68
    invoke-direct {v4, p2}, Lq/c;-><init>(Lq/b;)V

    .line 69
    .line 70
    .line 71
    iput-object p0, v0, Lp/I;->g:Lp/l0;

    .line 72
    .line 73
    iput-object p1, v0, Lp/I;->h:Lp/u;

    .line 74
    .line 75
    iput v3, v0, Lp/I;->k:I

    .line 76
    .line 77
    invoke-virtual {v2, v4, v0}, Lq/i;->a(Lq/h;Lx1/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    if-ne p2, v1, :cond_3

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :goto_1
    const/4 p2, 0x0

    .line 85
    iput-object p2, p0, Lp/l0;->x:Lq/b;

    .line 86
    .line 87
    :cond_4
    iget-wide p1, p1, Lp/u;->a:J

    .line 88
    .line 89
    invoke-virtual {p0, p1, p2}, Lp/l0;->D0(J)V

    .line 90
    .line 91
    .line 92
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 93
    .line 94
    :goto_2
    return-object v1
.end method

.method public static final z0(Lp/l0;Lx1/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lp/G;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lp/G;

    .line 10
    .line 11
    iget v1, v0, Lp/G;->j:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lp/G;->j:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lp/G;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lp/G;-><init>(Lp/l0;Lx1/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, Lp/G;->h:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 31
    .line 32
    iget v2, v0, Lp/G;->j:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lp/G;->g:Lp/l0;

    .line 40
    .line 41
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lp/l0;->x:Lq/b;

    .line 57
    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    iget-object v2, p0, Lp/l0;->v:Lq/i;

    .line 61
    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    new-instance v4, Lq/a;

    .line 65
    .line 66
    invoke-direct {v4, p1}, Lq/a;-><init>(Lq/b;)V

    .line 67
    .line 68
    .line 69
    iput-object p0, v0, Lp/G;->g:Lp/l0;

    .line 70
    .line 71
    iput v3, v0, Lp/G;->j:I

    .line 72
    .line 73
    invoke-virtual {v2, v4, v0}, Lq/i;->a(Lq/h;Lx1/c;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v1, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 81
    iput-object p1, p0, Lp/l0;->x:Lq/b;

    .line 82
    .line 83
    :cond_4
    const-wide/16 v0, 0x0

    .line 84
    .line 85
    invoke-virtual {p0, v0, v1}, Lp/l0;->D0(J)V

    .line 86
    .line 87
    .line 88
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 89
    .line 90
    :goto_2
    return-object v1
.end method


# virtual methods
.method public final C(Lx0/i;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lp/l0;->u:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lp/l0;->J:LD/z;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lp/l0;->K:Lp/k0;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    new-instance v0, LD/z;

    .line 15
    .line 16
    const/16 v2, 0x9

    .line 17
    .line 18
    invoke-direct {v0, v2, p0}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lp/l0;->J:LD/z;

    .line 22
    .line 23
    new-instance v0, Lp/k0;

    .line 24
    .line 25
    invoke-direct {v0, p0, v1}, Lp/k0;-><init>(Lp/l0;Lv1/d;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lp/l0;->K:Lp/k0;

    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lp/l0;->J:LD/z;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 35
    .line 36
    sget-object v2, Lx0/h;->d:Lx0/s;

    .line 37
    .line 38
    new-instance v3, Lx0/a;

    .line 39
    .line 40
    invoke-direct {v3, v1, v0}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v2, v3}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v0, p0, Lp/l0;->K:Lp/k0;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    sget-object v1, Lx0/r;->a:[LJ1/d;

    .line 51
    .line 52
    sget-object v1, Lx0/h;->e:Lx0/s;

    .line 53
    .line 54
    invoke-virtual {p1, v1, v0}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method public final C0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lp/l0;->x:Lq/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lp/l0;->v:Lq/i;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lq/a;

    .line 10
    .line 11
    invoke-direct {v2, v0}, Lq/a;-><init>(Lq/b;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lq/i;->b(Lq/h;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lp/l0;->x:Lq/b;

    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public final D0(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Lp/l0;->C:LF0/n;

    .line 2
    .line 3
    iget-object v0, v0, LF0/n;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LD1/j;

    .line 6
    .line 7
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LM1/w;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v1, Lp/e0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, p1, p2, v2}, Lp/e0;-><init>(Lp/l0;JLv1/d;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-static {v0, v2, p2, v1, p1}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p2, "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public final N()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp/l0;->z:Lk0/C;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lk0/C;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final W(Lk0/i;Lk0/j;J)V
    .locals 9

    .line 1
    iget-object v0, p1, Lk0/i;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    const/4 v4, 0x0

    .line 10
    if-ge v3, v1, :cond_2

    .line 11
    .line 12
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    check-cast v5, Lk0/s;

    .line 17
    .line 18
    iget-object v6, p0, Lp/l0;->t:Lp/e;

    .line 19
    .line 20
    invoke-virtual {v6, v5}, Lp/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    iget-boolean v0, p0, Lp/l0;->u:Z

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget-object v0, p0, Lp/l0;->z:Lk0/C;

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    new-instance v0, Lp/F;

    .line 41
    .line 42
    invoke-direct {v0, p0, v4}, Lp/F;-><init>(Lp/l0;Lv1/d;)V

    .line 43
    .line 44
    .line 45
    sget-object v1, Lk0/w;->a:Lk0/i;

    .line 46
    .line 47
    new-instance v1, Lk0/C;

    .line 48
    .line 49
    invoke-direct {v1, v4, v4, v4, v0}, Lk0/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lp/l0;->z:Lk0/C;

    .line 56
    .line 57
    :cond_0
    iget-object v0, p0, Lp/l0;->z:Lk0/C;

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0, p1, p2, p3, p4}, Lk0/C;->W(Lk0/i;Lk0/j;J)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    :goto_1
    sget-object p3, Lk0/j;->e:Lk0/j;

    .line 69
    .line 70
    if-ne p2, p3, :cond_6

    .line 71
    .line 72
    iget p2, p1, Lk0/i;->c:I

    .line 73
    .line 74
    const/4 p3, 0x6

    .line 75
    invoke-static {p2, p3}, Lk0/q;->d(II)Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    iget-object p1, p1, Lk0/i;->a:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    move p3, v2

    .line 88
    :goto_2
    if-ge p3, p2, :cond_4

    .line 89
    .line 90
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p4

    .line 94
    check-cast p4, Lk0/s;

    .line 95
    .line 96
    invoke-virtual {p4}, Lk0/s;->b()Z

    .line 97
    .line 98
    .line 99
    move-result p4

    .line 100
    if-eqz p4, :cond_3

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_3
    add-int/lit8 p3, p3, 0x1

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    iget-object p2, p0, Lp/l0;->I:Lp/a;

    .line 107
    .line 108
    invoke-static {p2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object p2, p2, Lq0/D;->t:LL0/b;

    .line 116
    .line 117
    new-instance p3, LY/c;

    .line 118
    .line 119
    const-wide/16 v0, 0x0

    .line 120
    .line 121
    invoke-direct {p3, v0, v1}, LY/c;-><init>(J)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 125
    .line 126
    .line 127
    move-result p4

    .line 128
    move v0, v2

    .line 129
    :goto_3
    iget-wide v5, p3, LY/c;->a:J

    .line 130
    .line 131
    if-ge v0, p4, :cond_5

    .line 132
    .line 133
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p3

    .line 137
    check-cast p3, Lk0/s;

    .line 138
    .line 139
    iget-wide v7, p3, Lk0/s;->j:J

    .line 140
    .line 141
    invoke-static {v5, v6, v7, v8}, LY/c;->h(JJ)J

    .line 142
    .line 143
    .line 144
    move-result-wide v5

    .line 145
    new-instance p3, LY/c;

    .line 146
    .line 147
    invoke-direct {p3, v5, v6}, LY/c;-><init>(J)V

    .line 148
    .line 149
    .line 150
    add-int/lit8 v0, v0, 0x1

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_5
    const/16 p3, 0x40

    .line 154
    .line 155
    int-to-float p3, p3

    .line 156
    invoke-interface {p2, p3}, LL0/b;->H(F)F

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    neg-float p2, p2

    .line 161
    invoke-static {p2, v5, v6}, LY/c;->i(FJ)J

    .line 162
    .line 163
    .line 164
    move-result-wide p2

    .line 165
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 166
    .line 167
    .line 168
    move-result-object p4

    .line 169
    new-instance v0, Lp/i0;

    .line 170
    .line 171
    invoke-direct {v0, p0, p2, p3, v4}, Lp/i0;-><init>(Lp/l0;JLv1/d;)V

    .line 172
    .line 173
    .line 174
    const/4 p2, 0x3

    .line 175
    invoke-static {p4, v4, v2, v0, p2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 176
    .line 177
    .line 178
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    :goto_4
    if-ge v2, p2, :cond_6

    .line 183
    .line 184
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    check-cast p3, Lk0/s;

    .line 189
    .line 190
    invoke-virtual {p3}, Lk0/s;->a()V

    .line 191
    .line 192
    .line 193
    add-int/lit8 v2, v2, 0x1

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_6
    :goto_5
    return-void
.end method

.method public final g0()V
    .locals 2

    .line 1
    new-instance v0, Lp/E;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, Lp/E;-><init>(Lp/l0;I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lq0/f;->q(LS/p;Lkotlin/jvm/functions/Function0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final h0(LX/k;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, LX/k;->b(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final n(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final o0()V
    .locals 2

    .line 1
    new-instance v0, Lp/E;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, Lp/E;-><init>(Lp/l0;I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lq0/f;->q(LS/p;Lkotlin/jvm/functions/Function0;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lp/a;->a:Lp/a;

    .line 11
    .line 12
    iput-object v0, p0, Lp/l0;->I:Lp/a;

    .line 13
    .line 14
    return-void
.end method

.method public final p0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lp/l0;->y:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lp/l0;->C0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final r(Landroid/view/KeyEvent;)Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Lp/l0;->u:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    invoke-static {p1}, Li0/c;->u(Landroid/view/KeyEvent;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    sget-wide v4, Li0/a;->l:J

    .line 11
    .line 12
    invoke-static {v2, v3, v4, v5}, Li0/a;->a(JJ)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, LY/d;->u(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    sget-wide v4, Li0/a;->k:J

    .line 27
    .line 28
    invoke-static {v2, v3, v4, v5}, Li0/a;->a(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_5

    .line 33
    .line 34
    :cond_0
    invoke-static {p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x2

    .line 39
    invoke-static {v0, v2}, LY/h;->o(II)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_5

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    iget-object v0, p0, Lp/l0;->F:Lp/u0;

    .line 52
    .line 53
    iget-object v0, v0, Lp/u0;->d:Lp/N;

    .line 54
    .line 55
    sget-object v2, Lp/N;->d:Lp/N;

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    if-ne v0, v2, :cond_1

    .line 59
    .line 60
    move v0, v3

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    move v0, v1

    .line 63
    :goto_0
    const/4 v2, 0x0

    .line 64
    iget-object v4, p0, Lp/l0;->H:Lp/k;

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget-wide v4, v4, Lp/k;->y:J

    .line 69
    .line 70
    const-wide v6, 0xffffffffL

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    and-long/2addr v4, v6

    .line 76
    long-to-int v0, v4

    .line 77
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    invoke-static {p1}, LY/d;->u(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v4

    .line 85
    sget-wide v6, Li0/a;->k:J

    .line 86
    .line 87
    invoke-static {v4, v5, v6, v7}, Li0/a;->a(JJ)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_2

    .line 92
    .line 93
    int-to-float p1, v0

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    int-to-float p1, v0

    .line 96
    neg-float p1, p1

    .line 97
    :goto_1
    invoke-static {v2, p1}, LY/d;->z(FF)J

    .line 98
    .line 99
    .line 100
    move-result-wide v4

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    iget-wide v4, v4, Lp/k;->y:J

    .line 103
    .line 104
    const/16 v0, 0x20

    .line 105
    .line 106
    shr-long/2addr v4, v0

    .line 107
    long-to-int v0, v4

    .line 108
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    invoke-static {p1}, LY/d;->u(I)J

    .line 113
    .line 114
    .line 115
    move-result-wide v4

    .line 116
    sget-wide v6, Li0/a;->k:J

    .line 117
    .line 118
    invoke-static {v4, v5, v6, v7}, Li0/a;->a(JJ)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_4

    .line 123
    .line 124
    int-to-float p1, v0

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    int-to-float p1, v0

    .line 127
    neg-float p1, p1

    .line 128
    :goto_2
    invoke-static {p1, v2}, LY/d;->z(FF)J

    .line 129
    .line 130
    .line 131
    move-result-wide v4

    .line 132
    :goto_3
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    new-instance v0, Lp/g0;

    .line 137
    .line 138
    const/4 v2, 0x0

    .line 139
    invoke-direct {v0, p0, v4, v5, v2}, Lp/g0;-><init>(Lp/l0;JLv1/d;)V

    .line 140
    .line 141
    .line 142
    const/4 v4, 0x3

    .line 143
    invoke-static {p1, v2, v1, v0, v4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 144
    .line 145
    .line 146
    move v1, v3

    .line 147
    :cond_5
    return v1
.end method
