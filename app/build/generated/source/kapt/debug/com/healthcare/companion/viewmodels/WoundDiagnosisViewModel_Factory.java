package com.healthcare.companion.viewmodels;

import com.healthcare.companion.repository.WoundDiagnosisRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class WoundDiagnosisViewModel_Factory implements Factory<WoundDiagnosisViewModel> {
  private final Provider<WoundDiagnosisRepository> repositoryProvider;

  public WoundDiagnosisViewModel_Factory(Provider<WoundDiagnosisRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public WoundDiagnosisViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static WoundDiagnosisViewModel_Factory create(
      Provider<WoundDiagnosisRepository> repositoryProvider) {
    return new WoundDiagnosisViewModel_Factory(repositoryProvider);
  }

  public static WoundDiagnosisViewModel newInstance(WoundDiagnosisRepository repository) {
    return new WoundDiagnosisViewModel(repository);
  }
}
