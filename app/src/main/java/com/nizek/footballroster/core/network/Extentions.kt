package com.nizek.footballroster.core.network

import android.content.Context

inline fun<T, X> DataHolder<T>.mapIfSuccess(block: (T) -> X): DataHolder<X> {
    return when(this) {
        is DataHolder.Error -> {
            DataHolder.Error(this.data, this.meta)
        }

        is DataHolder.Success -> {
            DataHolder.Success(block(this.data), this.meta)
        }
    }
}

fun readJsonFromRaw(context: Context, resId: Int): String {
    return context.resources.openRawResource(resId).bufferedReader().use { it.readText() }
}

suspend inline fun DataHolder<*>.doOnError(crossinline block: suspend (MetaEntity?) -> Unit): DataHolder<*> {
    if(this is DataHolder.Error) {
        block(this.meta)
    }

    return this
}

suspend inline fun<T> DataHolder<T>.doOnSuccess(crossinline block: suspend (T) -> Unit): DataHolder<T> {
    if(this is DataHolder.Success<T>) {
        block(this.data)
    }

    return this
}