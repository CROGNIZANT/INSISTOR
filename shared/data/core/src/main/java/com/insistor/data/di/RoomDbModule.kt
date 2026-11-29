package com.insistor.data.di

import android.content.Context
import com.insistor.data.db.InsistorRoomDatabase
import com.insistor.data.db.dao.read.AccountDao
import com.insistor.data.db.dao.read.BudgetDao
import com.insistor.data.db.dao.read.CategoryDao
import com.insistor.data.db.dao.read.ExchangeRatesDao
import com.insistor.data.db.dao.read.LoanDao
import com.insistor.data.db.dao.read.LoanRecordDao
import com.insistor.data.db.dao.read.PlannedPaymentRuleDao
import com.insistor.data.db.dao.read.SettingsDao
import com.insistor.data.db.dao.read.TagAssociationDao
import com.insistor.data.db.dao.read.TagDao
import com.insistor.data.db.dao.read.TransactionDao
import com.insistor.data.db.dao.read.UserDao
import com.insistor.data.db.dao.write.WriteAccountDao
import com.insistor.data.db.dao.write.WriteBudgetDao
import com.insistor.data.db.dao.write.WriteCategoryDao
import com.insistor.data.db.dao.write.WriteExchangeRatesDao
import com.insistor.data.db.dao.write.WriteLoanDao
import com.insistor.data.db.dao.write.WriteLoanRecordDao
import com.insistor.data.db.dao.write.WritePlannedPaymentRuleDao
import com.insistor.data.db.dao.write.WriteSettingsDao
import com.insistor.data.db.dao.write.WriteTagAssociationDao
import com.insistor.data.db.dao.write.WriteTagDao
import com.insistor.data.db.dao.write.WriteTransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomDbModule {

    @Provides
    @Singleton
    fun provideInsistorRoomDatabase(
        @ApplicationContext appContext: Context,
    ): InsistorRoomDatabase {
        return InsistorRoomDatabase.create(
            applicationContext = appContext,
        )
    }

    @Provides
    fun provideUserDao(db: InsistorRoomDatabase): UserDao {
        return db.userDao
    }

    @Provides
    fun provideAccountDao(db: InsistorRoomDatabase): AccountDao {
        return db.accountDao
    }

    @Provides
    fun provideTransactionDao(db: InsistorRoomDatabase): TransactionDao {
        return db.transactionDao
    }

    @Provides
    fun provideCategoryDao(db: InsistorRoomDatabase): CategoryDao {
        return db.categoryDao
    }

    @Provides
    fun provideBudgetDao(db: InsistorRoomDatabase): BudgetDao {
        return db.budgetDao
    }

    @Provides
    fun provideSettingsDao(db: InsistorRoomDatabase): SettingsDao {
        return db.settingsDao
    }

    @Provides
    fun provideLoanDao(db: InsistorRoomDatabase): LoanDao {
        return db.loanDao
    }

    @Provides
    fun provideLoanRecordDao(db: InsistorRoomDatabase): LoanRecordDao {
        return db.loanRecordDao
    }

    @Provides
    fun providePlannedPaymentRuleDao(db: InsistorRoomDatabase): PlannedPaymentRuleDao {
        return db.plannedPaymentRuleDao
    }

    @Provides
    fun provideTagDao(db: InsistorRoomDatabase): TagDao {
        return db.tagDao
    }

    @Provides
    fun provideTagAssociationDao(db: InsistorRoomDatabase): TagAssociationDao {
        return db.tagAssociationDao
    }

    @Provides
    fun provideExchangeRatesDao(
        roomDatabase: InsistorRoomDatabase
    ): ExchangeRatesDao {
        return roomDatabase.exchangeRatesDao
    }

    @Provides
    fun provideWriteAccountDao(db: InsistorRoomDatabase): WriteAccountDao {
        return db.writeAccountDao
    }

    @Provides
    fun provideWriteTransactionDao(db: InsistorRoomDatabase): WriteTransactionDao {
        return db.writeTransactionDao
    }

    @Provides
    fun provideWriteCategoryDao(db: InsistorRoomDatabase): WriteCategoryDao {
        return db.writeCategoryDao
    }

    @Provides
    fun provideWriteBudgetDao(db: InsistorRoomDatabase): WriteBudgetDao {
        return db.writeBudgetDao
    }

    @Provides
    fun provideWriteSettingsDao(db: InsistorRoomDatabase): WriteSettingsDao {
        return db.writeSettingsDao
    }

    @Provides
    fun provideWriteLoanDao(db: InsistorRoomDatabase): WriteLoanDao {
        return db.writeLoanDao
    }

    @Provides
    fun provideWriteLoanRecordDao(db: InsistorRoomDatabase): WriteLoanRecordDao {
        return db.writeLoanRecordDao
    }

    @Provides
    fun provideWritePlannedPaymentRuleDao(db: InsistorRoomDatabase): WritePlannedPaymentRuleDao {
        return db.writePlannedPaymentRuleDao
    }

    @Provides
    fun provideWriteExchangeRatesDao(db: InsistorRoomDatabase): WriteExchangeRatesDao {
        return db.writeExchangeRatesDao
    }

    @Provides
    fun provideWriteTagDao(db: InsistorRoomDatabase): WriteTagDao {
        return db.writeTagDao
    }

    @Provides
    fun provideWriteTagAssociationDao(db: InsistorRoomDatabase): WriteTagAssociationDao {
        return db.writeTagAssociationDao
    }
}
