.class public final Ln/j0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ln/j0;->e:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Ln/o0;

    .line 2
    .line 3
    iget v1, p0, Ln/j0;->e:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ln/o0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
