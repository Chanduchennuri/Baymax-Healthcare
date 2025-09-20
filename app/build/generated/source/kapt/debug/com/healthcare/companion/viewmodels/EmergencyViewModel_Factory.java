package com.healthcare.companion.viewmodels;

import com.healthcare.companion.repository.EmergencyRepository;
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
public final class EmergencyViewModel_Factory implements Factory<EmergencyViewModel> {
  private final Provider<EmergencyRepository> repositoryProvider;

  public EmergencyViewModel_Factory(Provider<EmergencyRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public EmergencyViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static EmergencyViewModel_Factory create(
      Provider<EmergencyRepository> repositoryProvider) {
    return new EmergencyViewModel_Factory(repositoryProvider);
  }

  public static EmergencyViewModel newInstance(EmergencyRepository repository) {
    return new EmergencyViewModel(repository);
  }
}
