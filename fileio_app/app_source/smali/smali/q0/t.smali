.class public final Lq0/t;
.super Lq0/Z;
.source "SourceFile"


# static fields
.field public static final O:LZ/g;


# instance fields
.field public final M:Lq0/n0;

.field public N:Lq0/s;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, LZ/t;->h:I

    .line 6
    .line 7
    sget-wide v1, LZ/t;->d:J

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, LZ/g;->e(J)V

    .line 10
    .line 11
    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LZ/g;->k(F)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, LZ/g;->l(I)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lq0/t;->O:LZ/g;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lq0/D;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lq0/Z;-><init>(Lq0/D;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lq0/n0;

    .line 5
    .line 6
    invoke-direct {v0}, LS/p;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, v0, LS/p;->g:I

    .line 11
    .line 12
    iput-object v0, p0, Lq0/t;->M:Lq0/n0;

    .line 13
    .line 14
    iput-object p0, v0, LS/p;->k:Lq0/Z;

    .line 15
    .line 16
    iget-object p1, p1, Lq0/D;->f:Lq0/D;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    new-instance p1, Lq0/s;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lq0/O;-><init>(Lq0/Z;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    iput-object p1, p0, Lq0/t;->N:Lq0/s;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final D0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/t;->N:Lq0/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lq0/s;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lq0/O;-><init>(Lq0/Z;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lq0/t;->N:Lq0/s;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final G0()Lq0/O;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/t;->N:Lq0/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final I0()LS/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/t;->M:Lq0/n0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final N(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/D;->r()Ly/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ly/s;->u()Lo0/E;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lq0/D;

    .line 14
    .line 15
    iget-object v2, v0, Lq0/D;->y:LG/t;

    .line 16
    .line 17
    iget-object v2, v2, LG/t;->d:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Lq0/Z;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/D;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v1, v2, v0, p1}, Lo0/E;->a(Lo0/m;Ljava/util/List;I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public final N0(Lq0/d;JLq0/r;ZZ)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v8, p2

    .line 6
    .line 7
    move-object/from16 v7, p4

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v6, 0x1

    .line 11
    iget-object v3, v0, Lq0/Z;->o:Lq0/D;

    .line 12
    .line 13
    iget v4, v1, Lq0/d;->d:I

    .line 14
    .line 15
    packed-switch v4, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3}, Lq0/D;->o()Lx0/i;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    iget-boolean v4, v4, Lx0/i;->f:Z

    .line 25
    .line 26
    if-ne v4, v6, :cond_0

    .line 27
    .line 28
    move v4, v6

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v4, v2

    .line 31
    :goto_0
    xor-int/2addr v4, v6

    .line 32
    goto :goto_1

    .line 33
    :pswitch_0
    move v4, v6

    .line 34
    :goto_1
    if-eqz v4, :cond_4

    .line 35
    .line 36
    invoke-static/range {p2 .. p3}, LY/d;->Z(J)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    iget-object v4, v0, Lq0/Z;->G:Lq0/e0;

    .line 44
    .line 45
    if-eqz v4, :cond_3

    .line 46
    .line 47
    iget-boolean v5, v0, Lq0/Z;->s:Z

    .line 48
    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    invoke-interface {v4, v8, v9}, Lq0/e0;->j(J)Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_2
    :goto_2
    if-eqz p5, :cond_4

    .line 59
    .line 60
    invoke-virtual/range {p0 .. p0}, Lq0/Z;->H0()J

    .line 61
    .line 62
    .line 63
    move-result-wide v4

    .line 64
    invoke-virtual {v0, v8, v9, v4, v5}, Lq0/Z;->z0(JJ)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_4

    .line 73
    .line 74
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_4

    .line 79
    .line 80
    move/from16 v17, v2

    .line 81
    .line 82
    :goto_3
    move v2, v6

    .line 83
    goto :goto_5

    .line 84
    :cond_3
    :goto_4
    move/from16 v17, p6

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    move/from16 v17, p6

    .line 88
    .line 89
    :goto_5
    if-eqz v2, :cond_a

    .line 90
    .line 91
    iget v5, v7, Lq0/r;->f:I

    .line 92
    .line 93
    invoke-virtual {v3}, Lq0/D;->u()LI/d;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iget v3, v2, LI/d;->f:I

    .line 98
    .line 99
    if-lez v3, :cond_8

    .line 100
    .line 101
    sub-int/2addr v3, v6

    .line 102
    iget-object v4, v2, LI/d;->d:[Ljava/lang/Object;

    .line 103
    .line 104
    move/from16 v18, v3

    .line 105
    .line 106
    :goto_6
    aget-object v2, v4, v18

    .line 107
    .line 108
    check-cast v2, Lq0/D;

    .line 109
    .line 110
    invoke-virtual {v2}, Lq0/D;->E()Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_5

    .line 115
    .line 116
    iget v3, v1, Lq0/d;->d:I

    .line 117
    .line 118
    packed-switch v3, :pswitch_data_1

    .line 119
    .line 120
    .line 121
    iget-object v2, v2, Lq0/D;->y:LG/t;

    .line 122
    .line 123
    iget-object v3, v2, LG/t;->d:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v3, Lq0/Z;

    .line 126
    .line 127
    invoke-virtual {v3, v8, v9, v6}, Lq0/Z;->F0(JZ)J

    .line 128
    .line 129
    .line 130
    move-result-wide v12

    .line 131
    iget-object v2, v2, LG/t;->d:Ljava/lang/Object;

    .line 132
    .line 133
    move-object v10, v2

    .line 134
    check-cast v10, Lq0/Z;

    .line 135
    .line 136
    sget-object v11, Lq0/Z;->L:Lq0/d;

    .line 137
    .line 138
    const/4 v15, 0x1

    .line 139
    move-object/from16 v14, p4

    .line 140
    .line 141
    move/from16 v16, v17

    .line 142
    .line 143
    invoke-virtual/range {v10 .. v16}, Lq0/Z;->M0(Lq0/d;JLq0/r;ZZ)V

    .line 144
    .line 145
    .line 146
    move-object v10, v4

    .line 147
    move v11, v5

    .line 148
    move v12, v6

    .line 149
    move-object v13, v7

    .line 150
    goto :goto_7

    .line 151
    :pswitch_1
    move-object v10, v4

    .line 152
    move-wide/from16 v3, p2

    .line 153
    .line 154
    move v11, v5

    .line 155
    move-object/from16 v5, p4

    .line 156
    .line 157
    move v12, v6

    .line 158
    move/from16 v6, p5

    .line 159
    .line 160
    move-object v13, v7

    .line 161
    move/from16 v7, v17

    .line 162
    .line 163
    invoke-virtual/range {v2 .. v7}, Lq0/D;->w(JLq0/r;ZZ)V

    .line 164
    .line 165
    .line 166
    :goto_7
    invoke-virtual/range {p4 .. p4}, Lq0/r;->a()J

    .line 167
    .line 168
    .line 169
    move-result-wide v2

    .line 170
    const/16 v4, 0x20

    .line 171
    .line 172
    shr-long v4, v2, v4

    .line 173
    .line 174
    long-to-int v4, v4

    .line 175
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    const/4 v5, 0x0

    .line 180
    cmpg-float v4, v4, v5

    .line 181
    .line 182
    if-gez v4, :cond_6

    .line 183
    .line 184
    const-wide v4, 0xffffffffL

    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    and-long/2addr v2, v4

    .line 190
    long-to-int v2, v2

    .line 191
    if-eqz v2, :cond_6

    .line 192
    .line 193
    iget-boolean v2, v13, Lq0/r;->h:Z

    .line 194
    .line 195
    if-eqz v2, :cond_9

    .line 196
    .line 197
    iget v2, v13, Lq0/r;->g:I

    .line 198
    .line 199
    sub-int/2addr v2, v12

    .line 200
    iput v2, v13, Lq0/r;->f:I

    .line 201
    .line 202
    goto :goto_8

    .line 203
    :cond_5
    move-object v10, v4

    .line 204
    move v11, v5

    .line 205
    move v12, v6

    .line 206
    move-object v13, v7

    .line 207
    :cond_6
    :goto_8
    add-int/lit8 v18, v18, -0x1

    .line 208
    .line 209
    if-gez v18, :cond_7

    .line 210
    .line 211
    goto :goto_9

    .line 212
    :cond_7
    move-object v4, v10

    .line 213
    move v5, v11

    .line 214
    move v6, v12

    .line 215
    move-object v7, v13

    .line 216
    goto :goto_6

    .line 217
    :cond_8
    move v11, v5

    .line 218
    move-object v13, v7

    .line 219
    :cond_9
    :goto_9
    iput v11, v13, Lq0/r;->f:I

    .line 220
    .line 221
    :cond_a
    return-void

    .line 222
    nop

    .line 223
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch

    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_1
    .end packed-switch
.end method

.method public final Q(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/D;->r()Ly/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ly/s;->u()Lo0/E;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lq0/D;

    .line 14
    .line 15
    iget-object v2, v0, Lq0/D;->y:LG/t;

    .line 16
    .line 17
    iget-object v2, v2, LG/t;->d:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Lq0/Z;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/D;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v1, v2, v0, p1}, Lo0/E;->h(Lo0/m;Ljava/util/List;I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public final R(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/D;->r()Ly/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ly/s;->u()Lo0/E;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lq0/D;

    .line 14
    .line 15
    iget-object v2, v0, Lq0/D;->y:LG/t;

    .line 16
    .line 17
    iget-object v2, v2, LG/t;->d:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Lq0/Z;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/D;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v1, v2, v0, p1}, Lo0/E;->g(Lo0/m;Ljava/util/List;I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public final U0(LZ/p;Lc0/b;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    invoke-static {v0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Lq0/D;->u()LI/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v2, v0, LI/d;->f:I

    .line 12
    .line 13
    if-lez v2, :cond_2

    .line 14
    .line 15
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    :cond_0
    aget-object v4, v0, v3

    .line 19
    .line 20
    check-cast v4, Lq0/D;

    .line 21
    .line 22
    invoke-virtual {v4}, Lq0/D;->E()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4, p1, p2}, Lq0/D;->j(LZ/p;Lc0/b;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 32
    .line 33
    if-lt v3, v2, :cond_0

    .line 34
    .line 35
    :cond_2
    check-cast v1, Lr0/w;

    .line 36
    .line 37
    invoke-virtual {v1}, Lr0/w;->getShowLayoutBounds()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    sget-object p2, Lq0/t;->O:LZ/g;

    .line 44
    .line 45
    invoke-virtual {p0, p1, p2}, Lq0/Z;->B0(LZ/p;LZ/g;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    return-void
.end method

.method public final a(J)Lo0/M;
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Lo0/M;->h0(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 5
    .line 6
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget v2, v1, LI/d;->f:I

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :cond_0
    aget-object v4, v1, v3

    .line 18
    .line 19
    check-cast v4, Lq0/D;

    .line 20
    .line 21
    iget-object v4, v4, Lq0/D;->z:Lq0/K;

    .line 22
    .line 23
    iget-object v4, v4, Lq0/K;->r:Lq0/J;

    .line 24
    .line 25
    const/4 v5, 0x3

    .line 26
    iput v5, v4, Lq0/J;->n:I

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    if-lt v3, v2, :cond_0

    .line 31
    .line 32
    :cond_1
    iget-object v1, v0, Lq0/D;->r:Lo0/E;

    .line 33
    .line 34
    invoke-virtual {v0}, Lq0/D;->m()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v1, p0, v0, p1, p2}, Lo0/E;->c(Lo0/G;Ljava/util/List;J)Lo0/F;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Lq0/Z;->X0(Lo0/F;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lq0/Z;->S0()V

    .line 46
    .line 47
    .line 48
    return-object p0
.end method

.method public final c(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/D;->r()Ly/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ly/s;->u()Lo0/E;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lq0/D;

    .line 14
    .line 15
    iget-object v2, v0, Lq0/D;->y:LG/t;

    .line 16
    .line 17
    iget-object v2, v2, LG/t;->d:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Lq0/Z;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/D;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v1, v2, v0, p1}, Lo0/E;->f(Lo0/m;Ljava/util/List;I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public final c0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lq0/Z;->V0(JFLkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lq0/N;->j:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lq0/Z;->T0()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lq0/Z;->o:Lq0/D;

    .line 13
    .line 14
    iget-object p1, p1, Lq0/D;->z:Lq0/K;

    .line 15
    .line 16
    iget-object p1, p1, Lq0/K;->r:Lq0/J;

    .line 17
    .line 18
    invoke-virtual {p1}, Lq0/J;->p0()V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final k0(Lo0/l;)I
    .locals 5

    .line 1
    iget-object v0, p0, Lq0/t;->N:Lq0/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lq0/s;->k0(Lo0/l;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 11
    .line 12
    iget-object v0, v0, Lq0/D;->z:Lq0/K;

    .line 13
    .line 14
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 15
    .line 16
    iget-object v1, v0, Lq0/J;->H:Lq0/K;

    .line 17
    .line 18
    iget v2, v1, Lq0/K;->c:I

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    iget-object v4, v0, Lq0/J;->v:Lq0/E;

    .line 22
    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    iput-boolean v3, v4, Lq0/E;->d:Z

    .line 26
    .line 27
    iget-boolean v2, v4, Lq0/E;->b:Z

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    iput-boolean v3, v1, Lq0/K;->e:Z

    .line 32
    .line 33
    iput-boolean v3, v1, Lq0/K;->f:Z

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iput-boolean v3, v4, Lq0/E;->e:Z

    .line 37
    .line 38
    :cond_2
    :goto_0
    invoke-virtual {v0}, Lq0/J;->O()Lq0/t;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-boolean v3, v1, Lq0/N;->k:Z

    .line 43
    .line 44
    invoke-virtual {v0}, Lq0/J;->h()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Lq0/J;->O()Lq0/t;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    iput-boolean v1, v0, Lq0/N;->k:Z

    .line 53
    .line 54
    iget-object v0, v4, Lq0/E;->g:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Ljava/lang/Integer;

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/high16 p1, -0x80000000

    .line 70
    .line 71
    :goto_1
    return p1
.end method
