package com.channapatna.namma

import android.app.Application
import com.channapatna.namma.data.ChannapatnaDatabase
import com.channapatna.namma.data.repository.ChannapatnaRepository

class ChannapatnaApplication : Application() {
    val database by lazy { ChannapatnaDatabase.getDatabase(this) }
    val repository by lazy { ChannapatnaRepository(database) }
}
