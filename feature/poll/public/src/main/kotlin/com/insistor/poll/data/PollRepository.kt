package com.insistor.poll.data

import arrow.core.Either
import com.insistor.domain.usecase.android.DeviceId
import com.insistor.poll.data.model.PollId
import com.insistor.poll.data.model.PollOptionId

interface PollRepository {
  suspend fun hasVoted(poll: PollId): Boolean
  suspend fun setVoted(poll: PollId, voted: Boolean)
  suspend fun vote(
    deviceId: DeviceId,
    poll: PollId,
    option: PollOptionId
  ): Either<String, Unit>
}