.class public final Lw0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ScrollCaptureCallback;


# instance fields
.field public final a:Lx0/m;

.field public final b:LL0/i;

.field public final c:Lw0/k;

.field public final d:LR1/d;

.field public final e:LA0/q;


# direct methods
.method public constructor <init>(Lx0/m;LL0/i;LR1/d;Lw0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/f;->a:Lx0/m;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/f;->b:LL0/i;

    .line 7
    .line 8
    iput-object p4, p0, Lw0/f;->c:Lw0/k;

    .line 9
    .line 10
    sget-object p1, Lw0/h;->d:Lw0/h;

    .line 11
    .line 12
    new-instance p4, LR1/d;

    .line 13
    .line 14
    iget-object p3, p3, LR1/d;->d:Lv1/i;

    .line 15
    .line 16
    invoke-interface {p3, p1}, Lv1/i;->o(Lv1/i;)Lv1/i;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p4, p1}, LR1/d;-><init>(Lv1/i;)V

    .line 21
    .line 22
    .line 23
    iput-object p4, p0, Lw0/f;->d:LR1/d;

    .line 24
    .line 25
    new-instance p1, LA0/q;

    .line 26
    .line 27
    invoke-virtual {p2}, LL0/i;->a()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    new-instance p3, Lw0/e;

    .line 32
    .line 33
    const/4 p4, 0x0

    .line 34
    invoke-direct {p3, p0, p4}, Lw0/e;-><init>(Lw0/f;Lv1/d;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p1, p2, p3}, LA0/q;-><init>(ILw0/e;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lw0/f;->e:LA0/q;

    .line 41
    .line 42
    return-void
.end method

.method public static final a(Lw0/f;Landroid/view/ScrollCaptureSession;LL0/i;Lx1/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p3, Lw0/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p3

    .line 9
    check-cast v0, Lw0/c;

    .line 10
    .line 11
    iget v1, v0, Lw0/c;->n:I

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
    iput v1, v0, Lw0/c;->n:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lw0/c;

    .line 24
    .line 25
    invoke-direct {v0, p0, p3}, Lw0/c;-><init>(Lw0/f;Lx1/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p3, v0, Lw0/c;->l:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 31
    .line 32
    iget v2, v0, Lw0/c;->n:I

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
    iget p0, v0, Lw0/c;->k:I

    .line 43
    .line 44
    iget p1, v0, Lw0/c;->j:I

    .line 45
    .line 46
    iget-object p2, v0, Lw0/c;->i:LL0/i;

    .line 47
    .line 48
    iget-object v1, v0, Lw0/c;->h:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-static {v1}, LA0/n;->c(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iget-object v0, v0, Lw0/c;->g:Lw0/f;

    .line 55
    .line 56
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    iget p0, v0, Lw0/c;->k:I

    .line 70
    .line 71
    iget p1, v0, Lw0/c;->j:I

    .line 72
    .line 73
    iget-object p2, v0, Lw0/c;->i:LL0/i;

    .line 74
    .line 75
    iget-object v2, v0, Lw0/c;->h:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {v2}, LA0/n;->c(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-object v4, v0, Lw0/c;->g:Lw0/f;

    .line 82
    .line 83
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move v5, p0

    .line 87
    move p3, p1

    .line 88
    move-object p1, v2

    .line 89
    move-object p0, v4

    .line 90
    goto :goto_4

    .line 91
    :cond_3
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget p3, p2, LL0/i;->b:I

    .line 95
    .line 96
    iget-object v2, p0, Lw0/f;->e:LA0/q;

    .line 97
    .line 98
    iput-object p0, v0, Lw0/c;->g:Lw0/f;

    .line 99
    .line 100
    iput-object p1, v0, Lw0/c;->h:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object p2, v0, Lw0/c;->i:LL0/i;

    .line 103
    .line 104
    iput p3, v0, Lw0/c;->j:I

    .line 105
    .line 106
    iget v5, p2, LL0/i;->d:I

    .line 107
    .line 108
    iput v5, v0, Lw0/c;->k:I

    .line 109
    .line 110
    iput v4, v0, Lw0/c;->n:I

    .line 111
    .line 112
    if-gt p3, v5, :cond_d

    .line 113
    .line 114
    sub-int v4, v5, p3

    .line 115
    .line 116
    iget v6, v2, LA0/q;->a:I

    .line 117
    .line 118
    if-gt v4, v6, :cond_c

    .line 119
    .line 120
    int-to-float v4, p3

    .line 121
    iget v7, v2, LA0/q;->b:F

    .line 122
    .line 123
    cmpl-float v8, v4, v7

    .line 124
    .line 125
    sget-object v9, Lr1/m;->a:Lr1/m;

    .line 126
    .line 127
    if-ltz v8, :cond_4

    .line 128
    .line 129
    int-to-float v8, v5

    .line 130
    int-to-float v10, v6

    .line 131
    add-float/2addr v10, v7

    .line 132
    cmpg-float v8, v8, v10

    .line 133
    .line 134
    if-gtz v8, :cond_4

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_4
    cmpg-float v4, v4, v7

    .line 138
    .line 139
    if-gez v4, :cond_5

    .line 140
    .line 141
    move v4, p3

    .line 142
    goto :goto_1

    .line 143
    :cond_5
    sub-int v4, v5, v6

    .line 144
    .line 145
    :goto_1
    int-to-float v4, v4

    .line 146
    sub-float/2addr v4, v7

    .line 147
    invoke-virtual {v2, v4, v0}, LA0/q;->b(FLx1/c;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-ne v2, v1, :cond_6

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_6
    move-object v2, v9

    .line 155
    :goto_2
    if-ne v2, v1, :cond_7

    .line 156
    .line 157
    move-object v9, v2

    .line 158
    :cond_7
    :goto_3
    if-ne v9, v1, :cond_8

    .line 159
    .line 160
    goto/16 :goto_6

    .line 161
    .line 162
    :cond_8
    :goto_4
    sget-object v2, Lw0/d;->f:Lw0/d;

    .line 163
    .line 164
    iput-object p0, v0, Lw0/c;->g:Lw0/f;

    .line 165
    .line 166
    iput-object p1, v0, Lw0/c;->h:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object p2, v0, Lw0/c;->i:LL0/i;

    .line 169
    .line 170
    iput p3, v0, Lw0/c;->j:I

    .line 171
    .line 172
    iput v5, v0, Lw0/c;->k:I

    .line 173
    .line 174
    iput v3, v0, Lw0/c;->n:I

    .line 175
    .line 176
    iget-object v3, v0, Lx1/c;->e:Lv1/i;

    .line 177
    .line 178
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v3}, LG/d;->E(Lv1/i;)LG/X;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-interface {v3, v2, v0}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    if-ne v0, v1, :cond_9

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_9
    move-object v0, p0

    .line 193
    move-object v1, p1

    .line 194
    move p1, p3

    .line 195
    move p0, v5

    .line 196
    :goto_5
    iget-object p3, v0, Lw0/f;->e:LA0/q;

    .line 197
    .line 198
    iget v2, p3, LA0/q;->b:F

    .line 199
    .line 200
    invoke-static {v2}, LF1/a;->a0(F)I

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    sub-int/2addr p1, v2

    .line 205
    iget p3, p3, LA0/q;->a:I

    .line 206
    .line 207
    const/4 v2, 0x0

    .line 208
    invoke-static {p1, v2, p3}, La/a;->u(III)I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    iget-object p3, v0, Lw0/f;->e:LA0/q;

    .line 213
    .line 214
    iget v3, p3, LA0/q;->b:F

    .line 215
    .line 216
    invoke-static {v3}, LF1/a;->a0(F)I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    sub-int/2addr p0, v3

    .line 221
    iget p3, p3, LA0/q;->a:I

    .line 222
    .line 223
    invoke-static {p0, v2, p3}, La/a;->u(III)I

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    iget p3, p2, LL0/i;->a:I

    .line 228
    .line 229
    if-ne p1, p0, :cond_a

    .line 230
    .line 231
    sget-object v1, LL0/i;->e:LL0/i;

    .line 232
    .line 233
    goto :goto_6

    .line 234
    :cond_a
    iget-object v2, v0, Lw0/f;->a:Lx0/m;

    .line 235
    .line 236
    invoke-virtual {v2}, Lx0/m;->c()Lq0/Z;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    if-eqz v2, :cond_b

    .line 241
    .line 242
    invoke-static {v1}, LA0/n;->e(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-virtual {v3}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    :try_start_0
    invoke-static {}, LA0/j;->c()Landroid/graphics/BlendMode;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-static {v3, v4}, Lr0/J0;->c(Landroid/graphics/Canvas;Landroid/graphics/BlendMode;)V

    .line 255
    .line 256
    .line 257
    sget-object v4, LZ/d;->a:Landroid/graphics/Canvas;

    .line 258
    .line 259
    new-instance v4, LZ/c;

    .line 260
    .line 261
    invoke-direct {v4}, LZ/c;-><init>()V

    .line 262
    .line 263
    .line 264
    iput-object v3, v4, LZ/c;->a:Landroid/graphics/Canvas;

    .line 265
    .line 266
    int-to-float v5, p3

    .line 267
    neg-float v5, v5

    .line 268
    int-to-float v6, p1

    .line 269
    neg-float v6, v6

    .line 270
    invoke-virtual {v4, v5, v6}, LZ/c;->q(FF)V

    .line 271
    .line 272
    .line 273
    const/4 v5, 0x0

    .line 274
    invoke-virtual {v2, v4, v5}, Lq0/Z;->A0(LZ/p;Lc0/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 275
    .line 276
    .line 277
    invoke-static {v1}, LA0/n;->e(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v1, v3}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 282
    .line 283
    .line 284
    iget-object v0, v0, Lw0/f;->e:LA0/q;

    .line 285
    .line 286
    iget v0, v0, LA0/q;->b:F

    .line 287
    .line 288
    invoke-static {v0}, LF1/a;->a0(F)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    new-instance v1, LL0/i;

    .line 293
    .line 294
    add-int/2addr p1, v0

    .line 295
    add-int/2addr p0, v0

    .line 296
    iget p2, p2, LL0/i;->c:I

    .line 297
    .line 298
    invoke-direct {v1, p3, p1, p2, p0}, LL0/i;-><init>(IIII)V

    .line 299
    .line 300
    .line 301
    :goto_6
    return-object v1

    .line 302
    :catchall_0
    move-exception p0

    .line 303
    invoke-static {v1}, LA0/n;->e(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    invoke-virtual {p1, v3}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 308
    .line 309
    .line 310
    throw p0

    .line 311
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 312
    .line 313
    const-string p1, "Could not find coordinator for semantics node."

    .line 314
    .line 315
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    throw p0

    .line 319
    :cond_c
    const-string p0, "Expected range ("

    .line 320
    .line 321
    const-string p1, ") to be \u2264 viewportSize="

    .line 322
    .line 323
    invoke-static {p0, v4, p1, v6}, LA/m;->e(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 328
    .line 329
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    throw p1

    .line 337
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    new-instance p0, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    const-string p1, "Expected min="

    .line 343
    .line 344
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    const-string p1, " \u2264 max="

    .line 351
    .line 352
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 363
    .line 364
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p1
.end method


# virtual methods
.method public final onScrollCaptureEnd(Ljava/lang/Runnable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lw0/f;->d:LR1/d;

    .line 2
    .line 3
    sget-object v1, LM1/g0;->e:LM1/g0;

    .line 4
    .line 5
    new-instance v2, Lw0/a;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v2, p0, p1, v3}, Lw0/a;-><init>(Lw0/f;Ljava/lang/Runnable;Lv1/d;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static {v0, v1, v3, v2, p1}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onScrollCaptureImageRequest(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lw0/f;->d:LR1/d;

    .line 2
    .line 3
    new-instance v7, Lw0/b;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v1, v7

    .line 7
    move-object v2, p0

    .line 8
    move-object v3, p1

    .line 9
    move-object v4, p3

    .line 10
    move-object v5, p4

    .line 11
    invoke-direct/range {v1 .. v6}, Lw0/b;-><init>(Lw0/f;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;Lv1/d;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    const/4 p3, 0x0

    .line 16
    const/4 p4, 0x3

    .line 17
    invoke-static {v0, p1, p3, v7, p4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance p3, Lr0/x0;

    .line 22
    .line 23
    const/16 p4, 0xa

    .line 24
    .line 25
    invoke-direct {p3, p4, p2}, Lr0/x0;-><init>(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p3}, LM1/d0;->p(Lkotlin/jvm/functions/Function1;)LM1/E;

    .line 29
    .line 30
    .line 31
    new-instance p3, Lw0/g;

    .line 32
    .line 33
    const/4 p4, 0x0

    .line 34
    invoke-direct {p3, p4, p1}, Lw0/g;-><init>(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p3}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onScrollCaptureSearch(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lw0/f;->b:LL0/i;

    .line 2
    .line 3
    invoke-static {p1}, LZ/J;->y(LL0/i;)Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p2, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onScrollCaptureStart(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lw0/f;->e:LA0/q;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    iput p2, p1, LA0/q;->b:F

    .line 5
    .line 6
    iget-object p1, p0, Lw0/f;->c:Lw0/k;

    .line 7
    .line 8
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 9
    .line 10
    iget-object p1, p1, Lw0/k;->a:LG/j0;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
