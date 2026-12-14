package sg.edu.nus.iss.androidwalkthrough20261214.data.model

data class UserRequest(
    val fullName: String,
    val userName: String,
    val password: String? = null,
    val active: Boolean
)
