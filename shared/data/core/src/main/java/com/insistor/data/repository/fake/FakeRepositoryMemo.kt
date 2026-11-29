package com.insistor.data.repository.fake

import com.insistor.base.TestDispatchersProvider
import com.insistor.data.DataObserver
import com.insistor.data.repository.RepositoryMemoFactory
import org.jetbrains.annotations.VisibleForTesting

@VisibleForTesting
fun fakeRepositoryMemoFactory(): RepositoryMemoFactory = RepositoryMemoFactory(
    dataObserver = DataObserver(),
    dispatchers = TestDispatchersProvider
)