package com.example.di

import android.content.Context
import com.example.BuildConfig
import com.example.data.auth.AuthRepository
import com.example.data.auth.AuthRepositoryImpl
import com.example.data.auth.AuthService
import com.example.data.auth.SupabaseAuthService
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage

import androidx.room.Room
import com.example.data.local.AppDatabase
import com.example.data.profile.ProfileRepository
import com.example.data.profile.ProfileRepositoryImpl
import com.example.data.profile.ProfileService
import com.example.data.profile.SupabaseProfileService

import com.example.data.follower.FollowerRepository
import com.example.data.follower.FollowerRepositoryImpl
import com.example.data.follower.FollowerService
import com.example.data.follower.SupabaseFollowerService

import com.example.data.professional.ProfessionalRepository
import com.example.data.professional.ProfessionalRepositoryImpl
import com.example.data.professional.ProfessionalService
import com.example.data.professional.SupabaseProfessionalService

import com.example.data.business.BusinessRepository
import com.example.data.business.BusinessRepositoryImpl
import com.example.data.business.BusinessService
import com.example.data.business.SupabaseBusinessService
import com.example.data.verification.VerificationRepository
import com.example.data.verification.VerificationRepositoryImpl
import com.example.data.verification.VerificationService
import com.example.data.verification.SupabaseVerificationService

import com.example.data.post.PostRepository
import com.example.data.post.PostRepositoryImpl
import com.example.data.post.PostService
import com.example.data.post.SupabasePostService
import com.example.data.story.StoryRepository
import com.example.data.story.StoryRepositoryImpl
import com.example.data.story.StoryService
import com.example.data.story.SupabaseStoryService
import com.example.data.reel.ReelRepository
import com.example.data.reel.ReelRepositoryImpl
import com.example.data.reel.ReelService
import com.example.data.reel.SupabaseReelService
import com.example.data.bookmark.BookmarkRepository
import com.example.data.bookmark.BookmarkRepositoryImpl
import com.example.data.bookmark.BookmarkService
import com.example.data.bookmark.SupabaseBookmarkService
import com.example.data.comment.CommentRepository
import com.example.data.comment.CommentRepositoryImpl
import com.example.data.comment.CommentService
import com.example.data.comment.SupabaseCommentService

interface AppContainer {
    val supabaseClient: SupabaseClient
    val authService: AuthService
    val authRepository: AuthRepository
    val appDatabase: AppDatabase
    val profileService: ProfileService
    val profileRepository: ProfileRepository
    val followerService: FollowerService
    val followerRepository: FollowerRepository
    val professionalService: ProfessionalService
    val professionalRepository: ProfessionalRepository
    val businessService: BusinessService
    val businessRepository: BusinessRepository
    val verificationService: VerificationService
    val verificationRepository: VerificationRepository
    
    val postService: PostService
    val postRepository: PostRepository
    val storyService: StoryService
    val storyRepository: StoryRepository
    val reelService: ReelService
    val reelRepository: ReelRepository
    val bookmarkService: BookmarkService
    val bookmarkRepository: BookmarkRepository
    val commentService: CommentService
    val commentRepository: CommentRepository
    val searchService: com.example.data.search.SearchService
    val searchRepository: com.example.data.search.SearchRepository
    val conversationRepository: com.example.data.messaging.ConversationRepository
    val messageRepository: com.example.data.messaging.MessageRepository
    val callRepository: com.example.data.messaging.CallRepository
    
    val notificationService: com.example.data.notification.NotificationServiceImpl
    val notificationRepository: com.example.data.notification.NotificationRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    override val supabaseClient: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_ANON_KEY
        ) {
            install(Auth)
            install(Postgrest)
            install(Storage)
            install(Realtime)
        }
    }

    override val authService: AuthService by lazy {
        SupabaseAuthService(supabaseClient)
    }

    override val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authService)
    }

    override val appDatabase: AppDatabase by lazy {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "q_database"
        ).fallbackToDestructiveMigration().build()
    }

    override val profileService: ProfileService by lazy {
        SupabaseProfileService(supabaseClient)
    }

    override val profileRepository: ProfileRepository by lazy {
        ProfileRepositoryImpl(profileService, appDatabase.profileDao())
    }

    override val followerService: FollowerService by lazy {
        SupabaseFollowerService(supabaseClient)
    }

    override val followerRepository: FollowerRepository by lazy {
        FollowerRepositoryImpl(followerService)
    }

    override val professionalService: ProfessionalService by lazy {
        SupabaseProfessionalService(supabaseClient)
    }

    override val professionalRepository: ProfessionalRepository by lazy {
        ProfessionalRepositoryImpl(professionalService)
    }

    override val businessService: BusinessService by lazy {
        SupabaseBusinessService(supabaseClient)
    }

    override val businessRepository: BusinessRepository by lazy {
        BusinessRepositoryImpl(businessService)
    }

    override val verificationService: VerificationService by lazy {
        SupabaseVerificationService(supabaseClient)
    }

    override val verificationRepository: VerificationRepository by lazy {
        VerificationRepositoryImpl(verificationService)
    }
    
    override val postService: PostService by lazy {
        SupabasePostService(supabaseClient)
    }

    override val postRepository: PostRepository by lazy {
        PostRepositoryImpl(postService, appDatabase.postDao())
    }

    override val storyService: StoryService by lazy {
        SupabaseStoryService(supabaseClient)
    }

    override val storyRepository: StoryRepository by lazy {
        StoryRepositoryImpl(storyService, appDatabase.storyDao())
    }

    override val reelService: ReelService by lazy {
        SupabaseReelService(supabaseClient)
    }

    override val reelRepository: ReelRepository by lazy {
        ReelRepositoryImpl(reelService, appDatabase.reelDao())
    }

    override val bookmarkService: BookmarkService by lazy {
        SupabaseBookmarkService(supabaseClient)
    }

    override val bookmarkRepository: BookmarkRepository by lazy {
        BookmarkRepositoryImpl(bookmarkService)
    }

    override val commentService: CommentService by lazy {
        SupabaseCommentService(supabaseClient)
    }

    override val commentRepository: CommentRepository by lazy {
        CommentRepositoryImpl(commentService)
    }

    override val searchService: com.example.data.search.SearchService by lazy {
        com.example.data.search.SearchServiceImpl()
    }

    override val searchRepository: com.example.data.search.SearchRepository by lazy {
        com.example.data.search.SearchRepositoryImpl(searchService, appDatabase.recentSearchDao(), appDatabase.savedSearchDao())
    }

    private val messagingService: com.example.data.messaging.MessagingServiceImpl by lazy {
        com.example.data.messaging.MessagingServiceImpl()
    }

    override val conversationRepository: com.example.data.messaging.ConversationRepository by lazy {
        com.example.data.messaging.ConversationRepositoryImpl(appDatabase.conversationDao(), messagingService)
    }

    override val messageRepository: com.example.data.messaging.MessageRepository by lazy {
        com.example.data.messaging.MessageRepositoryImpl(appDatabase.messageDao(), messagingService)
    }

    override val callRepository: com.example.data.messaging.CallRepository by lazy {
        com.example.data.messaging.CallRepositoryImpl(appDatabase.callHistoryDao(), messagingService)
    }

    override val notificationService: com.example.data.notification.NotificationServiceImpl by lazy {
        com.example.data.notification.NotificationServiceImpl()
    }

    override val notificationRepository: com.example.data.notification.NotificationRepository by lazy {
        com.example.data.notification.NotificationRepositoryImpl(appDatabase.notificationDao(), notificationService)
    }
}
