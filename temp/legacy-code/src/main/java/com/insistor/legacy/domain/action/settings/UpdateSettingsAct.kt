package com.insistor.legacy.domain.action.settings

import com.insistor.data.db.dao.write.WriteSettingsDao
import com.insistor.frp.action.FPAction
import com.insistor.legacy.datamodel.Settings
import javax.inject.Inject

class UpdateSettingsAct @Inject constructor(
    private val writeSettingsDao: WriteSettingsDao
) : FPAction<Settings, Settings>() {
    override suspend fun Settings.compose(): suspend () -> Settings = suspend {
        writeSettingsDao.save(this.toEntity())
        this
    }
}
