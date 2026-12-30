package com.lcdcode.moodcairns.data.db

import android.content.Context
import androidx.room.Room
import com.lcdcode.moodcairns.data.dao.JournalDao
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Owns the lifecycle of the SQLCipher-encrypted [JournalDatabase], mirroring
 * [MoodDatabaseHolder]: open only while unlocked, and any DAO access while locked throws so
 * a missed lock check surfaces loudly instead of silently reading nothing.
 */
@Singleton
class JournalDatabaseHolder @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val databaseState = MutableStateFlow<JournalDatabase?>(null)

    /** [journalKey] is zeroed by SupportOpenHelperFactory once handed to SQLCipher. */
    @Synchronized
    fun open(journalKey: ByteArray) {
        if (databaseState.value != null) {
            journalKey.fill(0)
            return
        }
        SqlCipherLibs.load()
        val factory = SupportOpenHelperFactory(rawKeyPassphrase(journalKey))
        journalKey.fill(0)
        databaseState.value = Room.databaseBuilder(context, JournalDatabase::class.java, JournalDatabase.NAME)
            .openHelperFactory(factory)
            .addMigrations(JOURNAL_MIGRATION_1_2)
            .build()
    }

    @Synchronized
    fun close() {
        val current = databaseState.value
        databaseState.value = null
        current?.close()
    }

    fun isOpen(): Boolean = databaseState.value != null

    /** Suspends while locked so transient foreground collectors do not crash. */
    suspend fun awaitDatabase(): JournalDatabase = databaseState.filterNotNull().first()

    fun journalDao(): JournalDao = requireDb().journalDao()

    fun database(): JournalDatabase = requireDb()

    private fun requireDb(): JournalDatabase = databaseState.value
        ?: error("JournalDatabase accessed while locked")
}
