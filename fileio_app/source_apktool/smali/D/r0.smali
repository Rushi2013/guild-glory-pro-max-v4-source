.class public abstract LD/r0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LD/r0;->a:F

    .line 5
    .line 6
    return-void
.end method

.method public static final a(LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLr/T;LO/o;LG/p;I)V
    .locals 25

    move-wide/from16 v12, p6

    move-object/from16 v14, p12

    move/from16 v15, p13

    const/4 v0, 0x2

    const v1, -0x48b06cf1

    .line 1
    invoke-virtual {v14, v1}, LG/p;->W(I)LG/p;

    or-int/lit8 v1, v15, 0x36

    and-int/lit16 v2, v15, 0x180

    move-object/from16 v11, p2

    if-nez v2, :cond_1

    invoke-virtual {v14, v11}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/16 v2, 0x100

    goto :goto_0

    :cond_0
    const/16 v2, 0x80

    :goto_0
    or-int/2addr v1, v2

    :cond_1
    const v2, 0x36c00

    or-int/2addr v1, v2

    const/high16 v2, 0x180000

    and-int/2addr v2, v15

    if-nez v2, :cond_3

    invoke-virtual {v14, v12, v13}, LG/p;->e(J)Z

    move-result v2

    if-eqz v2, :cond_2

    const/high16 v2, 0x100000

    goto :goto_1

    :cond_2
    const/high16 v2, 0x80000

    :goto_1
    or-int/2addr v1, v2

    :cond_3
    const/high16 v2, 0xc00000

    and-int v3, v15, v2

    if-nez v3, :cond_4

    const/high16 v3, 0x400000

    or-int/2addr v1, v3

    :cond_4
    const/high16 v3, 0x6000000

    and-int/2addr v3, v15

    if-nez v3, :cond_5

    const/high16 v3, 0x2000000

    or-int/2addr v1, v3

    :cond_5
    const/high16 v3, 0x30000000

    and-int/2addr v3, v15

    move-object/from16 v10, p11

    if-nez v3, :cond_7

    invoke-virtual {v14, v10}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/high16 v3, 0x20000000

    goto :goto_2

    :cond_6
    const/high16 v3, 0x10000000

    :goto_2
    or-int/2addr v1, v3

    :cond_7
    const v3, 0x12492493

    and-int/2addr v3, v1

    const v4, 0x12492492

    if-ne v3, v4, :cond_9

    invoke-virtual/range {p12 .. p12}, LG/p;->B()Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_3

    .line 2
    :cond_8
    invoke-virtual/range {p12 .. p12}, LG/p;->P()V

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-wide/from16 v9, p8

    move-object/from16 v11, p10

    goto/16 :goto_6

    .line 3
    :cond_9
    :goto_3
    invoke-virtual/range {p12 .. p12}, LG/p;->R()V

    and-int/lit8 v3, v15, 0x1

    const v4, -0xfc00001

    if-eqz v3, :cond_b

    invoke-virtual/range {p12 .. p12}, LG/p;->z()Z

    move-result v3

    if-eqz v3, :cond_a

    goto :goto_4

    .line 4
    :cond_a
    invoke-virtual/range {p12 .. p12}, LG/p;->P()V

    and-int/2addr v1, v4

    move-object/from16 v2, p0

    move-object/from16 v17, p1

    move-object/from16 v18, p3

    move-object/from16 v19, p4

    move/from16 v20, p5

    move-wide/from16 v21, p8

    move/from16 v23, v1

    move-object/from16 v1, p10

    goto :goto_5

    .line 5
    :cond_b
    :goto_4
    sget-object v3, LS/n;->a:LS/n;

    sget-object v5, LD/H;->a:LO/o;

    sget-object v6, LD/H;->b:LO/o;

    sget-object v7, LD/H;->c:LO/o;

    .line 6
    invoke-static {v12, v13, v14}, LD/E;->a(JLG/p;)J

    move-result-wide v8

    .line 7
    sget-object v16, Lr/U;->u:Ljava/util/WeakHashMap;

    invoke-static/range {p12 .. p12}, Lr/b;->e(LG/p;)Lr/U;

    move-result-object v2

    and-int/2addr v1, v4

    .line 8
    iget-object v2, v2, Lr/U;->g:Lr/a;

    move/from16 v20, v0

    move/from16 v23, v1

    move-object v1, v2

    move-object v2, v3

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    move-object/from16 v19, v7

    move-wide/from16 v21, v8

    :goto_5
    invoke-virtual/range {p12 .. p12}, LG/p;->q()V

    .line 9
    invoke-virtual {v14, v1}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v3

    .line 10
    invoke-virtual/range {p12 .. p12}, LG/p;->K()Ljava/lang/Object;

    move-result-object v4

    .line 11
    sget-object v5, LG/l;->a:LG/W;

    if-nez v3, :cond_c

    if-ne v4, v5, :cond_d

    .line 12
    :cond_c
    new-instance v4, LE/h;

    invoke-direct {v4, v1}, LE/h;-><init>(Lr/T;)V

    .line 13
    invoke-virtual {v14, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 14
    :cond_d
    move-object v9, v4

    check-cast v9, LE/h;

    .line 15
    invoke-virtual {v14, v9}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v14, v1}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 16
    invoke-virtual/range {p12 .. p12}, LG/p;->K()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_e

    if-ne v4, v5, :cond_f

    .line 17
    :cond_e
    new-instance v4, LA/y;

    invoke-direct {v4, v9, v0, v1}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 18
    invoke-virtual {v14, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 19
    :cond_f
    check-cast v4, Lkotlin/jvm/functions/Function1;

    sget-object v0, Lr/W;->a:Lp0/h;

    .line 20
    sget-object v0, Lr0/n;->k:Lr0/n;

    .line 21
    new-instance v3, LA/j0;

    const/4 v5, 0x3

    invoke-direct {v3, v5, v4}, LA/j0;-><init>(ILjava/lang/Object;)V

    invoke-static {v2, v0, v3}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    move-result-object v0

    .line 22
    new-instance v8, LD/n0;

    move-object v3, v8

    move/from16 v4, v20

    move-object/from16 v5, v17

    move-object/from16 v6, p11

    move-object/from16 v7, v18

    move-object/from16 p0, v1

    move-object v1, v8

    move-object/from16 v8, v19

    move-object/from16 v10, p2

    invoke-direct/range {v3 .. v10}, LD/n0;-><init>(ILkotlin/jvm/functions/Function2;LO/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LE/h;Lkotlin/jvm/functions/Function2;)V

    const v3, -0x75f846d6

    invoke-static {v3, v1, v14}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    move-result-object v8

    shr-int/lit8 v1, v23, 0xc

    and-int/lit16 v1, v1, 0x380

    const/high16 v3, 0xc00000

    or-int v10, v1, v3

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/16 v16, 0x72

    move-object/from16 v23, p0

    move-object/from16 v24, v2

    move-wide/from16 v2, p6

    move-wide/from16 v4, v21

    move-object/from16 v9, p12

    move/from16 v11, v16

    .line 23
    invoke-static/range {v0 .. v11}, LD/z0;->a(LS/q;LZ/O;JJFFLO/o;LG/p;II)V

    move-object/from16 v2, v17

    move-object/from16 v4, v18

    move-object/from16 v5, v19

    move/from16 v6, v20

    move-wide/from16 v9, v21

    move-object/from16 v11, v23

    move-object/from16 v1, v24

    .line 24
    :goto_6
    invoke-virtual/range {p12 .. p12}, LG/p;->t()LG/s0;

    move-result-object v14

    if-eqz v14, :cond_10

    new-instance v7, LD/o0;

    move-object v0, v7

    move-object/from16 v3, p2

    move-object v15, v7

    move-wide/from16 v7, p6

    move-object/from16 v12, p11

    move/from16 v13, p13

    invoke-direct/range {v0 .. v13}, LD/o0;-><init>(LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLr/T;LO/o;I)V

    .line 25
    iput-object v15, v14, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method

.method public static final b(ILkotlin/jvm/functions/Function2;LO/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lr/T;Lkotlin/jvm/functions/Function2;LG/p;I)V
    .locals 19

    .line 1
    move-object/from16 v0, p7

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v1, -0x3a252186

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LG/p;->W(I)LG/p;

    .line 9
    .line 10
    .line 11
    and-int/lit8 v1, v8, 0x6

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    move/from16 v1, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LG/p;->d(I)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    const/4 v3, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v3, 0x2

    .line 26
    :goto_0
    or-int/2addr v3, v8

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move/from16 v1, p0

    .line 29
    .line 30
    move v3, v8

    .line 31
    :goto_1
    and-int/lit8 v4, v8, 0x30

    .line 32
    .line 33
    const/16 v5, 0x20

    .line 34
    .line 35
    if-nez v4, :cond_3

    .line 36
    .line 37
    move-object/from16 v4, p1

    .line 38
    .line 39
    invoke-virtual {v0, v4}, LG/p;->h(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    move v6, v5

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v6, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v3, v6

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object/from16 v4, p1

    .line 52
    .line 53
    :goto_3
    and-int/lit16 v6, v8, 0x180

    .line 54
    .line 55
    if-nez v6, :cond_5

    .line 56
    .line 57
    move-object/from16 v6, p2

    .line 58
    .line 59
    invoke-virtual {v0, v6}, LG/p;->h(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_4

    .line 64
    .line 65
    const/16 v9, 0x100

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    const/16 v9, 0x80

    .line 69
    .line 70
    :goto_4
    or-int/2addr v3, v9

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    move-object/from16 v6, p2

    .line 73
    .line 74
    :goto_5
    and-int/lit16 v9, v8, 0xc00

    .line 75
    .line 76
    const/16 v10, 0x800

    .line 77
    .line 78
    move-object/from16 v15, p3

    .line 79
    .line 80
    if-nez v9, :cond_7

    .line 81
    .line 82
    invoke-virtual {v0, v15}, LG/p;->h(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-eqz v9, :cond_6

    .line 87
    .line 88
    move v9, v10

    .line 89
    goto :goto_6

    .line 90
    :cond_6
    const/16 v9, 0x400

    .line 91
    .line 92
    :goto_6
    or-int/2addr v3, v9

    .line 93
    :cond_7
    and-int/lit16 v9, v8, 0x6000

    .line 94
    .line 95
    const/16 v11, 0x4000

    .line 96
    .line 97
    move-object/from16 v14, p4

    .line 98
    .line 99
    if-nez v9, :cond_9

    .line 100
    .line 101
    invoke-virtual {v0, v14}, LG/p;->h(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-eqz v9, :cond_8

    .line 106
    .line 107
    move v9, v11

    .line 108
    goto :goto_7

    .line 109
    :cond_8
    const/16 v9, 0x2000

    .line 110
    .line 111
    :goto_7
    or-int/2addr v3, v9

    .line 112
    :cond_9
    const/high16 v9, 0x30000

    .line 113
    .line 114
    and-int/2addr v9, v8

    .line 115
    const/high16 v12, 0x20000

    .line 116
    .line 117
    move-object/from16 v13, p5

    .line 118
    .line 119
    if-nez v9, :cond_b

    .line 120
    .line 121
    invoke-virtual {v0, v13}, LG/p;->f(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    if-eqz v9, :cond_a

    .line 126
    .line 127
    move v9, v12

    .line 128
    goto :goto_8

    .line 129
    :cond_a
    const/high16 v9, 0x10000

    .line 130
    .line 131
    :goto_8
    or-int/2addr v3, v9

    .line 132
    :cond_b
    const/high16 v9, 0x180000

    .line 133
    .line 134
    and-int/2addr v9, v8

    .line 135
    if-nez v9, :cond_d

    .line 136
    .line 137
    move-object/from16 v9, p6

    .line 138
    .line 139
    invoke-virtual {v0, v9}, LG/p;->h(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v17

    .line 143
    if-eqz v17, :cond_c

    .line 144
    .line 145
    const/high16 v17, 0x100000

    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_c
    const/high16 v17, 0x80000

    .line 149
    .line 150
    :goto_9
    or-int v3, v3, v17

    .line 151
    .line 152
    goto :goto_a

    .line 153
    :cond_d
    move-object/from16 v9, p6

    .line 154
    .line 155
    :goto_a
    const v17, 0x92493

    .line 156
    .line 157
    .line 158
    and-int v7, v3, v17

    .line 159
    .line 160
    const v2, 0x92492

    .line 161
    .line 162
    .line 163
    if-ne v7, v2, :cond_f

    .line 164
    .line 165
    invoke-virtual/range {p7 .. p7}, LG/p;->B()Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-nez v2, :cond_e

    .line 170
    .line 171
    goto :goto_b

    .line 172
    :cond_e
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_13

    .line 176
    .line 177
    :cond_f
    :goto_b
    and-int/lit8 v2, v3, 0x70

    .line 178
    .line 179
    const/4 v7, 0x0

    .line 180
    const/16 v18, 0x1

    .line 181
    .line 182
    if-ne v2, v5, :cond_10

    .line 183
    .line 184
    move/from16 v2, v18

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_10
    move v2, v7

    .line 188
    :goto_c
    and-int/lit16 v5, v3, 0x1c00

    .line 189
    .line 190
    if-ne v5, v10, :cond_11

    .line 191
    .line 192
    move/from16 v5, v18

    .line 193
    .line 194
    goto :goto_d

    .line 195
    :cond_11
    move v5, v7

    .line 196
    :goto_d
    or-int/2addr v2, v5

    .line 197
    const/high16 v5, 0x70000

    .line 198
    .line 199
    and-int/2addr v5, v3

    .line 200
    if-ne v5, v12, :cond_12

    .line 201
    .line 202
    move/from16 v5, v18

    .line 203
    .line 204
    goto :goto_e

    .line 205
    :cond_12
    move v5, v7

    .line 206
    :goto_e
    or-int/2addr v2, v5

    .line 207
    const v5, 0xe000

    .line 208
    .line 209
    .line 210
    and-int/2addr v5, v3

    .line 211
    if-ne v5, v11, :cond_13

    .line 212
    .line 213
    move/from16 v5, v18

    .line 214
    .line 215
    goto :goto_f

    .line 216
    :cond_13
    move v5, v7

    .line 217
    :goto_f
    or-int/2addr v2, v5

    .line 218
    and-int/lit8 v5, v3, 0xe

    .line 219
    .line 220
    const/4 v10, 0x4

    .line 221
    if-ne v5, v10, :cond_14

    .line 222
    .line 223
    move/from16 v5, v18

    .line 224
    .line 225
    goto :goto_10

    .line 226
    :cond_14
    move v5, v7

    .line 227
    :goto_10
    or-int/2addr v2, v5

    .line 228
    const/high16 v5, 0x380000

    .line 229
    .line 230
    and-int/2addr v5, v3

    .line 231
    const/high16 v10, 0x100000

    .line 232
    .line 233
    if-ne v5, v10, :cond_15

    .line 234
    .line 235
    move/from16 v5, v18

    .line 236
    .line 237
    goto :goto_11

    .line 238
    :cond_15
    move v5, v7

    .line 239
    :goto_11
    or-int/2addr v2, v5

    .line 240
    and-int/lit16 v3, v3, 0x380

    .line 241
    .line 242
    const/16 v5, 0x100

    .line 243
    .line 244
    if-ne v3, v5, :cond_16

    .line 245
    .line 246
    goto :goto_12

    .line 247
    :cond_16
    move/from16 v18, v7

    .line 248
    .line 249
    :goto_12
    or-int v2, v2, v18

    .line 250
    .line 251
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    if-nez v2, :cond_17

    .line 256
    .line 257
    sget-object v2, LG/l;->a:LG/W;

    .line 258
    .line 259
    if-ne v3, v2, :cond_18

    .line 260
    .line 261
    :cond_17
    new-instance v3, LD/n0;

    .line 262
    .line 263
    move-object v9, v3

    .line 264
    move-object/from16 v10, p1

    .line 265
    .line 266
    move-object/from16 v11, p3

    .line 267
    .line 268
    move-object/from16 v12, p4

    .line 269
    .line 270
    move/from16 v13, p0

    .line 271
    .line 272
    move-object/from16 v14, p5

    .line 273
    .line 274
    move-object/from16 v15, p6

    .line 275
    .line 276
    move-object/from16 v16, p2

    .line 277
    .line 278
    invoke-direct/range {v9 .. v16}, LD/n0;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILr/T;Lkotlin/jvm/functions/Function2;LO/o;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v0, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    :cond_18
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 285
    .line 286
    const/4 v2, 0x0

    .line 287
    invoke-static {v2, v3, v0, v7}, Lo0/S;->b(LS/q;Lkotlin/jvm/functions/Function2;LG/p;I)V

    .line 288
    .line 289
    .line 290
    :goto_13
    invoke-virtual/range {p7 .. p7}, LG/p;->t()LG/s0;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    if-eqz v9, :cond_19

    .line 295
    .line 296
    new-instance v10, LD/q0;

    .line 297
    .line 298
    move-object v0, v10

    .line 299
    move/from16 v1, p0

    .line 300
    .line 301
    move-object/from16 v2, p1

    .line 302
    .line 303
    move-object/from16 v3, p2

    .line 304
    .line 305
    move-object/from16 v4, p3

    .line 306
    .line 307
    move-object/from16 v5, p4

    .line 308
    .line 309
    move-object/from16 v6, p5

    .line 310
    .line 311
    move-object/from16 v7, p6

    .line 312
    .line 313
    move/from16 v8, p8

    .line 314
    .line 315
    invoke-direct/range {v0 .. v8}, LD/q0;-><init>(ILkotlin/jvm/functions/Function2;LO/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lr/T;Lkotlin/jvm/functions/Function2;I)V

    .line 316
    .line 317
    .line 318
    iput-object v10, v9, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 319
    .line 320
    :cond_19
    return-void
.end method
