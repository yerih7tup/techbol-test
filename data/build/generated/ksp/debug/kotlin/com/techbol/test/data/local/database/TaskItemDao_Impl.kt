package com.techbol.test.`data`.local.database

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TaskItemDao_Impl(
  __db: RoomDatabase,
) : TaskItemDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfTaskItem: EntityInsertAdapter<TaskItem>
  init {
    this.__db = __db
    this.__insertAdapterOfTaskItem = object : EntityInsertAdapter<TaskItem>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `TaskItem` (`name`,`uid`) VALUES (?,nullif(?, 0))"

      protected override fun bind(statement: SQLiteStatement, entity: TaskItem) {
        statement.bindText(1, entity.name)
        statement.bindLong(2, entity.uid.toLong())
      }
    }
  }

  public override suspend fun insertTaskItem(item: TaskItem): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfTaskItem.insert(_connection, item)
  }

  public override fun getTaskItems(): Flow<List<TaskItem>> {
    val _sql: String = "SELECT * FROM taskitem ORDER BY uid DESC LIMIT 10"
    return createFlow(__db, false, arrayOf("taskitem")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfUid: Int = getColumnIndexOrThrow(_stmt, "uid")
        val _result: MutableList<TaskItem> = mutableListOf()
        while (_stmt.step()) {
          val _item: TaskItem
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          _item = TaskItem(_tmpName)
          _item.uid = _stmt.getLong(_columnIndexOfUid).toInt()
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
