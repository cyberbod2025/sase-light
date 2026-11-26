package com.example

import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDate
import platform.Foundation.NSTemporaryDirectory
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.stringByAppendingPathComponent
import platform.Foundation.writeToFile

actual fun getPlatformName(): String = "iOS"

actual fun formatTimestamp(pattern: String): String {
    val formatter = NSDateFormatter()
    formatter.dateFormat = pattern
    return formatter.stringFromDate(NSDate())
}

actual fun currentEpochMillis(): Long = (NSDate().timeIntervalSince1970 * 1_000.0).toLong()

actual fun exportTextFileToDisk(fileName: String, content: String): String {
    val sanitizedName = fileName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
    val path = (NSTemporaryDirectory() as NSString).stringByAppendingPathComponent(sanitizedName)
    val success = (content as NSString).writeToFile(path, atomically = true, encoding = NSUTF8StringEncoding, error = null)
    if (!success) {
        error("No fue posible escribir el archivo en iOS: $path")
    }
    return path
}
