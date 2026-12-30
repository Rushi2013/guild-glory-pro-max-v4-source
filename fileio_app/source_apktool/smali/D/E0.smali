.class public abstract LD/E0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/T0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LD/D;->q:LD/D;

    .line 2
    .line 3
    new-instance v1, LG/T0;

    .line 4
    .line 5
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, LD/E0;->a:LG/T0;

    .line 9
    .line 10
    return-void
.end method

.method public static final a(ILG/p;)Lz0/G;
    .locals 1

    .line 1
    sget-object v0, LD/E0;->a:LG/T0;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LD/D0;

    .line 8
    .line 9
    invoke-static {p0}, Lm/g;->c(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance p0, LM1/o;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :pswitch_0
    iget-object p0, p1, LD/D0;->i:Lz0/G;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_1
    iget-object p0, p1, LD/D0;->h:Lz0/G;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_2
    iget-object p0, p1, LD/D0;->g:Lz0/G;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_3
    iget-object p0, p1, LD/D0;->o:Lz0/G;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_4
    iget-object p0, p1, LD/D0;->n:Lz0/G;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_5
    iget-object p0, p1, LD/D0;->m:Lz0/G;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_6
    iget-object p0, p1, LD/D0;->f:Lz0/G;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_7
    iget-object p0, p1, LD/D0;->e:Lz0/G;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_8
    iget-object p0, p1, LD/D0;->d:Lz0/G;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_9
    iget-object p0, p1, LD/D0;->c:Lz0/G;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_a
    iget-object p0, p1, LD/D0;->b:Lz0/G;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_b
    iget-object p0, p1, LD/D0;->a:Lz0/G;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_c
    iget-object p0, p1, LD/D0;->l:Lz0/G;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_d
    iget-object p0, p1, LD/D0;->k:Lz0/G;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_e
    iget-object p0, p1, LD/D0;->j:Lz0/G;

    .line 65
    .line 66
    :goto_0
    return-object p0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
