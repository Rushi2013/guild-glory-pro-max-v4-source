.class public abstract Lo/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LO0/F;

.field public static final b:Lo/c;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, LO0/F;

    .line 2
    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v1, v2}, LO0/F;-><init>(IZ)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lo/p;->a:LO0/F;

    .line 10
    .line 11
    new-instance v0, Lo/c;

    .line 12
    .line 13
    sget-wide v4, LZ/t;->c:J

    .line 14
    .line 15
    sget-wide v8, LZ/t;->b:J

    .line 16
    .line 17
    const v1, 0x3ec28f5c    # 0.38f

    .line 18
    .line 19
    .line 20
    invoke-static {v1, v8, v9}, LZ/t;->b(FJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v10

    .line 24
    invoke-static {v1, v8, v9}, LZ/t;->b(FJ)J

    .line 25
    .line 26
    .line 27
    move-result-wide v12

    .line 28
    move-object v3, v0

    .line 29
    move-wide v6, v8

    .line 30
    invoke-direct/range {v3 .. v13}, Lo/c;-><init>(JJJJJ)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lo/p;->b:Lo/c;

    .line 34
    .line 35
    return-void
.end method

.method public static final a(Lo/c;LS/q;LO/o;LG/p;I)V
    .locals 10

    .line 1
    const v0, -0x36e94d1d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p4, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p4

    .line 23
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p3, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 40
    .line 41
    if-nez v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p3, p2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    :cond_5
    and-int/lit16 v1, v0, 0x93

    .line 56
    .line 57
    const/16 v2, 0x92

    .line 58
    .line 59
    if-ne v1, v2, :cond_7

    .line 60
    .line 61
    invoke-virtual {p3}, LG/p;->B()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_6
    invoke-virtual {p3}, LG/p;->P()V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_6

    .line 72
    .line 73
    :cond_7
    :goto_4
    sget v3, Lo/k;->d:F

    .line 74
    .line 75
    sget v1, Lo/k;->e:F

    .line 76
    .line 77
    invoke-static {v1}, Lv/e;->b(F)Lv/d;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const-wide/16 v5, 0x0

    .line 82
    .line 83
    const-wide/16 v7, 0x0

    .line 84
    .line 85
    const/16 v9, 0x1c

    .line 86
    .line 87
    move-object v2, p1

    .line 88
    invoke-static/range {v2 .. v9}, Li0/c;->H(LS/q;FLv/d;JJI)LS/q;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-wide v2, p0, Lo/c;->a:J

    .line 93
    .line 94
    sget-object v4, LZ/J;->a:LE0/a;

    .line 95
    .line 96
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/foundation/a;->b(LS/q;JLZ/O;)LS/q;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {v1}, Landroidx/compose/foundation/layout/b;->s(LS/q;)LS/q;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget v2, Lo/k;->i:F

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    const/4 v4, 0x1

    .line 108
    invoke-static {v1, v3, v2, v4}, Landroidx/compose/foundation/layout/b;->k(LS/q;FFI)LS/q;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-static {p3}, LY/d;->i0(LG/p;)Ln/o0;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-static {v1, v2}, LY/d;->p0(LS/q;Ln/o0;)LS/q;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    shl-int/lit8 v0, v0, 0x3

    .line 121
    .line 122
    and-int/lit16 v0, v0, 0x1c00

    .line 123
    .line 124
    sget-object v2, Lr/j;->c:Lr/d;

    .line 125
    .line 126
    sget-object v3, LS/b;->p:LS/g;

    .line 127
    .line 128
    const/4 v5, 0x0

    .line 129
    invoke-static {v2, v3, p3, v5}, Lr/r;->a(Lr/h;LS/g;LG/p;I)Lr/t;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    iget v3, p3, LG/p;->P:I

    .line 134
    .line 135
    invoke-virtual {p3}, LG/p;->m()LG/n0;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    invoke-static {p3, v1}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 144
    .line 145
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 149
    .line 150
    invoke-virtual {p3}, LG/p;->Y()V

    .line 151
    .line 152
    .line 153
    iget-boolean v7, p3, LG/p;->O:Z

    .line 154
    .line 155
    if-eqz v7, :cond_8

    .line 156
    .line 157
    invoke-virtual {p3, v6}, LG/p;->l(Lq0/n;)V

    .line 158
    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_8
    invoke-virtual {p3}, LG/p;->h0()V

    .line 162
    .line 163
    .line 164
    :goto_5
    sget-object v6, Lq0/i;->e:Lq0/h;

    .line 165
    .line 166
    invoke-static {p3, v2, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 167
    .line 168
    .line 169
    sget-object v2, Lq0/i;->d:Lq0/h;

    .line 170
    .line 171
    invoke-static {p3, v5, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 172
    .line 173
    .line 174
    sget-object v2, Lq0/i;->f:Lq0/h;

    .line 175
    .line 176
    iget-boolean v5, p3, LG/p;->O:Z

    .line 177
    .line 178
    if-nez v5, :cond_9

    .line 179
    .line 180
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-static {v5, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    if-nez v5, :cond_a

    .line 193
    .line 194
    :cond_9
    invoke-static {v3, p3, v3, v2}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 195
    .line 196
    .line 197
    :cond_a
    sget-object v2, Lq0/i;->c:Lq0/h;

    .line 198
    .line 199
    invoke-static {p3, v1, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 200
    .line 201
    .line 202
    sget-object v1, Lr/u;->a:Lr/u;

    .line 203
    .line 204
    shr-int/lit8 v0, v0, 0x6

    .line 205
    .line 206
    and-int/lit8 v0, v0, 0x70

    .line 207
    .line 208
    or-int/lit8 v0, v0, 0x6

    .line 209
    .line 210
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {p2, v1, p3, v0}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p3, v4}, LG/p;->p(Z)V

    .line 218
    .line 219
    .line 220
    :goto_6
    invoke-virtual {p3}, LG/p;->t()LG/s0;

    .line 221
    .line 222
    .line 223
    move-result-object p3

    .line 224
    if-eqz p3, :cond_b

    .line 225
    .line 226
    new-instance v6, LA/a;

    .line 227
    .line 228
    const/4 v5, 0x5

    .line 229
    move-object v0, v6

    .line 230
    move-object v1, p0

    .line 231
    move-object v2, p1

    .line 232
    move-object v3, p2

    .line 233
    move v4, p4

    .line 234
    invoke-direct/range {v0 .. v5}, LA/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    .line 235
    .line 236
    .line 237
    iput-object v6, p3, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 238
    .line 239
    :cond_b
    return-void
.end method

.method public static final b(Ljava/lang/String;ZLo/c;LS/q;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;LG/p;I)V
    .locals 31

    .line 1
    move-object/from16 v12, p0

    .line 2
    .line 3
    move/from16 v13, p1

    .line 4
    .line 5
    move-object/from16 v14, p2

    .line 6
    .line 7
    move-object/from16 v15, p3

    .line 8
    .line 9
    move-object/from16 v11, p4

    .line 10
    .line 11
    move-object/from16 v10, p5

    .line 12
    .line 13
    move-object/from16 v9, p6

    .line 14
    .line 15
    move/from16 v8, p7

    .line 16
    .line 17
    const v0, 0x2f25fb7f

    .line 18
    .line 19
    .line 20
    invoke-virtual {v9, v0}, LG/p;->W(I)LG/p;

    .line 21
    .line 22
    .line 23
    and-int/lit8 v0, v8, 0x6

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v9, v12}, LG/p;->f(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int/2addr v0, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v0, v8

    .line 39
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 40
    .line 41
    const/16 v4, 0x20

    .line 42
    .line 43
    if-nez v3, :cond_3

    .line 44
    .line 45
    invoke-virtual {v9, v13}, LG/p;->g(Z)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    move v3, v4

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v3, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v3

    .line 56
    :cond_3
    and-int/lit16 v3, v8, 0x180

    .line 57
    .line 58
    if-nez v3, :cond_5

    .line 59
    .line 60
    invoke-virtual {v9, v14}, LG/p;->f(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_4

    .line 65
    .line 66
    const/16 v3, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v3, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v3

    .line 72
    :cond_5
    and-int/lit16 v3, v8, 0xc00

    .line 73
    .line 74
    if-nez v3, :cond_7

    .line 75
    .line 76
    invoke-virtual {v9, v15}, LG/p;->f(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_6

    .line 81
    .line 82
    const/16 v3, 0x800

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_6
    const/16 v3, 0x400

    .line 86
    .line 87
    :goto_4
    or-int/2addr v0, v3

    .line 88
    :cond_7
    and-int/lit16 v3, v8, 0x6000

    .line 89
    .line 90
    if-nez v3, :cond_9

    .line 91
    .line 92
    invoke-virtual {v9, v11}, LG/p;->h(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_8

    .line 97
    .line 98
    const/16 v3, 0x4000

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/16 v3, 0x2000

    .line 102
    .line 103
    :goto_5
    or-int/2addr v0, v3

    .line 104
    :cond_9
    const/high16 v3, 0x30000

    .line 105
    .line 106
    and-int/2addr v3, v8

    .line 107
    const/high16 v5, 0x20000

    .line 108
    .line 109
    if-nez v3, :cond_b

    .line 110
    .line 111
    invoke-virtual {v9, v10}, LG/p;->h(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_a

    .line 116
    .line 117
    move v3, v5

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v3, 0x10000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v0, v3

    .line 122
    :cond_b
    const v3, 0x12493

    .line 123
    .line 124
    .line 125
    and-int/2addr v3, v0

    .line 126
    const v6, 0x12492

    .line 127
    .line 128
    .line 129
    if-ne v3, v6, :cond_d

    .line 130
    .line 131
    invoke-virtual/range {p6 .. p6}, LG/p;->B()Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-nez v3, :cond_c

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_c
    invoke-virtual/range {p6 .. p6}, LG/p;->P()V

    .line 139
    .line 140
    .line 141
    move-object v12, v9

    .line 142
    goto/16 :goto_11

    .line 143
    .line 144
    :cond_d
    :goto_7
    sget-object v3, Lo/k;->f:LS/h;

    .line 145
    .line 146
    sget-object v6, Lr/j;->a:Lr/b;

    .line 147
    .line 148
    sget v6, Lo/k;->h:F

    .line 149
    .line 150
    new-instance v7, Lr/g;

    .line 151
    .line 152
    invoke-direct {v7, v6}, Lr/g;-><init>(F)V

    .line 153
    .line 154
    .line 155
    and-int/lit8 v2, v0, 0x70

    .line 156
    .line 157
    if-ne v2, v4, :cond_e

    .line 158
    .line 159
    const/4 v2, 0x1

    .line 160
    goto :goto_8

    .line 161
    :cond_e
    const/4 v2, 0x0

    .line 162
    :goto_8
    const/high16 v4, 0x70000

    .line 163
    .line 164
    and-int/2addr v4, v0

    .line 165
    if-ne v4, v5, :cond_f

    .line 166
    .line 167
    const/4 v4, 0x1

    .line 168
    goto :goto_9

    .line 169
    :cond_f
    const/4 v4, 0x0

    .line 170
    :goto_9
    or-int/2addr v2, v4

    .line 171
    invoke-virtual/range {p6 .. p6}, LG/p;->K()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    if-nez v2, :cond_10

    .line 176
    .line 177
    sget-object v2, LG/l;->a:LG/W;

    .line 178
    .line 179
    if-ne v4, v2, :cond_11

    .line 180
    .line 181
    :cond_10
    new-instance v4, Lc/c;

    .line 182
    .line 183
    invoke-direct {v4, v10, v13}, Lc/c;-><init>(Lkotlin/jvm/functions/Function0;Z)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v9, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_11
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 190
    .line 191
    const/4 v2, 0x4

    .line 192
    invoke-static {v15, v13, v12, v4, v2}, Landroidx/compose/foundation/a;->e(LS/q;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;I)LS/q;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    sget-object v4, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 197
    .line 198
    invoke-interface {v2, v4}, LS/q;->i(LS/q;)LS/q;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    sget v4, Lo/k;->a:F

    .line 203
    .line 204
    sget v5, Lo/k;->b:F

    .line 205
    .line 206
    sget v8, Lo/k;->c:F

    .line 207
    .line 208
    invoke-static {v2, v4, v8, v5, v8}, Landroidx/compose/foundation/layout/b;->q(LS/q;FFFF)LS/q;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    const/4 v4, 0x0

    .line 213
    const/4 v5, 0x2

    .line 214
    invoke-static {v2, v6, v4, v5}, Landroidx/compose/foundation/layout/b;->k(LS/q;FFI)LS/q;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    const/16 v4, 0x36

    .line 219
    .line 220
    invoke-static {v7, v3, v9, v4}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    iget v4, v9, LG/p;->P:I

    .line 225
    .line 226
    invoke-virtual/range {p6 .. p6}, LG/p;->m()LG/n0;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    invoke-static {v9, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 235
    .line 236
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 240
    .line 241
    invoke-virtual/range {p6 .. p6}, LG/p;->Y()V

    .line 242
    .line 243
    .line 244
    iget-boolean v7, v9, LG/p;->O:Z

    .line 245
    .line 246
    if-eqz v7, :cond_12

    .line 247
    .line 248
    invoke-virtual {v9, v6}, LG/p;->l(Lq0/n;)V

    .line 249
    .line 250
    .line 251
    goto :goto_a

    .line 252
    :cond_12
    invoke-virtual/range {p6 .. p6}, LG/p;->h0()V

    .line 253
    .line 254
    .line 255
    :goto_a
    sget-object v7, Lq0/i;->e:Lq0/h;

    .line 256
    .line 257
    invoke-static {v9, v3, v7}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 258
    .line 259
    .line 260
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 261
    .line 262
    invoke-static {v9, v5, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 263
    .line 264
    .line 265
    sget-object v5, Lq0/i;->f:Lq0/h;

    .line 266
    .line 267
    iget-boolean v8, v9, LG/p;->O:Z

    .line 268
    .line 269
    if-nez v8, :cond_13

    .line 270
    .line 271
    invoke-virtual/range {p6 .. p6}, LG/p;->K()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-static {v8, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-nez v1, :cond_14

    .line 284
    .line 285
    :cond_13
    invoke-static {v4, v9, v4, v5}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 286
    .line 287
    .line 288
    :cond_14
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 289
    .line 290
    invoke-static {v9, v2, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 291
    .line 292
    .line 293
    if-nez v11, :cond_15

    .line 294
    .line 295
    const v1, 0x210e0ccd

    .line 296
    .line 297
    .line 298
    invoke-virtual {v9, v1}, LG/p;->U(I)V

    .line 299
    .line 300
    .line 301
    const/4 v1, 0x0

    .line 302
    :goto_b
    invoke-virtual {v9, v1}, LG/p;->p(Z)V

    .line 303
    .line 304
    .line 305
    goto :goto_e

    .line 306
    :cond_15
    const v2, 0x210e0cce

    .line 307
    .line 308
    .line 309
    invoke-virtual {v9, v2}, LG/p;->U(I)V

    .line 310
    .line 311
    .line 312
    sget-object v18, LS/n;->a:LS/n;

    .line 313
    .line 314
    sget v22, Lo/k;->j:F

    .line 315
    .line 316
    const/16 v23, 0x2

    .line 317
    .line 318
    const/16 v20, 0x0

    .line 319
    .line 320
    move/from16 v19, v22

    .line 321
    .line 322
    move/from16 v21, v22

    .line 323
    .line 324
    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/layout/b;->n(LS/q;FFFFI)LS/q;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    sget-object v4, LS/b;->d:LS/i;

    .line 329
    .line 330
    const/4 v8, 0x0

    .line 331
    invoke-static {v4, v8}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    iget v8, v9, LG/p;->P:I

    .line 336
    .line 337
    invoke-virtual/range {p6 .. p6}, LG/p;->m()LG/n0;

    .line 338
    .line 339
    .line 340
    move-result-object v10

    .line 341
    invoke-static {v9, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    invoke-virtual/range {p6 .. p6}, LG/p;->Y()V

    .line 346
    .line 347
    .line 348
    iget-boolean v12, v9, LG/p;->O:Z

    .line 349
    .line 350
    if-eqz v12, :cond_16

    .line 351
    .line 352
    invoke-virtual {v9, v6}, LG/p;->l(Lq0/n;)V

    .line 353
    .line 354
    .line 355
    goto :goto_c

    .line 356
    :cond_16
    invoke-virtual/range {p6 .. p6}, LG/p;->h0()V

    .line 357
    .line 358
    .line 359
    :goto_c
    invoke-static {v9, v4, v7}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v9, v10, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 363
    .line 364
    .line 365
    iget-boolean v3, v9, LG/p;->O:Z

    .line 366
    .line 367
    if-nez v3, :cond_17

    .line 368
    .line 369
    invoke-virtual/range {p6 .. p6}, LG/p;->K()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    if-nez v3, :cond_18

    .line 382
    .line 383
    :cond_17
    invoke-static {v8, v9, v8, v5}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 384
    .line 385
    .line 386
    :cond_18
    invoke-static {v9, v2, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 387
    .line 388
    .line 389
    if-eqz v13, :cond_19

    .line 390
    .line 391
    iget-wide v1, v14, Lo/c;->c:J

    .line 392
    .line 393
    goto :goto_d

    .line 394
    :cond_19
    iget-wide v1, v14, Lo/c;->e:J

    .line 395
    .line 396
    :goto_d
    new-instance v3, LZ/t;

    .line 397
    .line 398
    invoke-direct {v3, v1, v2}, LZ/t;-><init>(J)V

    .line 399
    .line 400
    .line 401
    const/4 v1, 0x0

    .line 402
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    invoke-interface {v11, v3, v9, v2}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    const/4 v2, 0x1

    .line 410
    invoke-virtual {v9, v2}, LG/p;->p(Z)V

    .line 411
    .line 412
    .line 413
    goto :goto_b

    .line 414
    :goto_e
    if-eqz v13, :cond_1a

    .line 415
    .line 416
    iget-wide v1, v14, Lo/c;->b:J

    .line 417
    .line 418
    :goto_f
    move-wide/from16 v19, v1

    .line 419
    .line 420
    goto :goto_10

    .line 421
    :cond_1a
    iget-wide v1, v14, Lo/c;->d:J

    .line 422
    .line 423
    goto :goto_f

    .line 424
    :goto_10
    new-instance v2, Lz0/G;

    .line 425
    .line 426
    sget-wide v21, Lo/k;->k:J

    .line 427
    .line 428
    sget-object v23, Lo/k;->l:LE0/l;

    .line 429
    .line 430
    sget-wide v25, Lo/k;->n:J

    .line 431
    .line 432
    sget v27, Lo/k;->g:I

    .line 433
    .line 434
    sget-wide v28, Lo/k;->m:J

    .line 435
    .line 436
    const/16 v24, 0x0

    .line 437
    .line 438
    const v30, 0xfd7f78

    .line 439
    .line 440
    .line 441
    move-object/from16 v18, v2

    .line 442
    .line 443
    invoke-direct/range {v18 .. v30}, Lz0/G;-><init>(JJLE0/l;LE0/n;JIJI)V

    .line 444
    .line 445
    .line 446
    const/high16 v1, 0x3f800000    # 1.0f

    .line 447
    .line 448
    float-to-double v3, v1

    .line 449
    const-wide/16 v5, 0x0

    .line 450
    .line 451
    cmpl-double v3, v3, v5

    .line 452
    .line 453
    if-lez v3, :cond_1c

    .line 454
    .line 455
    new-instance v3, Landroidx/compose/foundation/layout/LayoutWeightElement;

    .line 456
    .line 457
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 458
    .line 459
    .line 460
    invoke-static {v1, v4}, La/a;->r(FF)F

    .line 461
    .line 462
    .line 463
    move-result v1

    .line 464
    const/4 v8, 0x1

    .line 465
    invoke-direct {v3, v1, v8}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    .line 466
    .line 467
    .line 468
    and-int/lit8 v0, v0, 0xe

    .line 469
    .line 470
    const/high16 v1, 0x180000

    .line 471
    .line 472
    or-int v10, v0, v1

    .line 473
    .line 474
    const/4 v7, 0x0

    .line 475
    const/4 v12, 0x0

    .line 476
    const/4 v4, 0x0

    .line 477
    const/4 v5, 0x0

    .line 478
    const/4 v6, 0x0

    .line 479
    const/16 v16, 0x1

    .line 480
    .line 481
    const/16 v17, 0x1b8

    .line 482
    .line 483
    move-object/from16 v0, p0

    .line 484
    .line 485
    move-object v1, v3

    .line 486
    move-object v3, v4

    .line 487
    move v4, v5

    .line 488
    move v5, v6

    .line 489
    move/from16 v6, v16

    .line 490
    .line 491
    move-object v8, v12

    .line 492
    move-object v12, v9

    .line 493
    move-object/from16 v9, p6

    .line 494
    .line 495
    move/from16 v11, v17

    .line 496
    .line 497
    invoke-static/range {v0 .. v11}, Lw/N;->a(Ljava/lang/String;LS/q;Lz0/G;Lkotlin/jvm/functions/Function1;IZIILA/Z;LG/p;II)V

    .line 498
    .line 499
    .line 500
    const/4 v0, 0x1

    .line 501
    invoke-virtual {v12, v0}, LG/p;->p(Z)V

    .line 502
    .line 503
    .line 504
    :goto_11
    invoke-virtual/range {p6 .. p6}, LG/p;->t()LG/s0;

    .line 505
    .line 506
    .line 507
    move-result-object v8

    .line 508
    if-eqz v8, :cond_1b

    .line 509
    .line 510
    new-instance v9, Lo/b;

    .line 511
    .line 512
    move-object v0, v9

    .line 513
    move-object/from16 v1, p0

    .line 514
    .line 515
    move/from16 v2, p1

    .line 516
    .line 517
    move-object/from16 v3, p2

    .line 518
    .line 519
    move-object/from16 v4, p3

    .line 520
    .line 521
    move-object/from16 v5, p4

    .line 522
    .line 523
    move-object/from16 v6, p5

    .line 524
    .line 525
    move/from16 v7, p7

    .line 526
    .line 527
    invoke-direct/range {v0 .. v7}, Lo/b;-><init>(Ljava/lang/String;ZLo/c;LS/q;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;I)V

    .line 528
    .line 529
    .line 530
    iput-object v9, v8, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 531
    .line 532
    :cond_1b
    return-void

    .line 533
    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 534
    .line 535
    const-string v1, "invalid weight 1.0; must be greater than zero"

    .line 536
    .line 537
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    throw v0
.end method

.method public static final c(Lo/h;Lkotlin/jvm/functions/Function0;LS/q;LA/y;LG/p;I)V
    .locals 25

    .line 1
    move-object/from16 v7, p4

    .line 2
    .line 3
    move/from16 v8, p5

    .line 4
    .line 5
    const v0, 0x2a7121cd

    .line 6
    .line 7
    .line 8
    invoke-virtual {v7, v0}, LG/p;->W(I)LG/p;

    .line 9
    .line 10
    .line 11
    and-int/lit8 v0, v8, 0x6

    .line 12
    .line 13
    move-object/from16 v9, p0

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v7, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int/2addr v0, v8

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v0, v8

    .line 29
    :goto_1
    and-int/lit8 v1, v8, 0x30

    .line 30
    .line 31
    move-object/from16 v10, p1

    .line 32
    .line 33
    if-nez v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {v7, v10}, LG/p;->h(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    const/16 v1, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v1, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr v0, v1

    .line 47
    :cond_3
    and-int/lit16 v1, v8, 0x180

    .line 48
    .line 49
    move-object/from16 v11, p2

    .line 50
    .line 51
    if-nez v1, :cond_5

    .line 52
    .line 53
    invoke-virtual {v7, v11}, LG/p;->f(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    const/16 v1, 0x100

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    const/16 v1, 0x80

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v1

    .line 65
    :cond_5
    and-int/lit16 v1, v8, 0xc00

    .line 66
    .line 67
    move-object/from16 v12, p3

    .line 68
    .line 69
    if-nez v1, :cond_7

    .line 70
    .line 71
    invoke-virtual {v7, v12}, LG/p;->h(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    const/16 v1, 0x800

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    const/16 v1, 0x400

    .line 81
    .line 82
    :goto_4
    or-int/2addr v0, v1

    .line 83
    :cond_7
    and-int/lit16 v1, v0, 0x493

    .line 84
    .line 85
    const/16 v2, 0x492

    .line 86
    .line 87
    if-ne v1, v2, :cond_9

    .line 88
    .line 89
    invoke-virtual/range {p4 .. p4}, LG/p;->B()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_8

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_8
    invoke-virtual/range {p4 .. p4}, LG/p;->P()V

    .line 97
    .line 98
    .line 99
    goto/16 :goto_b

    .line 100
    .line 101
    :cond_9
    :goto_5
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LG/T0;

    .line 102
    .line 103
    invoke-virtual {v7, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Landroid/content/Context;

    .line 108
    .line 109
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LG/z;

    .line 110
    .line 111
    invoke-virtual {v7, v2}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Landroid/content/res/Configuration;

    .line 116
    .line 117
    invoke-virtual {v7, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    invoke-virtual {v7, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    or-int/2addr v2, v3

    .line 126
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    if-nez v2, :cond_a

    .line 131
    .line 132
    sget-object v2, LG/l;->a:LG/W;

    .line 133
    .line 134
    if-ne v3, v2, :cond_12

    .line 135
    .line 136
    :cond_a
    sget-object v2, Lo/p;->b:Lo/c;

    .line 137
    .line 138
    iget-wide v3, v2, Lo/c;->a:J

    .line 139
    .line 140
    const v5, 0x1010031

    .line 141
    .line 142
    .line 143
    filled-new-array {v5}, [I

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    const v6, 0x1030086

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v6, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-static {v3, v4}, LZ/J;->B(J)I

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    const/4 v13, 0x0

    .line 159
    invoke-virtual {v5, v13, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 160
    .line 161
    .line 162
    move-result v14

    .line 163
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 164
    .line 165
    .line 166
    if-ne v14, v6, :cond_b

    .line 167
    .line 168
    :goto_6
    move-wide v15, v3

    .line 169
    goto :goto_7

    .line 170
    :cond_b
    invoke-static {v14}, LZ/J;->c(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v3

    .line 174
    goto :goto_6

    .line 175
    :goto_7
    const v3, 0x1010036

    .line 176
    .line 177
    .line 178
    filled-new-array {v3}, [I

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    const v4, 0x1030080

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v4, v3}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v1, v13}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 194
    .line 195
    .line 196
    iget-wide v4, v2, Lo/c;->b:J

    .line 197
    .line 198
    invoke-static {v4, v5}, LZ/J;->B(J)I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    const/4 v6, 0x0

    .line 203
    if-eqz v3, :cond_c

    .line 204
    .line 205
    const v13, 0x101009e

    .line 206
    .line 207
    .line 208
    filled-new-array {v13}, [I

    .line 209
    .line 210
    .line 211
    move-result-object v13

    .line 212
    invoke-virtual {v3, v13, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 213
    .line 214
    .line 215
    move-result v13

    .line 216
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    goto :goto_8

    .line 221
    :cond_c
    move-object v13, v6

    .line 222
    :goto_8
    if-eqz v13, :cond_e

    .line 223
    .line 224
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 225
    .line 226
    .line 227
    move-result v14

    .line 228
    if-ne v14, v1, :cond_d

    .line 229
    .line 230
    goto :goto_9

    .line 231
    :cond_d
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    invoke-static {v1}, LZ/J;->c(I)J

    .line 236
    .line 237
    .line 238
    move-result-wide v4

    .line 239
    :cond_e
    :goto_9
    move-wide/from16 v19, v4

    .line 240
    .line 241
    iget-wide v1, v2, Lo/c;->d:J

    .line 242
    .line 243
    invoke-static {v1, v2}, LZ/J;->B(J)I

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    if-eqz v3, :cond_f

    .line 248
    .line 249
    const v5, -0x101009e

    .line 250
    .line 251
    .line 252
    filled-new-array {v5}, [I

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    invoke-virtual {v3, v5, v4}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    :cond_f
    if-eqz v6, :cond_11

    .line 265
    .line 266
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    if-ne v3, v4, :cond_10

    .line 271
    .line 272
    goto :goto_a

    .line 273
    :cond_10
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    invoke-static {v1}, LZ/J;->c(I)J

    .line 278
    .line 279
    .line 280
    move-result-wide v1

    .line 281
    :cond_11
    :goto_a
    move-wide/from16 v23, v1

    .line 282
    .line 283
    new-instance v3, Lo/c;

    .line 284
    .line 285
    move-object v14, v3

    .line 286
    move-wide/from16 v17, v19

    .line 287
    .line 288
    move-wide/from16 v21, v23

    .line 289
    .line 290
    invoke-direct/range {v14 .. v24}, Lo/c;-><init>(JJJJJ)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v7, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    :cond_12
    check-cast v3, Lo/c;

    .line 297
    .line 298
    and-int/lit16 v1, v0, 0x3fe

    .line 299
    .line 300
    shl-int/lit8 v0, v0, 0x3

    .line 301
    .line 302
    const v2, 0xe000

    .line 303
    .line 304
    .line 305
    and-int/2addr v0, v2

    .line 306
    or-int v6, v1, v0

    .line 307
    .line 308
    move-object/from16 v0, p0

    .line 309
    .line 310
    move-object/from16 v1, p1

    .line 311
    .line 312
    move-object/from16 v2, p2

    .line 313
    .line 314
    move-object/from16 v4, p3

    .line 315
    .line 316
    move-object/from16 v5, p4

    .line 317
    .line 318
    invoke-static/range {v0 .. v6}, Lo/p;->d(Lo/h;Lkotlin/jvm/functions/Function0;LS/q;Lo/c;LA/y;LG/p;I)V

    .line 319
    .line 320
    .line 321
    :goto_b
    invoke-virtual/range {p4 .. p4}, LG/p;->t()LG/s0;

    .line 322
    .line 323
    .line 324
    move-result-object v6

    .line 325
    if-eqz v6, :cond_13

    .line 326
    .line 327
    new-instance v7, LD/m;

    .line 328
    .line 329
    move-object v0, v7

    .line 330
    move-object/from16 v1, p0

    .line 331
    .line 332
    move-object/from16 v2, p1

    .line 333
    .line 334
    move-object/from16 v3, p2

    .line 335
    .line 336
    move-object/from16 v4, p3

    .line 337
    .line 338
    move/from16 v5, p5

    .line 339
    .line 340
    invoke-direct/range {v0 .. v5}, LD/m;-><init>(Lo/h;Lkotlin/jvm/functions/Function0;LS/q;LA/y;I)V

    .line 341
    .line 342
    .line 343
    iput-object v7, v6, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 344
    .line 345
    :cond_13
    return-void
.end method

.method public static final d(Lo/h;Lkotlin/jvm/functions/Function0;LS/q;Lo/c;LA/y;LG/p;I)V
    .locals 9

    .line 1
    const v0, 0x56425b5b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p5, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p6, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p5, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p6

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p6

    .line 23
    :goto_1
    and-int/lit8 v1, p6, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p5, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit16 v1, p6, 0x180

    .line 40
    .line 41
    if-nez v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p5, p2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    :cond_5
    and-int/lit16 v1, p6, 0xc00

    .line 56
    .line 57
    if-nez v1, :cond_7

    .line 58
    .line 59
    invoke-virtual {p5, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_6

    .line 64
    .line 65
    const/16 v1, 0x800

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_6
    const/16 v1, 0x400

    .line 69
    .line 70
    :goto_4
    or-int/2addr v0, v1

    .line 71
    :cond_7
    and-int/lit16 v1, p6, 0x6000

    .line 72
    .line 73
    if-nez v1, :cond_9

    .line 74
    .line 75
    invoke-virtual {p5, p4}, LG/p;->h(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_8

    .line 80
    .line 81
    const/16 v1, 0x4000

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_8
    const/16 v1, 0x2000

    .line 85
    .line 86
    :goto_5
    or-int/2addr v0, v1

    .line 87
    :cond_9
    and-int/lit16 v1, v0, 0x2493

    .line 88
    .line 89
    const/16 v2, 0x2492

    .line 90
    .line 91
    if-ne v1, v2, :cond_b

    .line 92
    .line 93
    invoke-virtual {p5}, LG/p;->B()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_a

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_a
    invoke-virtual {p5}, LG/p;->P()V

    .line 101
    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_b
    :goto_6
    sget-object v4, Lo/p;->a:LO0/F;

    .line 105
    .line 106
    new-instance v1, LD/W;

    .line 107
    .line 108
    invoke-direct {v1, p3, p2, p4}, LD/W;-><init>(Lo/c;LS/q;LA/y;)V

    .line 109
    .line 110
    .line 111
    const v2, 0x2f709e7d

    .line 112
    .line 113
    .line 114
    invoke-static {v2, v1, p5}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    and-int/lit8 v1, v0, 0xe

    .line 119
    .line 120
    or-int/lit16 v1, v1, 0xd80

    .line 121
    .line 122
    and-int/lit8 v0, v0, 0x70

    .line 123
    .line 124
    or-int v7, v1, v0

    .line 125
    .line 126
    const/4 v8, 0x0

    .line 127
    move-object v2, p0

    .line 128
    move-object v3, p1

    .line 129
    move-object v6, p5

    .line 130
    invoke-static/range {v2 .. v8}, LO0/o;->a(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;LG/p;II)V

    .line 131
    .line 132
    .line 133
    :goto_7
    invoke-virtual {p5}, LG/p;->t()LG/s0;

    .line 134
    .line 135
    .line 136
    move-result-object p5

    .line 137
    if-eqz p5, :cond_c

    .line 138
    .line 139
    new-instance v8, LO/j;

    .line 140
    .line 141
    const/4 v7, 0x1

    .line 142
    move-object v0, v8

    .line 143
    move-object v1, p0

    .line 144
    move-object v2, p1

    .line 145
    move-object v3, p2

    .line 146
    move-object v4, p3

    .line 147
    move-object v5, p4

    .line 148
    move v6, p6

    .line 149
    invoke-direct/range {v0 .. v7}, LO/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 150
    .line 151
    .line 152
    iput-object v8, p5, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 153
    .line 154
    :cond_c
    return-void
.end method
