package org.rideshare.authentication.`data`.database

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AuthenticationDao_Impl(
  __db: RoomDatabase,
) : AuthenticationDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfUserEntity: EntityUpsertAdapter<UserEntity>
  init {
    this.__db = __db
    this.__upsertAdapterOfUserEntity = EntityUpsertAdapter<UserEntity>(object :
        EntityInsertAdapter<UserEntity>() {
      protected override fun createQuery(): String =
          "INSERT INTO `UserEntity` (`googleUserId`,`googleUsername`,`googleProfilePhotoUrl`,`googleAccessToken`,`apiUserId`,`apiAccessToken`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: UserEntity) {
        statement.bindText(1, entity.googleUserId)
        val _tmpGoogleUsername: String? = entity.googleUsername
        if (_tmpGoogleUsername == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpGoogleUsername)
        }
        val _tmpGoogleProfilePhotoUrl: String? = entity.googleProfilePhotoUrl
        if (_tmpGoogleProfilePhotoUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpGoogleProfilePhotoUrl)
        }
        val _tmpGoogleAccessToken: String? = entity.googleAccessToken
        if (_tmpGoogleAccessToken == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpGoogleAccessToken)
        }
        statement.bindText(5, entity.apiUserId)
        statement.bindText(6, entity.apiAccessToken)
      }
    }, object : EntityDeleteOrUpdateAdapter<UserEntity>() {
      protected override fun createQuery(): String =
          "UPDATE `UserEntity` SET `googleUserId` = ?,`googleUsername` = ?,`googleProfilePhotoUrl` = ?,`googleAccessToken` = ?,`apiUserId` = ?,`apiAccessToken` = ? WHERE `googleUserId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: UserEntity) {
        statement.bindText(1, entity.googleUserId)
        val _tmpGoogleUsername: String? = entity.googleUsername
        if (_tmpGoogleUsername == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpGoogleUsername)
        }
        val _tmpGoogleProfilePhotoUrl: String? = entity.googleProfilePhotoUrl
        if (_tmpGoogleProfilePhotoUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpGoogleProfilePhotoUrl)
        }
        val _tmpGoogleAccessToken: String? = entity.googleAccessToken
        if (_tmpGoogleAccessToken == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpGoogleAccessToken)
        }
        statement.bindText(5, entity.apiUserId)
        statement.bindText(6, entity.apiAccessToken)
        statement.bindText(7, entity.googleUserId)
      }
    })
  }

  public override suspend fun upsert(user: UserEntity): Unit = performSuspending(__db, false, true)
      { _connection ->
    __upsertAdapterOfUserEntity.upsert(_connection, user)
  }

  public override suspend fun getUser(): UserEntity? {
    val _sql: String = "SELECT * FROM UserEntity ORDER BY googleUserId DESC LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _cursorIndexOfGoogleUserId: Int = getColumnIndexOrThrow(_stmt, "googleUserId")
        val _cursorIndexOfGoogleUsername: Int = getColumnIndexOrThrow(_stmt, "googleUsername")
        val _cursorIndexOfGoogleProfilePhotoUrl: Int = getColumnIndexOrThrow(_stmt,
            "googleProfilePhotoUrl")
        val _cursorIndexOfGoogleAccessToken: Int = getColumnIndexOrThrow(_stmt, "googleAccessToken")
        val _cursorIndexOfApiUserId: Int = getColumnIndexOrThrow(_stmt, "apiUserId")
        val _cursorIndexOfApiAccessToken: Int = getColumnIndexOrThrow(_stmt, "apiAccessToken")
        val _result: UserEntity?
        if (_stmt.step()) {
          val _tmpGoogleUserId: String
          _tmpGoogleUserId = _stmt.getText(_cursorIndexOfGoogleUserId)
          val _tmpGoogleUsername: String?
          if (_stmt.isNull(_cursorIndexOfGoogleUsername)) {
            _tmpGoogleUsername = null
          } else {
            _tmpGoogleUsername = _stmt.getText(_cursorIndexOfGoogleUsername)
          }
          val _tmpGoogleProfilePhotoUrl: String?
          if (_stmt.isNull(_cursorIndexOfGoogleProfilePhotoUrl)) {
            _tmpGoogleProfilePhotoUrl = null
          } else {
            _tmpGoogleProfilePhotoUrl = _stmt.getText(_cursorIndexOfGoogleProfilePhotoUrl)
          }
          val _tmpGoogleAccessToken: String?
          if (_stmt.isNull(_cursorIndexOfGoogleAccessToken)) {
            _tmpGoogleAccessToken = null
          } else {
            _tmpGoogleAccessToken = _stmt.getText(_cursorIndexOfGoogleAccessToken)
          }
          val _tmpApiUserId: String
          _tmpApiUserId = _stmt.getText(_cursorIndexOfApiUserId)
          val _tmpApiAccessToken: String
          _tmpApiAccessToken = _stmt.getText(_cursorIndexOfApiAccessToken)
          _result =
              UserEntity(_tmpGoogleUserId,_tmpGoogleUsername,_tmpGoogleProfilePhotoUrl,_tmpGoogleAccessToken,_tmpApiUserId,_tmpApiAccessToken)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteUser() {
    val _sql: String = "DELETE FROM UserEntity"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
