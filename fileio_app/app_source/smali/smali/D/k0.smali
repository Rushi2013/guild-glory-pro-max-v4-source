.class public abstract LD/k0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LC/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LC/h;

    .line 2
    .line 3
    const v1, 0x3da3d70a    # 0.08f

    .line 4
    .line 5
    .line 6
    const v2, 0x3dcccccd    # 0.1f

    .line 7
    .line 8
    .line 9
    const v3, 0x3e23d70a    # 0.16f

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v3, v2, v1, v2}, LC/h;-><init>(FFFF)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LD/k0;->a:LC/h;

    .line 16
    .line 17
    return-void
.end method

.method public static final a(Lkotlin/jvm/functions/Function0;LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JJJJFLO0/w;LG/p;II)V
    .locals 35

    move-object/from16 v14, p18

    const/16 v0, 0x10

    const/4 v1, 0x2

    const v2, -0x7c0ed530

    .line 1
    invoke-virtual {v14, v2}, LG/p;->W(I)LG/p;

    and-int/lit8 v2, p19, 0x6

    move-object/from16 v15, p0

    if-nez v2, :cond_1

    invoke-virtual {v14, v15}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    or-int v2, p19, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p19

    :goto_1
    and-int/lit8 v3, p19, 0x30

    move-object/from16 v12, p1

    if-nez v3, :cond_3

    invoke-virtual {v14, v12}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    move v3, v0

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    or-int/lit16 v2, v2, 0x6d80

    const/high16 v3, 0x30000

    and-int v3, p19, v3

    move-object/from16 v13, p5

    if-nez v3, :cond_5

    invoke-virtual {v14, v13}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/high16 v3, 0x20000

    goto :goto_3

    :cond_4
    const/high16 v3, 0x10000

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    const/high16 v3, 0x180000

    and-int v3, p19, v3

    move-object/from16 v10, p6

    if-nez v3, :cond_7

    invoke-virtual {v14, v10}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/high16 v3, 0x100000

    goto :goto_4

    :cond_6
    const/high16 v3, 0x80000

    :goto_4
    or-int/2addr v2, v3

    :cond_7
    const/high16 v3, 0xc00000

    and-int v3, p19, v3

    if-nez v3, :cond_8

    const/high16 v3, 0x400000

    or-int/2addr v2, v3

    :cond_8
    const/high16 v3, 0x6000000

    and-int v3, p19, v3

    move-wide/from16 v8, p8

    if-nez v3, :cond_a

    invoke-virtual {v14, v8, v9}, LG/p;->e(J)Z

    move-result v3

    if-eqz v3, :cond_9

    const/high16 v3, 0x4000000

    goto :goto_5

    :cond_9
    const/high16 v3, 0x2000000

    :goto_5
    or-int/2addr v2, v3

    :cond_a
    const/high16 v3, 0x30000000

    and-int v3, p19, v3

    if-nez v3, :cond_b

    const/high16 v3, 0x10000000

    or-int/2addr v2, v3

    :cond_b
    and-int/lit8 v3, p20, 0x6

    if-nez v3, :cond_c

    or-int/lit8 v1, p20, 0x2

    goto :goto_6

    :cond_c
    move/from16 v1, p20

    :goto_6
    and-int/lit8 v3, p20, 0x30

    if-nez v3, :cond_d

    or-int/2addr v1, v0

    :cond_d
    or-int/lit16 v0, v1, 0xd80

    const v1, 0x12492493

    and-int/2addr v1, v2

    const v3, 0x12492492

    if-ne v1, v3, :cond_f

    and-int/lit16 v1, v0, 0x493

    const/16 v3, 0x492

    if-ne v1, v3, :cond_f

    invoke-virtual/range {p18 .. p18}, LG/p;->B()Z

    move-result v1

    if-nez v1, :cond_e

    goto :goto_7

    .line 2
    :cond_e
    invoke-virtual/range {p18 .. p18}, LG/p;->P()V

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v8, p7

    move-wide/from16 v11, p10

    move-wide/from16 v13, p12

    move-wide/from16 v15, p14

    move/from16 v17, p16

    move-object/from16 v18, p17

    goto/16 :goto_a

    .line 3
    :cond_f
    :goto_7
    invoke-virtual/range {p18 .. p18}, LG/p;->R()V

    and-int/lit8 v1, p19, 0x1

    const v3, -0x71c00001

    if-eqz v1, :cond_11

    invoke-virtual/range {p18 .. p18}, LG/p;->z()Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_8

    .line 4
    :cond_10
    invoke-virtual/range {p18 .. p18}, LG/p;->P()V

    and-int v1, v2, v3

    and-int/lit8 v0, v0, -0x7f

    move-object/from16 v21, p2

    move-object/from16 v22, p3

    move-object/from16 v23, p4

    move-object/from16 v24, p7

    move-wide/from16 v25, p10

    move-wide/from16 v27, p12

    move-wide/from16 v29, p14

    move/from16 v31, p16

    move-object/from16 v32, p17

    goto :goto_9

    :cond_11
    :goto_8
    sget-object v1, LS/n;->a:LS/n;

    sget v4, LD/a;->a:F

    .line 5
    sget v4, LF/b;->a:I

    .line 6
    invoke-static {v4, v14}, LD/v0;->a(ILG/p;)LZ/O;

    move-result-object v4

    .line 7
    sget v5, LF/b;->f:I

    .line 8
    invoke-static {v5, v14}, LD/E;->c(ILG/p;)J

    move-result-wide v5

    and-int/2addr v2, v3

    .line 9
    sget v3, LF/b;->b:I

    .line 10
    invoke-static {v3, v14}, LD/E;->c(ILG/p;)J

    move-result-wide v16

    .line 11
    sget v3, LF/b;->d:I

    .line 12
    invoke-static {v3, v14}, LD/E;->c(ILG/p;)J

    move-result-wide v18

    and-int/lit8 v0, v0, -0x7f

    .line 13
    sget v3, LD/a;->a:F

    new-instance v7, LO0/w;

    invoke-direct {v7}, LO0/w;-><init>()V

    const/4 v11, 0x0

    move-object/from16 v21, v1

    move v1, v2

    move/from16 v31, v3

    move-object/from16 v24, v4

    move-wide/from16 v25, v5

    move-object/from16 v32, v7

    move-object/from16 v22, v11

    move-object/from16 v23, v22

    move-wide/from16 v27, v16

    move-wide/from16 v29, v18

    :goto_9
    invoke-virtual/range {p18 .. p18}, LG/p;->q()V

    const v2, 0x7ffffffe

    and-int v19, v1, v2

    and-int/lit16 v0, v0, 0x1ffe

    move/from16 v20, v0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, v21

    move-object/from16 v3, v22

    move-object/from16 v4, v23

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, v24

    move-wide/from16 v8, p8

    move-wide/from16 v10, v25

    move-wide/from16 v12, v27

    move-wide/from16 v14, v29

    move/from16 v16, v31

    move-object/from16 v17, v32

    move-object/from16 v18, p18

    .line 14
    invoke-static/range {v0 .. v20}, LD/n;->c(Lkotlin/jvm/functions/Function0;LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JJJJFLO0/w;LG/p;II)V

    move-object/from16 v3, v21

    move-object/from16 v4, v22

    move-object/from16 v5, v23

    move-object/from16 v8, v24

    move-wide/from16 v11, v25

    move-wide/from16 v13, v27

    move-wide/from16 v15, v29

    move/from16 v17, v31

    move-object/from16 v18, v32

    .line 15
    :goto_a
    invoke-virtual/range {p18 .. p18}, LG/p;->t()LG/s0;

    move-result-object v9

    if-eqz v9, :cond_12

    new-instance v10, LD/k;

    move-object v0, v10

    const/16 v21, 0x1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v33, v9

    move-object/from16 v34, v10

    move-wide/from16 v9, p8

    move/from16 v19, p19

    move/from16 v20, p20

    invoke-direct/range {v0 .. v21}, LD/k;-><init>(Lkotlin/jvm/functions/Function0;LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JJJJFLO0/w;III)V

    move-object/from16 v0, v33

    move-object/from16 v1, v34

    .line 16
    iput-object v1, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_12
    return-void
.end method

.method public static final b(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;LG/p;I)V
    .locals 19

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v14, p2

    .line 4
    .line 5
    move-object/from16 v15, p4

    .line 6
    .line 7
    move-object/from16 v1, p6

    .line 8
    .line 9
    move-object/from16 v0, p7

    .line 10
    .line 11
    move-object/from16 v13, p8

    .line 12
    .line 13
    move/from16 v12, p9

    .line 14
    .line 15
    sget-object v3, Lo1/c;->d:LO/o;

    .line 16
    .line 17
    const v4, 0x26c01063

    .line 18
    .line 19
    .line 20
    invoke-virtual {v13, v4}, LG/p;->W(I)LG/p;

    .line 21
    .line 22
    .line 23
    and-int/lit8 v4, v12, 0x6

    .line 24
    .line 25
    const/4 v5, 0x4

    .line 26
    move-object/from16 v11, p0

    .line 27
    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v13, v11}, LG/p;->h(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v5, 0x2

    .line 38
    :goto_0
    or-int v4, v12, v5

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v4, v12

    .line 42
    :goto_1
    and-int/lit8 v5, v12, 0x30

    .line 43
    .line 44
    if-nez v5, :cond_3

    .line 45
    .line 46
    invoke-virtual {v13, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_2

    .line 51
    .line 52
    const/16 v5, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v5, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v4, v5

    .line 58
    :cond_3
    and-int/lit16 v5, v12, 0x180

    .line 59
    .line 60
    const/16 v6, 0x100

    .line 61
    .line 62
    if-nez v5, :cond_5

    .line 63
    .line 64
    invoke-virtual {v13, v14}, LG/p;->g(Z)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_4

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v6, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v4, v6

    .line 74
    :cond_5
    and-int/lit16 v5, v12, 0xc00

    .line 75
    .line 76
    move-object/from16 v10, p3

    .line 77
    .line 78
    if-nez v5, :cond_7

    .line 79
    .line 80
    invoke-virtual {v13, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_6

    .line 85
    .line 86
    const/16 v5, 0x800

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_6
    const/16 v5, 0x400

    .line 90
    .line 91
    :goto_4
    or-int/2addr v4, v5

    .line 92
    :cond_7
    and-int/lit16 v5, v12, 0x6000

    .line 93
    .line 94
    if-nez v5, :cond_9

    .line 95
    .line 96
    invoke-virtual {v13, v15}, LG/p;->f(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_8

    .line 101
    .line 102
    const/16 v5, 0x4000

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_8
    const/16 v5, 0x2000

    .line 106
    .line 107
    :goto_5
    or-int/2addr v4, v5

    .line 108
    :cond_9
    const/high16 v5, 0x30000

    .line 109
    .line 110
    and-int/2addr v5, v12

    .line 111
    move-object/from16 v9, p5

    .line 112
    .line 113
    if-nez v5, :cond_b

    .line 114
    .line 115
    invoke-virtual {v13, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_a

    .line 120
    .line 121
    const/high16 v5, 0x20000

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_a
    const/high16 v5, 0x10000

    .line 125
    .line 126
    :goto_6
    or-int/2addr v4, v5

    .line 127
    :cond_b
    const/high16 v5, 0x180000

    .line 128
    .line 129
    and-int/2addr v5, v12

    .line 130
    const/4 v6, 0x0

    .line 131
    if-nez v5, :cond_d

    .line 132
    .line 133
    invoke-virtual {v13, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_c

    .line 138
    .line 139
    const/high16 v5, 0x100000

    .line 140
    .line 141
    goto :goto_7

    .line 142
    :cond_c
    const/high16 v5, 0x80000

    .line 143
    .line 144
    :goto_7
    or-int/2addr v4, v5

    .line 145
    :cond_d
    const/high16 v5, 0xc00000

    .line 146
    .line 147
    and-int/2addr v5, v12

    .line 148
    if-nez v5, :cond_f

    .line 149
    .line 150
    invoke-virtual {v13, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-eqz v5, :cond_e

    .line 155
    .line 156
    const/high16 v5, 0x800000

    .line 157
    .line 158
    goto :goto_8

    .line 159
    :cond_e
    const/high16 v5, 0x400000

    .line 160
    .line 161
    :goto_8
    or-int/2addr v4, v5

    .line 162
    :cond_f
    const/high16 v5, 0x6000000

    .line 163
    .line 164
    and-int/2addr v5, v12

    .line 165
    if-nez v5, :cond_11

    .line 166
    .line 167
    invoke-virtual {v13, v0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-eqz v5, :cond_10

    .line 172
    .line 173
    const/high16 v5, 0x4000000

    .line 174
    .line 175
    goto :goto_9

    .line 176
    :cond_10
    const/high16 v5, 0x2000000

    .line 177
    .line 178
    :goto_9
    or-int/2addr v4, v5

    .line 179
    :cond_11
    const/high16 v5, 0x30000000

    .line 180
    .line 181
    and-int/2addr v5, v12

    .line 182
    if-nez v5, :cond_13

    .line 183
    .line 184
    invoke-virtual {v13, v3}, LG/p;->h(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-eqz v3, :cond_12

    .line 189
    .line 190
    const/high16 v3, 0x20000000

    .line 191
    .line 192
    goto :goto_a

    .line 193
    :cond_12
    const/high16 v3, 0x10000000

    .line 194
    .line 195
    :goto_a
    or-int/2addr v4, v3

    .line 196
    :cond_13
    const v3, 0x12492493

    .line 197
    .line 198
    .line 199
    and-int/2addr v3, v4

    .line 200
    const v4, 0x12492492

    .line 201
    .line 202
    .line 203
    if-ne v3, v4, :cond_15

    .line 204
    .line 205
    invoke-virtual/range {p8 .. p8}, LG/p;->B()Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    if-nez v3, :cond_14

    .line 210
    .line 211
    goto :goto_b

    .line 212
    :cond_14
    invoke-virtual/range {p8 .. p8}, LG/p;->P()V

    .line 213
    .line 214
    .line 215
    move-object v2, v13

    .line 216
    goto/16 :goto_11

    .line 217
    .line 218
    :cond_15
    :goto_b
    invoke-virtual/range {p8 .. p8}, LG/p;->R()V

    .line 219
    .line 220
    .line 221
    and-int/lit8 v3, v12, 0x1

    .line 222
    .line 223
    if-eqz v3, :cond_17

    .line 224
    .line 225
    invoke-virtual/range {p8 .. p8}, LG/p;->z()Z

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-eqz v3, :cond_16

    .line 230
    .line 231
    goto :goto_c

    .line 232
    :cond_16
    invoke-virtual/range {p8 .. p8}, LG/p;->P()V

    .line 233
    .line 234
    .line 235
    :cond_17
    :goto_c
    invoke-virtual/range {p8 .. p8}, LG/p;->q()V

    .line 236
    .line 237
    .line 238
    const v3, -0xe413d8f

    .line 239
    .line 240
    .line 241
    invoke-virtual {v13, v3}, LG/p;->U(I)V

    .line 242
    .line 243
    .line 244
    sget-object v3, LG/l;->a:LG/W;

    .line 245
    .line 246
    if-nez v0, :cond_19

    .line 247
    .line 248
    invoke-virtual/range {p8 .. p8}, LG/p;->K()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    if-ne v4, v3, :cond_18

    .line 253
    .line 254
    new-instance v4, Lq/i;

    .line 255
    .line 256
    invoke-direct {v4}, Lq/i;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v13, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_18
    check-cast v4, Lq/i;

    .line 263
    .line 264
    move-object/from16 v16, v4

    .line 265
    .line 266
    goto :goto_d

    .line 267
    :cond_19
    move-object/from16 v16, v0

    .line 268
    .line 269
    :goto_d
    const/4 v3, 0x0

    .line 270
    invoke-virtual {v13, v3}, LG/p;->p(Z)V

    .line 271
    .line 272
    .line 273
    if-eqz v14, :cond_1a

    .line 274
    .line 275
    iget-wide v4, v15, LD/t;->a:J

    .line 276
    .line 277
    :goto_e
    move-wide v6, v4

    .line 278
    goto :goto_f

    .line 279
    :cond_1a
    iget-wide v4, v15, LD/t;->c:J

    .line 280
    .line 281
    goto :goto_e

    .line 282
    :goto_f
    if-eqz v14, :cond_1b

    .line 283
    .line 284
    iget-wide v4, v15, LD/t;->b:J

    .line 285
    .line 286
    goto :goto_10

    .line 287
    :cond_1b
    iget-wide v4, v15, LD/t;->d:J

    .line 288
    .line 289
    :goto_10
    const v8, -0xe4123e0

    .line 290
    .line 291
    .line 292
    invoke-virtual {v13, v8}, LG/p;->U(I)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v13, v3}, LG/p;->p(Z)V

    .line 296
    .line 297
    .line 298
    int-to-float v8, v3

    .line 299
    sget-object v3, LD/y;->f:LD/y;

    .line 300
    .line 301
    invoke-static {v2, v3}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 302
    .line 303
    .line 304
    move-result-object v18

    .line 305
    new-instance v3, LD/A;

    .line 306
    .line 307
    invoke-direct {v3, v4, v5, v1}, LD/A;-><init>(JLr/H;)V

    .line 308
    .line 309
    .line 310
    const v0, 0x3902db2e

    .line 311
    .line 312
    .line 313
    invoke-static {v0, v3, v13}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    const/4 v3, 0x0

    .line 318
    int-to-float v3, v3

    .line 319
    sget-object v1, LD/z0;->a:LG/z;

    .line 320
    .line 321
    invoke-virtual {v13, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v17

    .line 325
    move-object/from16 v2, v17

    .line 326
    .line 327
    check-cast v2, LL0/e;

    .line 328
    .line 329
    iget v2, v2, LL0/e;->d:F

    .line 330
    .line 331
    add-float/2addr v2, v3

    .line 332
    sget-object v3, LD/I;->a:LG/z;

    .line 333
    .line 334
    move/from16 v17, v8

    .line 335
    .line 336
    new-instance v8, LZ/t;

    .line 337
    .line 338
    invoke-direct {v8, v4, v5}, LZ/t;-><init>(J)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v3, v8}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    new-instance v4, LL0/e;

    .line 346
    .line 347
    invoke-direct {v4, v2}, LL0/e;-><init>(F)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v4}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    filled-new-array {v3, v1}, [LG/q0;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    new-instance v8, LD/y0;

    .line 359
    .line 360
    move-object v3, v8

    .line 361
    move-object/from16 v4, v18

    .line 362
    .line 363
    move-object/from16 v5, p3

    .line 364
    .line 365
    move-object v14, v8

    .line 366
    move v8, v2

    .line 367
    move-object/from16 v9, v16

    .line 368
    .line 369
    move/from16 v10, p2

    .line 370
    .line 371
    move-object/from16 v11, p0

    .line 372
    .line 373
    move/from16 v12, v17

    .line 374
    .line 375
    move-object v2, v13

    .line 376
    move-object v13, v0

    .line 377
    invoke-direct/range {v3 .. v13}, LD/y0;-><init>(LS/q;LZ/O;JFLq/i;ZLkotlin/jvm/functions/Function0;FLO/o;)V

    .line 378
    .line 379
    .line 380
    const v0, 0x4c46b75c    # 5.209227E7f

    .line 381
    .line 382
    .line 383
    invoke-static {v0, v14, v2}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    const/16 v3, 0x38

    .line 388
    .line 389
    invoke-static {v1, v0, v2, v3}, LG/d;->b([LG/q0;LO/o;LG/p;I)V

    .line 390
    .line 391
    .line 392
    :goto_11
    invoke-virtual/range {p8 .. p8}, LG/p;->t()LG/s0;

    .line 393
    .line 394
    .line 395
    move-result-object v11

    .line 396
    if-eqz v11, :cond_1c

    .line 397
    .line 398
    new-instance v12, LD/B;

    .line 399
    .line 400
    const/4 v10, 0x0

    .line 401
    move-object v0, v12

    .line 402
    move-object/from16 v1, p0

    .line 403
    .line 404
    move-object/from16 v2, p1

    .line 405
    .line 406
    move/from16 v3, p2

    .line 407
    .line 408
    move-object/from16 v4, p3

    .line 409
    .line 410
    move-object/from16 v5, p4

    .line 411
    .line 412
    move-object/from16 v6, p5

    .line 413
    .line 414
    move-object/from16 v7, p6

    .line 415
    .line 416
    move-object/from16 v8, p7

    .line 417
    .line 418
    move/from16 v9, p9

    .line 419
    .line 420
    invoke-direct/range {v0 .. v10}, LD/B;-><init>(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;II)V

    .line 421
    .line 422
    .line 423
    iput-object v12, v11, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 424
    .line 425
    :cond_1c
    return-void
.end method

.method public static final c(LS/q;FJLG/p;II)V
    .locals 13

    .line 1
    move v2, p1

    .line 2
    move-wide v3, p2

    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const v1, 0x47a9d25

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LG/p;->W(I)LG/p;

    .line 11
    .line 12
    .line 13
    and-int/lit8 v1, p6, 0x1

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    or-int/lit8 v6, v5, 0x6

    .line 18
    .line 19
    move v7, v6

    .line 20
    move-object v6, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v6, v5, 0x6

    .line 23
    .line 24
    if-nez v6, :cond_2

    .line 25
    .line 26
    move-object v6, p0

    .line 27
    invoke-virtual {v0, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-eqz v7, :cond_1

    .line 32
    .line 33
    const/4 v7, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v7, 0x2

    .line 36
    :goto_0
    or-int/2addr v7, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move-object v6, p0

    .line 39
    move v7, v5

    .line 40
    :goto_1
    and-int/lit8 v8, v5, 0x30

    .line 41
    .line 42
    const/16 v9, 0x20

    .line 43
    .line 44
    if-nez v8, :cond_4

    .line 45
    .line 46
    invoke-virtual {v0, p1}, LG/p;->c(F)Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-eqz v8, :cond_3

    .line 51
    .line 52
    move v8, v9

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    const/16 v8, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v7, v8

    .line 57
    :cond_4
    and-int/lit16 v8, v5, 0x180

    .line 58
    .line 59
    const/16 v10, 0x100

    .line 60
    .line 61
    if-nez v8, :cond_6

    .line 62
    .line 63
    invoke-virtual {v0, v3, v4}, LG/p;->e(J)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_5

    .line 68
    .line 69
    move v8, v10

    .line 70
    goto :goto_3

    .line 71
    :cond_5
    const/16 v8, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v7, v8

    .line 74
    :cond_6
    and-int/lit16 v8, v7, 0x93

    .line 75
    .line 76
    const/16 v11, 0x92

    .line 77
    .line 78
    if-ne v8, v11, :cond_8

    .line 79
    .line 80
    invoke-virtual/range {p4 .. p4}, LG/p;->B()Z

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    if-nez v8, :cond_7

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_7
    invoke-virtual/range {p4 .. p4}, LG/p;->P()V

    .line 88
    .line 89
    .line 90
    move-object v1, v6

    .line 91
    goto :goto_9

    .line 92
    :cond_8
    :goto_4
    invoke-virtual/range {p4 .. p4}, LG/p;->R()V

    .line 93
    .line 94
    .line 95
    and-int/lit8 v8, v5, 0x1

    .line 96
    .line 97
    if-eqz v8, :cond_b

    .line 98
    .line 99
    invoke-virtual/range {p4 .. p4}, LG/p;->z()Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_9

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_9
    invoke-virtual/range {p4 .. p4}, LG/p;->P()V

    .line 107
    .line 108
    .line 109
    :cond_a
    move-object v1, v6

    .line 110
    goto :goto_6

    .line 111
    :cond_b
    :goto_5
    if-eqz v1, :cond_a

    .line 112
    .line 113
    sget-object v1, LS/n;->a:LS/n;

    .line 114
    .line 115
    :goto_6
    invoke-virtual/range {p4 .. p4}, LG/p;->q()V

    .line 116
    .line 117
    .line 118
    sget-object v6, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 119
    .line 120
    invoke-interface {v1, v6}, LS/q;->i(LS/q;)LS/q;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-static {v6, p1}, Landroidx/compose/foundation/layout/b;->f(LS/q;F)LS/q;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    and-int/lit8 v8, v7, 0x70

    .line 129
    .line 130
    const/4 v11, 0x1

    .line 131
    const/4 v12, 0x0

    .line 132
    if-ne v8, v9, :cond_c

    .line 133
    .line 134
    move v8, v11

    .line 135
    goto :goto_7

    .line 136
    :cond_c
    move v8, v12

    .line 137
    :goto_7
    and-int/lit16 v9, v7, 0x380

    .line 138
    .line 139
    xor-int/lit16 v9, v9, 0x180

    .line 140
    .line 141
    if-le v9, v10, :cond_d

    .line 142
    .line 143
    invoke-virtual {v0, v3, v4}, LG/p;->e(J)Z

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-nez v9, :cond_f

    .line 148
    .line 149
    :cond_d
    and-int/lit16 v7, v7, 0x180

    .line 150
    .line 151
    if-ne v7, v10, :cond_e

    .line 152
    .line 153
    goto :goto_8

    .line 154
    :cond_e
    move v11, v12

    .line 155
    :cond_f
    :goto_8
    or-int v7, v8, v11

    .line 156
    .line 157
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    if-nez v7, :cond_10

    .line 162
    .line 163
    sget-object v7, LG/l;->a:LG/W;

    .line 164
    .line 165
    if-ne v8, v7, :cond_11

    .line 166
    .line 167
    :cond_10
    new-instance v8, LD/L;

    .line 168
    .line 169
    invoke-direct {v8, p1, v3, v4}, LD/L;-><init>(FJ)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v8}, LG/p;->e0(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 176
    .line 177
    invoke-static {v6, v8, v0, v12}, LY/f;->b(LS/q;Lkotlin/jvm/functions/Function1;LG/p;I)V

    .line 178
    .line 179
    .line 180
    :goto_9
    invoke-virtual/range {p4 .. p4}, LG/p;->t()LG/s0;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    if-eqz v7, :cond_12

    .line 185
    .line 186
    new-instance v8, LD/M;

    .line 187
    .line 188
    move-object v0, v8

    .line 189
    move v2, p1

    .line 190
    move-wide v3, p2

    .line 191
    move/from16 v5, p5

    .line 192
    .line 193
    move/from16 v6, p6

    .line 194
    .line 195
    invoke-direct/range {v0 .. v6}, LD/M;-><init>(LS/q;FJII)V

    .line 196
    .line 197
    .line 198
    iput-object v8, v7, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 199
    .line 200
    :cond_12
    return-void
.end method

.method public static final d(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;LG/p;I)V
    .locals 22

    .line 1
    move-object/from16 v10, p8

    .line 2
    .line 3
    move/from16 v11, p9

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    sget-object v1, Lo1/c;->d:LO/o;

    .line 7
    .line 8
    const v2, -0x7d8d8bca

    .line 9
    .line 10
    .line 11
    invoke-virtual {v10, v2}, LG/p;->W(I)LG/p;

    .line 12
    .line 13
    .line 14
    and-int/lit8 v2, v11, 0x6

    .line 15
    .line 16
    move-object/from16 v12, p0

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v10, v12}, LG/p;->h(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v11

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v11

    .line 32
    :goto_1
    or-int/lit16 v3, v2, 0x1b0

    .line 33
    .line 34
    and-int/lit16 v4, v11, 0xc00

    .line 35
    .line 36
    if-nez v4, :cond_2

    .line 37
    .line 38
    or-int/lit16 v3, v2, 0x5b0

    .line 39
    .line 40
    :cond_2
    and-int/lit16 v2, v11, 0x6000

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    or-int/lit16 v3, v3, 0x2000

    .line 45
    .line 46
    :cond_3
    const/high16 v2, 0x6db0000

    .line 47
    .line 48
    or-int/2addr v2, v3

    .line 49
    const/high16 v3, 0x30000000

    .line 50
    .line 51
    and-int/2addr v3, v11

    .line 52
    if-nez v3, :cond_5

    .line 53
    .line 54
    invoke-virtual {v10, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    const/high16 v1, 0x20000000

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/high16 v1, 0x10000000

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v1

    .line 66
    :cond_5
    const v1, 0x12492493

    .line 67
    .line 68
    .line 69
    and-int/2addr v1, v2

    .line 70
    const v3, 0x12492492

    .line 71
    .line 72
    .line 73
    if-ne v1, v3, :cond_7

    .line 74
    .line 75
    invoke-virtual/range {p8 .. p8}, LG/p;->B()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_6

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    invoke-virtual/range {p8 .. p8}, LG/p;->P()V

    .line 83
    .line 84
    .line 85
    move-object/from16 v2, p1

    .line 86
    .line 87
    move/from16 v3, p2

    .line 88
    .line 89
    move-object/from16 v4, p3

    .line 90
    .line 91
    move-object/from16 v5, p4

    .line 92
    .line 93
    move-object/from16 v6, p5

    .line 94
    .line 95
    move-object/from16 v7, p6

    .line 96
    .line 97
    move-object/from16 v8, p7

    .line 98
    .line 99
    goto/16 :goto_6

    .line 100
    .line 101
    :cond_7
    :goto_3
    invoke-virtual/range {p8 .. p8}, LG/p;->R()V

    .line 102
    .line 103
    .line 104
    and-int/lit8 v1, v11, 0x1

    .line 105
    .line 106
    const v3, -0xfc01

    .line 107
    .line 108
    .line 109
    if-eqz v1, :cond_9

    .line 110
    .line 111
    invoke-virtual/range {p8 .. p8}, LG/p;->z()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_8

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_8
    invoke-virtual/range {p8 .. p8}, LG/p;->P()V

    .line 119
    .line 120
    .line 121
    and-int v0, v2, v3

    .line 122
    .line 123
    move-object/from16 v13, p1

    .line 124
    .line 125
    move/from16 v14, p2

    .line 126
    .line 127
    move-object/from16 v15, p3

    .line 128
    .line 129
    move-object/from16 v16, p4

    .line 130
    .line 131
    move-object/from16 v17, p5

    .line 132
    .line 133
    move-object/from16 v18, p6

    .line 134
    .line 135
    move-object/from16 v19, p7

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_9
    :goto_4
    sget-object v1, LS/n;->a:LS/n;

    .line 139
    .line 140
    sget-object v4, LD/u;->a:Lr/H;

    .line 141
    .line 142
    const/4 v4, 0x5

    .line 143
    invoke-static {v4, v10}, LD/v0;->a(ILG/p;)LZ/O;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    sget-object v5, LD/E;->a:LG/T0;

    .line 148
    .line 149
    invoke-virtual {v10, v5}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    check-cast v5, LD/C;

    .line 154
    .line 155
    iget-object v6, v5, LD/C;->K:LD/t;

    .line 156
    .line 157
    if-nez v6, :cond_a

    .line 158
    .line 159
    new-instance v6, LD/t;

    .line 160
    .line 161
    sget-wide v18, LZ/t;->f:J

    .line 162
    .line 163
    const/16 v7, 0x1a

    .line 164
    .line 165
    invoke-static {v5, v7}, LD/E;->b(LD/C;I)J

    .line 166
    .line 167
    .line 168
    move-result-wide v16

    .line 169
    const/16 v7, 0x12

    .line 170
    .line 171
    invoke-static {v5, v7}, LD/E;->b(LD/C;I)J

    .line 172
    .line 173
    .line 174
    move-result-wide v7

    .line 175
    const v9, 0x3ec28f5c    # 0.38f

    .line 176
    .line 177
    .line 178
    invoke-static {v9, v7, v8}, LZ/t;->b(FJ)J

    .line 179
    .line 180
    .line 181
    move-result-wide v20

    .line 182
    move-object v13, v6

    .line 183
    move-wide/from16 v14, v18

    .line 184
    .line 185
    invoke-direct/range {v13 .. v21}, LD/t;-><init>(JJJJ)V

    .line 186
    .line 187
    .line 188
    iput-object v6, v5, LD/C;->K:LD/t;

    .line 189
    .line 190
    :cond_a
    and-int/2addr v2, v3

    .line 191
    sget-object v3, LD/u;->a:Lr/H;

    .line 192
    .line 193
    const/4 v5, 0x0

    .line 194
    move v14, v0

    .line 195
    move-object v13, v1

    .line 196
    move v0, v2

    .line 197
    move-object/from16 v18, v3

    .line 198
    .line 199
    move-object v15, v4

    .line 200
    move-object/from16 v17, v5

    .line 201
    .line 202
    move-object/from16 v19, v17

    .line 203
    .line 204
    move-object/from16 v16, v6

    .line 205
    .line 206
    :goto_5
    invoke-virtual/range {p8 .. p8}, LG/p;->q()V

    .line 207
    .line 208
    .line 209
    const v1, 0x7ffffffe

    .line 210
    .line 211
    .line 212
    and-int v9, v0, v1

    .line 213
    .line 214
    move-object/from16 v0, p0

    .line 215
    .line 216
    move-object v1, v13

    .line 217
    move v2, v14

    .line 218
    move-object v3, v15

    .line 219
    move-object/from16 v4, v16

    .line 220
    .line 221
    move-object/from16 v5, v17

    .line 222
    .line 223
    move-object/from16 v6, v18

    .line 224
    .line 225
    move-object/from16 v7, v19

    .line 226
    .line 227
    move-object/from16 v8, p8

    .line 228
    .line 229
    invoke-static/range {v0 .. v9}, LD/k0;->b(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;LG/p;I)V

    .line 230
    .line 231
    .line 232
    move-object v2, v13

    .line 233
    move v3, v14

    .line 234
    move-object v4, v15

    .line 235
    move-object/from16 v5, v16

    .line 236
    .line 237
    move-object/from16 v6, v17

    .line 238
    .line 239
    move-object/from16 v7, v18

    .line 240
    .line 241
    move-object/from16 v8, v19

    .line 242
    .line 243
    :goto_6
    invoke-virtual/range {p8 .. p8}, LG/p;->t()LG/s0;

    .line 244
    .line 245
    .line 246
    move-result-object v13

    .line 247
    if-eqz v13, :cond_b

    .line 248
    .line 249
    new-instance v14, LD/B;

    .line 250
    .line 251
    const/4 v10, 0x1

    .line 252
    move-object v0, v14

    .line 253
    move-object/from16 v1, p0

    .line 254
    .line 255
    move/from16 v9, p9

    .line 256
    .line 257
    invoke-direct/range {v0 .. v10}, LD/B;-><init>(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;II)V

    .line 258
    .line 259
    .line 260
    iput-object v14, v13, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 261
    .line 262
    :cond_b
    return-void
.end method
