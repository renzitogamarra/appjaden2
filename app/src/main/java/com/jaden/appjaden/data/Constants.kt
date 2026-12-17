package com.jaden.appjaden.data

object Constants {
    // TODO: cambia por TU código de alumno (ejemplo: "d18159" -> BD "bdd18159")
    const val CODIGO_ALUMNO = "d00000"

    // Regla: "bd" + código del alumno
    const val DB_NAME = "bd$CODIGO_ALUMNO"

    // Regla: "tbl" + primer nombre del alumno
    const val TABLE_NAME = "tbljaden"
}
