package app_movil2.com.domain.service

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PermissionService @Inject constructor() {
    
    fun hasPermission(context: Context, permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    fun hasCameraPermission(context: Context): Boolean {
        return hasPermission(context, android.Manifest.permission.CAMERA)
    }
    
    fun hasStoragePermission(context: Context): Boolean {
        return hasPermission(context, android.Manifest.permission.READ_EXTERNAL_STORAGE) &&
                hasPermission(context, android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
    }
    
    fun getRequiredPermissions(): Array<String> {
        return arrayOf(
            android.Manifest.permission.CAMERA,
            android.Manifest.permission.READ_EXTERNAL_STORAGE,
            android.Manifest.permission.WRITE_EXTERNAL_STORAGE
        )
    }
}
