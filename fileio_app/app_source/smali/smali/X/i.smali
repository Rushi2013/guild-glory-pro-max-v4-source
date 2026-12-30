.class public final LX/i;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final f:LX/i;

.field public static final g:LX/i;

.field public static final h:LX/i;

.field public static final i:LX/i;

.field public static final j:LX/i;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LX/i;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LX/i;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LX/i;->f:LX/i;

    .line 9
    .line 10
    new-instance v0, LX/i;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2}, LX/i;-><init>(II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LX/i;->g:LX/i;

    .line 18
    .line 19
    new-instance v0, LX/i;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-direct {v0, v1, v2}, LX/i;-><init>(II)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LX/i;->h:LX/i;

    .line 27
    .line 28
    new-instance v0, LX/i;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    const/4 v2, 0x3

    .line 32
    invoke-direct {v0, v1, v2}, LX/i;-><init>(II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LX/i;->i:LX/i;

    .line 36
    .line 37
    new-instance v0, LX/i;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    const/4 v2, 0x4

    .line 41
    invoke-direct {v0, v1, v2}, LX/i;-><init>(II)V

    .line 42
    .line 43
    .line 44
    sput-object v0, LX/i;->j:LX/i;

    .line 45
    .line 46
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, LX/i;->e:I

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LX/i;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LX/t;

    .line 7
    .line 8
    invoke-static {p1}, LX/d;->B(LX/t;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :pswitch_0
    check-cast p1, LX/t;

    .line 18
    .line 19
    invoke-static {p1}, LX/d;->B(LX/t;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :pswitch_1
    check-cast p1, LX/b;

    .line 29
    .line 30
    iget p1, p1, LX/b;->a:I

    .line 31
    .line 32
    sget-object p1, LX/p;->b:LX/p;

    .line 33
    .line 34
    return-object p1

    .line 35
    :pswitch_2
    check-cast p1, LX/b;

    .line 36
    .line 37
    iget p1, p1, LX/b;->a:I

    .line 38
    .line 39
    sget-object p1, LX/p;->b:LX/p;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_3
    check-cast p1, LX/k;

    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    invoke-interface {p1, v0}, LX/k;->b(Z)V

    .line 46
    .line 47
    .line 48
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
