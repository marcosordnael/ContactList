package br.edu.scl.ifsp.sdm.contactlist.modal

import android.content.Intent
import android.location.Address
import android.os.Parcelable
import br.edu.scl.ifsp.sdm.contactlist.modal.Constant.INVALID_CONTACT_ID
import kotlinx.parcelize.Parcelize

@Parcelize
data class Contact(
    val id: Int? = INVALID_CONTACT_ID,
    var name: String = "",
    var address: String = "",
    var phone: String = "",
    var email: String = "",
): Parcelable
