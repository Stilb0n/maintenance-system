
package org.example.model

enum class RequestStatus(val displayName: String) {
    NEW("Новая"),
    ASSIGNED("Назначена"),
    IN_PROGRESS("В работе"),
    COMPLETED("Выполнена"),
    CLOSED("Закрыта"),
    REWORK("На доработке"),
    CANCELLED("Отменена")
}
