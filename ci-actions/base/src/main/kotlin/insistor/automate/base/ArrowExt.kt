package insistor.automate.base

import arrow.core.Either

fun <A, B> Either<A, B>.getOrThrow(): B {
    return fold(
        ifLeft = { throw InsistorError(it.toString()) },
        ifRight = { it }
    )
}
