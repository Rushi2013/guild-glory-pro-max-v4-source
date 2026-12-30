.class public abstract LD/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:LS/q;

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:Lm/s;

.field public static final g:Lm/s;

.field public static final h:Lm/s;

.field public static final i:Lm/s;

.field public static final j:Lm/s;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LD/i0;->a:F

    .line 5
    .line 6
    sget-object v1, LD/g0;->e:LD/g0;

    .line 7
    .line 8
    invoke-static {v1}, Landroidx/compose/ui/layout/a;->a(Lkotlin/jvm/functions/Function3;)LS/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, LD/y;->g:LD/y;

    .line 13
    .line 14
    new-instance v3, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-direct {v3, v2, v4}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, v3}, LS/q;->i(LS/q;)LS/q;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v1, v2, v0, v4}, Landroidx/compose/foundation/layout/b;->k(LS/q;FFI)LS/q;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LD/i0;->b:LS/q;

    .line 30
    .line 31
    const/16 v0, 0xf0

    .line 32
    .line 33
    int-to-float v0, v0

    .line 34
    sput v0, LD/i0;->c:F

    .line 35
    .line 36
    sget v0, LF/i;->b:F

    .line 37
    .line 38
    sput v0, LD/i0;->d:F

    .line 39
    .line 40
    sget v1, LF/i;->c:F

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    int-to-float v3, v3

    .line 44
    mul-float/2addr v0, v3

    .line 45
    sub-float/2addr v1, v0

    .line 46
    sput v1, LD/i0;->e:F

    .line 47
    .line 48
    new-instance v0, Lm/s;

    .line 49
    .line 50
    const v1, 0x3e4ccccd    # 0.2f

    .line 51
    .line 52
    .line 53
    const v3, 0x3f4ccccd    # 0.8f

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, v1, v2, v3}, Lm/s;-><init>(FFF)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LD/i0;->f:Lm/s;

    .line 60
    .line 61
    new-instance v0, Lm/s;

    .line 62
    .line 63
    const v3, 0x3ecccccd    # 0.4f

    .line 64
    .line 65
    .line 66
    const/high16 v4, 0x3f800000    # 1.0f

    .line 67
    .line 68
    invoke-direct {v0, v3, v2, v4}, Lm/s;-><init>(FFF)V

    .line 69
    .line 70
    .line 71
    sput-object v0, LD/i0;->g:Lm/s;

    .line 72
    .line 73
    new-instance v0, Lm/s;

    .line 74
    .line 75
    const v4, 0x3f266666    # 0.65f

    .line 76
    .line 77
    .line 78
    invoke-direct {v0, v2, v2, v4}, Lm/s;-><init>(FFF)V

    .line 79
    .line 80
    .line 81
    sput-object v0, LD/i0;->h:Lm/s;

    .line 82
    .line 83
    new-instance v0, Lm/s;

    .line 84
    .line 85
    const v4, 0x3dcccccd    # 0.1f

    .line 86
    .line 87
    .line 88
    const v5, 0x3ee66666    # 0.45f

    .line 89
    .line 90
    .line 91
    invoke-direct {v0, v4, v2, v5}, Lm/s;-><init>(FFF)V

    .line 92
    .line 93
    .line 94
    sput-object v0, LD/i0;->i:Lm/s;

    .line 95
    .line 96
    new-instance v0, Lm/s;

    .line 97
    .line 98
    invoke-direct {v0, v3, v2, v1}, Lm/s;-><init>(FFF)V

    .line 99
    .line 100
    .line 101
    sput-object v0, LD/i0;->j:Lm/s;

    .line 102
    .line 103
    return-void
.end method

.method public static final a(FIIJJLG/p;LS/q;)V
    .locals 32

    .line 1
    move/from16 v11, p0

    .line 2
    .line 3
    move/from16 v12, p2

    .line 4
    .line 5
    move-wide/from16 v13, p3

    .line 6
    .line 7
    move-object/from16 v15, p7

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    const v0, -0x6e80f9f

    .line 11
    .line 12
    .line 13
    invoke-virtual {v15, v0}, LG/p;->W(I)LG/p;

    .line 14
    .line 15
    .line 16
    or-int/lit8 v0, v12, 0x6

    .line 17
    .line 18
    and-int/lit8 v1, v12, 0x30

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v15, v13, v14}, LG/p;->e(J)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/16 v1, 0x10

    .line 32
    .line 33
    :goto_0
    or-int/2addr v0, v1

    .line 34
    :cond_1
    and-int/lit16 v1, v12, 0x180

    .line 35
    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {v15, v11}, LG/p;->c(F)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    const/16 v1, 0x100

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/16 v1, 0x80

    .line 48
    .line 49
    :goto_1
    or-int/2addr v0, v1

    .line 50
    :cond_3
    and-int/lit16 v1, v12, 0xc00

    .line 51
    .line 52
    if-nez v1, :cond_4

    .line 53
    .line 54
    or-int/lit16 v0, v0, 0x400

    .line 55
    .line 56
    :cond_4
    or-int/lit16 v0, v0, 0x6000

    .line 57
    .line 58
    and-int/lit16 v1, v0, 0x2493

    .line 59
    .line 60
    const/16 v2, 0x2492

    .line 61
    .line 62
    if-ne v1, v2, :cond_6

    .line 63
    .line 64
    invoke-virtual/range {p7 .. p7}, LG/p;->B()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_5

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_5
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 72
    .line 73
    .line 74
    move/from16 v7, p1

    .line 75
    .line 76
    move-wide/from16 v5, p5

    .line 77
    .line 78
    move-object/from16 v1, p8

    .line 79
    .line 80
    goto/16 :goto_a

    .line 81
    .line 82
    :cond_6
    :goto_2
    invoke-virtual/range {p7 .. p7}, LG/p;->R()V

    .line 83
    .line 84
    .line 85
    and-int/lit8 v1, v12, 0x1

    .line 86
    .line 87
    if-eqz v1, :cond_8

    .line 88
    .line 89
    invoke-virtual/range {p7 .. p7}, LG/p;->z()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_7

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_7
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 97
    .line 98
    .line 99
    and-int/lit16 v0, v0, -0x1c01

    .line 100
    .line 101
    move/from16 v22, p1

    .line 102
    .line 103
    move-wide/from16 v6, p5

    .line 104
    .line 105
    move-object/from16 v5, p8

    .line 106
    .line 107
    :goto_3
    move v4, v0

    .line 108
    goto :goto_5

    .line 109
    :cond_8
    :goto_4
    sget-object v1, LS/n;->a:LS/n;

    .line 110
    .line 111
    sget v2, LD/c0;->a:I

    .line 112
    .line 113
    sget-wide v2, LZ/t;->f:J

    .line 114
    .line 115
    and-int/lit16 v0, v0, -0x1c01

    .line 116
    .line 117
    sget v4, LD/c0;->b:I

    .line 118
    .line 119
    move-object v5, v1

    .line 120
    move-wide v6, v2

    .line 121
    move/from16 v22, v4

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :goto_5
    invoke-virtual/range {p7 .. p7}, LG/p;->q()V

    .line 125
    .line 126
    .line 127
    sget-object v0, Lr0/m0;->f:LG/T0;

    .line 128
    .line 129
    invoke-virtual {v15, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, LL0/b;

    .line 134
    .line 135
    new-instance v3, Lb0/g;

    .line 136
    .line 137
    invoke-interface {v0, v11}, LL0/b;->H(F)F

    .line 138
    .line 139
    .line 140
    move-result v17

    .line 141
    const/16 v18, 0x0

    .line 142
    .line 143
    const/16 v20, 0x0

    .line 144
    .line 145
    const/16 v21, 0x1a

    .line 146
    .line 147
    move-object/from16 v16, v3

    .line 148
    .line 149
    move/from16 v19, v22

    .line 150
    .line 151
    invoke-direct/range {v16 .. v21}, Lb0/g;-><init>(FFIII)V

    .line 152
    .line 153
    .line 154
    invoke-static/range {p7 .. p7}, Lm/e;->j(LG/p;)Lm/G;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const/4 v1, 0x0

    .line 159
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v16

    .line 163
    const/4 v0, 0x5

    .line 164
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v17

    .line 168
    sget-object v18, Lm/n0;->b:Ly/s;

    .line 169
    .line 170
    sget-object v0, Lm/x;->c:LA/s;

    .line 171
    .line 172
    const/16 v8, 0x1a04

    .line 173
    .line 174
    const/4 v10, 0x2

    .line 175
    invoke-static {v8, v1, v0, v10}, Lm/e;->l(IILm/w;I)Lm/m0;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    invoke-static {v8}, Lm/e;->i(Lm/v;)Lm/C;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    const/16 v21, 0x10

    .line 184
    .line 185
    const/16 v23, 0x0

    .line 186
    .line 187
    const v24, 0x81b8

    .line 188
    .line 189
    .line 190
    move-object v9, v0

    .line 191
    move-object v0, v2

    .line 192
    move-object/from16 v1, v16

    .line 193
    .line 194
    move-object/from16 v26, v2

    .line 195
    .line 196
    move-object/from16 v2, v17

    .line 197
    .line 198
    move-object/from16 v27, v3

    .line 199
    .line 200
    move-object/from16 v3, v18

    .line 201
    .line 202
    move/from16 v28, v4

    .line 203
    .line 204
    move-object v4, v8

    .line 205
    move-object v8, v5

    .line 206
    move-object/from16 v5, v23

    .line 207
    .line 208
    move-wide/from16 v29, v6

    .line 209
    .line 210
    move-object/from16 v6, p7

    .line 211
    .line 212
    move/from16 v7, v24

    .line 213
    .line 214
    move-object/from16 v31, v8

    .line 215
    .line 216
    move/from16 v8, v21

    .line 217
    .line 218
    invoke-static/range {v0 .. v8}, Lm/e;->e(Lm/G;Ljava/lang/Number;Ljava/lang/Number;Ly/s;Lm/C;Ljava/lang/String;LG/p;II)Lm/D;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    const/16 v0, 0x534

    .line 223
    .line 224
    const/4 v8, 0x0

    .line 225
    invoke-static {v0, v8, v9, v10}, Lm/e;->l(IILm/w;I)Lm/m0;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-static {v1}, Lm/e;->i(Lm/v;)Lm/C;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    const/high16 v2, 0x438f0000    # 286.0f

    .line 234
    .line 235
    move-object/from16 v3, v26

    .line 236
    .line 237
    invoke-static {v3, v2, v1, v15}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    new-instance v1, Lm/K;

    .line 242
    .line 243
    new-instance v2, Lm/J;

    .line 244
    .line 245
    invoke-direct {v2}, Lm/J;-><init>()V

    .line 246
    .line 247
    .line 248
    iput v0, v2, Lm/J;->a:I

    .line 249
    .line 250
    const/4 v5, 0x0

    .line 251
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    invoke-virtual {v2, v6, v8}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    sget-object v9, LD/i0;->j:Lm/s;

    .line 260
    .line 261
    iput-object v9, v6, Lm/I;->b:Lm/w;

    .line 262
    .line 263
    const/high16 v6, 0x43910000    # 290.0f

    .line 264
    .line 265
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    const/16 v8, 0x29a

    .line 270
    .line 271
    invoke-virtual {v2, v10, v8}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 272
    .line 273
    .line 274
    invoke-direct {v1, v2}, Lm/K;-><init>(Lm/J;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v1}, Lm/e;->i(Lm/v;)Lm/C;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-static {v3, v6, v1, v15}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    new-instance v1, Lm/K;

    .line 286
    .line 287
    new-instance v2, Lm/J;

    .line 288
    .line 289
    invoke-direct {v2}, Lm/J;-><init>()V

    .line 290
    .line 291
    .line 292
    iput v0, v2, Lm/J;->a:I

    .line 293
    .line 294
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-virtual {v2, v0, v8}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    iput-object v9, v0, Lm/I;->b:Lm/w;

    .line 303
    .line 304
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    iget v5, v2, Lm/J;->a:I

    .line 309
    .line 310
    invoke-virtual {v2, v0, v5}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 311
    .line 312
    .line 313
    invoke-direct {v1, v2}, Lm/K;-><init>(Lm/J;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v1}, Lm/e;->i(Lm/v;)Lm/C;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-static {v3, v6, v0, v15}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    sget-object v0, Ln/Q;->g:Ln/Q;

    .line 325
    .line 326
    sget-object v1, Lx0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 327
    .line 328
    new-instance v1, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    .line 329
    .line 330
    const/4 v2, 0x1

    .line 331
    invoke-direct {v1, v0, v2}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 332
    .line 333
    .line 334
    move-object/from16 v9, v31

    .line 335
    .line 336
    invoke-interface {v9, v1}, LS/q;->i(LS/q;)LS/q;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    sget v1, LD/i0;->e:F

    .line 341
    .line 342
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 343
    .line 344
    .line 345
    move-result-object v8

    .line 346
    move-wide/from16 v0, v29

    .line 347
    .line 348
    invoke-virtual {v15, v0, v1}, LG/p;->e(J)Z

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    move-object/from16 v5, v27

    .line 353
    .line 354
    invoke-virtual {v15, v5}, LG/p;->h(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v16

    .line 358
    or-int v3, v3, v16

    .line 359
    .line 360
    invoke-virtual {v15, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v16

    .line 364
    or-int v3, v3, v16

    .line 365
    .line 366
    invoke-virtual {v15, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v16

    .line 370
    or-int v3, v3, v16

    .line 371
    .line 372
    invoke-virtual {v15, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v16

    .line 376
    or-int v3, v3, v16

    .line 377
    .line 378
    invoke-virtual {v15, v7}, LG/p;->f(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v16

    .line 382
    or-int v3, v3, v16

    .line 383
    .line 384
    move-wide/from16 v29, v0

    .line 385
    .line 386
    move/from16 v2, v28

    .line 387
    .line 388
    and-int/lit16 v0, v2, 0x380

    .line 389
    .line 390
    const/16 v1, 0x100

    .line 391
    .line 392
    if-ne v0, v1, :cond_9

    .line 393
    .line 394
    const/4 v1, 0x1

    .line 395
    goto :goto_6

    .line 396
    :cond_9
    const/4 v1, 0x0

    .line 397
    :goto_6
    or-int v0, v3, v1

    .line 398
    .line 399
    and-int/lit8 v1, v2, 0x70

    .line 400
    .line 401
    xor-int/lit8 v1, v1, 0x30

    .line 402
    .line 403
    const/16 v3, 0x20

    .line 404
    .line 405
    if-le v1, v3, :cond_a

    .line 406
    .line 407
    invoke-virtual {v15, v13, v14}, LG/p;->e(J)Z

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    if-nez v1, :cond_b

    .line 412
    .line 413
    :cond_a
    and-int/lit8 v1, v2, 0x30

    .line 414
    .line 415
    if-ne v1, v3, :cond_c

    .line 416
    .line 417
    :cond_b
    const/16 v25, 0x1

    .line 418
    .line 419
    goto :goto_7

    .line 420
    :cond_c
    const/16 v25, 0x0

    .line 421
    .line 422
    :goto_7
    or-int v0, v0, v25

    .line 423
    .line 424
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    if-nez v0, :cond_e

    .line 429
    .line 430
    sget-object v0, LG/l;->a:LG/W;

    .line 431
    .line 432
    if-ne v1, v0, :cond_d

    .line 433
    .line 434
    goto :goto_8

    .line 435
    :cond_d
    move-object v12, v8

    .line 436
    move-object/from16 v18, v9

    .line 437
    .line 438
    move-wide/from16 v16, v29

    .line 439
    .line 440
    const/4 v13, 0x0

    .line 441
    goto :goto_9

    .line 442
    :cond_e
    :goto_8
    new-instance v3, LD/d0;

    .line 443
    .line 444
    move-wide/from16 v16, v29

    .line 445
    .line 446
    move-object v0, v3

    .line 447
    move-wide/from16 v1, v16

    .line 448
    .line 449
    move-object v11, v3

    .line 450
    move-object v3, v5

    .line 451
    move-object v5, v10

    .line 452
    move-object v12, v8

    .line 453
    const/4 v10, 0x0

    .line 454
    move/from16 v8, p0

    .line 455
    .line 456
    move-object/from16 v18, v9

    .line 457
    .line 458
    move v13, v10

    .line 459
    move-wide/from16 v9, p3

    .line 460
    .line 461
    invoke-direct/range {v0 .. v10}, LD/d0;-><init>(JLb0/g;Lm/D;Lm/D;Lm/D;Lm/D;FJ)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v15, v11}, LG/p;->e0(Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    move-object v1, v11

    .line 468
    :goto_9
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 469
    .line 470
    invoke-static {v12, v1, v15, v13}, LY/f;->b(LS/q;Lkotlin/jvm/functions/Function1;LG/p;I)V

    .line 471
    .line 472
    .line 473
    move-wide/from16 v5, v16

    .line 474
    .line 475
    move-object/from16 v1, v18

    .line 476
    .line 477
    move/from16 v7, v22

    .line 478
    .line 479
    :goto_a
    invoke-virtual/range {p7 .. p7}, LG/p;->t()LG/s0;

    .line 480
    .line 481
    .line 482
    move-result-object v9

    .line 483
    if-eqz v9, :cond_f

    .line 484
    .line 485
    new-instance v10, LD/e0;

    .line 486
    .line 487
    move-object v0, v10

    .line 488
    move-wide/from16 v2, p3

    .line 489
    .line 490
    move/from16 v4, p0

    .line 491
    .line 492
    move/from16 v8, p2

    .line 493
    .line 494
    invoke-direct/range {v0 .. v8}, LD/e0;-><init>(LS/q;JFJII)V

    .line 495
    .line 496
    .line 497
    iput-object v10, v9, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 498
    .line 499
    :cond_f
    return-void
.end method

.method public static final b(FIIJJLG/p;LS/q;)V
    .locals 21

    .line 1
    move/from16 v8, p2

    .line 2
    .line 3
    move-wide/from16 v2, p3

    .line 4
    .line 5
    move-wide/from16 v4, p5

    .line 6
    .line 7
    move-object/from16 v0, p7

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const v6, 0x21d4b971

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v6}, LG/p;->W(I)LG/p;

    .line 14
    .line 15
    .line 16
    and-int/lit8 v6, v8, 0x6

    .line 17
    .line 18
    if-nez v6, :cond_1

    .line 19
    .line 20
    invoke-virtual/range {p7 .. p8}, LG/p;->f(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v6, 0x2

    .line 29
    :goto_0
    or-int/2addr v6, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v6, v8

    .line 32
    :goto_1
    and-int/lit8 v7, v8, 0x30

    .line 33
    .line 34
    if-nez v7, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0, v2, v3}, LG/p;->e(J)Z

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    if-eqz v7, :cond_2

    .line 41
    .line 42
    const/16 v7, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v7, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v6, v7

    .line 48
    :cond_3
    and-int/lit16 v7, v8, 0x180

    .line 49
    .line 50
    if-nez v7, :cond_5

    .line 51
    .line 52
    invoke-virtual {v0, v4, v5}, LG/p;->e(J)Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_4

    .line 57
    .line 58
    const/16 v7, 0x100

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    const/16 v7, 0x80

    .line 62
    .line 63
    :goto_3
    or-int/2addr v6, v7

    .line 64
    :cond_5
    or-int/lit16 v6, v6, 0x6c00

    .line 65
    .line 66
    and-int/lit16 v7, v6, 0x2493

    .line 67
    .line 68
    const/16 v11, 0x2492

    .line 69
    .line 70
    if-ne v7, v11, :cond_7

    .line 71
    .line 72
    invoke-virtual/range {p7 .. p7}, LG/p;->B()Z

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-nez v7, :cond_6

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_6
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 80
    .line 81
    .line 82
    move/from16 v7, p0

    .line 83
    .line 84
    move/from16 v6, p1

    .line 85
    .line 86
    goto/16 :goto_d

    .line 87
    .line 88
    :cond_7
    :goto_4
    invoke-virtual/range {p7 .. p7}, LG/p;->R()V

    .line 89
    .line 90
    .line 91
    and-int/lit8 v7, v8, 0x1

    .line 92
    .line 93
    if-eqz v7, :cond_9

    .line 94
    .line 95
    invoke-virtual/range {p7 .. p7}, LG/p;->z()Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_8

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 103
    .line 104
    .line 105
    move/from16 v7, p0

    .line 106
    .line 107
    move/from16 v20, p1

    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_9
    :goto_5
    sget v7, LD/c0;->a:I

    .line 111
    .line 112
    sget v11, LD/c0;->c:F

    .line 113
    .line 114
    move/from16 v20, v7

    .line 115
    .line 116
    move v7, v11

    .line 117
    :goto_6
    invoke-virtual/range {p7 .. p7}, LG/p;->q()V

    .line 118
    .line 119
    .line 120
    invoke-static/range {p7 .. p7}, Lm/e;->j(LG/p;)Lm/G;

    .line 121
    .line 122
    .line 123
    move-result-object v11

    .line 124
    new-instance v12, Lm/K;

    .line 125
    .line 126
    new-instance v13, Lm/J;

    .line 127
    .line 128
    invoke-direct {v13}, Lm/J;-><init>()V

    .line 129
    .line 130
    .line 131
    const/16 v14, 0x708

    .line 132
    .line 133
    iput v14, v13, Lm/J;->a:I

    .line 134
    .line 135
    const/4 v15, 0x0

    .line 136
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    const/4 v10, 0x0

    .line 141
    invoke-virtual {v13, v9, v10}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    sget-object v10, LD/i0;->f:Lm/s;

    .line 146
    .line 147
    iput-object v10, v9, Lm/I;->b:Lm/w;

    .line 148
    .line 149
    const/high16 v9, 0x3f800000    # 1.0f

    .line 150
    .line 151
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    const/16 v1, 0x2ee

    .line 156
    .line 157
    invoke-virtual {v13, v10, v1}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 158
    .line 159
    .line 160
    invoke-direct {v12, v13}, Lm/K;-><init>(Lm/J;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v12}, Lm/e;->i(Lm/v;)Lm/C;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-static {v11, v9, v1, v0}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    new-instance v1, Lm/K;

    .line 172
    .line 173
    new-instance v10, Lm/J;

    .line 174
    .line 175
    invoke-direct {v10}, Lm/J;-><init>()V

    .line 176
    .line 177
    .line 178
    iput v14, v10, Lm/J;->a:I

    .line 179
    .line 180
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    const/16 v15, 0x14d

    .line 185
    .line 186
    invoke-virtual {v10, v13, v15}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    sget-object v15, LD/i0;->g:Lm/s;

    .line 191
    .line 192
    iput-object v15, v13, Lm/I;->b:Lm/w;

    .line 193
    .line 194
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 195
    .line 196
    .line 197
    move-result-object v13

    .line 198
    const/16 v15, 0x49f

    .line 199
    .line 200
    invoke-virtual {v10, v13, v15}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 201
    .line 202
    .line 203
    invoke-direct {v1, v10}, Lm/K;-><init>(Lm/J;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v1}, Lm/e;->i(Lm/v;)Lm/C;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-static {v11, v9, v1, v0}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 211
    .line 212
    .line 213
    move-result-object v15

    .line 214
    new-instance v1, Lm/K;

    .line 215
    .line 216
    new-instance v10, Lm/J;

    .line 217
    .line 218
    invoke-direct {v10}, Lm/J;-><init>()V

    .line 219
    .line 220
    .line 221
    iput v14, v10, Lm/J;->a:I

    .line 222
    .line 223
    const/4 v13, 0x0

    .line 224
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    const/16 v13, 0x3e8

    .line 229
    .line 230
    invoke-virtual {v10, v14, v13}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 231
    .line 232
    .line 233
    move-result-object v13

    .line 234
    sget-object v14, LD/i0;->h:Lm/s;

    .line 235
    .line 236
    iput-object v14, v13, Lm/I;->b:Lm/w;

    .line 237
    .line 238
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 239
    .line 240
    .line 241
    move-result-object v13

    .line 242
    const/16 v14, 0x61f

    .line 243
    .line 244
    invoke-virtual {v10, v13, v14}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 245
    .line 246
    .line 247
    invoke-direct {v1, v10}, Lm/K;-><init>(Lm/J;)V

    .line 248
    .line 249
    .line 250
    invoke-static {v1}, Lm/e;->i(Lm/v;)Lm/C;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-static {v11, v9, v1, v0}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    new-instance v10, Lm/K;

    .line 259
    .line 260
    new-instance v13, Lm/J;

    .line 261
    .line 262
    invoke-direct {v13}, Lm/J;-><init>()V

    .line 263
    .line 264
    .line 265
    const/16 v14, 0x708

    .line 266
    .line 267
    iput v14, v13, Lm/J;->a:I

    .line 268
    .line 269
    const/16 v19, 0x0

    .line 270
    .line 271
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 272
    .line 273
    .line 274
    move-result-object v14

    .line 275
    const/16 v9, 0x4f3

    .line 276
    .line 277
    invoke-virtual {v13, v14, v9}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    sget-object v14, LD/i0;->i:Lm/s;

    .line 282
    .line 283
    iput-object v14, v9, Lm/I;->b:Lm/w;

    .line 284
    .line 285
    const/high16 v9, 0x3f800000    # 1.0f

    .line 286
    .line 287
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 288
    .line 289
    .line 290
    move-result-object v14

    .line 291
    const/16 v9, 0x708

    .line 292
    .line 293
    invoke-virtual {v13, v14, v9}, Lm/J;->a(Ljava/lang/Float;I)Lm/I;

    .line 294
    .line 295
    .line 296
    invoke-direct {v10, v13}, Lm/K;-><init>(Lm/J;)V

    .line 297
    .line 298
    .line 299
    invoke-static {v10}, Lm/e;->i(Lm/v;)Lm/C;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    const/high16 v10, 0x3f800000    # 1.0f

    .line 304
    .line 305
    invoke-static {v11, v10, v9, v0}, Lm/e;->c(Lm/G;FLm/C;LG/p;)Lm/D;

    .line 306
    .line 307
    .line 308
    move-result-object v13

    .line 309
    sget-object v9, LD/i0;->b:LS/q;

    .line 310
    .line 311
    move-object/from16 v14, p8

    .line 312
    .line 313
    invoke-interface {v14, v9}, LS/q;->i(LS/q;)LS/q;

    .line 314
    .line 315
    .line 316
    move-result-object v9

    .line 317
    sget-object v10, Ln/Q;->g:Ln/Q;

    .line 318
    .line 319
    sget-object v11, Lx0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 320
    .line 321
    new-instance v11, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    .line 322
    .line 323
    const/4 v8, 0x1

    .line 324
    invoke-direct {v11, v10, v8}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 325
    .line 326
    .line 327
    invoke-interface {v9, v11}, LS/q;->i(LS/q;)LS/q;

    .line 328
    .line 329
    .line 330
    move-result-object v9

    .line 331
    sget v10, LD/i0;->c:F

    .line 332
    .line 333
    sget v11, LD/i0;->d:F

    .line 334
    .line 335
    invoke-static {v9, v10, v11}, Landroidx/compose/foundation/layout/b;->p(LS/q;FF)LS/q;

    .line 336
    .line 337
    .line 338
    move-result-object v11

    .line 339
    and-int/lit16 v9, v6, 0x1c00

    .line 340
    .line 341
    const/16 v10, 0x800

    .line 342
    .line 343
    if-ne v9, v10, :cond_a

    .line 344
    .line 345
    move v9, v8

    .line 346
    goto :goto_7

    .line 347
    :cond_a
    const/4 v9, 0x0

    .line 348
    :goto_7
    const v10, 0xe000

    .line 349
    .line 350
    .line 351
    and-int/2addr v10, v6

    .line 352
    const/16 v8, 0x4000

    .line 353
    .line 354
    if-ne v10, v8, :cond_b

    .line 355
    .line 356
    const/4 v8, 0x1

    .line 357
    goto :goto_8

    .line 358
    :cond_b
    const/4 v8, 0x0

    .line 359
    :goto_8
    or-int/2addr v8, v9

    .line 360
    invoke-virtual {v0, v12}, LG/p;->f(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v9

    .line 364
    or-int/2addr v8, v9

    .line 365
    and-int/lit16 v9, v6, 0x380

    .line 366
    .line 367
    xor-int/lit16 v9, v9, 0x180

    .line 368
    .line 369
    const/16 v10, 0x100

    .line 370
    .line 371
    if-le v9, v10, :cond_c

    .line 372
    .line 373
    invoke-virtual {v0, v4, v5}, LG/p;->e(J)Z

    .line 374
    .line 375
    .line 376
    move-result v9

    .line 377
    if-nez v9, :cond_d

    .line 378
    .line 379
    :cond_c
    and-int/lit16 v9, v6, 0x180

    .line 380
    .line 381
    if-ne v9, v10, :cond_e

    .line 382
    .line 383
    :cond_d
    const/4 v9, 0x1

    .line 384
    goto :goto_9

    .line 385
    :cond_e
    const/4 v9, 0x0

    .line 386
    :goto_9
    or-int/2addr v8, v9

    .line 387
    invoke-virtual {v0, v15}, LG/p;->f(Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v9

    .line 391
    or-int/2addr v8, v9

    .line 392
    and-int/lit8 v9, v6, 0x70

    .line 393
    .line 394
    xor-int/lit8 v9, v9, 0x30

    .line 395
    .line 396
    const/16 v10, 0x20

    .line 397
    .line 398
    if-le v9, v10, :cond_f

    .line 399
    .line 400
    invoke-virtual {v0, v2, v3}, LG/p;->e(J)Z

    .line 401
    .line 402
    .line 403
    move-result v9

    .line 404
    if-nez v9, :cond_10

    .line 405
    .line 406
    :cond_f
    and-int/lit8 v6, v6, 0x30

    .line 407
    .line 408
    if-ne v6, v10, :cond_11

    .line 409
    .line 410
    :cond_10
    const/16 v18, 0x1

    .line 411
    .line 412
    goto :goto_a

    .line 413
    :cond_11
    const/16 v18, 0x0

    .line 414
    .line 415
    :goto_a
    or-int v6, v8, v18

    .line 416
    .line 417
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v8

    .line 421
    or-int/2addr v6, v8

    .line 422
    invoke-virtual {v0, v13}, LG/p;->f(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v8

    .line 426
    or-int/2addr v6, v8

    .line 427
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v8

    .line 431
    if-nez v6, :cond_13

    .line 432
    .line 433
    sget-object v6, LG/l;->a:LG/W;

    .line 434
    .line 435
    if-ne v8, v6, :cond_12

    .line 436
    .line 437
    goto :goto_b

    .line 438
    :cond_12
    move-object v2, v11

    .line 439
    const/4 v6, 0x0

    .line 440
    goto :goto_c

    .line 441
    :cond_13
    :goto_b
    new-instance v8, LD/h0;

    .line 442
    .line 443
    move-object v9, v8

    .line 444
    const/4 v6, 0x0

    .line 445
    move/from16 v10, v20

    .line 446
    .line 447
    move-object v2, v11

    .line 448
    move v11, v7

    .line 449
    move-object v3, v13

    .line 450
    move-wide/from16 v13, p5

    .line 451
    .line 452
    move-wide/from16 v16, p3

    .line 453
    .line 454
    move-object/from16 v18, v1

    .line 455
    .line 456
    move-object/from16 v19, v3

    .line 457
    .line 458
    invoke-direct/range {v9 .. v19}, LD/h0;-><init>(IFLm/D;JLm/D;JLm/D;Lm/D;)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {v0, v8}, LG/p;->e0(Ljava/lang/Object;)V

    .line 462
    .line 463
    .line 464
    :goto_c
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 465
    .line 466
    invoke-static {v2, v8, v0, v6}, LY/f;->b(LS/q;Lkotlin/jvm/functions/Function1;LG/p;I)V

    .line 467
    .line 468
    .line 469
    move/from16 v6, v20

    .line 470
    .line 471
    :goto_d
    invoke-virtual/range {p7 .. p7}, LG/p;->t()LG/s0;

    .line 472
    .line 473
    .line 474
    move-result-object v9

    .line 475
    if-eqz v9, :cond_14

    .line 476
    .line 477
    new-instance v10, LD/e0;

    .line 478
    .line 479
    move-object v0, v10

    .line 480
    move-object/from16 v1, p8

    .line 481
    .line 482
    move-wide/from16 v2, p3

    .line 483
    .line 484
    move-wide/from16 v4, p5

    .line 485
    .line 486
    move/from16 v8, p2

    .line 487
    .line 488
    invoke-direct/range {v0 .. v8}, LD/e0;-><init>(LS/q;JJIFI)V

    .line 489
    .line 490
    .line 491
    iput-object v10, v9, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 492
    .line 493
    :cond_14
    return-void
.end method

.method public static final c(Lb0/d;FFJFI)V
    .locals 18

    .line 1
    invoke-interface/range {p0 .. p0}, Lb0/d;->g()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, LY/i;->d(J)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-interface/range {p0 .. p0}, Lb0/d;->g()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v1, v2}, LY/i;->b(J)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x2

    .line 18
    int-to-float v2, v2

    .line 19
    div-float v3, v1, v2

    .line 20
    .line 21
    invoke-interface/range {p0 .. p0}, Lb0/d;->getLayoutDirection()LL0/k;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    sget-object v5, LL0/k;->d:LL0/k;

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    if-ne v4, v5, :cond_0

    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v4, v6

    .line 33
    :goto_0
    const/high16 v5, 0x3f800000    # 1.0f

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    move/from16 v7, p1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    sub-float v7, v5, p2

    .line 41
    .line 42
    :goto_1
    mul-float/2addr v7, v0

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    move/from16 v5, p2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    sub-float v5, v5, p1

    .line 49
    .line 50
    :goto_2
    mul-float/2addr v5, v0

    .line 51
    move/from16 v4, p6

    .line 52
    .line 53
    invoke-static {v4, v6}, LZ/J;->p(II)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-nez v6, :cond_4

    .line 58
    .line 59
    cmpl-float v1, v1, v0

    .line 60
    .line 61
    if-lez v1, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    div-float v1, p5, v2

    .line 65
    .line 66
    sub-float/2addr v0, v1

    .line 67
    new-instance v2, LI1/a;

    .line 68
    .line 69
    invoke-direct {v2, v1, v0}, LI1/a;-><init>(FF)V

    .line 70
    .line 71
    .line 72
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0, v2}, La/a;->w(Ljava/lang/Float;LI1/a;)Ljava/lang/Comparable;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Ljava/lang/Number;

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {v1, v2}, La/a;->w(Ljava/lang/Float;LI1/a;)Ljava/lang/Comparable;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Ljava/lang/Number;

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    sub-float v2, p2, p1

    .line 101
    .line 102
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    const/4 v5, 0x0

    .line 107
    cmpl-float v2, v2, v5

    .line 108
    .line 109
    if-lez v2, :cond_5

    .line 110
    .line 111
    invoke-static {v0, v3}, LY/d;->z(FF)J

    .line 112
    .line 113
    .line 114
    move-result-wide v11

    .line 115
    invoke-static {v1, v3}, LY/d;->z(FF)J

    .line 116
    .line 117
    .line 118
    move-result-wide v13

    .line 119
    const/16 v17, 0x1e0

    .line 120
    .line 121
    move-object/from16 v8, p0

    .line 122
    .line 123
    move-wide/from16 v9, p3

    .line 124
    .line 125
    move/from16 v15, p5

    .line 126
    .line 127
    move/from16 v16, p6

    .line 128
    .line 129
    invoke-static/range {v8 .. v17}, Lb0/d;->b0(Lb0/d;JJJFII)V

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_4
    :goto_3
    invoke-static {v7, v3}, LY/d;->z(FF)J

    .line 134
    .line 135
    .line 136
    move-result-wide v11

    .line 137
    invoke-static {v5, v3}, LY/d;->z(FF)J

    .line 138
    .line 139
    .line 140
    move-result-wide v13

    .line 141
    const/16 v16, 0x0

    .line 142
    .line 143
    const/16 v17, 0x1f0

    .line 144
    .line 145
    move-object/from16 v8, p0

    .line 146
    .line 147
    move-wide/from16 v9, p3

    .line 148
    .line 149
    move/from16 v15, p5

    .line 150
    .line 151
    invoke-static/range {v8 .. v17}, Lb0/d;->b0(Lb0/d;JJJFII)V

    .line 152
    .line 153
    .line 154
    :cond_5
    :goto_4
    return-void
.end method

.method public static final d(Lb0/d;FFJLb0/g;)V
    .locals 14

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    move-object/from16 v11, p5

    .line 4
    .line 5
    iget v1, v11, Lb0/g;->b:F

    .line 6
    .line 7
    div-float/2addr v1, v0

    .line 8
    invoke-interface {p0}, Lb0/d;->g()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    invoke-static {v2, v3}, LY/i;->d(J)F

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    mul-float/2addr v0, v1

    .line 17
    sub-float/2addr v2, v0

    .line 18
    invoke-static {v1, v1}, LY/d;->z(FF)J

    .line 19
    .line 20
    .line 21
    move-result-wide v6

    .line 22
    invoke-static {v2, v2}, LY/d;->E(FF)J

    .line 23
    .line 24
    .line 25
    move-result-wide v8

    .line 26
    const/high16 v10, 0x3f800000    # 1.0f

    .line 27
    .line 28
    const/4 v12, 0x0

    .line 29
    const/4 v13, 0x3

    .line 30
    move-object v1, p0

    .line 31
    move-wide/from16 v2, p3

    .line 32
    .line 33
    move v4, p1

    .line 34
    move/from16 v5, p2

    .line 35
    .line 36
    move-object/from16 v11, p5

    .line 37
    .line 38
    invoke-interface/range {v1 .. v13}, Lb0/d;->T(JFFJJFLb0/c;LZ/l;I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
