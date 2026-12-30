.class public final Ln/m0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final e:Ln/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln/m0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LD1/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln/m0;->e:Ln/m0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP/b;

    .line 2
    .line 3
    check-cast p2, Ln/o0;

    .line 4
    .line 5
    iget-object p1, p2, Ln/o0;->a:LG/g0;

    .line 6
    .line 7
    invoke-virtual {p1}, LG/g0;->g()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
