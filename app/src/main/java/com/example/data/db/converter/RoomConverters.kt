package com.example.data.db.converter

import androidx.room.TypeConverter
import com.example.model.Alternative
import org.json.JSONArray
import org.json.JSONObject

class RoomConverters {

    @TypeConverter
    fun fromAlternativesList(value: List<Alternative>?): String {
        if (value == null) return "[]"
        val array = JSONArray()
        for (item in value) {
            val obj = JSONObject()
            obj.put("letter", item.letter)
            obj.put("text", item.text)
            array.put(obj)
        }
        return array.toString()
    }

    @TypeConverter
    fun toAlternativesList(value: String?): List<Alternative> {
        if (value.isNullOrEmpty()) return emptyList()
        val list = mutableListOf<Alternative>()
        val array = JSONArray(value)
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            list.add(
                Alternative(
                    letter = obj.optString("letter", ""),
                    text = obj.optString("text", "")
                )
            )
        }
        return list
    }

    @TypeConverter
    fun fromStringMap(value: Map<String, String>?): String {
        if (value == null) return "{}"
        val obj = JSONObject()
        for ((k, v) in value) {
            obj.put(k, v)
        }
        return obj.toString()
    }

    @TypeConverter
    fun toStringMap(value: String?): Map<String, String> {
        if (value.isNullOrEmpty()) return emptyMap()
        val map = mutableMapOf<String, String>()
        val obj = JSONObject(value)
        val keys = obj.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            map[key] = obj.optString(key, "")
        }
        return map
    }
}
