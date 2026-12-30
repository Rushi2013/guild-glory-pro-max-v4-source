.class public final synthetic Lo1/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo1/S;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lo1/S;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lp1/G;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->b(Lp1/G;)Ljava/lang/CharSequence;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1

    .line 13
    :pswitch_0
    check-cast p1, LY/c;

    .line 14
    .line 15
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_1
    check-cast p1, Ll/m;

    .line 19
    .line 20
    const-string v0, "$this$AnimatedContent"

    .line 21
    .line 22
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/16 p1, 0x96

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x6

    .line 30
    invoke-static {p1, v0, v1, v2}, Lm/e;->l(IILm/w;I)Lm/m0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Ll/z;->a(Lm/m0;)Ll/D;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/16 v3, 0x6e

    .line 39
    .line 40
    invoke-static {v3, v0, v1, v2}, Lm/e;->l(IILm/w;I)Lm/m0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ll/E;

    .line 45
    .line 46
    new-instance v8, Ll/L;

    .line 47
    .line 48
    new-instance v3, Ll/F;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-direct {v3, v2, v0}, Ll/F;-><init>(FLm/y;)V

    .line 52
    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    const/16 v7, 0x3e

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    move-object v2, v8

    .line 60
    invoke-direct/range {v2 .. v7}, Ll/L;-><init>(Ll/F;LY/f;ZLjava/util/LinkedHashMap;I)V

    .line 61
    .line 62
    .line 63
    invoke-direct {v1, v8}, Ll/E;-><init>(Ll/L;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Ll/t;

    .line 67
    .line 68
    invoke-direct {v0, p1, v1}, Ll/t;-><init>(Ll/D;Ll/E;)V

    .line 69
    .line 70
    .line 71
    return-object v0

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
