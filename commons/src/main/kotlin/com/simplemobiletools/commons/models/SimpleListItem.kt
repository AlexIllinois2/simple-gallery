package com.simplemobiletools.commons.models

import android.os.Parcel
import android.os.Parcelable

data class SimpleListItem(val id: Int, val textRes: Int, val imageRes: Int? = null, val selected: Boolean = false) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readInt(),
        if (parcel.readByte().toInt() == 0) null else parcel.readInt(),
        parcel.readByte().toInt() != 0
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(id)
        parcel.writeInt(textRes)
        if (imageRes == null) {
            parcel.writeByte(0)
        } else {
            parcel.writeByte(1)
            parcel.writeInt(imageRes)
        }
        parcel.writeByte(if (selected) 1 else 0)
    }

    override fun describeContents() = 0

    companion object CREATOR : Parcelable.Creator<SimpleListItem> {
        override fun createFromParcel(parcel: Parcel) = SimpleListItem(parcel)

        override fun newArray(size: Int) = arrayOfNulls<SimpleListItem>(size)

        fun areItemsTheSame(old: SimpleListItem, new: SimpleListItem): Boolean {
            return old.id == new.id
        }

        fun areContentsTheSame(old: SimpleListItem, new: SimpleListItem): Boolean {
            return old.imageRes == new.imageRes && old.textRes == new.textRes && old.selected == new.selected
        }
    }
}
