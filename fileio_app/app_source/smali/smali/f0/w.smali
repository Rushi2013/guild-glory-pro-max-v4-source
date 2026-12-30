.class public final Lf0/w;
.super Lf0/u;
.source "SourceFile"


# instance fields
.field public final b:Lf0/b;

.field public c:Ljava/lang/String;

.field public d:Z

.field public final e:Lf0/a;

.field public f:LD1/j;

.field public final g:LG/j0;

.field public h:LZ/l;

.field public final i:LG/j0;

.field public j:J

.field public k:F

.field public l:F

.field public final m:Lf0/v;


# direct methods
.method public constructor <init>(Lf0/b;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf0/w;->b:Lf0/b;

    .line 5
    .line 6
    new-instance v0, Lf0/v;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lf0/v;-><init>(Lf0/w;I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p1, Lf0/b;->i:LD1/j;

    .line 13
    .line 14
    const-string p1, ""

    .line 15
    .line 16
    iput-object p1, p0, Lf0/w;->c:Ljava/lang/String;

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lf0/w;->d:Z

    .line 20
    .line 21
    new-instance p1, Lf0/a;

    .line 22
    .line 23
    invoke-direct {p1}, Lf0/a;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lf0/w;->e:Lf0/a;

    .line 27
    .line 28
    sget-object p1, Lf0/f;->g:Lf0/f;

    .line 29
    .line 30
    iput-object p1, p0, Lf0/w;->f:LD1/j;

    .line 31
    .line 32
    sget-object p1, LG/W;->i:LG/W;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {v0, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lf0/w;->g:LG/j0;

    .line 40
    .line 41
    new-instance v0, LY/i;

    .line 42
    .line 43
    const-wide/16 v1, 0x0

    .line 44
    .line 45
    invoke-direct {v0, v1, v2}, LY/i;-><init>(J)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lf0/w;->i:LG/j0;

    .line 53
    .line 54
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    iput-wide v0, p0, Lf0/w;->j:J

    .line 60
    .line 61
    const/high16 p1, 0x3f800000    # 1.0f

    .line 62
    .line 63
    iput p1, p0, Lf0/w;->k:F

    .line 64
    .line 65
    iput p1, p0, Lf0/w;->l:F

    .line 66
    .line 67
    new-instance p1, Lf0/v;

    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    invoke-direct {p1, p0, v0}, Lf0/v;-><init>(Lf0/w;I)V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lf0/w;->m:Lf0/v;

    .line 74
    .line 75
    return-void
.end method


# virtual methods
.method public final a(Lb0/d;)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lf0/w;->e(Lb0/d;FLZ/l;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e(Lb0/d;FLZ/l;)V
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, v0, Lf0/w;->b:Lf0/b;

    .line 10
    .line 11
    iget-boolean v7, v6, Lf0/b;->d:Z

    .line 12
    .line 13
    const/4 v8, 0x5

    .line 14
    iget-object v9, v0, Lf0/w;->g:LG/j0;

    .line 15
    .line 16
    if-eqz v7, :cond_4

    .line 17
    .line 18
    iget-wide v10, v6, Lf0/b;->e:J

    .line 19
    .line 20
    const-wide/16 v12, 0x10

    .line 21
    .line 22
    cmp-long v7, v10, v12

    .line 23
    .line 24
    if-eqz v7, :cond_4

    .line 25
    .line 26
    invoke-virtual {v9}, LG/j0;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    check-cast v7, LZ/l;

    .line 31
    .line 32
    sget v10, Lf0/y;->a:I

    .line 33
    .line 34
    if-eqz v7, :cond_0

    .line 35
    .line 36
    iget v7, v7, LZ/l;->c:I

    .line 37
    .line 38
    invoke-static {v7, v8}, LZ/J;->m(II)Z

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    if-nez v10, :cond_1

    .line 43
    .line 44
    invoke-static {v7, v3}, LZ/J;->m(II)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_4

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    if-nez v7, :cond_4

    .line 52
    .line 53
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 54
    .line 55
    iget v7, v1, LZ/l;->c:I

    .line 56
    .line 57
    invoke-static {v7, v8}, LZ/J;->m(II)Z

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    if-nez v10, :cond_3

    .line 62
    .line 63
    invoke-static {v7, v3}, LZ/J;->m(II)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_4

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    if-nez v1, :cond_4

    .line 71
    .line 72
    :cond_3
    :goto_1
    move v7, v5

    .line 73
    goto :goto_2

    .line 74
    :cond_4
    const/4 v7, 0x0

    .line 75
    :goto_2
    iget-boolean v10, v0, Lf0/w;->d:Z

    .line 76
    .line 77
    iget-object v12, v0, Lf0/w;->e:Lf0/a;

    .line 78
    .line 79
    if-nez v10, :cond_b

    .line 80
    .line 81
    iget-wide v13, v0, Lf0/w;->j:J

    .line 82
    .line 83
    invoke-interface/range {p1 .. p1}, Lb0/d;->g()J

    .line 84
    .line 85
    .line 86
    move-result-wide v3

    .line 87
    invoke-static {v13, v14, v3, v4}, LY/i;->a(JJ)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_b

    .line 92
    .line 93
    iget-object v3, v12, Lf0/a;->a:LA/Z;

    .line 94
    .line 95
    if-eqz v3, :cond_9

    .line 96
    .line 97
    iget-object v3, v3, LA/Z;->e:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v3, Landroid/graphics/Bitmap;

    .line 100
    .line 101
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    sget-object v4, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    .line 106
    .line 107
    if-ne v3, v4, :cond_5

    .line 108
    .line 109
    move v3, v5

    .line 110
    goto :goto_4

    .line 111
    :cond_5
    sget-object v4, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 112
    .line 113
    if-ne v3, v4, :cond_6

    .line 114
    .line 115
    const/4 v3, 0x2

    .line 116
    goto :goto_4

    .line 117
    :cond_6
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_4444:Landroid/graphics/Bitmap$Config;

    .line 118
    .line 119
    if-ne v3, v4, :cond_7

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_7
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 123
    .line 124
    const/16 v13, 0x1a

    .line 125
    .line 126
    if-lt v4, v13, :cond_8

    .line 127
    .line 128
    invoke-static {}, LA0/h;->a()Landroid/graphics/Bitmap$Config;

    .line 129
    .line 130
    .line 131
    move-result-object v14

    .line 132
    if-ne v3, v14, :cond_8

    .line 133
    .line 134
    const/4 v3, 0x3

    .line 135
    goto :goto_4

    .line 136
    :cond_8
    if-lt v4, v13, :cond_9

    .line 137
    .line 138
    invoke-static {}, LA0/h;->w()Landroid/graphics/Bitmap$Config;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    if-ne v3, v4, :cond_9

    .line 143
    .line 144
    const/4 v3, 0x4

    .line 145
    goto :goto_4

    .line 146
    :cond_9
    :goto_3
    const/4 v3, 0x0

    .line 147
    :goto_4
    invoke-static {v7, v3}, LZ/J;->o(II)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-nez v3, :cond_a

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_a
    move-object v10, v12

    .line 155
    goto/16 :goto_9

    .line 156
    .line 157
    :cond_b
    :goto_5
    invoke-static {v7, v5}, LZ/J;->o(II)Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-eqz v3, :cond_d

    .line 162
    .line 163
    iget-wide v3, v6, Lf0/b;->e:J

    .line 164
    .line 165
    new-instance v5, LZ/l;

    .line 166
    .line 167
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 168
    .line 169
    const/16 v10, 0x1d

    .line 170
    .line 171
    if-lt v6, v10, :cond_c

    .line 172
    .line 173
    sget-object v6, LZ/m;->a:LZ/m;

    .line 174
    .line 175
    invoke-virtual {v6, v3, v4, v8}, LZ/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    goto :goto_6

    .line 180
    :cond_c
    new-instance v6, Landroid/graphics/PorterDuffColorFilter;

    .line 181
    .line 182
    invoke-static {v3, v4}, LZ/J;->B(J)I

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    invoke-static {v8}, LZ/J;->E(I)Landroid/graphics/PorterDuff$Mode;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    invoke-direct {v6, v10, v13}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 191
    .line 192
    .line 193
    :goto_6
    invoke-direct {v5, v3, v4, v8, v6}, LZ/l;-><init>(JILandroid/graphics/ColorFilter;)V

    .line 194
    .line 195
    .line 196
    goto :goto_7

    .line 197
    :cond_d
    const/4 v5, 0x0

    .line 198
    :goto_7
    iput-object v5, v0, Lf0/w;->h:LZ/l;

    .line 199
    .line 200
    invoke-interface/range {p1 .. p1}, Lb0/d;->g()J

    .line 201
    .line 202
    .line 203
    move-result-wide v3

    .line 204
    invoke-static {v3, v4}, LY/i;->d(J)F

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    iget-object v4, v0, Lf0/w;->i:LG/j0;

    .line 209
    .line 210
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    check-cast v5, LY/i;

    .line 215
    .line 216
    iget-wide v5, v5, LY/i;->a:J

    .line 217
    .line 218
    invoke-static {v5, v6}, LY/i;->d(J)F

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    div-float/2addr v3, v5

    .line 223
    iput v3, v0, Lf0/w;->k:F

    .line 224
    .line 225
    invoke-interface/range {p1 .. p1}, Lb0/d;->g()J

    .line 226
    .line 227
    .line 228
    move-result-wide v5

    .line 229
    invoke-static {v5, v6}, LY/i;->b(J)F

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    check-cast v4, LY/i;

    .line 238
    .line 239
    iget-wide v4, v4, LY/i;->a:J

    .line 240
    .line 241
    invoke-static {v4, v5}, LY/i;->b(J)F

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    div-float/2addr v3, v4

    .line 246
    iput v3, v0, Lf0/w;->l:F

    .line 247
    .line 248
    invoke-interface/range {p1 .. p1}, Lb0/d;->g()J

    .line 249
    .line 250
    .line 251
    move-result-wide v3

    .line 252
    invoke-static {v3, v4}, LY/i;->d(J)F

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    float-to-double v3, v3

    .line 257
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 258
    .line 259
    .line 260
    move-result-wide v3

    .line 261
    double-to-float v3, v3

    .line 262
    float-to-int v3, v3

    .line 263
    invoke-interface/range {p1 .. p1}, Lb0/d;->g()J

    .line 264
    .line 265
    .line 266
    move-result-wide v4

    .line 267
    invoke-static {v4, v5}, LY/i;->b(J)F

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    float-to-double v4, v4

    .line 272
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 273
    .line 274
    .line 275
    move-result-wide v4

    .line 276
    double-to-float v4, v4

    .line 277
    float-to-int v4, v4

    .line 278
    invoke-static {v3, v4}, Li0/c;->c(II)J

    .line 279
    .line 280
    .line 281
    move-result-wide v3

    .line 282
    invoke-interface/range {p1 .. p1}, Lb0/d;->getLayoutDirection()LL0/k;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    iget-object v6, v12, Lf0/a;->a:LA/Z;

    .line 287
    .line 288
    iget-object v8, v12, Lf0/a;->b:LZ/c;

    .line 289
    .line 290
    const-wide v13, 0xffffffffL

    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    if-eqz v6, :cond_f

    .line 296
    .line 297
    if-eqz v8, :cond_f

    .line 298
    .line 299
    move-object v15, v12

    .line 300
    shr-long v11, v3, v2

    .line 301
    .line 302
    long-to-int v11, v11

    .line 303
    iget-object v12, v6, LA/Z;->e:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v12, Landroid/graphics/Bitmap;

    .line 306
    .line 307
    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getWidth()I

    .line 308
    .line 309
    .line 310
    move-result v10

    .line 311
    if-gt v11, v10, :cond_e

    .line 312
    .line 313
    and-long v10, v3, v13

    .line 314
    .line 315
    long-to-int v10, v10

    .line 316
    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getHeight()I

    .line 317
    .line 318
    .line 319
    move-result v11

    .line 320
    if-gt v10, v11, :cond_e

    .line 321
    .line 322
    move-object v10, v15

    .line 323
    iget v11, v10, Lf0/a;->d:I

    .line 324
    .line 325
    invoke-static {v11, v7}, LZ/J;->o(II)Z

    .line 326
    .line 327
    .line 328
    move-result v11

    .line 329
    if-nez v11, :cond_10

    .line 330
    .line 331
    goto :goto_8

    .line 332
    :cond_e
    move-object v10, v15

    .line 333
    goto :goto_8

    .line 334
    :cond_f
    move-object v10, v12

    .line 335
    :goto_8
    shr-long v11, v3, v2

    .line 336
    .line 337
    long-to-int v6, v11

    .line 338
    and-long v11, v3, v13

    .line 339
    .line 340
    long-to-int v8, v11

    .line 341
    invoke-static {v6, v8, v7}, LZ/J;->f(III)LA/Z;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    invoke-static {v6}, LZ/J;->a(LA/Z;)LZ/c;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    iput-object v6, v10, Lf0/a;->a:LA/Z;

    .line 350
    .line 351
    iput-object v8, v10, Lf0/a;->b:LZ/c;

    .line 352
    .line 353
    iput v7, v10, Lf0/a;->d:I

    .line 354
    .line 355
    :cond_10
    iput-wide v3, v10, Lf0/a;->c:J

    .line 356
    .line 357
    invoke-static {v3, v4}, Li0/c;->I(J)J

    .line 358
    .line 359
    .line 360
    move-result-wide v3

    .line 361
    iget-object v7, v10, Lf0/a;->e:Lb0/b;

    .line 362
    .line 363
    iget-object v11, v7, Lb0/b;->d:Lb0/a;

    .line 364
    .line 365
    iget-object v12, v11, Lb0/a;->a:LL0/b;

    .line 366
    .line 367
    iget-object v13, v11, Lb0/a;->b:LL0/k;

    .line 368
    .line 369
    iget-object v14, v11, Lb0/a;->c:LZ/p;

    .line 370
    .line 371
    move-wide/from16 v16, v3

    .line 372
    .line 373
    iget-wide v2, v11, Lb0/a;->d:J

    .line 374
    .line 375
    move-object/from16 v4, p1

    .line 376
    .line 377
    iput-object v4, v11, Lb0/a;->a:LL0/b;

    .line 378
    .line 379
    iput-object v5, v11, Lb0/a;->b:LL0/k;

    .line 380
    .line 381
    iput-object v8, v11, Lb0/a;->c:LZ/p;

    .line 382
    .line 383
    move-wide/from16 v4, v16

    .line 384
    .line 385
    iput-wide v4, v11, Lb0/a;->d:J

    .line 386
    .line 387
    invoke-virtual {v8}, LZ/c;->h()V

    .line 388
    .line 389
    .line 390
    sget-wide v17, LZ/t;->b:J

    .line 391
    .line 392
    const/16 v21, 0x3e

    .line 393
    .line 394
    const-wide/16 v19, 0x0

    .line 395
    .line 396
    move-object/from16 v16, v7

    .line 397
    .line 398
    invoke-static/range {v16 .. v21}, Lb0/d;->K(Lb0/d;JJI)V

    .line 399
    .line 400
    .line 401
    iget-object v4, v0, Lf0/w;->m:Lf0/v;

    .line 402
    .line 403
    invoke-virtual {v4, v7}, Lf0/v;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v8}, LZ/c;->b()V

    .line 407
    .line 408
    .line 409
    iget-object v4, v7, Lb0/b;->d:Lb0/a;

    .line 410
    .line 411
    iput-object v12, v4, Lb0/a;->a:LL0/b;

    .line 412
    .line 413
    iput-object v13, v4, Lb0/a;->b:LL0/k;

    .line 414
    .line 415
    iput-object v14, v4, Lb0/a;->c:LZ/p;

    .line 416
    .line 417
    iput-wide v2, v4, Lb0/a;->d:J

    .line 418
    .line 419
    iget-object v2, v6, LA/Z;->e:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast v2, Landroid/graphics/Bitmap;

    .line 422
    .line 423
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->prepareToDraw()V

    .line 424
    .line 425
    .line 426
    const/4 v2, 0x0

    .line 427
    iput-boolean v2, v0, Lf0/w;->d:Z

    .line 428
    .line 429
    invoke-interface/range {p1 .. p1}, Lb0/d;->g()J

    .line 430
    .line 431
    .line 432
    move-result-wide v2

    .line 433
    iput-wide v2, v0, Lf0/w;->j:J

    .line 434
    .line 435
    :goto_9
    if-eqz v1, :cond_11

    .line 436
    .line 437
    :goto_a
    move-object/from16 v30, v1

    .line 438
    .line 439
    goto :goto_b

    .line 440
    :cond_11
    invoke-virtual {v9}, LG/j0;->getValue()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    check-cast v1, LZ/l;

    .line 445
    .line 446
    if-eqz v1, :cond_12

    .line 447
    .line 448
    invoke-virtual {v9}, LG/j0;->getValue()Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    check-cast v1, LZ/l;

    .line 453
    .line 454
    goto :goto_a

    .line 455
    :cond_12
    iget-object v1, v0, Lf0/w;->h:LZ/l;

    .line 456
    .line 457
    goto :goto_a

    .line 458
    :goto_b
    iget-object v1, v10, Lf0/a;->a:LA/Z;

    .line 459
    .line 460
    if-eqz v1, :cond_14

    .line 461
    .line 462
    iget-wide v2, v10, Lf0/a;->c:J

    .line 463
    .line 464
    const/16 v4, 0x35a

    .line 465
    .line 466
    const/16 v5, 0x20

    .line 467
    .line 468
    and-int/2addr v4, v5

    .line 469
    if-eqz v4, :cond_13

    .line 470
    .line 471
    const/high16 v4, 0x3f800000    # 1.0f

    .line 472
    .line 473
    move/from16 v28, v4

    .line 474
    .line 475
    goto :goto_c

    .line 476
    :cond_13
    move/from16 v28, p2

    .line 477
    .line 478
    :goto_c
    sget-object v29, Lb0/f;->b:Lb0/f;

    .line 479
    .line 480
    const/16 v32, 0x1

    .line 481
    .line 482
    const-wide/16 v20, 0x0

    .line 483
    .line 484
    const-wide/16 v24, 0x0

    .line 485
    .line 486
    const/16 v31, 0x3

    .line 487
    .line 488
    move-object/from16 v18, p1

    .line 489
    .line 490
    move-object/from16 v19, v1

    .line 491
    .line 492
    move-wide/from16 v22, v2

    .line 493
    .line 494
    move-wide/from16 v26, v2

    .line 495
    .line 496
    invoke-interface/range {v18 .. v32}, Lb0/d;->j0(LA/Z;JJJJFLb0/c;LZ/l;II)V

    .line 497
    .line 498
    .line 499
    return-void

    .line 500
    :cond_14
    const-string v1, "drawCachedImage must be invoked first before attempting to draw the result into another destination"

    .line 501
    .line 502
    invoke-static {v1}, LY/h;->I(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    const/4 v1, 0x0

    .line 506
    throw v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Params: \tname: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lf0/w;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "\n\tviewportWidth: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lf0/w;->i:LG/j0;

    .line 19
    .line 20
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LY/i;

    .line 25
    .line 26
    iget-wide v2, v2, LY/i;->a:J

    .line 27
    .line 28
    invoke-static {v2, v3}, LY/i;->d(J)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "\n\tviewportHeight: "

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LY/i;

    .line 45
    .line 46
    iget-wide v1, v1, LY/i;->a:J

    .line 47
    .line 48
    invoke-static {v1, v2}, LY/i;->b(J)F

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v1, "\n"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v1, "StringBuilder().apply(builderAction).toString()"

    .line 65
    .line 66
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-object v0
.end method
