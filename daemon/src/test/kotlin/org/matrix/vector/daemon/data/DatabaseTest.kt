```kotlin
package org.matrix.vector.daemon.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import org.junit.Assert
import org.junit.Test
import org.matrix.vector.daemon.utils.FakeContext

class DatabaseTest {

    @Test
    fun testDatabaseCreation() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db: SQLiteDatabase = database.writableDatabase
        Assert.assertNotNull(db)
        db.close()
    }

    @Test
    fun testOnCreate() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db: SQLiteDatabase = database.writableDatabase
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        var count = 0
        while (cursor.moveToNext()) {
            count++
        }
        cursor.close()
        Assert.assertEquals(3, count)
        db.close()
    }

    @Test
    fun testOnDowngrade() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db: SQLiteDatabase = database.writableDatabase
        database.onDowngrade(db, 101, DB_VERSION)
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        var count = 0
        while (cursor.moveToNext()) {
            count++
        }
        cursor.close()
        Assert.assertEquals(3, count)
        db.close()
    }

    @Test
    fun testOnUpgrade() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db: SQLiteDatabase = database.writableDatabase
        database.onUpgrade(db, 1, DB_VERSION)
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        var count = 0
        while (cursor.moveToNext()) {
            count++
        }
        cursor.close()
        Assert.assertEquals(3, count)
        db.close()
    }

    @Test
    fun testWipeDatabase() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db: SQLiteDatabase = database.writableDatabase
        database.wipeDatabase(db)
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        var count = 0
        while (cursor.moveToNext()) {
            count++
        }
        cursor.close()
        Assert.assertEquals(0, count)
        db.close()
    }
}
```