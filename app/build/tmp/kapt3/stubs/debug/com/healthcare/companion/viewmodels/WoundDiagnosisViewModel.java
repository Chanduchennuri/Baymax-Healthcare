package com.healthcare.companion.viewmodels;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0011"}, d2 = {"Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/healthcare/companion/repository/WoundDiagnosisRepository;", "(Lcom/healthcare/companion/repository/WoundDiagnosisRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "analyzeWound", "", "bitmap", "Landroid/graphics/Bitmap;", "WoundDiagnosisState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class WoundDiagnosisViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.healthcare.companion.repository.WoundDiagnosisRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState> uiState = null;
    
    @javax.inject.Inject()
    public WoundDiagnosisViewModel(@org.jetbrains.annotations.NotNull()
    com.healthcare.companion.repository.WoundDiagnosisRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState> getUiState() {
        return null;
    }
    
    public final void analyzeWound(@org.jetbrains.annotations.NotNull()
    android.graphics.Bitmap bitmap) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n\u00a8\u0006\u000b"}, d2 = {"Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState;", "", "()V", "Error", "Idle", "Loading", "Success", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Error;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Idle;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Loading;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Success;", "app_debug"})
    public static abstract class WoundDiagnosisState {
        
        private WoundDiagnosisState() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Error;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class Error extends com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String message = null;
            
            public Error(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getMessage() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState.Error copy(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
                return null;
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Idle;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState;", "()V", "app_debug"})
        public static final class Idle extends com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState {
            @org.jetbrains.annotations.NotNull()
            public static final com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState.Idle INSTANCE = null;
            
            private Idle() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Loading;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState;", "()V", "app_debug"})
        public static final class Loading extends com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState {
            @org.jetbrains.annotations.NotNull()
            public static final com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState.Loading INSTANCE = null;
            
            private Loading() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J3\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2 = {"Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState$Success;", "Lcom/healthcare/companion/viewmodels/WoundDiagnosisViewModel$WoundDiagnosisState;", "woundType", "", "medicineRecommendations", "", "ayurvedicRemedies", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAyurvedicRemedies", "()Ljava/util/List;", "getMedicineRecommendations", "getWoundType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class Success extends com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String woundType = null;
            @org.jetbrains.annotations.NotNull()
            private final java.util.List<java.lang.String> medicineRecommendations = null;
            @org.jetbrains.annotations.NotNull()
            private final java.util.List<java.lang.String> ayurvedicRemedies = null;
            
            public Success(@org.jetbrains.annotations.NotNull()
            java.lang.String woundType, @org.jetbrains.annotations.NotNull()
            java.util.List<java.lang.String> medicineRecommendations, @org.jetbrains.annotations.NotNull()
            java.util.List<java.lang.String> ayurvedicRemedies) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getWoundType() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<java.lang.String> getMedicineRecommendations() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<java.lang.String> getAyurvedicRemedies() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<java.lang.String> component2() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<java.lang.String> component3() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.healthcare.companion.viewmodels.WoundDiagnosisViewModel.WoundDiagnosisState.Success copy(@org.jetbrains.annotations.NotNull()
            java.lang.String woundType, @org.jetbrains.annotations.NotNull()
            java.util.List<java.lang.String> medicineRecommendations, @org.jetbrains.annotations.NotNull()
            java.util.List<java.lang.String> ayurvedicRemedies) {
                return null;
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
    }
}