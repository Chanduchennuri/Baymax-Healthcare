package com.healthcare.companion.viewmodels;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0011"}, d2 = {"Lcom/healthcare/companion/viewmodels/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/healthcare/companion/repository/ProfileRepository;", "(Lcom/healthcare/companion/repository/ProfileRepository;)V", "_userProfile", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/healthcare/companion/data/UserProfile;", "userProfile", "Lkotlinx/coroutines/flow/StateFlow;", "getUserProfile", "()Lkotlinx/coroutines/flow/StateFlow;", "createDefaultProfile", "loadUserProfile", "", "updateProfile", "profile", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.healthcare.companion.repository.ProfileRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.healthcare.companion.data.UserProfile> _userProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.healthcare.companion.data.UserProfile> userProfile = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.healthcare.companion.repository.ProfileRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.healthcare.companion.data.UserProfile> getUserProfile() {
        return null;
    }
    
    private final void loadUserProfile() {
    }
    
    public final void updateProfile(@org.jetbrains.annotations.NotNull()
    com.healthcare.companion.data.UserProfile profile) {
    }
    
    private final com.healthcare.companion.data.UserProfile createDefaultProfile() {
        return null;
    }
}