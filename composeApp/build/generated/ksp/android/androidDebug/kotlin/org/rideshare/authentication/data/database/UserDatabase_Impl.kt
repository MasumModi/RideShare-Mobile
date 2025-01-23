package org.rideshare.authentication.`data`.database

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class UserDatabase_Impl : UserDatabase() {
  private val _authenticationDao: Lazy<AuthenticationDao> = lazy {
    AuthenticationDao_Impl(this)
  }


  public override val authenticationDao: AuthenticationDao
    get() = _authenticationDao.value

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "6c93be3ffbb4806dfeaa1b9dccb33f9e", "24a38b47a6b7771e8d1afdcbdda5b943") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `UserEntity` (`googleUserId` TEXT NOT NULL, `googleUsername` TEXT, `googleProfilePhotoUrl` TEXT, `googleAccessToken` TEXT, `apiUserId` TEXT NOT NULL, `apiAccessToken` TEXT NOT NULL, PRIMARY KEY(`googleUserId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6c93be3ffbb4806dfeaa1b9dccb33f9e')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `UserEntity`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsUserEntity: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsUserEntity.put("googleUserId", TableInfo.Column("googleUserId", "TEXT", true, 1,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserEntity.put("googleUsername", TableInfo.Column("googleUsername", "TEXT", false,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserEntity.put("googleProfilePhotoUrl", TableInfo.Column("googleProfilePhotoUrl",
            "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserEntity.put("googleAccessToken", TableInfo.Column("googleAccessToken", "TEXT",
            false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserEntity.put("apiUserId", TableInfo.Column("apiUserId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUserEntity.put("apiAccessToken", TableInfo.Column("apiAccessToken", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysUserEntity: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesUserEntity: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoUserEntity: TableInfo = TableInfo("UserEntity", _columnsUserEntity,
            _foreignKeysUserEntity, _indicesUserEntity)
        val _existingUserEntity: TableInfo = read(connection, "UserEntity")
        if (!_infoUserEntity.equals(_existingUserEntity)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |UserEntity(org.rideshare.authentication.data.database.UserEntity).
              | Expected:
              |""".trimMargin() + _infoUserEntity + """
              |
              | Found:
              |""".trimMargin() + _existingUserEntity)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "UserEntity")
  }

  public override fun clearAllTables() {
    super.performClear(false, "UserEntity")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(AuthenticationDao::class, AuthenticationDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }
}
