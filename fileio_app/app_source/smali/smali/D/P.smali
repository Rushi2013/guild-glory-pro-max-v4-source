.class public abstract LD/P;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LS/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LS/n;->a:LS/n;

    .line 2
    .line 3
    sget v1, LF/e;->a:F

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LD/P;->a:LS/q;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Lf0/e;Ljava/lang/String;LS/q;JLG/p;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p5

    .line 4
    .line 5
    move/from16 v9, p6

    .line 6
    .line 7
    const v2, -0x79033cc

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v2}, LG/p;->W(I)LG/p;

    .line 11
    .line 12
    .line 13
    and-int/lit8 v2, v9, 0x6

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x2

    .line 26
    :goto_0
    or-int/2addr v2, v9

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v2, v9

    .line 29
    :goto_1
    and-int/lit8 v3, v9, 0x30

    .line 30
    .line 31
    const/16 v4, 0x20

    .line 32
    .line 33
    move-object/from16 v10, p1

    .line 34
    .line 35
    if-nez v3, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    move v3, v4

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v3, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v2, v3

    .line 48
    :cond_3
    and-int/lit16 v3, v9, 0x180

    .line 49
    .line 50
    move-object/from16 v11, p2

    .line 51
    .line 52
    if-nez v3, :cond_5

    .line 53
    .line 54
    invoke-virtual {v0, v11}, LG/p;->f(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    const/16 v3, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v3, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v2, v3

    .line 66
    :cond_5
    and-int/lit16 v3, v9, 0xc00

    .line 67
    .line 68
    move-wide/from16 v12, p3

    .line 69
    .line 70
    if-nez v3, :cond_7

    .line 71
    .line 72
    invoke-virtual {v0, v12, v13}, LG/p;->e(J)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_6

    .line 77
    .line 78
    const/16 v3, 0x800

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v3, 0x400

    .line 82
    .line 83
    :goto_4
    or-int/2addr v2, v3

    .line 84
    :cond_7
    and-int/lit16 v3, v2, 0x493

    .line 85
    .line 86
    const/16 v5, 0x492

    .line 87
    .line 88
    if-ne v3, v5, :cond_9

    .line 89
    .line 90
    invoke-virtual/range {p5 .. p5}, LG/p;->B()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_8

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_8
    invoke-virtual/range {p5 .. p5}, LG/p;->P()V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_9

    .line 101
    .line 102
    :cond_9
    :goto_5
    invoke-virtual/range {p5 .. p5}, LG/p;->R()V

    .line 103
    .line 104
    .line 105
    and-int/lit8 v3, v9, 0x1

    .line 106
    .line 107
    if-eqz v3, :cond_b

    .line 108
    .line 109
    invoke-virtual/range {p5 .. p5}, LG/p;->z()Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_a

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_a
    invoke-virtual/range {p5 .. p5}, LG/p;->P()V

    .line 117
    .line 118
    .line 119
    :cond_b
    :goto_6
    invoke-virtual/range {p5 .. p5}, LG/p;->q()V

    .line 120
    .line 121
    .line 122
    sget-object v3, Lr0/m0;->f:LG/T0;

    .line 123
    .line 124
    invoke-virtual {v0, v3}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    check-cast v3, LL0/b;

    .line 129
    .line 130
    iget v5, v1, Lf0/e;->j:I

    .line 131
    .line 132
    int-to-float v5, v5

    .line 133
    invoke-interface {v3}, LL0/b;->b()F

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    int-to-long v7, v5

    .line 142
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    int-to-long v5, v5

    .line 147
    shl-long/2addr v7, v4

    .line 148
    const-wide v14, 0xffffffffL

    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    and-long v4, v5, v14

    .line 154
    .line 155
    or-long/2addr v4, v7

    .line 156
    invoke-virtual {v0, v4, v5}, LG/p;->e(J)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    invoke-virtual/range {p5 .. p5}, LG/p;->K()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    if-nez v4, :cond_c

    .line 165
    .line 166
    sget-object v4, LG/l;->a:LG/W;

    .line 167
    .line 168
    if-ne v5, v4, :cond_11

    .line 169
    .line 170
    :cond_c
    new-instance v4, Lf0/b;

    .line 171
    .line 172
    invoke-direct {v4}, Lf0/b;-><init>()V

    .line 173
    .line 174
    .line 175
    iget-object v5, v1, Lf0/e;->f:Lf0/x;

    .line 176
    .line 177
    invoke-static {v4, v5}, LY/d;->P(Lf0/b;Lf0/x;)V

    .line 178
    .line 179
    .line 180
    iget v5, v1, Lf0/e;->b:F

    .line 181
    .line 182
    invoke-interface {v3, v5}, LL0/b;->H(F)F

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    iget v6, v1, Lf0/e;->c:F

    .line 187
    .line 188
    invoke-interface {v3, v6}, LL0/b;->H(F)F

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    invoke-static {v5, v3}, LY/d;->E(FF)J

    .line 193
    .line 194
    .line 195
    move-result-wide v5

    .line 196
    iget v3, v1, Lf0/e;->d:F

    .line 197
    .line 198
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-eqz v7, :cond_d

    .line 203
    .line 204
    invoke-static {v5, v6}, LY/i;->d(J)F

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    :cond_d
    iget v7, v1, Lf0/e;->e:F

    .line 209
    .line 210
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 211
    .line 212
    .line 213
    move-result v8

    .line 214
    if-eqz v8, :cond_e

    .line 215
    .line 216
    invoke-static {v5, v6}, LY/i;->b(J)F

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    :cond_e
    invoke-static {v3, v7}, LY/d;->E(FF)J

    .line 221
    .line 222
    .line 223
    move-result-wide v7

    .line 224
    new-instance v3, Lf0/A;

    .line 225
    .line 226
    invoke-direct {v3, v4}, Lf0/A;-><init>(Lf0/b;)V

    .line 227
    .line 228
    .line 229
    iget-wide v14, v1, Lf0/e;->g:J

    .line 230
    .line 231
    const-wide/16 v16, 0x10

    .line 232
    .line 233
    cmp-long v4, v14, v16

    .line 234
    .line 235
    if-eqz v4, :cond_10

    .line 236
    .line 237
    new-instance v4, LZ/l;

    .line 238
    .line 239
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 240
    .line 241
    const/16 v10, 0x1d

    .line 242
    .line 243
    iget v11, v1, Lf0/e;->h:I

    .line 244
    .line 245
    if-lt v9, v10, :cond_f

    .line 246
    .line 247
    sget-object v9, LZ/m;->a:LZ/m;

    .line 248
    .line 249
    invoke-virtual {v9, v14, v15, v11}, LZ/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    goto :goto_7

    .line 254
    :cond_f
    new-instance v9, Landroid/graphics/PorterDuffColorFilter;

    .line 255
    .line 256
    invoke-static {v14, v15}, LZ/J;->B(J)I

    .line 257
    .line 258
    .line 259
    move-result v10

    .line 260
    invoke-static {v11}, LZ/J;->E(I)Landroid/graphics/PorterDuff$Mode;

    .line 261
    .line 262
    .line 263
    move-result-object v12

    .line 264
    invoke-direct {v9, v10, v12}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 265
    .line 266
    .line 267
    :goto_7
    invoke-direct {v4, v14, v15, v11, v9}, LZ/l;-><init>(JILandroid/graphics/ColorFilter;)V

    .line 268
    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_10
    const/4 v4, 0x0

    .line 272
    :goto_8
    new-instance v9, LY/i;

    .line 273
    .line 274
    invoke-direct {v9, v5, v6}, LY/i;-><init>(J)V

    .line 275
    .line 276
    .line 277
    iget-object v5, v3, Lf0/A;->d:LG/j0;

    .line 278
    .line 279
    invoke-virtual {v5, v9}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    iget-boolean v5, v1, Lf0/e;->i:Z

    .line 283
    .line 284
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    iget-object v6, v3, Lf0/A;->e:LG/j0;

    .line 289
    .line 290
    invoke-virtual {v6, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    iget-object v5, v3, Lf0/A;->f:Lf0/w;

    .line 294
    .line 295
    iget-object v6, v5, Lf0/w;->g:LG/j0;

    .line 296
    .line 297
    invoke-virtual {v6, v4}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    new-instance v4, LY/i;

    .line 301
    .line 302
    invoke-direct {v4, v7, v8}, LY/i;-><init>(J)V

    .line 303
    .line 304
    .line 305
    iget-object v6, v5, Lf0/w;->i:LG/j0;

    .line 306
    .line 307
    invoke-virtual {v6, v4}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    iget-object v4, v1, Lf0/e;->a:Ljava/lang/String;

    .line 311
    .line 312
    iput-object v4, v5, Lf0/w;->c:Ljava/lang/String;

    .line 313
    .line 314
    invoke-virtual {v0, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    move-object v5, v3

    .line 318
    :cond_11
    move-object v3, v5

    .line 319
    check-cast v3, Lf0/A;

    .line 320
    .line 321
    and-int/lit8 v4, v2, 0x70

    .line 322
    .line 323
    const/16 v5, 0x8

    .line 324
    .line 325
    or-int/2addr v4, v5

    .line 326
    and-int/lit16 v5, v2, 0x380

    .line 327
    .line 328
    or-int/2addr v4, v5

    .line 329
    and-int/lit16 v2, v2, 0x1c00

    .line 330
    .line 331
    or-int v8, v4, v2

    .line 332
    .line 333
    move-object v2, v3

    .line 334
    move-object/from16 v3, p1

    .line 335
    .line 336
    move-object/from16 v4, p2

    .line 337
    .line 338
    move-wide/from16 v5, p3

    .line 339
    .line 340
    move-object/from16 v7, p5

    .line 341
    .line 342
    invoke-static/range {v2 .. v8}, LD/P;->b(Lf0/A;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 343
    .line 344
    .line 345
    :goto_9
    invoke-virtual/range {p5 .. p5}, LG/p;->t()LG/s0;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    if-eqz v8, :cond_12

    .line 350
    .line 351
    new-instance v9, LD/O;

    .line 352
    .line 353
    const/4 v7, 0x0

    .line 354
    move-object v0, v9

    .line 355
    move-object/from16 v1, p0

    .line 356
    .line 357
    move-object/from16 v2, p1

    .line 358
    .line 359
    move-object/from16 v3, p2

    .line 360
    .line 361
    move-wide/from16 v4, p3

    .line 362
    .line 363
    move/from16 v6, p6

    .line 364
    .line 365
    invoke-direct/range {v0 .. v7}, LD/O;-><init>(Ljava/lang/Object;Ljava/lang/String;LS/q;JII)V

    .line 366
    .line 367
    .line 368
    iput-object v9, v8, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 369
    .line 370
    :cond_12
    return-void
.end method

.method public static final b(Lf0/A;Ljava/lang/String;LS/q;JLG/p;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-wide/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v0, p5

    .line 10
    .line 11
    move/from16 v6, p6

    .line 12
    .line 13
    const v7, -0x7faffaf9

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v7}, LG/p;->W(I)LG/p;

    .line 17
    .line 18
    .line 19
    and-int/lit8 v7, v6, 0x6

    .line 20
    .line 21
    if-nez v7, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    if-eqz v7, :cond_0

    .line 28
    .line 29
    const/4 v7, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v7, 0x2

    .line 32
    :goto_0
    or-int/2addr v7, v6

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v7, v6

    .line 35
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 36
    .line 37
    const/16 v9, 0x20

    .line 38
    .line 39
    if-nez v8, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    if-eqz v8, :cond_2

    .line 46
    .line 47
    move v8, v9

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v8, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v7, v8

    .line 52
    :cond_3
    and-int/lit16 v8, v6, 0x180

    .line 53
    .line 54
    if-nez v8, :cond_5

    .line 55
    .line 56
    invoke-virtual {v0, v3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_4

    .line 61
    .line 62
    const/16 v8, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v8, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v7, v8

    .line 68
    :cond_5
    and-int/lit16 v8, v6, 0xc00

    .line 69
    .line 70
    const/16 v10, 0x800

    .line 71
    .line 72
    if-nez v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v0, v4, v5}, LG/p;->e(J)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_6

    .line 79
    .line 80
    move v8, v10

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v8, 0x400

    .line 83
    .line 84
    :goto_4
    or-int/2addr v7, v8

    .line 85
    :cond_7
    and-int/lit16 v8, v7, 0x493

    .line 86
    .line 87
    const/16 v11, 0x492

    .line 88
    .line 89
    if-ne v8, v11, :cond_9

    .line 90
    .line 91
    invoke-virtual/range {p5 .. p5}, LG/p;->B()Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-nez v8, :cond_8

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_8
    invoke-virtual/range {p5 .. p5}, LG/p;->P()V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_d

    .line 102
    .line 103
    :cond_9
    :goto_5
    invoke-virtual/range {p5 .. p5}, LG/p;->R()V

    .line 104
    .line 105
    .line 106
    and-int/lit8 v8, v6, 0x1

    .line 107
    .line 108
    if-eqz v8, :cond_b

    .line 109
    .line 110
    invoke-virtual/range {p5 .. p5}, LG/p;->z()Z

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    if-eqz v8, :cond_a

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_a
    invoke-virtual/range {p5 .. p5}, LG/p;->P()V

    .line 118
    .line 119
    .line 120
    :cond_b
    :goto_6
    invoke-virtual/range {p5 .. p5}, LG/p;->q()V

    .line 121
    .line 122
    .line 123
    and-int/lit16 v8, v7, 0x1c00

    .line 124
    .line 125
    xor-int/lit16 v8, v8, 0xc00

    .line 126
    .line 127
    const/4 v12, 0x0

    .line 128
    if-le v8, v10, :cond_c

    .line 129
    .line 130
    invoke-virtual {v0, v4, v5}, LG/p;->e(J)Z

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    if-nez v8, :cond_d

    .line 135
    .line 136
    :cond_c
    and-int/lit16 v8, v7, 0xc00

    .line 137
    .line 138
    if-ne v8, v10, :cond_e

    .line 139
    .line 140
    :cond_d
    const/4 v8, 0x1

    .line 141
    goto :goto_7

    .line 142
    :cond_e
    move v8, v12

    .line 143
    :goto_7
    invoke-virtual/range {p5 .. p5}, LG/p;->K()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    sget-object v13, LG/l;->a:LG/W;

    .line 148
    .line 149
    if-nez v8, :cond_f

    .line 150
    .line 151
    if-ne v10, v13, :cond_12

    .line 152
    .line 153
    :cond_f
    sget-wide v14, LZ/t;->g:J

    .line 154
    .line 155
    invoke-static {v4, v5, v14, v15}, LZ/t;->c(JJ)Z

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    if-eqz v8, :cond_10

    .line 160
    .line 161
    const/4 v8, 0x0

    .line 162
    :goto_8
    move-object v10, v8

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    new-instance v8, LZ/l;

    .line 165
    .line 166
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 167
    .line 168
    const/16 v14, 0x1d

    .line 169
    .line 170
    const/4 v15, 0x5

    .line 171
    if-lt v10, v14, :cond_11

    .line 172
    .line 173
    sget-object v10, LZ/m;->a:LZ/m;

    .line 174
    .line 175
    invoke-virtual {v10, v4, v5, v15}, LZ/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    goto :goto_9

    .line 180
    :cond_11
    new-instance v10, Landroid/graphics/PorterDuffColorFilter;

    .line 181
    .line 182
    invoke-static/range {p3 .. p4}, LZ/J;->B(J)I

    .line 183
    .line 184
    .line 185
    move-result v14

    .line 186
    invoke-static {v15}, LZ/J;->E(I)Landroid/graphics/PorterDuff$Mode;

    .line 187
    .line 188
    .line 189
    move-result-object v11

    .line 190
    invoke-direct {v10, v14, v11}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 191
    .line 192
    .line 193
    :goto_9
    invoke-direct {v8, v4, v5, v15, v10}, LZ/l;-><init>(JILandroid/graphics/ColorFilter;)V

    .line 194
    .line 195
    .line 196
    goto :goto_8

    .line 197
    :goto_a
    invoke-virtual {v0, v10}, LG/p;->e0(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_12
    check-cast v10, LZ/l;

    .line 201
    .line 202
    const v8, -0x7fd87200

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v8}, LG/p;->U(I)V

    .line 206
    .line 207
    .line 208
    sget-object v8, LS/n;->a:LS/n;

    .line 209
    .line 210
    if-eqz v2, :cond_16

    .line 211
    .line 212
    and-int/lit8 v7, v7, 0x70

    .line 213
    .line 214
    if-ne v7, v9, :cond_13

    .line 215
    .line 216
    const/4 v11, 0x1

    .line 217
    goto :goto_b

    .line 218
    :cond_13
    move v11, v12

    .line 219
    :goto_b
    invoke-virtual/range {p5 .. p5}, LG/p;->K()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    if-nez v11, :cond_14

    .line 224
    .line 225
    if-ne v7, v13, :cond_15

    .line 226
    .line 227
    :cond_14
    new-instance v7, LD/l;

    .line 228
    .line 229
    const/4 v9, 0x1

    .line 230
    invoke-direct {v7, v2, v9}, LD/l;-><init>(Ljava/lang/String;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    :cond_15
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 237
    .line 238
    invoke-static {v8, v7}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    goto :goto_c

    .line 243
    :cond_16
    move-object v7, v8

    .line 244
    :goto_c
    invoke-virtual {v0, v12}, LG/p;->p(Z)V

    .line 245
    .line 246
    .line 247
    invoke-virtual/range {p0 .. p0}, Lf0/A;->b()J

    .line 248
    .line 249
    .line 250
    move-result-wide v13

    .line 251
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    invoke-static {v13, v14, v4, v5}, LY/i;->a(JJ)Z

    .line 257
    .line 258
    .line 259
    move-result v4

    .line 260
    if-nez v4, :cond_17

    .line 261
    .line 262
    invoke-virtual/range {p0 .. p0}, Lf0/A;->b()J

    .line 263
    .line 264
    .line 265
    move-result-wide v4

    .line 266
    invoke-static {v4, v5}, LY/i;->d(J)F

    .line 267
    .line 268
    .line 269
    move-result v9

    .line 270
    invoke-static {v9}, Ljava/lang/Float;->isInfinite(F)Z

    .line 271
    .line 272
    .line 273
    move-result v9

    .line 274
    if-eqz v9, :cond_18

    .line 275
    .line 276
    invoke-static {v4, v5}, LY/i;->b(J)F

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    if-eqz v4, :cond_18

    .line 285
    .line 286
    :cond_17
    sget-object v8, LD/P;->a:LS/q;

    .line 287
    .line 288
    :cond_18
    invoke-interface {v3, v8}, LS/q;->i(LS/q;)LS/q;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    invoke-static {v4, v1, v10}, Landroidx/compose/ui/draw/a;->d(LS/q;Lf0/A;LZ/l;)LS/q;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    invoke-interface {v4, v7}, LS/q;->i(LS/q;)LS/q;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    invoke-static {v4, v0, v12}, Lr/n;->a(LS/q;LG/p;I)V

    .line 301
    .line 302
    .line 303
    :goto_d
    invoke-virtual/range {p5 .. p5}, LG/p;->t()LG/s0;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    if-eqz v8, :cond_19

    .line 308
    .line 309
    new-instance v9, LD/O;

    .line 310
    .line 311
    const/4 v7, 0x1

    .line 312
    move-object v0, v9

    .line 313
    move-object/from16 v1, p0

    .line 314
    .line 315
    move-object/from16 v2, p1

    .line 316
    .line 317
    move-object/from16 v3, p2

    .line 318
    .line 319
    move-wide/from16 v4, p3

    .line 320
    .line 321
    move/from16 v6, p6

    .line 322
    .line 323
    invoke-direct/range {v0 .. v7}, LD/O;-><init>(Ljava/lang/Object;Ljava/lang/String;LS/q;JII)V

    .line 324
    .line 325
    .line 326
    iput-object v9, v8, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 327
    .line 328
    :cond_19
    return-void
.end method
