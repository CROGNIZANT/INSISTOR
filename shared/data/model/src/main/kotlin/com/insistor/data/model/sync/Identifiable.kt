package com.insistor.data.model.sync

interface Identifiable<ID : UniqueId> {
    val id: ID
}
