package org.next.level.software.timemoney.features.core.common.utils

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

inline fun <T> safeCall(
    execute: () -> T
): ResultCustomer<T, DataError> {
    return try {
        ResultCustomer.Success(execute())/* } catch (e: FirebaseAuthInvalidUserException) {
        ResultCustomer.Error(DataError.Remote.UNAUTHORIZED)
    } catch (e: FirebaseAuthInvalidCredentialsException) {
        ResultCustomer.Error(DataError.Remote.UNAUTHORIZED)
    } catch (e: FirebaseNetworkException) {
        ResultCustomer.Error(DataError.Remote.NO_INTERNET)
    */
    } catch (e: Exception) {
        ResultCustomer.Error(DataError.Remote.UNKNOWN)
    }
}