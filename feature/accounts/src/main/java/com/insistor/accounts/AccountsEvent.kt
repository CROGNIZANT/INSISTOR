package com.insistor.accounts

sealed interface AccountsEvent {
    data class OnReorder(val reorderedList: List<com.insistor.legacy.data.model.AccountData>) :
        AccountsEvent
    data class OnReorderModalVisible(val reorderVisible: Boolean) : AccountsEvent
}
