package com.training.data.config.service

import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID

class SupabaseStorageService {

    private val client = HttpClient(CIO) {
        expectSuccess = false
    }

    // ⚠️ GANTI dengan credentials Supabase kamu
    private val supabaseUrl = System.getenv("SUPABASE_URL")
        ?: "https://xxxxxxxxxxxx.supabase.co"
    private val supabaseKey = System.getenv("SUPABASE_KEY")
        ?: "your-supabase-anon-key"
    private val bucketName = "valkyries-images"

    /**
     * Upload file ke Supabase Storage
     * @return URL public dari file yang diupload
     */
    suspend fun uploadImage(
        fileBytes: ByteArray,
        fileName: String,
        contentType: String
    ): Result<String> {
        return try {
            val response: HttpResponse = client.post(
                "$supabaseUrl/storage/v1/object/$bucketName/$fileName"
            ) {
                header("Authorization", "Bearer $supabaseKey")
                header("apikey", supabaseKey)
                contentType(ContentType.parse(contentType))
                setBody(fileBytes)
            }

            if (response.status.isSuccess()) {
                val publicUrl = "$supabaseUrl/storage/v1/object/public/$bucketName/$fileName"
                Result.success(publicUrl)
            } else {
                val errorBody = response.bodyAsText()
                Result.failure(Exception("Upload failed: ${response.status} - $errorBody"))
            }

        } catch (e: Exception) {
            Result.failure(Exception("Error uploading image: ${e.message}"))
        }
    }

    /**
     * Delete file dari Supabase Storage
     */
    suspend fun deleteImage(fileName: String): Boolean {
        return try {
            val response: HttpResponse = client.delete(
                "$supabaseUrl/storage/v1/object/$bucketName/$fileName"
            ) {
                header("Authorization", "Bearer $supabaseKey")
                header("apikey", supabaseKey)
            }

            response.status.isSuccess()

        } catch (e: Exception) {
            println("❌ Error deleting image: ${e.message}")
            false
        }
    }

    /**
     * Generate unique filename dengan timestamp + UUID
     */
    fun generateFileName(originalFileName: String): String {
        val extension = originalFileName.substringAfterLast(".", "jpg")
        val uuid = UUID.randomUUID().toString().take(8)
        val timestamp = System.currentTimeMillis()
        return "valkyrie_${timestamp}_${uuid}.$extension"
    }

    /**
     * Extract filename dari URL Supabase
     * Example: https://xxx.supabase.co/storage/v1/object/public/bucket/file.jpg -> file.jpg
     */
    fun extractFileNameFromUrl(imageUrl: String): String? {
        if (imageUrl.isBlank()) return null
        return imageUrl.substringAfterLast("/", "")
    }

    /**
     * Validate apakah file adalah image
     */
    fun isValidImageType(contentType: String?): Boolean {
        if (contentType == null) return false
        return contentType.startsWith("image/") &&
                (contentType.contains("jpeg") ||
                        contentType.contains("jpg") ||
                        contentType.contains("png") ||
                        contentType.contains("webp"))
    }

    /**
     * Validate ukuran file (max 5MB)
     */
    fun isValidFileSize(fileSize: Int, maxSizeMB: Int = 5): Boolean {
        val maxBytes = maxSizeMB * 1024 * 1024
        return fileSize <= maxBytes
    }
}