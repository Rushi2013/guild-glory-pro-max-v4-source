.class public final Lq0/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/d;


# instance fields
.field public final d:Lb0/b;

.field public e:Lq0/o;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lb0/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb0/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LL0/b;->B(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public final D(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LL0/b;->D(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final E(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LL0/b;->E(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public final F(JFJFLb0/c;LZ/l;I)V
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 3
    .line 4
    move-wide v2, p1

    .line 5
    move v4, p3

    .line 6
    move-wide v5, p4

    .line 7
    move/from16 v7, p6

    .line 8
    .line 9
    move-object/from16 v8, p7

    .line 10
    .line 11
    move-object/from16 v9, p8

    .line 12
    .line 13
    move/from16 v10, p9

    .line 14
    .line 15
    invoke-virtual/range {v1 .. v10}, Lb0/b;->F(JFJFLb0/c;LZ/l;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final H(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/b;->b()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-float/2addr v0, p1

    .line 8
    return v0
.end method

.method public final I(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LL0/b;->I(J)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final S()LF0/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/b;->e:LF0/n;

    .line 4
    .line 5
    return-object v0
.end method

.method public final T(JFFJJFLb0/c;LZ/l;I)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 3
    .line 4
    move-wide v2, p1

    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p4

    .line 8
    .line 9
    move-wide/from16 v6, p5

    .line 10
    .line 11
    move-wide/from16 v8, p7

    .line 12
    .line 13
    move/from16 v10, p9

    .line 14
    .line 15
    move-object/from16 v11, p10

    .line 16
    .line 17
    move-object/from16 v12, p11

    .line 18
    .line 19
    move/from16 v13, p12

    .line 20
    .line 21
    invoke-virtual/range {v1 .. v13}, Lb0/b;->T(JFFJJFLb0/c;LZ/l;I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final U(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LL0/b;->U(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final X(JJJFLb0/c;LZ/l;I)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 3
    .line 4
    move-wide v2, p1

    .line 5
    move-wide v4, p3

    .line 6
    move-wide/from16 v6, p5

    .line 7
    .line 8
    move/from16 v8, p7

    .line 9
    .line 10
    move-object/from16 v9, p8

    .line 11
    .line 12
    move-object/from16 v10, p9

    .line 13
    .line 14
    move/from16 v11, p10

    .line 15
    .line 16
    invoke-virtual/range {v1 .. v11}, Lb0/b;->X(JJJFLb0/c;LZ/l;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final a()V
    .locals 12

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/b;->e:LF0/n;

    .line 4
    .line 5
    invoke-virtual {v1}, LF0/n;->h()LZ/p;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lq0/F;->e:Lq0/o;

    .line 10
    .line 11
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    move-object v3, v2

    .line 15
    check-cast v3, LS/p;

    .line 16
    .line 17
    iget-object v4, v3, LS/p;->d:LS/p;

    .line 18
    .line 19
    iget-object v4, v4, LS/p;->i:LS/p;

    .line 20
    .line 21
    const/4 v9, 0x4

    .line 22
    const/4 v10, 0x0

    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    :cond_0
    :goto_0
    move-object v4, v10

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    iget v5, v4, LS/p;->g:I

    .line 28
    .line 29
    and-int/2addr v5, v9

    .line 30
    if-nez v5, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    if-eqz v4, :cond_0

    .line 34
    .line 35
    iget v5, v4, LS/p;->f:I

    .line 36
    .line 37
    and-int/lit8 v6, v5, 0x2

    .line 38
    .line 39
    if-eqz v6, :cond_3

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    and-int/lit8 v5, v5, 0x4

    .line 43
    .line 44
    if-eqz v5, :cond_4

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_4
    iget-object v4, v4, LS/p;->i:LS/p;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :goto_2
    if-eqz v4, :cond_c

    .line 51
    .line 52
    move-object v11, v10

    .line 53
    :goto_3
    if-eqz v4, :cond_e

    .line 54
    .line 55
    instance-of v2, v4, Lq0/o;

    .line 56
    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    move-object v7, v4

    .line 60
    check-cast v7, Lq0/o;

    .line 61
    .line 62
    iget-object v2, v0, Lb0/b;->e:LF0/n;

    .line 63
    .line 64
    iget-object v2, v2, LF0/n;->a:Ljava/lang/Object;

    .line 65
    .line 66
    move-object v8, v2

    .line 67
    check-cast v8, Lc0/b;

    .line 68
    .line 69
    invoke-static {v7, v9}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    iget-wide v2, v6, Lo0/M;->f:J

    .line 74
    .line 75
    invoke-static {v2, v3}, Li0/c;->I(J)J

    .line 76
    .line 77
    .line 78
    move-result-wide v4

    .line 79
    iget-object v2, v6, Lq0/Z;->o:Lq0/D;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {v2}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Lr0/w;

    .line 89
    .line 90
    invoke-virtual {v2}, Lr0/w;->getSharedDrawScope()Lq0/F;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    move-object v3, v1

    .line 95
    invoke-virtual/range {v2 .. v8}, Lq0/F;->c(LZ/p;JLq0/Z;Lq0/o;Lc0/b;)V

    .line 96
    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_5
    iget v2, v4, LS/p;->f:I

    .line 100
    .line 101
    and-int/2addr v2, v9

    .line 102
    if-eqz v2, :cond_b

    .line 103
    .line 104
    instance-of v2, v4, Lq0/m;

    .line 105
    .line 106
    if-eqz v2, :cond_b

    .line 107
    .line 108
    move-object v2, v4

    .line 109
    check-cast v2, Lq0/m;

    .line 110
    .line 111
    iget-object v2, v2, Lq0/m;->r:LS/p;

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    :goto_4
    const/4 v5, 0x1

    .line 115
    if-eqz v2, :cond_a

    .line 116
    .line 117
    iget v6, v2, LS/p;->f:I

    .line 118
    .line 119
    and-int/2addr v6, v9

    .line 120
    if-eqz v6, :cond_9

    .line 121
    .line 122
    add-int/lit8 v3, v3, 0x1

    .line 123
    .line 124
    if-ne v3, v5, :cond_6

    .line 125
    .line 126
    move-object v4, v2

    .line 127
    goto :goto_5

    .line 128
    :cond_6
    if-nez v11, :cond_7

    .line 129
    .line 130
    new-instance v11, LI/d;

    .line 131
    .line 132
    const/16 v5, 0x10

    .line 133
    .line 134
    new-array v5, v5, [LS/p;

    .line 135
    .line 136
    invoke-direct {v11, v5}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_7
    if-eqz v4, :cond_8

    .line 140
    .line 141
    invoke-virtual {v11, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    move-object v4, v10

    .line 145
    :cond_8
    invoke-virtual {v11, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_9
    :goto_5
    iget-object v2, v2, LS/p;->i:LS/p;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_a
    if-ne v3, v5, :cond_b

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_b
    :goto_6
    invoke-static {v11}, Lq0/f;->f(LI/d;)LS/p;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    goto :goto_3

    .line 159
    :cond_c
    invoke-static {v2, v9}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v2}, Lq0/Z;->I0()LS/p;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    iget-object v3, v3, LS/p;->d:LS/p;

    .line 168
    .line 169
    if-ne v4, v3, :cond_d

    .line 170
    .line 171
    iget-object v2, v2, Lq0/Z;->p:Lq0/Z;

    .line 172
    .line 173
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_d
    iget-object v0, v0, Lb0/b;->e:LF0/n;

    .line 177
    .line 178
    iget-object v0, v0, LF0/n;->a:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v0, Lc0/b;

    .line 181
    .line 182
    invoke-virtual {v2, v1, v0}, Lq0/Z;->U0(LZ/p;Lc0/b;)V

    .line 183
    .line 184
    .line 185
    :cond_e
    return-void
.end method

.method public final b()F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/b;->b()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final c(LZ/p;JLq0/Z;Lq0/o;Lc0/b;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lq0/F;->e:Lq0/o;

    .line 2
    .line 3
    iput-object p5, p0, Lq0/F;->e:Lq0/o;

    .line 4
    .line 5
    iget-object v1, p4, Lq0/Z;->o:Lq0/D;

    .line 6
    .line 7
    iget-object v1, v1, Lq0/D;->u:LL0/k;

    .line 8
    .line 9
    iget-object v2, p0, Lq0/F;->d:Lb0/b;

    .line 10
    .line 11
    iget-object v3, v2, Lb0/b;->e:LF0/n;

    .line 12
    .line 13
    invoke-virtual {v3}, LF0/n;->j()LL0/b;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-object v2, v2, Lb0/b;->e:LF0/n;

    .line 18
    .line 19
    invoke-virtual {v2}, LF0/n;->n()LL0/k;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v2}, LF0/n;->h()LZ/p;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v2}, LF0/n;->p()J

    .line 28
    .line 29
    .line 30
    move-result-wide v6

    .line 31
    iget-object v8, v2, LF0/n;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v8, Lc0/b;

    .line 34
    .line 35
    invoke-virtual {v2, p4}, LF0/n;->x(LL0/b;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v1}, LF0/n;->z(LL0/k;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, LF0/n;->w(LZ/p;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, p2, p3}, LF0/n;->A(J)V

    .line 45
    .line 46
    .line 47
    iput-object p6, v2, LF0/n;->a:Ljava/lang/Object;

    .line 48
    .line 49
    invoke-interface {p1}, LZ/p;->h()V

    .line 50
    .line 51
    .line 52
    :try_start_0
    invoke-interface {p5, p0}, Lq0/o;->e(Lq0/F;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, LZ/p;->b()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v3}, LF0/n;->x(LL0/b;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v4}, LF0/n;->z(LL0/k;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v5}, LF0/n;->w(LZ/p;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v6, v7}, LF0/n;->A(J)V

    .line 68
    .line 69
    .line 70
    iput-object v8, v2, LF0/n;->a:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v0, p0, Lq0/F;->e:Lq0/o;

    .line 73
    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p2

    .line 76
    invoke-interface {p1}, LZ/p;->b()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v3}, LF0/n;->x(LL0/b;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v4}, LF0/n;->z(LL0/k;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v5}, LF0/n;->w(LZ/p;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v6, v7}, LF0/n;->A(J)V

    .line 89
    .line 90
    .line 91
    iput-object v8, v2, LF0/n;->a:Ljava/lang/Object;

    .line 92
    .line 93
    throw p2
.end method

.method public final d(LZ/i;JFLb0/c;LZ/l;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    iget-object v1, v0, Lb0/b;->d:Lb0/a;

    .line 4
    .line 5
    iget-object v7, v1, Lb0/a;->c:LZ/p;

    .line 6
    .line 7
    move-wide v1, p2

    .line 8
    move-object v3, p5

    .line 9
    move v4, p4

    .line 10
    move-object v5, p6

    .line 11
    move v6, p7

    .line 12
    invoke-static/range {v0 .. v6}, Lb0/b;->a(Lb0/b;JLb0/c;FLZ/l;I)LZ/g;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-interface {v7, p1, p2}, LZ/p;->d(LZ/I;LZ/g;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final d0(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LL0/b;->d0(I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final e(LZ/J;JJFLb0/c;LZ/l;I)V
    .locals 13

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 3
    .line 4
    iget-object v2, v1, Lb0/b;->d:Lb0/a;

    .line 5
    .line 6
    iget-object v8, v2, Lb0/a;->c:LZ/p;

    .line 7
    .line 8
    invoke-static/range {p2 .. p3}, LY/c;->d(J)F

    .line 9
    .line 10
    .line 11
    move-result v9

    .line 12
    invoke-static/range {p2 .. p3}, LY/c;->e(J)F

    .line 13
    .line 14
    .line 15
    move-result v10

    .line 16
    invoke-static/range {p2 .. p3}, LY/c;->d(J)F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static/range {p4 .. p5}, LY/i;->d(J)F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    add-float v11, v3, v2

    .line 25
    .line 26
    invoke-static/range {p2 .. p3}, LY/c;->e(J)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-static/range {p4 .. p5}, LY/i;->b(J)F

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    add-float v12, v3, v2

    .line 35
    .line 36
    const/4 v7, 0x1

    .line 37
    move-object v2, p1

    .line 38
    move-object/from16 v3, p7

    .line 39
    .line 40
    move/from16 v4, p6

    .line 41
    .line 42
    move-object/from16 v5, p8

    .line 43
    .line 44
    move/from16 v6, p9

    .line 45
    .line 46
    invoke-virtual/range {v1 .. v7}, Lb0/b;->c(LZ/J;Lb0/c;FLZ/l;II)LZ/g;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    move-object p1, v8

    .line 51
    move p2, v9

    .line 52
    move/from16 p3, v10

    .line 53
    .line 54
    move/from16 p4, v11

    .line 55
    .line 56
    move/from16 p5, v12

    .line 57
    .line 58
    move-object/from16 p6, v1

    .line 59
    .line 60
    invoke-interface/range {p1 .. p6}, LZ/p;->m(FFFFLZ/g;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final e0(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LL0/b;->e0(J)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final f0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/b;->b()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    div-float/2addr p1, v0

    .line 8
    return p1
.end method

.method public final g()J
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lb0/d;->g()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getLayoutDirection()LL0/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/a;->b:LL0/k;

    .line 6
    .line 7
    return-object v0
.end method

.method public final j(LZ/I;LZ/J;FLb0/c;LZ/l;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    invoke-virtual/range {v0 .. v6}, Lb0/b;->j(LZ/I;LZ/J;FLb0/c;LZ/l;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final j0(LA/Z;JJJJFLb0/c;LZ/l;II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    move-wide/from16 v3, p2

    .line 8
    .line 9
    move-wide/from16 v5, p4

    .line 10
    .line 11
    move-wide/from16 v7, p6

    .line 12
    .line 13
    move-wide/from16 v9, p8

    .line 14
    .line 15
    move/from16 v11, p10

    .line 16
    .line 17
    move-object/from16 v12, p11

    .line 18
    .line 19
    move-object/from16 v13, p12

    .line 20
    .line 21
    move/from16 v14, p13

    .line 22
    .line 23
    move/from16 v15, p14

    .line 24
    .line 25
    invoke-virtual/range {v1 .. v15}, Lb0/b;->j0(LA/Z;JJJJFLb0/c;LZ/l;II)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final k(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LL0/b;->k(F)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final p(JJJFIFLZ/l;I)V
    .locals 13

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 3
    .line 4
    move-wide v2, p1

    .line 5
    move-wide/from16 v4, p3

    .line 6
    .line 7
    move-wide/from16 v6, p5

    .line 8
    .line 9
    move/from16 v8, p7

    .line 10
    .line 11
    move/from16 v9, p8

    .line 12
    .line 13
    move/from16 v10, p9

    .line 14
    .line 15
    move-object/from16 v11, p10

    .line 16
    .line 17
    move/from16 v12, p11

    .line 18
    .line 19
    invoke-virtual/range {v1 .. v12}, Lb0/b;->p(JJJFIFLZ/l;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final q()F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb0/b;->q()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final v()J
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lb0/d;->v()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
