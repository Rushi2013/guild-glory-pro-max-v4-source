.class public abstract LD/s;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LO0/F;


# direct methods
.method static constructor <clinit>()V
    .locals 3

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
    sput-object v0, LD/s;->a:LO0/F;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(ZLkotlin/jvm/functions/Function0;LS/q;JLn/o0;LO0/F;LZ/O;JFFLO/o;LG/p;II)V
    .locals 30

    move-object/from16 v0, p13

    move/from16 v14, p14

    const/4 v1, 0x0

    const/4 v2, 0x1

    const v3, 0x55597dec

    .line 1
    invoke-virtual {v0, v3}, LG/p;->W(I)LG/p;

    and-int/lit8 v3, v14, 0x6

    if-nez v3, :cond_1

    move/from16 v3, p0

    invoke-virtual {v0, v3}, LG/p;->g(Z)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v14

    goto :goto_1

    :cond_1
    move/from16 v3, p0

    move v4, v14

    :goto_1
    and-int/lit8 v5, v14, 0x30

    const/16 v6, 0x20

    const/16 v7, 0x10

    if-nez v5, :cond_3

    move-object/from16 v5, p1

    invoke-virtual {v0, v5}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    move v8, v6

    goto :goto_2

    :cond_2
    move v8, v7

    :goto_2
    or-int/2addr v4, v8

    goto :goto_3

    :cond_3
    move-object/from16 v5, p1

    :goto_3
    or-int/lit16 v8, v4, 0xd80

    and-int/lit16 v9, v14, 0x6000

    if-nez v9, :cond_4

    or-int/lit16 v8, v4, 0x2d80

    :cond_4
    const/high16 v4, 0x30000

    or-int/2addr v4, v8

    const/high16 v9, 0x180000

    and-int/2addr v9, v14

    if-nez v9, :cond_5

    const/high16 v4, 0xb0000

    or-int/2addr v4, v8

    :cond_5
    const/high16 v8, 0xc00000

    and-int/2addr v8, v14

    if-nez v8, :cond_6

    const/high16 v8, 0x400000

    or-int/2addr v4, v8

    :cond_6
    const/high16 v8, 0x36000000

    or-int/2addr v4, v8

    or-int/lit8 v8, p15, 0x6

    and-int/lit8 v9, p15, 0x30

    move-object/from16 v13, p12

    if-nez v9, :cond_8

    invoke-virtual {v0, v13}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    move v7, v6

    :cond_7
    or-int/2addr v8, v7

    :cond_8
    const v7, 0x12492493

    and-int/2addr v7, v4

    const v9, 0x12492492

    if-ne v7, v9, :cond_a

    and-int/lit8 v7, v8, 0x13

    const/16 v8, 0x12

    if-ne v7, v8, :cond_a

    invoke-virtual/range {p13 .. p13}, LG/p;->B()Z

    move-result v7

    if-nez v7, :cond_9

    goto :goto_4

    .line 2
    :cond_9
    invoke-virtual/range {p13 .. p13}, LG/p;->P()V

    move-object/from16 v3, p2

    move-wide/from16 v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move/from16 v12, p11

    goto/16 :goto_8

    .line 3
    :cond_a
    :goto_4
    invoke-virtual/range {p13 .. p13}, LG/p;->R()V

    and-int/lit8 v7, v14, 0x1

    const v8, -0x1f8e001

    if-eqz v7, :cond_c

    invoke-virtual/range {p13 .. p13}, LG/p;->z()Z

    move-result v7

    if-eqz v7, :cond_b

    goto :goto_5

    .line 4
    :cond_b
    invoke-virtual/range {p13 .. p13}, LG/p;->P()V

    and-int/2addr v4, v8

    move-object/from16 v7, p2

    move-wide/from16 v2, p3

    move-object/from16 v6, p5

    move-object/from16 v9, p6

    move-object/from16 v10, p7

    move-wide/from16 v26, p8

    move/from16 v8, p10

    move/from16 v11, p11

    goto :goto_6

    .line 5
    :cond_c
    :goto_5
    sget-object v7, LS/n;->a:LS/n;

    int-to-float v9, v1

    .line 6
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v10

    int-to-long v10, v10

    .line 7
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v2, v9

    shl-long v9, v10, v6

    const-wide v15, 0xffffffffL

    and-long/2addr v2, v15

    or-long/2addr v2, v9

    .line 8
    invoke-static/range {p13 .. p13}, LY/d;->i0(LG/p;)Ln/o0;

    move-result-object v6

    .line 9
    sget-object v9, LD/s;->a:LO0/F;

    .line 10
    sget v10, LD/T;->a:F

    .line 11
    sget v10, LF/g;->b:I

    .line 12
    invoke-static {v10, v0}, LD/v0;->a(ILG/p;)LZ/O;

    move-result-object v10

    const/16 v11, 0x25

    .line 13
    invoke-static {v11, v0}, LD/E;->c(ILG/p;)J

    move-result-wide v15

    and-int/2addr v4, v8

    .line 14
    sget v8, LD/T;->a:F

    .line 15
    sget v11, LD/T;->b:F

    move-wide/from16 v26, v15

    .line 16
    :goto_6
    invoke-virtual/range {p13 .. p13}, LG/p;->q()V

    .line 17
    invoke-virtual/range {p13 .. p13}, LG/p;->K()Ljava/lang/Object;

    move-result-object v15

    .line 18
    sget-object v12, LG/l;->a:LG/W;

    if-ne v15, v12, :cond_d

    .line 19
    new-instance v15, Lm/L;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v15, v1}, Lm/L;-><init>(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v0, v15}, LG/p;->e0(Ljava/lang/Object;)V

    .line 21
    :cond_d
    move-object v1, v15

    check-cast v1, Lm/L;

    .line 22
    invoke-static/range {p0 .. p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    .line 23
    iget-object v5, v1, Lm/L;->c:LG/j0;

    .line 24
    invoke-virtual {v5, v15}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 25
    iget-object v5, v1, Lm/L;->b:LG/j0;

    .line 26
    invoke-virtual {v5}, LG/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    .line 27
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_e

    .line 28
    iget-object v5, v1, Lm/L;->c:LG/j0;

    .line 29
    invoke-virtual {v5}, LG/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    .line 30
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_13

    .line 31
    :cond_e
    invoke-virtual/range {p13 .. p13}, LG/p;->K()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v12, :cond_f

    .line 32
    sget-wide v13, LZ/T;->b:J

    .line 33
    new-instance v5, LZ/T;

    invoke-direct {v5, v13, v14}, LZ/T;-><init>(J)V

    .line 34
    sget-object v13, LG/W;->i:LG/W;

    .line 35
    invoke-static {v5, v13}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    move-result-object v5

    .line 36
    invoke-virtual {v0, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 37
    :cond_f
    check-cast v5, LG/c0;

    .line 38
    sget-object v13, Lr0/m0;->f:LG/T0;

    .line 39
    invoke-virtual {v0, v13}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v13

    .line 40
    check-cast v13, LL0/b;

    and-int/lit16 v14, v4, 0x1c00

    const/16 v15, 0x800

    if-ne v14, v15, :cond_10

    const/4 v14, 0x1

    goto :goto_7

    :cond_10
    const/4 v14, 0x0

    .line 41
    :goto_7
    invoke-virtual {v0, v13}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v14, v15

    .line 42
    invoke-virtual/range {p13 .. p13}, LG/p;->K()Ljava/lang/Object;

    move-result-object v15

    if-nez v14, :cond_11

    if-ne v15, v12, :cond_12

    .line 43
    :cond_11
    new-instance v15, LE/d;

    new-instance v12, LD/q;

    const/4 v14, 0x0

    invoke-direct {v12, v5, v14}, LD/q;-><init>(LG/c0;I)V

    invoke-direct {v15, v2, v3, v13, v12}, LE/d;-><init>(JLL0/b;LD/q;)V

    .line 44
    invoke-virtual {v0, v15}, LG/p;->e0(Ljava/lang/Object;)V

    .line 45
    :cond_12
    move-object v12, v15

    check-cast v12, LE/d;

    .line 46
    new-instance v13, LD/o;

    move-object v15, v13

    move-object/from16 v16, v7

    move-object/from16 v17, v1

    move-object/from16 v18, v5

    move-object/from16 v19, v6

    move-object/from16 v20, v10

    move-wide/from16 v21, v26

    move/from16 v23, v8

    move/from16 v24, v11

    move-object/from16 v25, p12

    invoke-direct/range {v15 .. v25}, LD/o;-><init>(LS/q;Lm/L;LG/c0;Ln/o0;LZ/O;JFFLO/o;)V

    const v1, 0x7ec6f865

    invoke-static {v1, v13, v0}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    move-result-object v1

    and-int/lit8 v5, v4, 0x70

    or-int/lit16 v5, v5, 0xc00

    shr-int/lit8 v4, v4, 0x9

    and-int/lit16 v4, v4, 0x380

    or-int/2addr v4, v5

    const/4 v5, 0x0

    move-object/from16 p2, v12

    move-object/from16 p3, p1

    move-object/from16 p4, v9

    move-object/from16 p5, v1

    move-object/from16 p6, p13

    move/from16 p7, v4

    move/from16 p8, v5

    .line 47
    invoke-static/range {p2 .. p8}, LO0/o;->a(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;LG/p;II)V

    :cond_13
    move-wide v4, v2

    move-object v3, v7

    move-object v7, v9

    move v12, v11

    move v11, v8

    move-object v8, v10

    move-wide/from16 v9, v26

    .line 48
    :goto_8
    invoke-virtual/range {p13 .. p13}, LG/p;->t()LG/s0;

    move-result-object v15

    if-eqz v15, :cond_14

    new-instance v14, LD/p;

    move-object v0, v14

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v13, p12

    move-object/from16 v28, v14

    move/from16 v14, p14

    move-object/from16 v29, v15

    move/from16 v15, p15

    invoke-direct/range {v0 .. v15}, LD/p;-><init>(ZLkotlin/jvm/functions/Function0;LS/q;JLn/o0;LO0/F;LZ/O;JFFLO/o;II)V

    move-object/from16 v1, v28

    move-object/from16 v0, v29

    .line 49
    iput-object v1, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_14
    return-void
.end method

.method public static final b(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;LG/p;I)V
    .locals 27

    .line 1
    move-object/from16 v11, p9

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v1, 0x6cdbbe60

    .line 5
    .line 6
    .line 7
    invoke-virtual {v11, v1}, LG/p;->W(I)LG/p;

    .line 8
    .line 9
    .line 10
    and-int/lit8 v1, p10, 0x6

    .line 11
    .line 12
    move-object/from16 v12, p0

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v11, v12}, LG/p;->h(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x2

    .line 25
    :goto_0
    or-int v1, p10, v1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move/from16 v1, p10

    .line 29
    .line 30
    :goto_1
    and-int/lit8 v2, p10, 0x30

    .line 31
    .line 32
    move-object/from16 v13, p1

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v11, v13}, LG/p;->h(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/16 v2, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v2, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v1, v2

    .line 48
    :cond_3
    const v2, 0x36d80

    .line 49
    .line 50
    .line 51
    or-int/2addr v2, v1

    .line 52
    const/high16 v3, 0x180000

    .line 53
    .line 54
    and-int v3, p10, v3

    .line 55
    .line 56
    if-nez v3, :cond_4

    .line 57
    .line 58
    const v2, 0xb6d80

    .line 59
    .line 60
    .line 61
    or-int/2addr v2, v1

    .line 62
    :cond_4
    const/high16 v1, 0x6c00000

    .line 63
    .line 64
    or-int/2addr v1, v2

    .line 65
    const v2, 0x2492493

    .line 66
    .line 67
    .line 68
    and-int/2addr v2, v1

    .line 69
    const v3, 0x2492492

    .line 70
    .line 71
    .line 72
    if-ne v2, v3, :cond_6

    .line 73
    .line 74
    invoke-virtual/range {p9 .. p9}, LG/p;->B()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_5

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_5
    invoke-virtual/range {p9 .. p9}, LG/p;->P()V

    .line 82
    .line 83
    .line 84
    move-object/from16 v3, p2

    .line 85
    .line 86
    move-object/from16 v4, p3

    .line 87
    .line 88
    move-object/from16 v5, p4

    .line 89
    .line 90
    move/from16 v6, p5

    .line 91
    .line 92
    move-object/from16 v7, p6

    .line 93
    .line 94
    move-object/from16 v8, p7

    .line 95
    .line 96
    move-object/from16 v9, p8

    .line 97
    .line 98
    goto/16 :goto_6

    .line 99
    .line 100
    :cond_6
    :goto_3
    invoke-virtual/range {p9 .. p9}, LG/p;->R()V

    .line 101
    .line 102
    .line 103
    and-int/lit8 v2, p10, 0x1

    .line 104
    .line 105
    const v3, -0x380001

    .line 106
    .line 107
    .line 108
    if-eqz v2, :cond_8

    .line 109
    .line 110
    invoke-virtual/range {p9 .. p9}, LG/p;->z()Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_7

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_7
    invoke-virtual/range {p9 .. p9}, LG/p;->P()V

    .line 118
    .line 119
    .line 120
    and-int v0, v1, v3

    .line 121
    .line 122
    move-object/from16 v14, p2

    .line 123
    .line 124
    move-object/from16 v15, p3

    .line 125
    .line 126
    move-object/from16 v16, p4

    .line 127
    .line 128
    move/from16 v17, p5

    .line 129
    .line 130
    move-object/from16 v18, p6

    .line 131
    .line 132
    move-object/from16 v19, p7

    .line 133
    .line 134
    move-object/from16 v20, p8

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_8
    :goto_4
    sget-object v2, LS/n;->a:LS/n;

    .line 138
    .line 139
    sget v4, LD/T;->a:F

    .line 140
    .line 141
    sget-object v4, LD/E;->a:LG/T0;

    .line 142
    .line 143
    invoke-virtual {v11, v4}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    check-cast v4, LD/C;

    .line 148
    .line 149
    iget-object v5, v4, LD/C;->L:LD/U;

    .line 150
    .line 151
    if-nez v5, :cond_9

    .line 152
    .line 153
    new-instance v5, LD/U;

    .line 154
    .line 155
    sget v6, LF/f;->i:I

    .line 156
    .line 157
    invoke-static {v4, v6}, LD/E;->b(LD/C;I)J

    .line 158
    .line 159
    .line 160
    move-result-wide v15

    .line 161
    sget v6, LF/f;->j:I

    .line 162
    .line 163
    invoke-static {v4, v6}, LD/E;->b(LD/C;I)J

    .line 164
    .line 165
    .line 166
    move-result-wide v17

    .line 167
    sget v6, LF/f;->k:I

    .line 168
    .line 169
    invoke-static {v4, v6}, LD/E;->b(LD/C;I)J

    .line 170
    .line 171
    .line 172
    move-result-wide v19

    .line 173
    sget v6, LF/f;->f:I

    .line 174
    .line 175
    invoke-static {v4, v6}, LD/E;->b(LD/C;I)J

    .line 176
    .line 177
    .line 178
    move-result-wide v6

    .line 179
    sget v8, LF/f;->a:F

    .line 180
    .line 181
    invoke-static {v8, v6, v7}, LZ/t;->b(FJ)J

    .line 182
    .line 183
    .line 184
    move-result-wide v21

    .line 185
    sget v6, LF/f;->g:I

    .line 186
    .line 187
    invoke-static {v4, v6}, LD/E;->b(LD/C;I)J

    .line 188
    .line 189
    .line 190
    move-result-wide v6

    .line 191
    sget v8, LF/f;->b:F

    .line 192
    .line 193
    invoke-static {v8, v6, v7}, LZ/t;->b(FJ)J

    .line 194
    .line 195
    .line 196
    move-result-wide v23

    .line 197
    sget v6, LF/f;->h:I

    .line 198
    .line 199
    invoke-static {v4, v6}, LD/E;->b(LD/C;I)J

    .line 200
    .line 201
    .line 202
    move-result-wide v6

    .line 203
    sget v8, LF/f;->c:F

    .line 204
    .line 205
    invoke-static {v8, v6, v7}, LZ/t;->b(FJ)J

    .line 206
    .line 207
    .line 208
    move-result-wide v25

    .line 209
    move-object v14, v5

    .line 210
    invoke-direct/range {v14 .. v26}, LD/U;-><init>(JJJJJJ)V

    .line 211
    .line 212
    .line 213
    iput-object v5, v4, LD/C;->L:LD/U;

    .line 214
    .line 215
    :cond_9
    and-int/2addr v1, v3

    .line 216
    sget-object v3, LD/T;->c:Lr/H;

    .line 217
    .line 218
    const/4 v4, 0x0

    .line 219
    move/from16 v17, v0

    .line 220
    .line 221
    move v0, v1

    .line 222
    move-object v14, v2

    .line 223
    move-object/from16 v19, v3

    .line 224
    .line 225
    move-object v15, v4

    .line 226
    move-object/from16 v16, v15

    .line 227
    .line 228
    move-object/from16 v20, v16

    .line 229
    .line 230
    move-object/from16 v18, v5

    .line 231
    .line 232
    :goto_5
    invoke-virtual/range {p9 .. p9}, LG/p;->q()V

    .line 233
    .line 234
    .line 235
    const v1, 0xffffffe

    .line 236
    .line 237
    .line 238
    and-int v10, v0, v1

    .line 239
    .line 240
    move-object/from16 v0, p0

    .line 241
    .line 242
    move-object/from16 v1, p1

    .line 243
    .line 244
    move-object v2, v14

    .line 245
    move-object v3, v15

    .line 246
    move-object/from16 v4, v16

    .line 247
    .line 248
    move/from16 v5, v17

    .line 249
    .line 250
    move-object/from16 v6, v18

    .line 251
    .line 252
    move-object/from16 v7, v19

    .line 253
    .line 254
    move-object/from16 v8, v20

    .line 255
    .line 256
    move-object/from16 v9, p9

    .line 257
    .line 258
    invoke-static/range {v0 .. v10}, LD/Z;->b(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;LG/p;I)V

    .line 259
    .line 260
    .line 261
    move-object v3, v14

    .line 262
    move-object v4, v15

    .line 263
    move-object/from16 v5, v16

    .line 264
    .line 265
    move/from16 v6, v17

    .line 266
    .line 267
    move-object/from16 v7, v18

    .line 268
    .line 269
    move-object/from16 v8, v19

    .line 270
    .line 271
    move-object/from16 v9, v20

    .line 272
    .line 273
    :goto_6
    invoke-virtual/range {p9 .. p9}, LG/p;->t()LG/s0;

    .line 274
    .line 275
    .line 276
    move-result-object v14

    .line 277
    if-eqz v14, :cond_a

    .line 278
    .line 279
    new-instance v15, LD/r;

    .line 280
    .line 281
    const/4 v11, 0x0

    .line 282
    move-object v0, v15

    .line 283
    move-object/from16 v1, p0

    .line 284
    .line 285
    move-object/from16 v2, p1

    .line 286
    .line 287
    move/from16 v10, p10

    .line 288
    .line 289
    invoke-direct/range {v0 .. v11}, LD/r;-><init>(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;II)V

    .line 290
    .line 291
    .line 292
    iput-object v15, v14, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 293
    .line 294
    :cond_a
    return-void
.end method
